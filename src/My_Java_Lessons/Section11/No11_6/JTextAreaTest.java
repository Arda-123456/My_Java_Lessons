package My_Java_Lessons.Section11.No11_6;

import javax.swing.*;
import java.awt.*;

public class JTextAreaTest extends JFrame {
    public JTextAreaTest() {
        setSize(300, 200);
        setTitle("JTextArea Test");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        Container container = getContentPane();
        JTextArea jTextArea = new JTextArea("This is a test,It can wrap text.When the text is long enough than the width of the text area, it will wrap to the next line.", 10, 20);
        jTextArea.setLineWrap(true);
        container.add(jTextArea);
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(JTextAreaTest::new);
    }
}
