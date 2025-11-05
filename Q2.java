import java.awt.*;
import java.awt.event.*;

public class Q2 extends Frame implements ActionListener {
    Label krishnaLabel;
    TextField krishnaTextField;
    Button krishnaButton;

    public Q2() {
        setLayout(new FlowLayout());

        krishnaLabel = new Label("Enter your name:");
        krishnaTextField = new TextField(20);
        krishnaButton = new Button("Click Me");

        add(krishnaLabel);
        add(krishnaTextField);
        add(krishnaButton);

        krishnaButton.addActionListener(this);

        setTitle("AWT Event Handling - Krishna Jain");
        setSize(300, 150);
        setVisible(true);

        // Close window event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String krishnaName = krishnaTextField.getText();
        System.out.println("Hello, " + krishnaName);
    }

    public static void main(String[] args) {
        new Q2();
    }
}
