package parser;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import shape.EColor;

public class ShapeHandler extends DefaultHandler {
    
    private final ShapeBuilder builder;

    public ShapeHandler(ShapeBuilder builder) {
        this.builder = builder;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        String elementName = localName.isEmpty() ? qName : localName;

        switch (elementName) {
            case "shapes":
            case "group":
                builder.startShapeGroup();
                String name = attributes.getValue("name");
                builder.setLabel(name);
                break;

            case "rectangle":
                builder.startRectangle();
                handleColorAttribute(attributes);
                break;

            case "line":
                builder.startLine();
                handleColorAttribute(attributes);
                break;

            case "circle":
                builder.startCircle();
                handleColorAttribute(attributes);
                String radiusStr = attributes.getValue("radius");
                if (radiusStr != null) {
                    builder.setRadius(Integer.parseInt(radiusStr));
                }
                break;

            case "ellipse":
                builder.startEllipse();
                handleColorAttribute(attributes);
                String hRadStr = attributes.getValue("hRadius");
                String vRadStr = attributes.getValue("vRadius");
                if (hRadStr != null && vRadStr != null) {
                    builder.setRadii(Integer.parseInt(hRadStr), Integer.parseInt(vRadStr));
                }
                break;

            case "p1":
            case "p2":
            case "center":
                String xStr = attributes.getValue("x");
                String yStr = attributes.getValue("y");
                if (xStr != null && yStr != null) {
                    builder.addPoint(Integer.parseInt(xStr), Integer.parseInt(yStr));
                }
                break;
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        String elementName = localName.isEmpty() ? qName : localName;

        switch (elementName) {
            case "shapes":
            case "group":
            case "rectangle":
            case "line":
            case "circle":
            case "ellipse":
                builder.stop();
                break;
        }
    }

    private void handleColorAttribute(Attributes attributes) {
        String colorStr = attributes.getValue("color");
        if (colorStr != null) {
            try {
                EColor color = EColor.valueOf(colorStr.toUpperCase());
                builder.setColor(color);
            } catch (IllegalArgumentException e) {
                System.err.println("Couleur inconnue dans le XML : " + colorStr);
            }
        }
    }
}