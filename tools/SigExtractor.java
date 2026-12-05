import com.sun.source.tree.*;
import javax.lang.model.element.Modifier;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.Trees;

import javax.tools.*;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

/**
 * Parses decompiled Minecraft sources (parse-only, no symbol resolution) and
 * emits faithful Java STUB files: same packages, hierarchy, generics, static-ness,
 * varargs, record/enum/annotation shapes -- bodies replaced by
 * `throw new UnsupportedOperationException()` (omitted for abstract/native/interface-abstract).
 *
 * Usage: java SigExtractor <srcRoot> <outRoot>
 */
public class SigExtractor {

    static final Set<String> KEEP_IMPORT_PREFIXES = Set.of(
            "java.", "javax.lang.model", "javax.annotation.processing",
            "org.joml.", "com.google.gson.", "org.slf4j.",
            "com.mojang.authlib.", "com.mojang.serialization.", "com.mojang.datafixers.",
            "com.mojang.brigadier.", "org.lwjgl.", "org.jetbrains.", "org.jspecify.",
            "javax.annotation.", "org.apache.commons.", "it.unimi."
    );

    static SourcePositions POS;
    static CharSequence SOURCE_TEXT;

    public static void main(String[] args) throws Exception {
        Path srcRoot = Paths.get(args[0]).toAbsolutePath().normalize();
        Path outRoot = Paths.get(args[1]).toAbsolutePath().normalize();
        List<Path> files = new ArrayList<>();
        try (Stream<Path> walk = Files.walk(srcRoot)) {
            walk.filter(p -> p.toString().endsWith(".java"))
                    .filter(p -> !p.getFileName().toString().equals("package-info.java"))
                    .filter(p -> !p.getFileName().toString().equals("module-info.java"))
                    .forEach(files::add);
        }
        files.sort(Comparator.naturalOrder());
        System.err.println("Parsing " + files.size() + " files...");

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diags = new DiagnosticCollector<>();
        StandardJavaFileManager fm = compiler.getStandardFileManager(diags, null, StandardCharsets.UTF_8);
        Iterable<? extends JavaFileObject> units = fm.getJavaFileObjectsFromPaths(files);
        JavacTask task = (JavacTask) compiler.getTask(null, fm, diags,
                List.of("-proc:none", "-encoding", "UTF-8"), null, units);
        Trees trees = Trees.instance(task);
        POS = trees.getSourcePositions();
        Iterable<? extends CompilationUnitTree> parsed = task.parse();

        long parseErr = diags.getDiagnostics().stream().filter(d -> d.getKind() == Diagnostic.Kind.ERROR).count();
        System.err.println("Parse errors: " + parseErr + " (of " + diags.getDiagnostics().size() + " diagnostics)");

        Set<String> treePackages = new HashSet<>();
        for (Path p : files) {
            Path rel = srcRoot.relativize(p);
            String pkg = rel.getParent() == null ? "" : rel.getParent().toString().replace(File.separatorChar, '.');
            treePackages.add(pkg);
        }

        int emitted = 0, failed = 0;
        for (CompilationUnitTree unit : parsed) {
            try {
                if (emitUnit(unit, outRoot, treePackages)) emitted++;
            } catch (Exception e) {
                failed++;
                System.err.println("FAILED " + unit.getSourceFile() + ": " + e);
            }
        }
        System.err.println("Emitted " + emitted + " top-level stubs (" + failed + " failures) -> " + outRoot);
        fm.close();
    }

