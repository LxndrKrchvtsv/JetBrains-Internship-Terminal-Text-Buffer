import org.aleksandr_krichevtsov.terminal_text_buffer.CellStyle;
import org.aleksandr_krichevtsov.terminal_text_buffer.TerminalColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellStyleTest {

	@Test
	void shouldPackAndUnpackCellStyleCorrectly() {
		TerminalColor fg = TerminalColor.GREEN;
		TerminalColor bg = TerminalColor.BLUE;

		boolean isBold = true;
		boolean isItalic = false;
		boolean isUnderline = true;

		int packedStyle = CellStyle.pack(fg, bg, isBold, isItalic, isUnderline);

		assertEquals(TerminalColor.GREEN, CellStyle.getForeground(packedStyle), "Foreground color should match");
		assertEquals(TerminalColor.BLUE, CellStyle.getBackground(packedStyle), "Background color should match");

		assertTrue(CellStyle.isBold(packedStyle), "Bold flag should be true");
		assertFalse(CellStyle.isItalic(packedStyle), "Italic flag should be false");
		assertTrue(CellStyle.isUnderline(packedStyle), "Underline flag should be true");
	}

	@Test
	void shouldPackAndUnpackDefaultStyle() {
		int packedStyle = CellStyle.pack(TerminalColor.DEFAULT, TerminalColor.DEFAULT, false, false, false);

		assertEquals(TerminalColor.DEFAULT, CellStyle.getForeground(packedStyle));
		assertEquals(TerminalColor.DEFAULT, CellStyle.getBackground(packedStyle));

		assertFalse(CellStyle.isBold(packedStyle));
		assertFalse(CellStyle.isItalic(packedStyle));
		assertFalse(CellStyle.isUnderline(packedStyle));
	}
}
