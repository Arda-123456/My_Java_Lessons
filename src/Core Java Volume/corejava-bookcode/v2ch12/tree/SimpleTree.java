package corejava;

import module java.desktop;

/**
 * This program shows a simple tree.
 */
class SimpleTree {
    void main() {
        EventQueue.invokeLater(() -> {
            var frame = new SimpleTreeFrame();
            frame.setTitle("SimpleTree");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
