package shape;

import java.awt.Color;

public enum EColor {
	BLUE(Color.blue), RED(Color.red), GREEN(Color.green), YELLOW(Color.yellow), BLACK(Color.black); 

	private final Color c;

	EColor(Color c) {
		this.c = c;
	}

	public Color getAwtColor() {
		return c;
	}

	@Override
	public String toString() {
		return this.name().toLowerCase();
	}
}
