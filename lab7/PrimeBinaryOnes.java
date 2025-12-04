import java.util.Comparator;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

public class PrimeBinaryOnes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ціле число n: ");
        int n = scanner.nextInt();

        if (n < 2) {
            System.out.println("Серед чисел ≤ " + n + " немає простих чисел.");
            return;
        }

        // Лямбда для перевірки простоти числа
        IntPredicate isPrime = PrimeBinaryOnes::isPrime;

        // Потік простих чисел від 2 до n
        Optional<Integer> bestPrime = IntStream.rangeClosed(2, n)
                .filter(isPrime) // lambda / functional interface
                .boxed()
                .max(
                        Comparator
                                // максимум за кількістю одиниць у двійковому представленні
                                .comparingInt((Integer value) -> Integer.bitCount(value))
                                // при рівності — мінімальне просте число (щоб результат був однозначний)
                                .thenComparingInt(value -> value));

        if (bestPrime.isEmpty()) {
            System.out.println("Серед чисел ≤ " + n + " немає простих чисел.");
            return;
        }

        int prime = bestPrime.get();
        String binary = Integer.toBinaryString(prime);
        int onesCount = Integer.bitCount(prime);

        System.out.println("Найкраще просте число: " + prime);
        System.out.println("Двійковий вигляд:       " + binary);
        System.out.println("Кількість одиниць:      " + onesCount);
    }

    // Класичний метод перевірки простоти (без lambda — як допоміжна функція)
    private static boolean isPrime(int value) {
        if (value < 2)
            return false;
        if (value == 2)
            return true;
        if (value % 2 == 0)
            return false;

        int limit = (int) Math.sqrt(value);
        for (int divisor = 3; divisor <= limit; divisor += 2) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}