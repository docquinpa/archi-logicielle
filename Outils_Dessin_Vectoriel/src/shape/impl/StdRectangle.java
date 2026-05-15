package shape.impl;

import java.awt.Point;

import shape.EColor;
import shape.Rectangle;
import shape.visitor.ShapeVisitor;

public class StdRectangle implements Rectangle {
	private Point p1;
	private Point p2;
	private EColor color;

	public StdRectangle(Point x1, Point x2, EColor c) {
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
		if (x1 == null || x1.x < 0 || x1.y < 0 || x1.x >= p2.x || x1.y >= p2.y) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives et valide");
		}
		this.p1 = x1;
	}

	@Override
	public Point getCoordX2() {
		return p2;
	}

	@Override
	public void setCoordX2(Point x2) {
		if (x2 == null || x2.x < 0 || x2.y < 0 || x2.x <= p1.x || x2.y <= p1.y) {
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
		visitor.visitRectangle(this);

	}

	private void checkCondition(Point x1, Point x2, EColor c) {
		if (x1 == null || x1.x < 0 || x1.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		if (x2 == null || x2.x < 0 || x2.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		if (x1.x >= x2.x || x1.y >= x2.y) {
			throw new IllegalArgumentException("Couple de points invalides");
		}
		if (c == null) {
			throw new IllegalArgumentException("La couleur est nulle");
		}
	}

}
