package commands;

import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import parser.StdShapeBuilder;
import parser.XMLLoader;
import shape.EColor;
import shape.Shape;
import shape.ShapeGroup;
import shape.factory.ShapeFactory;
import shape.factory.StdShapeFactory;
import shape.visitor.PrintShapeVisitor;
import shape.visitor.SaveShapeVisitor;
import shape.visitor.UnGroupVisitor;

public class StdCommands implements Commands {
	ShapeFactory factory = StdShapeFactory.getInstance();
	ShapeGroup root = factory.createGroup("Dessin vide", null);

	@Override
	public void save(String path) {
		if (!testRoot()) {
			return;
		}
		try (PrintWriter pw = new PrintWriter(new File(path))) {
			root.accept(new SaveShapeVisitor(pw));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void circle(int x, int y, int r, String color) {
		if (!testRoot()) {
			return;
		}
		try {
	        EColor col = EColor.valueOf(color.trim().toUpperCase());
	        Shape c = factory.createCircle(new Point(x, y), r, col);
	        this.root.add(c); 
	    } catch (IllegalArgumentException e) {
	        System.err.println("Erreur : La couleur '" + color + "' n'est pas supportée.");
	    }
		
	}

	@Override
	public void rectangle(int x1, int y1, int x2, int y2, String color) {
		if (!testRoot()) {
			return;
		}
		try {
	        EColor col = EColor.valueOf(color.trim().toUpperCase());
	        Shape c = factory.createRectangle(new Point(x1, y1), new Point(x2,y2), col);
	        this.root.add(c); 
	    } catch (IllegalArgumentException e) {
	        System.err.println("Erreur : La couleur '" + color + "' n'est pas supportée.");
	    }
	}

	@Override
	public void ellipse(int x, int y, int r1, int r2, String color) {
		if (!testRoot()) {
			return;
		}
		try {
	        EColor col = EColor.valueOf(color.trim().toUpperCase());
	        Shape c = factory.createEllipse(new Point(x, y), r1, r2, col);
	        this.root.add(c); 
	    } catch (IllegalArgumentException e) {
	        System.err.println("Erreur : La couleur '" + color + "' n'est pas supportée.");
	    }

	}

	@Override
	public void group(String label, int... ranks) {
		if (!testRoot()) {
			return;
		}
		List<Shape> rootShapes = root.getShapes();
		List<Shape> extracted = new ArrayList<>();

		int[] sortedRanks = ranks.clone();
		Arrays.sort(sortedRanks);

		for (int rank : sortedRanks) {
			int index = rank - 1;
			if (index >= 0 && index < rootShapes.size()) {
				extracted.add(rootShapes.get(index));
			} else {
				System.err.println("Erreur : Indice " + rank + " invalide.");
				return;
			}
		}

		ShapeGroup newGroup = factory.createGroup(label, new ArrayList<>());
		for (Shape s : extracted) {
			newGroup.add(s);
		}

		for (Shape s : extracted) {
			root.remove(s);
		}

		root.add(newGroup);
	}

	@Override
	public void line(int x1, int y1, int x2, int y2, String color) {
		if (!testRoot()) {
			return;
		}
		try {
	        EColor col = EColor.valueOf(color.trim().toUpperCase());
	        Shape c = factory.createLine(new Point(x1, y1), new Point(x2,y2), col);
	        this.root.add(c); 
	    } catch (IllegalArgumentException e) {
	        System.err.println("Erreur : La couleur '" + color + "' n'est pas supportée.");
	    }
	}

	@Override
	public String list() {
		if (!testRoot()) {
			return "Veuillez charger ou créer un fichier.\n";
		}
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		PrintShapeVisitor visitor = new PrintShapeVisitor(pw);
		int i = 1;
		for (Shape shape : root.getShapes()) {
			pw.print(i + " ");
			shape.accept(visitor);
			pw.print("\n");
			i++;
		}
		return sw.toString();
	}

	@Override
	public void unGroup(int r) {
		if (!testRoot()) {
			return;
		}
		List<Shape> shapes = root.getShapes();
		int index = r - 1;
		if (index < 0 || index >= shapes.size()) {
			System.err.println("Erreur : Indice " + r + " invalide.");
			return;
		}

		Shape target = shapes.get(index);
		UnGroupVisitor visitor = new UnGroupVisitor();
		target.accept(visitor);

		if (visitor.isGroup()) {
			root.remove(target);
			for (Shape s : visitor.getChildren()) {
				root.add(s);
			}
		} else {
			System.err.println("Erreur : L'élément à l'indice " + r + " n'est pas un groupe.");
		}
	}

	@Override
	public void load(String path) {
		StdShapeBuilder builder = new StdShapeBuilder();
		XMLLoader loader = new XMLLoader(builder);
		File file = new File(path);
		if (!file.exists()) {
			System.err.println("Erreur : Le fichier " + path + " est introuvable.");
			return;
		}
		loader.readData(file);
		root = builder.getResult();

	}

	@Override
	public void quit() {
		System.exit(0);
	}

	@Override
	public void newDrawing() {
		this.root = factory.createGroup("Nouveau Dessin", null);
	}
	
	public ShapeGroup getRoot() {
		return root;
	}

	private boolean testRoot() {
		if (root == null) {
			System.out.println("Veuillez charger ou créer un fichier.\n");
			return false;
		}
		return true;
	}

}