    static boolean emitUnit(CompilationUnitTree unit, Path outRoot, Set<String> treePackages) throws IOException {
        CURRENT = unit;
        SOURCE_TEXT = unit.getSourceFile().getCharContent(true);
        String pkg = unit.getPackageName() == null ? "" : unit.getPackageName().toString();

        // filter imports
        List<String> imports = new ArrayList<>();
        for (ImportTree imp : unit.getImports()) {
            if (imp.isStatic()) continue;
            String q = imp.getQualifiedIdentifier().toString();
            if (q.endsWith(".*")) {
                imports.add(q); // wildcards resolve via sourcepath / materialized externals
                continue;
            }
            imports.add(q); // keep everything: tree via sourcepath, externals via ext-stubs
        }

        List<? extends Tree> decls = unit.getTypeDecls();
        if (decls.isEmpty()) return false;

        // one output file per top-level type
        ClassTree top = (ClassTree) decls.get(0);
        String name = top.getSimpleName().toString();
        if (name.isEmpty()) return false;

        StringBuilder sb = new StringBuilder();
        if (!pkg.isEmpty()) sb.append("package ").append(pkg).append(";\n\n");
        for (String i : imports) sb.append("import ").append(i).append(";\n");
        if (!imports.isEmpty()) sb.append('\n');

        emitType(sb, top, 0);

        Path outFile = outRoot.resolve(pkg.replace('.', '/')).resolve(name + ".java");
        Files.createDirectories(outFile.getParent());
        Files.writeString(outFile, sb.toString(), StandardCharsets.UTF_8);

        // any additional top-level types in the same file (rare)
        for (int i = 1; i < decls.size(); i++) {
            ClassTree extra = (ClassTree) decls.get(i);
            String en = extra.getSimpleName().toString();
            if (en.isEmpty()) continue;
            StringBuilder sb2 = new StringBuilder();
            if (!pkg.isEmpty()) sb2.append("package ").append(pkg).append(";\n\n");
            for (String imp : imports) sb2.append("import ").append(imp).append(";\n");
            if (!imports.isEmpty()) sb2.append('\n');
            emitType(sb2, extra, 0);
            Path out2 = outRoot.resolve(pkg.replace('.', '/')).resolve(en + ".java");
            Files.createDirectories(out2.getParent());
            Files.writeString(out2, sb2.toString(), StandardCharsets.UTF_8);
        }
        return true;
    }

    static boolean keepImport(String q, Set<String> treePackages) {
        for (String pfx : KEEP_IMPORT_PREFIXES) {
            if (q.startsWith(pfx)) {
                // exclude in-tree packages that got listed by accident (com.mojang.blaze3d is in tree)
                String pkg = q.contains(".") ? q.substring(0, q.lastIndexOf('.')) : q;
                if (q.startsWith("com.mojang.blaze3d") || treePackages.contains(pkg)) {
                    // in-tree: keep only if package actually exists in tree (it does)
                    if (treePackages.contains(pkg)) return true;
                }
                return true;
            }
        }
        // in-tree packages (net.minecraft..., com.mojang.blaze3d, com.mojang.realmsclient...)
        String pkg = q.contains(".") ? q.substring(0, q.lastIndexOf('.')) : q;
        if (treePackages.contains(pkg)) return true;
        return false;
    }

    // ------------------------------------------------------------------ types

    static void emitType(StringBuilder sb, Tree t, int indent) {
        if (!(t instanceof ClassTree c)) return;
        String ind = "\t".repeat(indent);
        switch (c.getKind()) {
            case ENUM -> emitEnum(sb, c, indent);
            case RECORD -> emitRecord(sb, c, indent);
            case ANNOTATION_TYPE -> emitAnnotation(sb, c, indent);
            default -> emitClass(sb, c, indent);
        }
    }

    static Set<Modifier> flags(Tree t) {
        if (t instanceof ClassTree c) return c.getModifiers().getFlags();
        if (t instanceof MethodTree m) return m.getModifiers().getFlags();
        if (t instanceof VariableTree v) return v.getModifiers().getFlags();
        return EnumSet.noneOf(Modifier.class);
    }

    static String modString(Set<Modifier> flags, Set<Modifier> drop) {
        List<String> out = new ArrayList<>();
        for (Modifier m : new Modifier[]{
                Modifier.PUBLIC, Modifier.PROTECTED, Modifier.PRIVATE,
                Modifier.ABSTRACT, Modifier.STATIC, Modifier.FINAL,
                Modifier.SYNCHRONIZED, Modifier.NATIVE, Modifier.STRICTFP,
                Modifier.TRANSIENT, Modifier.VOLATILE, Modifier.DEFAULT}) {
            if (flags.contains(m) && !drop.contains(m)) out.add(m.toString().toLowerCase(Locale.ROOT));
        }
        return out.isEmpty() ? "" : String.join(" ", out) + " ";
    }

