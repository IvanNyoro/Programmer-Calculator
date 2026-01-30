import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class ProgrammerCalculator extends JFrame
{
    //These are the frame components
    private JTextField displayField;
    private JLabel hexLabel, decLabel, octLabel, binLabel;
    private CalculatorEngine engine = new CalculatorEngine();
    private boolean isNewInput = true; //Clears the screen when typing a new number


    public ProgrammerCalculator() {
        //1. Setting up the window (frame)
        setTitle("Programmer Calculator");
        setSize(350, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //2. Using BorderLayout to organize the sections
        setLayout(new BorderLayout());

        //3. Create the Display area (The Top Part)
        setupDisplay();

        //4. Create theButton area (The Bottom Part)
        setupButtons();
    }

    private void setupDisplay() {
        // Panel with a grid of 5 rows (1 for input, 4 for HEX/DEC/OCT/BIN)
        JPanel displayPanel = new JPanel(new GridLayout(5, 1));

        displayField = new JTextField("0");
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setEditable(false);// User shouldn't type  directly

        hexLabel = new JLabel(" HEX 0");
        decLabel = new JLabel(" DEC 0");
        octLabel = new JLabel(" OCT 0");
        binLabel = new JLabel(" BIN 0");

        displayPanel.add(displayField);
        displayPanel.add(hexLabel);
        displayPanel.add(decLabel);
        displayPanel.add(octLabel);
        displayPanel.add(binLabel);

        add(displayPanel, BorderLayout.NORTH);
    }

    private void setupButtons() {
        String[] labels = {
                "A", "<<", ">>", "AC", "⌫",
                "B", "(", ")", "%", "÷",
                "C", "7", "8", "9", "X",
                "D", "4", "5", "6", "-",
                "E", "1", "2", "3", "+",
                "F", "+/-", "0", ".", "="
        };

        //6 rows, 4 columns
        JPanel buttonPanel = new JPanel(new GridLayout(6,5,2,2));

        for (int i = 0; i < labels.length; i++){
            String text = labels[i];
            JButton btn = new JButton(text);

            //Logic
            btn.addActionListener(e -> handleButtonClick(text));// Send the button text to the handleButtonClick method
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.CENTER);
        }

        private void handleButtonClick(String text)
        {

            //1. Handle Digits (0 and 1 for Binary focus)
            if ("0123456789ABCDEF".contains(text))
            {
                String currentText = displayField.getText();

                if (currentText.equals("0") || isNewInput)
                {
                    displayField.setText(text);
                    isNewInput = false;
                }
                else
                {
                    displayField.setText(currentText + text);
                }

                //Parsing text as HEX
                try
                {
                    long currentValue = Long.parseLong(displayField.getText(),16);
                    updateSystemLabels(currentValue);
                }
                catch (NumberFormatException e) { // Handle cases where the number might be too large for a long
                }
            }
            //2. Handle Operations (Polymorphism!)
            else if ("+-X÷".contains(text))
            {
                engine.calculate(Long.parseLong(displayField.getText()));

                if (text.equals("+")) engine.setOperation(new Addition());
                else if (text.equals("-")) engine.setOperation(new Subtraction());
                else if (text.equals("X")) engine.setOperation(new Multiplication());
                else if (text.equals("÷")) engine.setOperation(new Division());

                isNewInput = true;
            }
            //3. Handle Equals
            else if (text.equals("="))
            {
                try
                {
                    engine.calculate(Long.parseLong(displayField.getText()));
                    long result = engine.getResult();
                    displayField.setText(String.valueOf(result));
                    updateSystemLabels(result);
                    engine.reset();
                    isNewInput = true;
                }
                catch (ArithmeticException ex)
                {
                    displayField.setText("Error: " + ex.getMessage());
                }
            }
            //4. Handle Clear
            else if (text.equals("AC"))
            {
                displayField.setText("0");
                engine.reset();
                updateSystemLabels(0);
                isNewInput = true;
            }
            // Handle Backspace
            else if (text.equals("⌫"))
            {
                String currentText = displayField.getText();
                if (currentText.length() > 0 && !currentText.equals("0"))
                {
                    //Remove the last character
                    String newText = currentText.substring(0, currentText.length() - 1);

                    //If we deleted the last digit, show "0"
                    if (newText.isEmpty()) {
                        newText = "0";
                        isNewInput = true;
                    }

                    displayField.setText(newText);

                    //Update the HEX/DEC/OCT/BIN Labels immediately
                    try
                    {
                        updateSystemLabels(Long.parseLong(newText,16));
                    } catch (NumberFormatException ex) {
                        updateSystemLabels(0);
                    }
                }
            }
        }

        private void performCalculation()
        {
            try
            {
                long value = Long.parseLong(displayField.getText(), 10); //Start with Decimal
                engine.calculate(value);
                long result = engine.getResult();

                displayField.setText(String.valueOf(result));
                updateSystemLabels(result);
            }
            catch (ArithmeticException ex)
            {
                displayField.setText("Error: " + ex.getMessage());
            }
        }

        private void updateSystemLabels(long value)
        {
            //Converting 'long' result using built-in Java methods
            hexLabel.setText(" HEX " + Long.toHexString(value).toUpperCase());
            decLabel.setText(" DEC " + value);
            octLabel.setText(" OCT " + Long.toOctalString(value));
            binLabel.setText(" BIN " + Long.toBinaryString(value));
        }

        public static void main(String[] args) {

        //This makes the window appear
        new ProgrammerCalculator().setVisible(true);
    }
    }


