package shape.visitor;

import java.awt.Graphics;
import java.awt.Point;

import shape.Circle;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.Shape;
import shape.ShapeGroup;

public class DrawShapeVisitor implements ShapeVisitor {
	private Graphics g;

	public DrawShapeVisitor(Graphics g) {
		if (g == null) {
			throw new IllegalArgumentException("Graphique null");
		}
		this.g = g;
	}

	@Override
	public void visitRectangle(Rectangle r) {
		if (r == null) {
			throw new IllegalArgumentException("Le rectangle ne doit pas être nul");
		}
		g.setColor(r.getColor().getAwtColor());
		Point p1 = r.getCoordX1();
		Point p2 = r.getCoordX2();
		int width = p2.x - p1.x;
		int height = p2.y - p1.y;
		g.drawRect(p1.x, p1.y, width, height);

	}

	@Override
	public void visitLine(Line l) {
		if (l == null) {
			throw new IllegalArgumentException("La ligne ne doit pas être nulle");
		}
		g.setColor(l.getColor().getAwtColor());
		Point p1 = l.getCoordX1();
		Point p2 = l.getCoordX2();
		g.drawLine(p1.x, p1.y, p2.x, p2.y);

	}

	@Override
	public void visitCircle(Circle c) {
		if (c == null) {
			throw new IllegalArgumentException("Le cercle ne doit pas être nul");
		}
		g.setColor(c.getColor().getAwtColor());
		Point cent = c.getCenter();
		int r = c.getRadius();
		g.drawOval(cent.x - r, cent.y - r, 2 * r, 2 * r);

	}

	@Override
	public void visitEllipse(Ellipse e) {
		if (e == null) {
			throw new IllegalArgumentException("L'ellipse ne doit pas être nulle");
		}
		g.setColor(e.getColor().getAwtColor());
		Point cent = e.getCenter();
		int hR = e.getHorizontalRadius();
		int vR = e.getVerticalRadius();
		g.drawOval(cent.x - hR, cent.y - vR, 2 * hR, 2 * vR);

	}

	@Override
	public void visitShapeGroup(ShapeGroup g) {
		if (g == null) {
			throw new IllegalArgumentException("Le groupe ne doit pas être nul");
		}
		for (Shape s : g.getShapes()) {
			s.accept(this);
		}

	}

}