    static final Set<Modifier> DROP_TYPE_MODS = Set.of(Modifier.SEALED, Modifier.NON_SEALED);

    static void emitClass(StringBuilder sb, ClassTree c, int indent) {
        String ind = "\t".repeat(indent);
        boolean isInterface = c.getKind() == Tree.Kind.INTERFACE || c.getKind() == Tree.Kind.ANNOTATION_TYPE;
        String name = c.getSimpleName().toString();
        if (name.isEmpty()) return;

        Set<Modifier> mods = new LinkedHashSet<>(c.getModifiers().getFlags());
        mods.removeAll(DROP_TYPE_MODS);
        if (isInterface) mods.remove(Modifier.ABSTRACT);

        StringBuilder head = new StringBuilder(ind);
        head.append(modString(mods, DROP_TYPE_MODS));
        head.append(isInterface ? "interface " : "class ");
        head.append(name);
        head.append(typeParams(c.getTypeParameters()));
        // extends / implements
        Tree ext = c.getExtendsClause();
        List<? extends Tree> impl = c.getImplementsClause();
        if (isInterface) {
            List<String> supers = new ArrayList<>();
            if (ext != null) supers.add(slice(ext));
            for (Tree t : impl) supers.add(slice(t));
            if (!supers.isEmpty()) head.append(" extends ").append(String.join(", ", supers));
        } else {
            if (ext != null) head.append(" extends ").append(slice(ext));
            if (!impl.isEmpty()) {
                List<String> ifs = new ArrayList<>();
                for (Tree t : impl) ifs.add(slice(t));
                head.append(" implements ").append(String.join(", ", ifs));
            }
        }
        head.append(" {\n");
        sb.append(head);

        emitMembers(sb, c.getMembers(), indent + 1, isInterface, name, false, null);
        if (!isInterface) {
            boolean hasCtor = false, hasNoArg = false;
            for (Tree m : c.getMembers()) {
                if (m instanceof MethodTree mt && mt.getReturnType() == null) {
                    hasCtor = true;
                    if (mt.getParameters().isEmpty()) hasNoArg = true;
                }
            }
            if (hasCtor && !hasNoArg) {
                sb.append(ind).append("\tpublic ").append(name).append("() {}\n");
            }
        }
        sb.append(ind).append("}\n");
    }

    static void emitEnum(StringBuilder sb, ClassTree e, int indent) {
        String ind = "\t".repeat(indent);
        String name = e.getSimpleName().toString();
        if (name.isEmpty()) return;
        Set<Modifier> mods = new LinkedHashSet<>(e.getModifiers().getFlags());
        mods.removeAll(DROP_TYPE_MODS);
        List<String> supers = new ArrayList<>();
        for (Tree t : e.getImplementsClause()) supers.add(slice(t));
        StringBuilder head = new StringBuilder(ind);
        head.append(modString(mods, DROP_TYPE_MODS)).append("enum ").append(name);
        if (!supers.isEmpty()) head.append(" implements ").append(String.join(", ", supers));
        head.append(" {\n");
        sb.append(head);

        // constants: leading VariableTree members (javac puts them first)
        List<String> constNames = new ArrayList<>();
        List<Tree> bodyMembers = new ArrayList<>();
        boolean seenNonConst = false;
        for (Tree m : e.getMembers()) {
            if (!seenNonConst && m instanceof VariableTree v && !v.getName().contentEquals("")
                    && v.getType() != null && name.equals(v.getType().toString())) {
                constNames.add(v.getName().toString());
            } else {
                seenNonConst = true;
                bodyMembers.add(m);
            }
        }
        if (!constNames.isEmpty()) {
            sb.append(ind).append('\t').append(String.join(", ", constNames)).append(";\n");
        }
        boolean hasCtor = bodyMembers.stream().anyMatch(m ->
                m instanceof MethodTree mt && mt.getReturnType() == null);
        if (hasCtor && !constNames.isEmpty()) {
            // ensure a no-arg constructor exists so `CONST;` compiles
            boolean noArg = bodyMembers.stream().anyMatch(m ->
                    m instanceof MethodTree mt && mt.getReturnType() == null
                            && mt.getParameters().isEmpty());
            if (!noArg) sb.append(ind).append('\t').append(name).append("() {}\n");
        }
        emitMembers(sb, bodyMembers, indent + 1, false, name, true, null);
        sb.append(ind).append("}\n");
    }

