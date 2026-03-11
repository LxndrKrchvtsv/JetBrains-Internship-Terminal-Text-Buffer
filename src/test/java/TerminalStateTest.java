import org.aleksandr_krichevtsov.terminal_text_buffer.CellStyle;
import org.aleksandr_krichevtsov.terminal_text_buffer.TerminalColor;
import org.aleksandr_krichevtsov.terminal_text_buffer.TerminalState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TerminalStateTest {

	@Test
	void shouldInitializeAtTopLeftWithDefaultStyle() {
		TerminalState state = new TerminalState(80, 24);

		assertEquals(0, state.getX(), "Initial X should be 0");
		assertEquals(0, state.getY(), "Initial Y should be 0");

		int defaultStyle = CellStyle.pack(TerminalColor.DEFAULT, TerminalColor.DEFAULT, false, false, false);

		assertEquals(defaultStyle, state.getCurrentStyle(), "Initial style should be DEFAULT");
	}

	@Test
	void shouldMoveCursorWithinBound() {
		TerminalState state = new TerminalState(80, 24);

		state.moveRight(10);
		state.moveDown(5);

		assertEquals(10, state.getX());
		assertEquals(5, state.getY());

		state.moveLeft(3);
		state.moveUp(2);

		assertEquals(7, state.getX());
		assertEquals(3, state.getY());
	}

	@Test
	void shouldNotMoveOutsideScreenBounds() {
		TerminalState state = new TerminalState(10, 10);

		state.moveLeft(20);
		state.moveUp(20);

		assertEquals(0, state.getX(), "X should not drop below 0");
		assertEquals(0, state.getY(), "Y should not drop below 0");

		state.moveRight(50);
		state.moveDown(50);

		assertEquals(9, state.getX(), "X should not exceed width - 1");
		assertEquals(9, state.getY(), "Y should not exceed height - 1");
	}

	@Test
	void shouldSetCursorPositionWithClamping() {
		TerminalState state = new TerminalState(80, 24);

		state.setCursor(1000, -5);

		assertEquals(79, state.getX());
		assertEquals(0, state.getY());
	}
}
