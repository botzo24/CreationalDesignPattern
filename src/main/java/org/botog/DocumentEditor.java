package org.botog;

import org.botog.factory.Document;
import org.botog.factory.DocumentFactory;

public class DocumentEditor {

    public void openDocument(String type) {
        try {
            Document doc = DocumentFactory.createDocument(type);
            doc.open();
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        DocumentEditor editor = new DocumentEditor();

        editor.openDocument("PDF");
        editor.openDocument("Word");
        editor.openDocument("HTML");
    }
}