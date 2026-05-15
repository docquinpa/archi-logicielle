package shape.visitor;

import java.util.List;

import shape.Circle;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.Shape;
import shape.ShapeGroup;

public class UnGroupVisitor implements ShapeVisitor {
	private List<Shape> children = null;

	@Override
	public void visitRectangle(Rectangle r) {
		if (r == null) {
			throw new IllegalArgumentException("Le rectangle ne doit pas être nul");
		}
	}

	@Override
	public void visitLine(Line l) {
		if (l == null) {
			throw new IllegalArgumentException("La ligne ne doit pas être nulle");
		}
	}

	@Override
	public void visitCircle(Circle c) {
		if (c == null) {
			throw new IllegalArgumentException("Le cercle ne doit pas être nul");
		}
	}

	@Override
	public void visitEllipse(Ellipse e) {
		if (e == null) {
			throw new IllegalArgumentException("L'ellipse ne doit pas être nulle");
		}
	}

	@Override
	public void visitShapeGroup(ShapeGroup g) {
		if (g == null) {
			throw new IllegalArgumentException("Le groupe ne doit pas être nul");
		}
		this.children = g.getShapes();
	}

	public List<Shape> getChildren() {
		return children;
	}

	public boolean isGroup() {
		return children != null;
	}
}
