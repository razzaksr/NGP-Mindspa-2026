import java.util.ArrayList;
import java.math.BigInteger;

class ProductOfNumbers {
    ArrayList<BigInteger> prefix;
    public ProductOfNumbers() {
        prefix = new ArrayList<>();
        prefix.add(BigInteger.ONE);
    }
    public void add(int num) {
        if (num == 0) {
            prefix.clear();
            prefix.add(BigInteger.ONE);
        } else {
            BigInteger last = prefix.get(prefix.size() - 1);
            prefix.add(last.multiply(BigInteger.valueOf(num)));
        }
    }
    public int getProduct(int k) {
        int size = prefix.size();
        if (k >= size) return 0;
        BigInteger total = prefix.get(size - 1);
        BigInteger previous = prefix.get(size - 1 - k);
        return total.divide(previous).intValue();
    }
}