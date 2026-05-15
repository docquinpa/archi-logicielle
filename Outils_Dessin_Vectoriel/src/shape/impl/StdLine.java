package shape.impl;

import java.awt.Point;

import shape.EColor;
import shape.Line;
import shape.visitor.ShapeVisitor;

public class StdLine implements Line {

	private Point p1;
	private Point p2;
	private EColor color;

	public StdLine(Point x1, Point x2, EColor c) {
		checkCondition(x1, x2, c);
		this.p1 = x1;
		this.p2 = x2;
		this.color = c;
	}

	@Override
	public Point getCoordX1() {

		return p1;
	}

	@Override
	public void setCoordX1(Point x1) {
		if (x1 == null || x1.x < 0 || x1.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		this.p1 = x1;
	}

	@Override
	public Point getCoordX2() {

		return p2;
	}

	@Override
	public void setCoordX2(Point x2) {
		if (x2 == null || x2.x < 0 || x2.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		this.p2 = x2;
	}

	@Override
	public EColor getColor() {

		return color;
	}

	@Override
	public void setColor(EColor c) {
		if (c == null) {
			throw new IllegalArgumentException("La couleur est nulle");
		}
		this.color = c;
	}

	@Override
	public void accept(ShapeVisitor visitor) {
		visitor.visitLine(this);

	}

	private void checkCondition(Point x1, Point x2, EColor c) {
		if (x1 == null || x1.x < 0 || x1.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		if (x2 == null || x2.x < 0 || x2.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		if (c == null) {
			throw new IllegalArgumentException("La couleur est nulle");
		}
	}

}
