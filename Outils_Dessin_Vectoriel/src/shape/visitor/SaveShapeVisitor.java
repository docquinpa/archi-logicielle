package shape.visitor;

import java.awt.Point;
import java.io.PrintWriter;

import shape.Circle;
import shape.Ellipse;
import shape.Line;
import shape.Rectangle;
import shape.Shape;
import shape.ShapeGroup;

public class SaveShapeVisitor implements ShapeVisitor {
    private PrintWriter writer;
    private int indent = 0;

    public SaveShapeVisitor(PrintWriter writer) {
        if (writer == null) {
            throw new IllegalArgumentException("Le writer ne doit pas être nul");
        }
        this.writer = writer;
    }

    private void printIndent() {
        for (int i = 0; i < indent; i++) writer.print("    ");
    }

    @Override
    public void visitRectangle(Rectangle r) {
        if (r == null) {
            throw new IllegalArgumentException("Le rectangle ne doit pas être nul");
        }
        printIndent();
        writer.println("<rectangle color=\"" + r.getColor() + "\">");
        indent++;

        printPoint("p1", r.getCoordX1());
        printPoint("p2", r.getCoordX2());
        
        indent--;
        printIndent();
        writer.println("</rectangle>");
    }

    @Override
    public void visitLine(Line l) {
        if (l == null) {
            throw new IllegalArgumentException("La ligne ne doit pas être nulle");
        }
        printIndent();
        writer.println("<line color=\"" + l.getColor() + "\">");
        indent++;

        printPoint("p1", l.getCoordX1());
        printPoint("p2", l.getCoordX2());
        
        indent--;
        printIndent();
        writer.println("</line>");
    }

    @Override
    public void visitCircle(Circle c) {
        if (c == null) {
            throw new IllegalArgumentException("Le cercle ne doit pas être nul");
        }
        printIndent();

        writer.println("<circle radius=\"" + c.getRadius() + "\" color=\"" + c.getColor() + "\">");
        indent++;
        
        printPoint("center", c.getCenter());
        
        indent--;
        printIndent();
        writer.println("</circle>");
    }

    @Override
    public void visitEllipse(Ellipse e) {
        if (e == null) {
            throw new IllegalArgumentException("L'ellipse ne doit pas être nulle");
        }
        printIndent();

        writer.println("<ellipse hRadius=\"" + e.getHorizontalRadius() + 
                       "\" vRadius=\"" + e.getVerticalRadius() + 
                       "\" color=\"" + e.getColor() + "\">");
        indent++;
        
        printPoint("center", e.getCenter());
        
        indent--;
        printIndent();
        writer.println("</ellipse>");
    }

    @Override
    public void visitShapeGroup(ShapeGroup g) {
        if (g == null) {
            throw new IllegalArgumentException("Le groupe ne doit pas être nul");
        }
        printIndent();
        writer.println("<group name=\"" + g.getName() + "\">");
        indent++;

        for (Shape s : g.getShapes()) {
            s.accept(this);
        }
        
        indent--;
        printIndent();
        writer.println("</group>");
    }

    private void printPoint(String tagName, Point p) {
        printIndent();
        writer.println("<" + tagName + " x=\"" + (int)p.getX() + "\" y=\"" + (int)p.getY() + "\"/>");
    }
}
