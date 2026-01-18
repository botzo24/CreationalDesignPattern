package org.botog.factory;

class HTMLDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening HTML Document");
    }
}
