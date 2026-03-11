
import org.aleksandr_krichevtsov.terminal_text_buffer.TerminalLine;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TerminalLineTest {

	@Test
	void shouldInitializeWithDefaultValues() {
		TerminalLine line = new TerminalLine(5);

		assertEquals("     ", line.getText());

		for (int i = 0; i < 5; i++) {
			assertEquals(TerminalLine.DEFAULT_CHAR_VALUE, line.charAt(i));
			assertEquals(TerminalLine.DEFAULT_STYLE, line.styleAt(i));
		}
	}

	@Test
	void shouldSetCharacterAndStyleAtIndex() {
		TerminalLine line = new TerminalLine(5);

		line.set(2, 'A', 99);

		assertEquals("  A  ", line.getText());
		assertEquals('A', line.charAt(2));
		assertEquals(99, line.styleAt(2));

		assertEquals(TerminalLine.DEFAULT_STYLE, line.styleAt(1));
	}

	@Test
	void shouldClearLineToDefaultValues() {
		TerminalLine line = new TerminalLine(5);
		line.set(0, 'X', 10);
		line.set(4, 'Y', 20);

		line.clear();

		assertEquals("     ", line.getText());
		assertEquals(TerminalLine.DEFAULT_STYLE, line.styleAt(0));
		assertEquals(TerminalLine.DEFAULT_STYLE, line.styleAt(4));
	}

	@Test
	void shouldClearLineWithSpecificStyle() {
		TerminalLine line = new TerminalLine(3);
		line.set(0, 'A', 5);

		int newBackgroundStyle = 42;
		line.clear(newBackgroundStyle);

		assertEquals("   ", line.getText());
		for (int i = 0; i < 3; i++) {
			assertEquals(newBackgroundStyle, line.styleAt(i));
		}
	}

	@Test
	void shouldFillEntireLine() {
		TerminalLine line = new TerminalLine(4);

		line.fill('*', 77);

		assertEquals("****", line.getText());
		for (int i = 0; i < 4; i++) {
			assertEquals('*', line.charAt(i));
			assertEquals(77, line.styleAt(i));
		}
	}

	@Test
	void shouldInsertCharacterAndShiftRight() {
		TerminalLine line = new TerminalLine(5);

		line.set(0, 'H', 1);
		line.set(1, 'e', 2);
		line.set(2, 'l', 3);
		line.set(3, 'l', 4);
		line.set(4, 'o', 5);

		line.insert(1, 'X', 99);

		assertEquals("HXell", line.getText());

		assertEquals(1, line.styleAt(0));
		assertEquals(99, line.styleAt(1));
		assertEquals(2, line.styleAt(2));
		assertEquals(3, line.styleAt(3));
		assertEquals(4, line.styleAt(4));
	}

	@Test
	void shouldReturnPackedDroppedDataOnInsert() {
		TerminalLine line = new TerminalLine(4);

		line.set(0, 'A', 10);
		line.set(1, 'B', 20);
		line.set(2, 'C', 30);
		line.set(3, 'D', 40);

		long droppedData = line.insert(0, 'X', 99);

		char droppedChar = (char) (droppedData & 0xFFFFL);
		int droppedStyle = (int) (droppedData >> 32);

		assertEquals('D', droppedChar, "Dropped character should be 'D'");
		assertEquals(40, droppedStyle, "Dropped style should be 40");

		assertEquals("XABC", line.getText());
	}

	@Test
	void shouldInsertAtTheVeryEndWithoutShifting() {
		TerminalLine line = new TerminalLine(3);

		line.set(0, '1', 1);
		line.set(1, '2', 2);
		line.set(2, '3', 3);

		long droppedData = line.insert(2, 'X', 99);

		char droppedChar = (char) (droppedData & 0xFFFFL);
		int droppedStyle = (int) (droppedData >> 32);

		assertEquals('3', droppedChar);
		assertEquals(3, droppedStyle);

		assertEquals("12X", line.getText());
		assertEquals(99, line.styleAt(2));
	}
}