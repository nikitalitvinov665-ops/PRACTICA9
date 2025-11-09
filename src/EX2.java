public class Test {
    int count;

    public static void main(String[] args) {
        // main должен быть static, так как вызывается без создания объекта
    }

    public int getCount() {
        return count;
        // НЕ static, так как метод использует переменную экземпляра count
    }

    public static int factorial(int n) {
        // factorial должен быть static, так как не использует переменные экземпляра
        int result = 1;
        for (int i = 1; i <= n; i++)
            result *= i;
        return result;
    }
}