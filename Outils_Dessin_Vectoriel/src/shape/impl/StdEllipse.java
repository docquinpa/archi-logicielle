package shape.impl;

import java.awt.Point;

import shape.EColor;
import shape.Ellipse;
import shape.visitor.ShapeVisitor;

public class StdEllipse implements Ellipse {

	private Point center;
	private int horizontalRadius;
	private int verticalRadius;
	private EColor color;

	public StdEllipse(Point c, int hRad, int vRad, EColor col) {
		checkCondition(c, hRad, vRad, col);
		this.center = c;
		this.horizontalRadius = hRad;
		this.verticalRadius = vRad;
		this.color = col;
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
	public int getHorizontalRadius() {
		return horizontalRadius;
	}

	@Override
	public void setHorizontalRadius(int r) {
		if (r < 0) {
			throw new IllegalArgumentException("Le rayon doit être positif");
		}
		this.horizontalRadius = r;
	}

	@Override
	public int getVerticalRadius() {
		return verticalRadius;
	}

	@Override
	public void setVerticalRadius(int r) {
		if (r < 0) {
			throw new IllegalArgumentException("Le rayon doit être positif");
		}
		this.verticalRadius = r;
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
		visitor.visitEllipse(this);

	}

	private void checkCondition(Point c, int hRad, int vRad, EColor col) {
		if (c == null || c.x < 0 || c.y < 0) {
			throw new IllegalArgumentException("Le point doit être des coordonnées positives");
		}
		if (hRad < 0) {
			throw new IllegalArgumentException("Le rayon doit être positif");
		}
		if (vRad < 0) {
			throw new IllegalArgumentException("Le rayon doit être positif");
		}
		if (col == null) {
			throw new IllegalArgumentException("La couleur est nulle");
		}
	}

}
