import javax.swing.*;

public class Calculator
{
    public static void add(JTextArea mainScreen,
                      JTextArea secondScreen) {
        {
            double num1 = 0, num2 = 0;
            String prevNum = "";
            String nextNum = "";
            double answer = 0;
            try {
                nextNum = mainScreen.getText();
                mainScreen.setText("");
                if (!nextNum.isEmpty()) {
                    prevNum = secondScreen.getText();
                    if (!prevNum.isEmpty()) {
                        num1 = Double.parseDouble(prevNum);
                    }
                    num2 = Double.parseDouble(nextNum);
                    answer = num1 + num2;
                    secondScreen.setText(String.valueOf(answer));
                }
            } catch (Exception error) {
                JOptionPane.showMessageDialog(null, "Error! " + error.getMessage());
            }
        }
    }
    public static void subtract(JTextArea mainScreen, JTextArea secondScreen){
        double num1=0,num2 = 0;
        String prevNum = "";
        String nextNum = "";
        double answer = 0;
        try
        {
            nextNum = mainScreen.getText();
            mainScreen.setText("");
            if (!nextNum.isEmpty())
            {
                prevNum = secondScreen.getText();
                if (!prevNum.isEmpty())
                {
                    num2 = Double.parseDouble(nextNum);
                    num1 = Double.parseDouble(prevNum);
                    answer = num1-num2;
                    secondScreen.setText(String.valueOf(answer));
                }
                else
                {
                    secondScreen.setText(nextNum);
                }

            }
        }
        catch (Exception error){
            JOptionPane.showMessageDialog(null,"Error! "+error.getMessage());
        }
    }
    public static void multiply(JTextArea mainScreen, JTextArea secondScreen)
    {
        double num1=1,num2 = 1;
        String prevNum = "";
        String nextNum = "";
        double answer = 0;
        try
        {
            nextNum = mainScreen.getText();
            mainScreen.setText("");
            if (!nextNum.isEmpty())
            {
                prevNum = secondScreen.getText();
                if (!prevNum.isEmpty())
                {
                    num1 = Double.parseDouble(prevNum);
                }
                num2 = Double.parseDouble(nextNum);
                answer = num1*num2;
                secondScreen.setText(String.valueOf(answer));
            }
        }
        catch (Exception error)
        {
            JOptionPane.showMessageDialog(null,"Error! "+error.getMessage());
        }
    }
    public static void divide(JTextArea mainScreen, JTextArea secondScreen)
    {
        double num1=1,num2 = 1;
        String prevNum = "";
        String nextNum = "";
        double answer = 0;
        try
        {
            nextNum = mainScreen.getText();
            mainScreen.setText("");
            if (!nextNum.isEmpty())
            {
                prevNum = secondScreen.getText();
                if (!prevNum.isEmpty())
                {
                    num1 = Double.parseDouble(prevNum);
                }
                num2 = Double.parseDouble(nextNum);
                answer = num1/num2;
                secondScreen.setText(String.valueOf(answer));
            }
        }
        catch (Exception error)
        {
            JOptionPane.showMessageDialog(null,"Error! "+error.getMessage());
        }
    }

    public static void squareRoot(JTextArea mainScreen, JTextArea secondScreen)
    {
        String num = mainScreen.getText();
        if (!num.isEmpty())
        {
            try
            {
                double number = Double.parseDouble(num);
                if (number < 0)
                {
                    JOptionPane.showMessageDialog(null,"Cannot take square root of negative number!");
                }

                else
                {
                    double answer = Math.sqrt(number);
                    String ans = String.valueOf(answer);
                    secondScreen.setText(ans);
                    mainScreen.setText("");
                }
            }
            catch(Exception e)
            {
                JOptionPane.showMessageDialog(null,"Error! "+e.getMessage());
            }
        }
    }
    public static void square(JTextArea mainScreen,JTextArea secondScreen){
        String num = mainScreen.getText();
        if (!num.isEmpty())
        {
            try
            {
                double number = Double.parseDouble(num);
                double answer = number*number;
                String ans = String.valueOf(answer);
                secondScreen.setText(ans);
                mainScreen.setText("");
            }
            catch(Exception e)
            {
                JOptionPane.showMessageDialog(null,"Error! "+e.getMessage());
            }
        }
    }
}
