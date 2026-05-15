package shape.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import shape.Shape;
import shape.ShapeGroup;
import shape.visitor.ShapeVisitor;

public class StdShapeGroup implements ShapeGroup {
	private String name;
	private List<Shape> list;

	public StdShapeGroup(String name) {
		final List<Shape> l = new ArrayList<Shape>();
		checkCondition(name, l);
		this.list = l;
		this.name = name;

	}

	public StdShapeGroup(String name, Collection<Shape> list) {
		checkCondition(name, list);
		this.name = name;

		this.list = new ArrayList<Shape>(list);
	}

	@Override
	public void add(Shape s) {
		if (s == null) {
			throw new IllegalArgumentException("La forme ne doit pas être nulle");
		}
		list.add(s);
	}

	@Override
	public void remove(int index) {
		if (index < 0 || index >= list.size()) {
			throw new IllegalArgumentException("L'index doit être compris entre 0 et getShapes().size()");
		}
		list.remove(index);
	}
	
	@Override
	public void remove(Shape shape) {
		if (shape == null) {
			throw new IllegalArgumentException("Shape null");
		}
		list.remove(shape);
	}

	@Override
	public List<Shape> getShapes() {
		return new ArrayList<Shape>(list);
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public void setName(String name) {
		if (name == null || name.length() > 20) {
			throw new IllegalArgumentException(
					"Le nom du groupe ne peut pas être null ou être supérieur à 20 caractères.");
		}
		this.name = name;
	}

	@Override
	public void accept(ShapeVisitor visitor) {
		visitor.visitShapeGroup(this);
	}

	private void checkCondition(String name, Collection<Shape> list) {
		if (name == null) {
			throw new IllegalArgumentException("Le nom du groupe ne peut pas être null.");
		}

		if (list == null) {
			throw new IllegalArgumentException("La liste des formes ne peut pas être nulle.");
		}

		if (name.length() > 20) {
			throw new IllegalArgumentException("Le nom du groupe '" + name + "' est trop long (max 20 caractères).");
		}

		for (Shape s : list) {
			if (s == null) {
				throw new IllegalArgumentException("Le groupe ne peut pas contenir d'élément null.");
			}
		}

	}

}
