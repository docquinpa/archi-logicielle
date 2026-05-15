package converter;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import parser.StdShapeBuilder;
import parser.XMLLoader;
import shape.ShapeGroup;
import shape.visitor.DrawShapeVisitor;

public class V2Bmp {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java V2Bmp input.vec output.png");
            return;
        }

        StdShapeBuilder builder = new StdShapeBuilder();
		XMLLoader loader = new XMLLoader(builder);
		File file1 = new File(args[0]);

		if (!file1.exists()) {
			System.err.println("Erreur : Le fichier " + args[0] + " est introuvable.");
			return;
		}
		
		loader.readData(file1);
		ShapeGroup root = builder.getResult();

        BufferedImage image = new BufferedImage(800, 600, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        DrawShapeVisitor visitor = new DrawShapeVisitor(g2d);
        root.accept(visitor);

        g2d.dispose();

        try {
            File outputFile = new File(args[1]);
            ImageIO.write(image, "png", outputFile);
            System.out.println("Image générée avec succès : " + args[1]);
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier : " + e.getMessage());
        }
    }
}