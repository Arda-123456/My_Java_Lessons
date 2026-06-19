package corejava;

import module java.desktop;

class Calculator {
    void main(String[] args) {
        EventQueue.invokeLater(() -> {
            var frame = new CalculatorFrame();
            frame.setTitle("Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
