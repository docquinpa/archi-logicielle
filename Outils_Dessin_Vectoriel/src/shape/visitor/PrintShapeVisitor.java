package shape.visitor;

import java.awt.Point;
import java.io.PrintWriter;

import shape.Circle;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.ShapeGroup;

public class PrintShapeVisitor implements ShapeVisitor {
	private PrintWriter writer;

	public PrintShapeVisitor(PrintWriter writer) {
		if (writer == null) {
			throw new IllegalArgumentException("Le writer ne doit pas être nul");
		}
		this.writer = writer;
	}

	@Override
	public void visitRectangle(Rectangle r) {
		if (r == null) {
			throw new IllegalArgumentException("Le rectangle ne doit pas être nul");
		}
		Point p1 = r.getCoordX1();
		Point p2 = r.getCoordX2();
		writer.print(
				"rectangle " + p1.x + " " + p1.y + " " + p2.x + " " + p2.y + " " + r.getColor().name().toLowerCase());

	}

	@Override
	public void visitLine(Line l) {
		if (l == null) {
			throw new IllegalArgumentException("La ligne ne doit pas être nulle");
		}
		Point p1 = l.getCoordX1();
		Point p2 = l.getCoordX2();
		writer.print("line " + p1.x + " " + p1.y + " " + p2.x + " " + p2.y + " " + l.getColor().name().toLowerCase());

	}

	@Override
	public void visitCircle(Circle c) {
		if (c == null) {
			throw new IllegalArgumentException("Le cercle ne doit pas être nul");
		}
		Point cent = c.getCenter();
		writer.print("circle " + cent.x + " " + cent.y + " " + c.getRadius() + " " + c.getColor().name().toLowerCase());
	}

	@Override
	public void visitEllipse(Ellipse e) {
		if (e == null) {
			throw new IllegalArgumentException("L'ellipse ne doit pas être nulle");
		}
		Point cent = e.getCenter();
		writer.print("ellipse " + cent.x + " " + cent.y + " " + e.getHorizontalRadius() + " " + e.getVerticalRadius()
				+ " " + e.getColor().name().toLowerCase());

	}

	@Override
	public void visitShapeGroup(ShapeGroup g) {
		if (g == null) {
			throw new IllegalArgumentException("Le groupe ne doit pas être nul");
		}
		writer.print("group " + "[" + g.getName() + "]");

	}

}
