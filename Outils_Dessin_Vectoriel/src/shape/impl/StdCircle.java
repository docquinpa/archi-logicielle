package shape.impl;

import java.awt.Point;

import shape.Circle;
import shape.EColor;
import shape.visitor.ShapeVisitor;

public class StdCircle implements Circle {

	private Point center;
	private int radius;
	private EColor color;

	public StdCircle(Point cent, int rad, EColor c) {
		checkCondition(cent, rad, c);
		this.center = cent;
		this.radius = rad;
		this.color = c;
	}

	@Override
	public Point getCenter() {

		return center;
	}

	@Override
	public void setCenter(Point cent) {
		if (cent == null || cent.x < 0 || cent.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		this.center = cent;
	}

	@Override
	public int getRadius() {
		return radius;
	}

	@Override
	public void setRadius(int r) {
		if (r < 0) {
			throw new IllegalArgumentException("Le rayon doit être positif");
		}
		this.radius = r;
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
		visitor.visitCircle(this);

	}

	private void checkCondition(Point cent, int rad, EColor c) {
		if (cent == null || cent.x < 0 || cent.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		if (rad < 0) {
			throw new IllegalArgumentException("Le rayon doit être positif");
		}
		if (c == null) {
			throw new IllegalArgumentException("La couleur est nulle");
		}
	}

}
