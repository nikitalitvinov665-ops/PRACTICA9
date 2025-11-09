public class F {
    int i;
    static String s;

    void imethod() {
    }

    static void smethod() {
    }
}

// Допустимые предложения:
public class TestF {
    public static void main(String[] args) {
        F f = new F();

        // Допустимые:
        System.out.println(f.i);        // 1 - доступ к переменной экземпляра через объект
        System.out.println(f.s);        // 2 - доступ к статической переменной через объект (не рекомендуется)
        f.imethod();                   // 3 - вызов метода экземпляра через объект
        f.smethod();                   // 4 - вызов статического метода через объект (не рекомендуется)

        // System.out.println(F.i);     // 5 - НЕ допустимо (i - переменная экземпляра)
        System.out.println(F.s);        // 6 - допустимо (s - статическая переменная)
        // F.imethod();                // 7 - НЕ допустимо (imethod - метод экземпляра)
        F.smethod();                   // 8 - допустимо (smethod - статический метод)
    }
}