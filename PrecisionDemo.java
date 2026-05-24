import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class PrecisionDemo {

    private static final int OPERATIONS = 10;
    private static final long SEED = 42L;

    public static void main(String[] args) {
        Random random = new Random(SEED);

        float floatAmount = 0.0f;
        BigDecimal bigDecimalAmount = BigDecimal.ZERO;

        BigDecimal exchangeRateBD = new BigDecimal("1.13754343");
        float exchangeRateFloat = 1.13754343f;

        System.out.println("=== Precision Demo: float vs BigDecimal ===");
        System.out.println("Base amount initialized to zero");
        System.out.println();

        System.out.printf("%-5s %-15s %-20s %-20s%n", "Step", "Delta", "float Amount", "BigDecimal Amount");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 1; i <= OPERATIONS; i++) {
            // Random amount between -100.00 and +100.00, rounded to 2 decimals
            int cents = random.nextInt(2001) - 1000; // -10000 to +10000 cents
            BigDecimal deltaBD = BigDecimal.valueOf(cents, 2);
            float deltaFloat = deltaBD.floatValue();

            floatAmount += deltaFloat;
            bigDecimalAmount = bigDecimalAmount.add(deltaBD);

            System.out.printf(
                "%-5d %-15s %-20.10f %-20s%n",
                i,
                deltaBD.toPlainString(),
                floatAmount,
                bigDecimalAmount.toPlainString()
            );
        }

        System.out.println();
        System.out.println("Applying exchange rate: " + exchangeRateBD.toPlainString());
        System.out.println();

        float floatConverted = floatAmount * exchangeRateFloat;
        BigDecimal bigDecimalConverted = bigDecimalAmount.multiply(exchangeRateBD);

        System.out.printf("%-25s %-20.10f%n", "Final float amount:", floatAmount);
        System.out.printf("%-25s %-20s%n", "Final BigDecimal amount:", bigDecimalAmount.toPlainString());
        System.out.println();

        System.out.printf("%-25s %-20.10f%n", "float after exchange rate:", floatConverted);
        System.out.printf("%-25s %-20s%n", "BigDecimal after exchange:", bigDecimalConverted.toPlainString());
        System.out.println();

        BigDecimal floatAsBD = new BigDecimal(Float.toString(floatConverted));
        BigDecimal difference = bigDecimalConverted.subtract(floatAsBD);

        System.out.printf("%-25s %s%n", "Precision difference:", difference.toPlainString());

        System.out.println();
        System.out.println("Rounded to 2 decimal places:");
        System.out.printf("%-25s %.2f%n", "float rounded:", floatConverted);
        System.out.printf(
            "%-25s %s%n",
            "BigDecimal rounded:",
            bigDecimalConverted.setScale(2, RoundingMode.HALF_UP).toPlainString()
        );
    }
}