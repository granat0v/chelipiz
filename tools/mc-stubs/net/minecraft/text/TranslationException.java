package net.minecraft.text;

import java.util.Locale;

public class TranslationException extends IllegalArgumentException {
	public TranslationException(TranslatableTextContent text, String message) { throw new UnsupportedOperationException(); }
	public TranslationException(TranslatableTextContent text, int index) { throw new UnsupportedOperationException(); }
	public TranslationException(TranslatableTextContent text, Throwable cause) { throw new UnsupportedOperationException(); }
	public TranslationException() {}
}
