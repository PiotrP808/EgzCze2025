import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Form {

    private JPanel panel1;
    private JSlider sliderR;
    private JSlider sliderG;
    private JSlider sliderB;
    private JButton downloadButton;
    private JPanel resultHexPanel;
    private JLabel resultHexLabel;
    private JLabel labelR;
    private JLabel labelG;
    private JLabel labelB;
    private JPanel colorResultPanel;

    int r, g, b;

    public Form() {
        r = g = b = 255;

        sliderR.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                r = sliderR.getValue();
                System.out.println("R: " + r);
                labelR.setText(String.valueOf(r));

                colorResultPanel.setBackground(new Color(r, g, b));
            }
        });

        sliderG.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                g = sliderG.getValue();
                System.out.println("G: " + g);
                labelG.setText(String.valueOf(g));

                colorResultPanel.setBackground(new Color(r, g, b));
            }
        });

        sliderB.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                b = sliderB.getValue();
                System.out.println("B: " + b);
                labelB.setText(String.valueOf(b));

                colorResultPanel.setBackground(new Color(r, g, b));
            }
        });

        downloadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultHexPanel.setBackground(new Color(r, g, b));
                resultHexLabel.setText(r + ", " + g + ", " + b);
            }
        });

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Wzornik kolorów RGB. Wykonał 00000000000");
        frame.setContentPane(new Form().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
