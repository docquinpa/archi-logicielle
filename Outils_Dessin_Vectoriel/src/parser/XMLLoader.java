package parser;

import java.io.File;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

public class XMLLoader {
    
    private final ShapeBuilder builder;

    public XMLLoader(ShapeBuilder builder) {
        this.builder = builder;
    }

    public void readData(File f) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setNamespaceAware(true); 
            
            SAXParser saxParser = factory.newSAXParser();

            ShapeHandler handler = new ShapeHandler(builder);

            saxParser.parse(f, handler);

        } catch (Exception e) {
            System.err.println("Erreur lors de la lecture du fichier XML : " + e.getMessage());
            e.printStackTrace();
        }
    }
}