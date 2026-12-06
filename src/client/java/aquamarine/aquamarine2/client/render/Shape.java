package aquamarine.aquamarine2.client.render;

/**
 * Rounded rectangle in logical units, optionally smooth-merged with a second rounded rectangle.
 * The merge is evaluated in the shader as a smooth union of both distance fields, which produces
 * a seamless liquid transition between the two shapes.
 */
public final class Shape {
    float x;
    float y;
    float w;
    float h;
    float tl;
    float tr;
    float br;
    float bl;
    boolean merged;
    float mx;
    float my;
    float mw;
    float mh;
    float mr;
    float smooth;

    private Shape(float x, float y, float w, float h) {
        this.x = x;
        this.y = y;
        this.w = Math.max(0f, w);
        this.h = Math.max(0f, h);
    }

    public static Shape rect(float x, float y, float w, float h) {
        return new Shape(x, y, w, h);
    }

    public static Shape rect(float x, float y, float w, float h, float radius) {
        return new Shape(x, y, w, h).radius(radius);
    }

    public static Shape circle(float cx, float cy, float radius) {
        return new Shape(cx - radius, cy - radius, radius * 2f, radius * 2f).radius(radius);
    }

    public Shape radius(float r) {
        tl = tr = br = bl = r;
        return this;
    }

    public Shape radii(float topLeft, float topRight, float bottomRight, float bottomLeft) {
        tl = topLeft;
        tr = topRight;
        br = bottomRight;
        bl = bottomLeft;
        return this;
    }

    public Shape merge(float x, float y, float w, float h, float radius, float smoothness) {
        if (w <= 0f || h <= 0f) {
            merged = false;
            return this;
        }
        merged = true;
        mx = x;
        my = y;
        mw = w;
        mh = h;
        mr = radius;
        smooth = smoothness;
        return this;
    }

    /**
     * Joins a second rounded rectangle with a plain circular fillet of the given radius where the
     * outlines meet, instead of the liquid blend of {@link #merge}.
     */
    public Shape fillet(float x, float y, float w, float h, float radius, float fillet) {
        return merge(x, y, w, h, radius, -Math.max(0.01f, fillet));
    }

    public Shape expand(float amount) {
        Shape s = new Shape(x - amount, y - amount, w + amount * 2f, h + amount * 2f)
                .radii(tl + amount, tr + amount, br + amount, bl + amount);
        if (merged) {
            s.merge(mx - amount, my - amount, mw + amount * 2f, mh + amount * 2f, mr + amount, smooth);
        }
        return s;
    }

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float width() {
        return w;
    }

    public float height() {
        return h;
    }
}
