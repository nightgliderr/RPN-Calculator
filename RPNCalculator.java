
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.util.Stack;

public class RPNCalculator implements ActionListener
{
    private JFrame frame;
    private JTextField display;
    private JTextArea stackDisplay;
    
    private Stack<Double> stack;
    private boolean clearDisplayOnDigitAction = false;
    
    private String[] buttonLabels = {
            "Clear", "Delete", "Swap", "+/-",
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "Enter", "+"
    };

    public static void main(String[] args)
    {
        new RPNCalculator();
    }

    public RPNCalculator()
    {
        frame = new JFrame("RPN Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setSize(350, 500);
        frame.setLayout(new BorderLayout());
        
        display = new JTextField();
        display.setFont(new Font("Arial", Font.PLAIN, 26));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(true);
        frame.add(display, BorderLayout.NORTH);
        
        stackDisplay = new JTextArea();
        stackDisplay.setFont(new Font("Arial", Font.PLAIN, 26));
        stackDisplay.setLineWrap(true); // Enables line wrapping
        stackDisplay.setWrapStyleWord(true); // Wraps at word boundaries
        stackDisplay.setEditable(false);
        frame.add(stackDisplay, BorderLayout.SOUTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));
        
        for (String label : buttonLabels)
        {
            JButton button = new JButton(label);
            button.setPreferredSize(new Dimension(80, 80));
            button.setFont(new Font("Arial", Font.PLAIN, 16));
            button.addActionListener(this);
            buttonPanel.add(button);
        }
        frame.add(buttonPanel, BorderLayout.CENTER);

        stack = new Stack<>();
        
        frame.pack();
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        String command = e.getActionCommand();

        switch (command)
        {
            case "0":
            case "1":
            case "2":
            case "3":
            case "4":
            case "5":
            case "6":
            case "7":
            case "8":
            case "9":
            case ".":
                if (clearDisplayOnDigitAction)
                {
                    display.setText(command);
                    clearDisplayOnDigitAction = false;
                } else
                    display.setText(display.getText() + command);
                break;
                
            case "+/-":  // switches numeric sign of value in display
                if (!display.getText().isEmpty())
                {
                  Double temp = -Double.parseDouble(display.getText());
                  display.setText(temp + "");
                }
                break;
                
            case "Clear":  // clears display and stack
                display.setText("");
                stack = new Stack<>();
                stackDisplay.setText(""); //clears text area
                break;
                
            case "Delete":  // deletes rightmost display character
                if (!display.getText().isEmpty())
                {
                    display.setText(display.getText().substring(0, display.getText().length() - 1));
                }
                break;
                
            case "Swap":  // flips order of top two values on the stack
               if(stack.size() > 1)
               {
                  double rightSide = stack.pop();
                  double leftSide = stack.pop();
                  stack.push(rightSide);
                  stack.push(leftSide);
                  stackDisplay.setText(stack.toString());
               }
                break;
                
            case "Enter":
                if(!display.getText().isEmpty())
                {
                  try//checking if parseDouble is successful or not
                  {
                     stack.push(Double.parseDouble(display.getText()));
                     clearDisplayOnDigitAction = true;
                     stackDisplay.setText(stack.toString());
                  }
                  catch (NumberFormatException f)
                  {
                     JOptionPane.showMessageDialog(frame, "Invalid number", "Error", JOptionPane.ERROR_MESSAGE);
                  }
                }
                break;
                
            case "+":
            case "-":
            case "*":
            case "/":
               if(stack.size() < 2)
               {
                  JOptionPane.showMessageDialog(frame, "Insufficient operands", "Error", JOptionPane.ERROR_MESSAGE);
               }
               else
               {
                  double right = stack.pop();
                  double left = stack.pop();
                  double result = 0;
                  
                  switch(command)
                  {
                     case "+":
                        result = left + right;
                        break;
                     case "-":
                        result = left - right;
                        break;
                     case "*":
                        result = left * right;
                        break;
                     case "/":
                        if(right == 0)
                        {
                           JOptionPane.showMessageDialog(frame, "Divide by Zero", "Error", JOptionPane.ERROR_MESSAGE);
                           stack.push(left);
                           stack.push(right);
                           return;
                        }
                        else
                           result = left / right;
                        break;
                  }
                  result = Math.round(result * Math.pow(10, 6)) / Math.pow(10, 6);
                  stack.push(result);
                  clearDisplayOnDigitAction = true; 
                  stackDisplay.setText(stack.toString());
               }
                break;
        }
    }
}