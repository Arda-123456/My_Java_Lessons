package corejava;

import module java.desktop;

class ActionDemo {
    void main() {
        EventQueue.invokeLater(() -> {
            var frame = new ActionFrame();
            frame.setTitle("ActionTest");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