    static void emitRecord(StringBuilder sb, ClassTree r, int indent) {
        String ind = "\t".repeat(indent);
        String name = r.getSimpleName().toString();
        if (name.isEmpty()) return;
        Set<Modifier> mods = new LinkedHashSet<>(flags(r));
        mods.removeAll(DROP_TYPE_MODS);
        List<String> supers = new ArrayList<>();
        for (Tree t : r.getImplementsClause()) supers.add(slice(t));
        StringBuilder head = new StringBuilder(ind);
        head.append(modString(mods, DROP_TYPE_MODS)).append("record ").append(name);
        head.append(typeParams(r.getTypeParameters()));
        head.append('(');
        List<String> comps = new ArrayList<>();
        List<String> comps0 = new ArrayList<>();
        boolean inHeader = true;
        for (Tree m : r.getMembers()) {
            if (inHeader && m instanceof VariableTree v && !v.getName().contentEquals("")
                    && !flags(v).contains(Modifier.STATIC)) {
                String ty = stripTypeAnns(stripArray(slice(v.getType())));
                comps.add(ty + " " + v.getName());
                comps0.add(v.getName().toString());
            } else {
                inHeader = false;
            }
        }
        head.append(String.join(", ", comps));
        head.append(')');
        if (!supers.isEmpty()) head.append(" implements ").append(String.join(", ", supers));
        head.append(" {\n");
        sb.append(head);
        // remaining members (skip explicit accessors of components)
        Set<String> compNames = new HashSet<>(comps0);
        List<Tree> members = new ArrayList<>();
        for (Tree m : r.getMembers()) {
            if (m instanceof VariableTree v && comps0.contains(v.getName().toString())) continue;
            if (m instanceof MethodTree mt && mt.getReturnType() == null) continue; // drop ctors (canonical is implicit; others must delegate)
            if (m instanceof MethodTree mt && mt.getReturnType() != null
                    && !mt.getName().contentEquals("")
                    && compNames.contains(mt.getName().toString())
                    && mt.getParameters().isEmpty()) continue;
            members.add(m);
        }
        emitMembers(sb, members, indent + 1, false, name, false, null);
        sb.append(ind).append("}\n");
    }

    static void emitAnnotation(StringBuilder sb, ClassTree a, int indent) {
        String ind = "\t".repeat(indent);
        String name = a.getSimpleName().toString();
        if (name.isEmpty()) return;
        Set<Modifier> mods = new LinkedHashSet<>(a.getModifiers().getFlags());
        mods.removeAll(DROP_TYPE_MODS);
        sb.append(ind).append(modString(mods, DROP_TYPE_MODS)).append("@interface ").append(name).append(" {\n");
        for (Tree m : a.getMembers()) {
            if (m instanceof MethodTree mt) {
                String ty = slice(mt.getReturnType());
                sb.append(ind).append('\t').append(ty).append(' ').append(mt.getName()).append("();\n");
            } else if (m instanceof VariableTree v) {
                String ty = stripTypeAnns(slice(v.getType()));
                Tree init = v.getInitializer();
                String val = init != null ? slice(init) : defaultLiteral(ty);
                sb.append(ind).append('\t').append(ty).append(' ').append(v.getName())
                        .append(" = ").append(val).append(";\n");
            } else if (m instanceof ClassTree) {
                emitType(sb, m, indentOf(ind) + 1);
            }
        }
        sb.append(ind).append("}\n");
    }

