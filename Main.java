import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args)
    {
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(null);
        buttonsPanel.setBounds(-180,-45,500,500);

        JTextArea mainScreen = new JTextArea();
        mainScreen.setBounds(0,85,240,60);
        mainScreen.setBackground(Color.lightGray);
        mainScreen.setEditable(false);
        mainScreen.setFont(new Font("Arial", Font.PLAIN, 15));
        mainScreen.setLayout(null);
        mainScreen.setLineWrap(true);

        JTextArea secondScreen = new JTextArea();
        secondScreen.setBounds(0,40,240,40);
        secondScreen.setLayout(null);
        secondScreen.setEditable(false);
        secondScreen.setFont(new Font("Arial", Font.PLAIN, 13));
        secondScreen.setBackground(Color.lightGray);

        JTextArea currentOperation = new JTextArea();
        currentOperation.setBounds(0,0,15,20);
        currentOperation.setLayout(null);
        currentOperation.setEditable(false);
        currentOperation.setFont(new Font("Arial", Font.PLAIN, 13));
        currentOperation.setBackground(Color.lightGray);


        JButton button9 = new JButton("9");
        button9.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"9");
            }
        });
        button9.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button9.setBounds(296, 231, 61, 39);
        buttonsPanel.add(button9);

        JButton button8 = new JButton("8");
        button8.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button8.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
        {
            mainScreen.setText(mainScreen.getText()+"8");
        }
        });
        button8.setBounds(237, 231, 61, 39);
        buttonsPanel.add(button8);

        JButton button7 = new JButton("7");
        button7.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button7.addActionListener(new ActionListener()
        {public void actionPerformed(ActionEvent e)
        {
            mainScreen.setText(mainScreen.getText()+"7");
        }
        });
        button7.setBounds(178, 231, 61, 39);
        buttonsPanel.add(button7);


        JButton button6 = new JButton("6");
        button6.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"6");
            }
        });
        button6.setBounds(296, 268, 61, 39);
        buttonsPanel.add(button6);

        JButton button5 = new JButton("5");
        button5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"5");
            }
        });
        button5.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button5.setBounds(237, 268, 61, 39);
        buttonsPanel.add(button5);

        JButton button4 = new JButton("4");
        button4.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"4");
            }
        });
        button4.setBounds(178, 268, 61, 39);
        buttonsPanel.add(button4);

        JButton button3 = new JButton("3");
        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"3");
            }
        });
        button3.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button3.setBounds(296, 305, 61, 39);
        buttonsPanel.add(button3);

        JButton button2 = new JButton("2");
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"2");
            }
        });
        button2.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button2.setBounds(237, 305, 61, 39);
        buttonsPanel.add(button2);

        JButton button1 = new JButton("1");
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"1");
            }
        });
        button1.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button1.setBounds(178, 305, 61, 39);
        buttonsPanel.add(button1);

        JButton buttonPoint = new JButton(".");
        buttonPoint.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+".");
            }
        });
        buttonPoint.setFont(new Font("Tahoma", Font.BOLD, 17));
        buttonPoint.setBounds(296, 342, 61, 39);
        buttonsPanel.add(buttonPoint);

        JButton button0 = new JButton("0");
        button0.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText(mainScreen.getText()+"0");
            }
        });
        button0.setFont(new Font("Tahoma", Font.PLAIN, 15));
        button0.setBounds(237, 342, 61, 39);
        buttonsPanel.add(button0);

        JButton buttonClear = new JButton("C");
        buttonClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                mainScreen.setText("");
                secondScreen.setText("");
                currentOperation.setText("");
            }
        });
        buttonClear.setFont(new Font("Tahoma", Font.PLAIN, 15));
        buttonClear.setBounds(178, 342, 61, 39);
        buttonsPanel.add(buttonClear);

        JButton buttonBackspace = new JButton("⌫");
        buttonBackspace.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    String text = mainScreen.getText();
                    text = text.substring(0, text.length() - 1);
                    mainScreen.setText(text);
                }

                catch(Exception e2)
                {

                }
            }
        });
        buttonBackspace.setBounds(356, 194, 61, 39);
        buttonsPanel.add(buttonBackspace);

        JButton buttonRoot = new JButton("√x");
        buttonRoot.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
               Calculator.squareRoot(mainScreen,secondScreen);
            }
        });
        buttonRoot.setFont(new Font("Tahoma", Font.PLAIN, 15));
        buttonRoot.setBounds(296, 194, 61, 39);
        buttonsPanel.add(buttonRoot);

        JButton buttonSquare = new JButton("x²");
        buttonSquare.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                Calculator.square(mainScreen,secondScreen);
            }
        });
        buttonSquare.setFont(new Font("Tahoma", Font.PLAIN, 15));
        buttonSquare.setBounds(237, 194, 61, 39);
        buttonsPanel.add(buttonSquare);

        JButton negativeSignButton = new JButton("-ve");
        negativeSignButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
               String text = mainScreen.getText();
               text="-"+text;
               mainScreen.setText(text);
            }
        });
        negativeSignButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        negativeSignButton.setBounds(178, 194, 63, 39);
        buttonsPanel.add(negativeSignButton);

        JButton buttonAdd = new JButton("+");
        buttonAdd.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                if (!mainScreen.getText().isEmpty() && !secondScreen.getText().isEmpty())
                {
                    Calculator.add(mainScreen,secondScreen);
                }
                else
                {
                    String num = mainScreen.getText();
                    currentOperation.setText("+");
                    if (!num.isEmpty())
                    {
                        try{
                            double n = Double.parseDouble(num);
                            secondScreen.setText(num);
                            mainScreen.setText("");
                        }
                        catch (NumberFormatException error){
                            JOptionPane.showMessageDialog(null, "Error! " + error.getMessage());
                        }
                    }
                }
            }
        });
        buttonAdd.setFont(new Font("Tahoma", Font.PLAIN, 15));
        buttonAdd.setBounds(356, 231, 61, 39);
        buttonsPanel.add(buttonAdd);

        JButton buttonSubtract = new JButton("-");
        buttonSubtract.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                if (!mainScreen.getText().isEmpty() && !secondScreen.getText().isEmpty())
                {
                    Calculator.subtract(mainScreen,secondScreen);
                }
                else
                {
                    String num = mainScreen.getText();
                    currentOperation.setText("-");
                    if (!num.isEmpty())
                    {
                        try{
                            double n = Double.parseDouble(num);
                            secondScreen.setText(num);
                            mainScreen.setText("");
                        }
                        catch (NumberFormatException error){
                            JOptionPane.showMessageDialog(null, "Error! " + error.getMessage());
                        }
                    }
                }
            }
        });
        buttonSubtract.setFont(new Font("Tahoma", Font.PLAIN, 20));
        buttonSubtract.setBounds(356, 268, 61, 39);
        buttonsPanel.add(buttonSubtract);

        JButton buttonMultiply = new JButton("X");
        buttonMultiply.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                if (!mainScreen.getText().isEmpty() && !secondScreen.getText().isEmpty())
                {
                    Calculator.multiply(mainScreen,secondScreen);
                }
                else
                {
                    String num = mainScreen.getText();
                    currentOperation.setText("X");
                    if (!num.isEmpty())
                    {
                        try{
                            double n = Double.parseDouble(num);
                            secondScreen.setText(num);
                            mainScreen.setText("");
                        }
                        catch (NumberFormatException error){
                            JOptionPane.showMessageDialog(null, "Error! " + error.getMessage());
                        }
                    }
                }
            }
        });
        buttonMultiply.setFont(new Font("Tahoma", Font.PLAIN, 15));
        buttonMultiply.setBounds(356, 305, 61, 39);
        buttonsPanel.add(buttonMultiply);

        JButton buttonDivide = new JButton("÷");
        buttonDivide.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                if (!mainScreen.getText().isEmpty() && !secondScreen.getText().isEmpty())
                {
                    Calculator.divide(mainScreen,secondScreen);
                }
                else
                {
                    String num = mainScreen.getText();
                    currentOperation.setText("/");
                    if (!num.isEmpty())
                    {
                        try{
                            double n = Double.parseDouble(num);
                            secondScreen.setText(num);
                            mainScreen.setText("");
                        }
                        catch (NumberFormatException error){
                            JOptionPane.showMessageDialog(null, "Error! " + error.getMessage());
                        }
                    }
                }
            }
        });
        buttonDivide.setFont(new Font("Tahoma", Font.PLAIN, 15));
        buttonDivide.setBounds(356, 341, 61, 40);
        buttonsPanel.add(buttonDivide);

        JButton equalButton = new JButton("=");
        equalButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                Calculator calculator = new Calculator();
                if (currentOperation.getText().equals("+"))
                {
                    calculator.add(mainScreen,secondScreen);
                }
                else if (currentOperation.getText().equals("-"))
                {
                    Calculator.subtract(mainScreen,secondScreen);
                }
                else if (currentOperation.getText().equals("X"))
                {
                    Calculator.multiply(mainScreen,secondScreen);
                }
                else if (currentOperation.getText().equals("/"))
                {
                    Calculator.divide(mainScreen,secondScreen);
                }
            }
        });
        equalButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        equalButton.setBounds(178, 378, 240, 27);
        buttonsPanel.add(equalButton);

        JFrame calculator = new JFrame();
        calculator.setBounds(500,100,250,400);
        calculator.setLayout(null);
        calculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        calculator.add(currentOperation);
        calculator.add(secondScreen);
        calculator.add(mainScreen);
        calculator.add(buttonsPanel);
        calculator.setVisible(true);

    }
}