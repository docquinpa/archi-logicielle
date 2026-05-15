package shape.factory;

import java.awt.Point;
import java.util.Collection;

import shape.Circle;
import shape.EColor;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.Shape;
import shape.ShapeGroup;
import shape.impl.StdCircle;
import shape.impl.StdEllipse;
import shape.impl.StdLine;
import shape.impl.StdRectangle;
import shape.impl.StdShapeGroup;

public final class StdShapeFactory implements ShapeFactory {
	private static StdShapeFactory instance;
	
	
	private StdShapeFactory() {
	}
	
	@Override
	public Circle createCircle(Point c, int r, EColor col) {
		return new StdCircle(c, r, col);
	}

	@Override
	public Rectangle createRectangle(Point x1, Point x2, EColor col) {
		return new StdRectangle(x1, x2, col);
	}

	@Override
	public Line createLine(Point x1, Point x2, EColor col) {
		return new StdLine(x1, x2, col);
	}
	
	@Override
	public Ellipse createEllipse(Point c, int hRad, int vRad, EColor col) {
		return new StdEllipse(c, hRad, vRad, col);
	}
	
	@Override
	public ShapeGroup createGroup(String name, Collection<Shape> l) {
		if (l == null) {
			return new StdShapeGroup(name);
		}
		return new StdShapeGroup(name, l);
	}
	
	public static StdShapeFactory getInstance() {
		if (instance == null) {
			instance = new StdShapeFactory();
		}
		return instance;
	}

}