    static int indentOf(String ind) {
        return ind.length(); // tabs
    }

    static void emitMembers(StringBuilder sb, List<? extends Tree> members, int indent,
                            boolean ownerIsInterface, String ownerName, boolean ownerIsEnum,
                            Set<String> recordComponents) {
        java.util.Set<String> seenSigs = new java.util.HashSet<>();
        String ind = "\t".repeat(indent);
        for (Tree m : members) {
            if (m instanceof VariableTree v) {
                emitField(sb, v, ind, ownerIsInterface);
            } else if (m instanceof MethodTree mt) {
                StringBuilder sigb = new StringBuilder(mt.getName()).append('(');
                for (VariableTree pt : mt.getParameters()) {
                    if (pt.getName().contentEquals("this")) continue;
                    sigb.append(stripTypeAnns(slice(pt.getType())).replaceAll("<[^>]*>", "")).append(',');
                }
                sigb.append(')');
                if (!seenSigs.add(sigb.toString())) continue; // same-erasure overload would not compile
                emitMethod(sb, mt, ind, ownerName, ownerIsEnum, ownerIsInterface);
            } else if (m instanceof ClassTree) {
                emitType(sb, m, indent);
            }
            // BlockTree (init blocks) and others: skipped
        }
    }

    static void emitField(StringBuilder sb, VariableTree v, String ind, boolean ownerIsInterface) {
        String name = v.getName().toString();
        if (name.isEmpty()) return;
        String ty = stripTypeAnns(slice(v.getType()));
        Set<Modifier> flags = v.getModifiers().getFlags();
        if (ownerIsInterface) {
            // interface fields must be initialized
            sb.append(ind).append("public static final ").append(ty).append(' ').append(name)
                    .append(" = ").append(defaultLiteral(ty)).append(";\n");
            return;
        }
        Set<Modifier> mods = new LinkedHashSet<>(flags);
        mods.remove(Modifier.FINAL); // avoid blank-final issues; bytecode access unchanged
        mods.removeAll(Set.of(Modifier.TRANSIENT, Modifier.VOLATILE));
        String mstr = modString(mods, Set.of());
        sb.append(ind).append(mstr.isEmpty() ? "public " : mstr).append(ty).append(' ').append(name).append(";\n");
    }

    static void emitMethod(StringBuilder sb, MethodTree mt, String ind, String ownerName, boolean ownerIsEnum, boolean ownerIsInterface) {
        String name = mt.getName().toString();
        boolean ctor = name.isEmpty() || name.equals("<init>") || name.equals("<clinit>");
        String ret = mt.getReturnType() == null ? null : stripTypeAnns(slice(mt.getReturnType()));

        Set<Modifier> flags = new LinkedHashSet<>(mt.getModifiers().getFlags());
        if (ownerIsEnum) {
            flags.remove(Modifier.ABSTRACT); // constant bodies implement these; stubs give them a throw-body
            flags.remove(Modifier.NATIVE);
        }
        Set<Modifier> mods = new LinkedHashSet<>(flags);
        mods.removeAll(Set.of(Modifier.DEFAULT, Modifier.SEALED, Modifier.NON_SEALED));
        // 'default' handled separately for interfaces

        StringBuilder head = new StringBuilder(ind);
        if (!ctor) {
            head.append(modString(flags, Set.of(Modifier.DEFAULT)));
            boolean wantsDefault = ownerIsInterface && !flags.contains(Modifier.ABSTRACT)
                    && !flags.contains(Modifier.STATIC) && !flags.contains(Modifier.PRIVATE)
                    && mt.getBody() != null;
            if (wantsDefault) head.append("default ");
            head.append(typeParams(mt.getTypeParameters(), false));
            head.append(ret).append(' ');
            head.append(name);
        } else {
            head.append(ownerIsEnum ? "" : "public "); // enum ctors forbid access modifiers
            head.append(typeParams(mt.getTypeParameters(), false));
            head.append(ownerName == null ? name : ownerName);
        }
        head.append('(');
        List<String> params = new ArrayList<>();
        for (VariableTree p : mt.getParameters()) {
            if (p.getName().contentEquals("this")) continue; // receiver param
            String pty = stripTypeAnns(slice(p.getType()));
            if (slice(p).contains("...")) {
                if (pty.endsWith("[]")) pty = pty.substring(0, pty.length() - 2) + "...";
                else if (!pty.contains("...")) pty = pty + "...";
            }
            params.add(pty + " " + p.getName());
        }
        head.append(String.join(", ", params)).append(')');
        if (!mt.getThrows().isEmpty()) {
            List<String> th = new ArrayList<>();
            for (Tree t : mt.getThrows()) th.add(slice(t));
            head.append(" throws ").append(String.join(", ", th));
        }

        boolean isAbstractMethod = flags.contains(Modifier.ABSTRACT)
                || flags.contains(Modifier.NATIVE)
                || (mt.getBody() == null);
        // interface default/static/private methods keep bodies (replaced by throw)
        boolean isDefaultMethod = flags.contains(Modifier.DEFAULT);

        if (isAbstractMethod && !isDefaultMethod && !flags.contains(Modifier.STATIC) && !ownerIsEnum) {
            head.append(";\n");
        } else {
            head.append(" { throw new UnsupportedOperationException(); }\n");
        }
        sb.append(head);
    }

