
public class Division extends Operation {
    @Override
    public long calculate (long a, long b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        else return a/b;
    }

}
