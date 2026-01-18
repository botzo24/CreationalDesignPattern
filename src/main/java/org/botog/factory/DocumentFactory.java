package org.botog.factory;

public class DocumentFactory {

    public static Document createDocument(String type) {
        if (type == null) {
            return null;
        }

        return switch (type.toUpperCase()) {
            case "PDF" -> new PDFDocument();
            case "WORD" -> new WordDocument();
            case "HTML" -> new HTMLDocument();
            default -> throw new IllegalArgumentException("Unknown document type: " + type);
        };
    }
}