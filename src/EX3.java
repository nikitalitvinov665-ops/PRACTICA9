public class C {
    // Переместим объявление объекта в начало класса
    Circle c = new Circle();

    public static void main(String[] args) {
        // Нельзя вызвать method1() напрямую - он метод экземпляра
        // Создаем объект и вызываем через него
        C obj = new C();
        obj.method1();
    }

    public void method1() {
        // Можно вызвать статический метод из метода экземпляра
        method2();
    }

    public static void method2() {
        // Нельзя обратиться к c.getArea() - c это переменная экземпляра
        // Создаем локальный объект Circle
        Circle circle = new Circle();
        System.out.println("What is area " + circle.getArea());
    }
}

class Circle {
    private double radius = 1.0;

    public double getArea() {
        return Math.PI * radius * radius;
    }
}