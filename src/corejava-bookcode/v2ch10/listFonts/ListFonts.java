package corejava;

import module java.desktop;

class ListFonts {
    void main() {
        String[] fontNames = GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getAvailableFontFamilyNames();

        for (String fontName : fontNames)
            IO.println(fontName);
    }
}
