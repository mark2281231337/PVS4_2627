package gui;

import javax.swing.*;
import java.awt.*;

public class Matrix extends JFrame {

    private JPanel matrix;
    private JLabel[][] labels;
    private final int DIMENSION = 20;
    private JButton paintButton;

    public Matrix(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setSize(600, 600);

        paintButton = new JButton("Paint");
        matrix = new JPanel(new GridLayout(DIMENSION, DIMENSION, 5, 5));
        labels = new JLabel[DIMENSION][DIMENSION];

        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                labels[i][j] = new JLabel();//String.format("x: %d | y: %d", j+1, DIMENSION - (i+1)
                labels[i][j].setOpaque(true);
                matrix.add(labels[i][j]);
            }
        }
        paintButton.addActionListener(e -> redraw());

        add(paintButton, BorderLayout.NORTH);
        add(matrix, BorderLayout.CENTER);
    }

    private void redraw() {
        try {
            paintButton.setText("Drawing");
            paintButton.setEnabled(false);


            for (int i = 0; i < DIMENSION; i++) {
                for (int j = 0; j < DIMENSION; j++) {
                    Thread.sleep(16);
                    int tmp = DIMENSION;
                    int tmp2 = 0;
                    labels[DIMENSION-i-1][DIMENSION-j-1].setBackground(Color.white);
                    labels[DIMENSION-j-1][DIMENSION-i-1].setBackground(Color.blue);
                    labels[i][j].setBackground(Color.red);
                    matrix.paintImmediately(0,0, getWidth(), getHeight());
                }
            }
            paintButton.setText("Finished drawing");
            //paintButton.setEnabled(true);



        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Matrix().setVisible(true);
    }
}
