package merge;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import parser.StdShapeBuilder;
import parser.XMLLoader;
import shape.Shape;
import shape.ShapeGroup;
import shape.factory.ShapeFactory;
import shape.factory.StdShapeFactory;
import shape.visitor.SaveShapeVisitor;

public class Merge {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java Merge A.vec B.vec result.vec");
            return;
        }

        StdShapeBuilder builder = new StdShapeBuilder();
		XMLLoader loader = new XMLLoader(builder);
		File file1 = new File(args[0]);
		File file2 = new File(args[1]);
		if (!file1.exists()) {
			System.err.println("Erreur : Le fichier " + args[0] + " est introuvable.");
			return;
		}
		if (!file2.exists()) {
			System.err.println("Erreur : Le fichier " + args[1] + " est introuvable.");
			return;
		}
		loader.readData(file1);
		ShapeGroup rootA = builder.getResult();
		loader.readData(file2);
		ShapeGroup rootB = builder.getResult();

        List<Shape> allShapes = new ArrayList<>();
        allShapes.addAll(rootA.getShapes());
        allShapes.addAll(rootB.getShapes());
        
        ShapeFactory factory = StdShapeFactory.getInstance();
        ShapeGroup fusion = factory.createGroup("Fusion", allShapes);

		try (PrintWriter pw = new PrintWriter(new File(args[2]))) {
			fusion.accept(new SaveShapeVisitor(pw));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
    }
}