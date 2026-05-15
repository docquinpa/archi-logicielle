package editor.ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import commands.Commands;
import shape.visitor.DrawShapeVisitor;

@SuppressWarnings("serial")
public class DrawingPanel extends JPanel {
    private Commands engine;

    public DrawingPanel(Commands engine) {
        this.engine = engine;
        this.setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        DrawShapeVisitor drawer = new DrawShapeVisitor(g2d);
        engine.getRoot().accept(drawer);
    }
}