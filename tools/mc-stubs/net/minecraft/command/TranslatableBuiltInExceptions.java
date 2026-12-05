package net.minecraft.command;

import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.text.Text;

public class TranslatableBuiltInExceptions implements BuiltInExceptionProvider {
	private static Dynamic2CommandExceptionType DOUBLE_TOO_LOW;
	private static Dynamic2CommandExceptionType DOUBLE_TOO_HIGH;
	private static Dynamic2CommandExceptionType FLOAT_TOO_LOW;
	private static Dynamic2CommandExceptionType FLOAT_TOO_HIGH;
	private static Dynamic2CommandExceptionType INTEGER_TOO_LOW;
	private static Dynamic2CommandExceptionType INTEGER_TOO_HIGH;
	private static Dynamic2CommandExceptionType LONG_TOO_LOW;
	private static Dynamic2CommandExceptionType LONG_TOO_HIGH;
	private static DynamicCommandExceptionType LITERAL_INCORRECT;
	private static SimpleCommandExceptionType READER_EXPECTED_START_QUOTE;
	private static SimpleCommandExceptionType READER_EXPECTED_END_QUOTE;
	private static DynamicCommandExceptionType READER_INVALID_ESCAPE;
	private static DynamicCommandExceptionType READER_INVALID_BOOL;
	private static DynamicCommandExceptionType READER_INVALID_INT;
	private static SimpleCommandExceptionType READER_EXPECTED_INT;
	private static DynamicCommandExceptionType READER_INVALID_LONG;
	private static SimpleCommandExceptionType READER_EXPECTED_LONG;
	private static DynamicCommandExceptionType READER_INVALID_DOUBLE;
	private static SimpleCommandExceptionType READER_EXPECTED_DOUBLE;
	private static DynamicCommandExceptionType READER_INVALID_FLOAT;
	private static SimpleCommandExceptionType READER_EXPECTED_FLOAT;
	private static SimpleCommandExceptionType READER_EXPECTED_BOOL;
	private static DynamicCommandExceptionType READER_EXPECTED_SYMBOL;
	private static SimpleCommandExceptionType DISPATCHER_UNKNOWN_COMMAND;
	private static SimpleCommandExceptionType DISPATCHER_UNKNOWN_ARGUMENT;
	private static SimpleCommandExceptionType DISPATCHER_EXPECTED_ARGUMENT_SEPARATOR;
	private static DynamicCommandExceptionType DISPATCHER_PARSE_EXCEPTION;
	public Dynamic2CommandExceptionType doubleTooLow() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType doubleTooHigh() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType floatTooLow() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType floatTooHigh() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType integerTooLow() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType integerTooHigh() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType longTooLow() { throw new UnsupportedOperationException(); }
	public Dynamic2CommandExceptionType longTooHigh() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType literalIncorrect() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedStartOfQuote() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedEndOfQuote() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerInvalidEscape() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerInvalidBool() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerInvalidInt() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedInt() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerInvalidLong() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedLong() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerInvalidDouble() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedDouble() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerInvalidFloat() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedFloat() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType readerExpectedBool() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType readerExpectedSymbol() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType dispatcherUnknownCommand() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType dispatcherUnknownArgument() { throw new UnsupportedOperationException(); }
	public SimpleCommandExceptionType dispatcherExpectedArgumentSeparator() { throw new UnsupportedOperationException(); }
	public DynamicCommandExceptionType dispatcherParseException() { throw new UnsupportedOperationException(); }
}
