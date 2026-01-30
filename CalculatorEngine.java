
public class CalculatorEngine {

    private long currentValue = 0; //Stores the first number
    public Operation currentOperation; //Polymorphism: stores any operation

    //This method takes an Operation object.
    public void setOperation(Operation op) {
        this.currentOperation = op;
    }

    public void calculate(long secondValue) {
        if (currentOperation != null) {
            currentValue = currentOperation.calculate(currentValue, secondValue);
        }
        else { currentValue = secondValue;}
    }

    public long getResult() {return currentValue;}

    public void reset() {
        currentValue = 0;
        currentOperation = null;
    }
}