    static String typeParams(List<? extends TypeParameterTree> tps) {
        return typeParams(tps, true);
    }

    static String typeParams(List<? extends TypeParameterTree> tps, boolean stripBounds) {
        if (tps == null || tps.isEmpty()) return "";
        List<String> parts = new ArrayList<>();
        for (TypeParameterTree tp : tps) {
            if (stripBounds || tp.getBounds().isEmpty()) {
                parts.add(tp.getName().toString());
            } else {
                List<String> bs = new ArrayList<>();
                for (Tree b : tp.getBounds()) bs.add(stripTypeAnns(slice(b)));
                parts.add(tp.getName() + " extends " + String.join(" & ", bs));
            }
        }
        return "<" + String.join(", ", parts) + ">";
    }


    /** Remove annotation markers from a type string (decompilers emit illegal `Type @Ann name` forms). */
    static String stripTypeAnns(String ty) {
        if (ty == null || ty.indexOf('@') < 0) return ty;
        String out = ty.replaceAll("@\\w+(\\s*\\([^)]*\\))?\\s*", " ").replaceAll("\\s+", " ").trim();
        return out.replaceAll("\\. +", ".");
    }

    static String slice(Tree t) {
        if (t == null) return "";
        long s = POS.getStartPosition(CURRENT, t);
        long e = POS.getEndPosition(CURRENT, t);
        if (s < 0 || e < 0 || e < s) return t.toString().trim();
        return SOURCE_TEXT.subSequence((int) s, (int) e).toString().trim();
    }

    static CompilationUnitTree CURRENT;

    static String stripArray(String ty) {
        ty = ty.trim();
        while (ty.endsWith("[]")) ty = ty.substring(0, ty.length() - 2);
        return ty;
    }

    static String stripOneArray(String ty) {
        ty = ty.trim();
        if (ty.endsWith("[]")) ty = ty.substring(0, ty.length() - 2);
        return ty;
    }

    static String defaultLiteral(String ty) {
        ty = ty.trim();
        if (ty.endsWith("[]") || ty.contains("<") || !isPrimitive(ty)) return "null";
        switch (ty) {
            case "boolean": return "false";
            case "char": return "'\\0'";
            case "byte": return "(byte) 0";
            case "short": return "(short) 0";
            case "long": return "0L";
            case "float": return "0f";
            case "double": return "0d";
            default: return "0";
        }
    }

    static boolean isPrimitive(String ty) {
        return switch (ty) {
            case "boolean", "char", "byte", "short", "int", "long", "float", "double" -> true;
            default -> false;
        };
    }
}
