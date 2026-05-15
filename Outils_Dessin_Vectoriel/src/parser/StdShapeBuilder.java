package parser;

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import shape.EColor;
import shape.Shape;
import shape.ShapeGroup;
import shape.factory.ShapeFactory;
import shape.factory.StdShapeFactory;

public class StdShapeBuilder implements ShapeBuilder {
	private ShapeFactory factory = StdShapeFactory.getInstance();

	private Deque<List<Shape>> stack = new ArrayDeque<>();

	private Deque<String> groupNames = new ArrayDeque<>();

	private ShapeType currentShape = null;
	private ShapeGroup root = null;

	private Point tmpP1 = null;
	private Point tmpP2 = null;
	private Point tmpCenter = null;

	private int tmpRadius = -1;
	private int tmpHRadius = -1;
	private int tmpVRadius = -1;

	private EColor tmpColor = null;

	@Override
	public void startRectangle() {
		currentShape = ShapeType.RECTANGLE;
	}

	@Override
	public void startCircle() {
		currentShape = ShapeType.CIRCLE;
	}

	@Override
	public void startLine() {
		currentShape = ShapeType.LINE;
	}

	@Override
	public void startEllipse() {
		currentShape = ShapeType.ELLIPSE;
	}

	@Override
	public void startShapeGroup() {
		currentShape = ShapeType.GROUP;
		stack.push(new ArrayList<>());
	}

	@Override
	public void stop() {
		if (currentShape == null)
			return;

		Shape createdShape = null;

		try {
			switch (currentShape) {
			case CIRCLE:
				createdShape = factory.createCircle(tmpCenter, tmpRadius, tmpColor);
				break;
			case ELLIPSE:
				createdShape = factory.createEllipse(tmpCenter, tmpHRadius, tmpVRadius, tmpColor);
				break;
			case LINE:
				createdShape = factory.createLine(tmpP1, tmpP2, tmpColor);
				break;
			case RECTANGLE:
				createdShape = factory.createRectangle(tmpP1, tmpP2, tmpColor);
				break;
			case GROUP:
				if (!stack.isEmpty() && !groupNames.isEmpty()) {
					List<Shape> children = stack.pop();
					String name = groupNames.pop();

					createdShape = factory.createGroup(name, children);
				} else {
					throw new IllegalArgumentException("XML mal formé : fermeture de groupe invalide.");
				}
				break;
			}

			if (createdShape != null) {
				if (stack.isEmpty()) {
					root = (ShapeGroup) createdShape;
				} else {
					stack.peek().add(createdShape);
				}
			}

		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("XML mal formé", e);
		} finally {
			resetTemp();
			currentShape = stack.isEmpty() ? null : ShapeType.GROUP;
		}
	}

	@Override
	public void addPoint(int x, int y) {
		Point p = new Point(x, y);
		if (currentShape == ShapeType.CIRCLE || currentShape == ShapeType.ELLIPSE) {
			tmpCenter = p;
		} else if (currentShape == ShapeType.RECTANGLE || currentShape == ShapeType.LINE) {
			if (tmpP1 == null) {
				tmpP1 = p;
			} else {
				tmpP2 = p;
			}
		}
	}

	@Override
	public void setRadius(int r) {
		this.tmpRadius = r;
	}

	@Override
	public void setRadii(int hRad, int vRad) {
		this.tmpHRadius = hRad;
		this.tmpVRadius = vRad;
	}

	@Override
	public void setColor(EColor col) {
		this.tmpColor = col;
	}

	@Override
	public void setLabel(String name) {
		String label = (name == null) ? "" : name;

		if (currentShape == ShapeType.GROUP) {
			groupNames.push(label);
		}
	}

	public ShapeGroup getResult() {
		return root;
	}

	private void resetTemp() {
		tmpP1 = tmpP2 = tmpCenter = null;
		tmpRadius = tmpHRadius = tmpVRadius = -1;
		tmpColor = null;
	}

	private enum ShapeType {
		CIRCLE, RECTANGLE, ELLIPSE, LINE, GROUP
	}
}