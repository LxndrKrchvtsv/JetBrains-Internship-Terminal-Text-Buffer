package org.aleksandr_krichevtsov.terminal_text_buffer;

public final class CellStyle {
	private static final int BOLD_SHIFT = 0;
	private static final int ITALIC_SHIFT = 1;
	private static final int UNDERLINE_SHIFT = 2;
	private static final int FG_SHIFT = 3;
	private static final int BG_SHIFT = 8;

	private static final int BOOLEAN_MASK = 1;
	private static final int COLOR_MASK = 31;

	private CellStyle() {
		throw new UnsupportedOperationException("Unable to instantiate a CellStyle (the utilitarian class)");
	}

	public static int pack(TerminalColor fg, TerminalColor bg, boolean isBold, boolean isItalic, boolean isUnderline) {
		int style = 0;

		style |= ((isBold ? 1 : 0) << BOLD_SHIFT);
		style |= ((isItalic ? 1 : 0) << ITALIC_SHIFT);
		style |= ((isUnderline ? 1 : 0) << UNDERLINE_SHIFT);

		style |= (fg.getCode() << FG_SHIFT);
		style |= (bg.getCode() << BG_SHIFT);

		return style;
	}

	public static TerminalColor getForeground(int packedStyle) {
		int colorCode = (packedStyle >> FG_SHIFT) & COLOR_MASK;

		return TerminalColor.fromCode(colorCode);
	}

	public static TerminalColor getBackground(int packedStyle) {
		int colorCode = (packedStyle >> BG_SHIFT) & COLOR_MASK;

		return TerminalColor.fromCode(colorCode);
	}

	public static boolean isBold(int packedStyle) {
		return ((packedStyle >> BOLD_SHIFT) & BOOLEAN_MASK) == 1;
	}

	public static boolean isItalic(int packedStyle) {
		return ((packedStyle >> ITALIC_SHIFT) & BOOLEAN_MASK) == 1;
	}

	public static boolean isUnderline(int packedStyle) {
		return ((packedStyle >> UNDERLINE_SHIFT) & BOOLEAN_MASK) == 1;
	}
}
