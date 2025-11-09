public class CircleArrayTest {
    public static void main(String[] args) {
        // Создаем массив из 5 объектов Circle
        Circle[] circles = new Circle[5];

        // Инициализируем круги с разными радиусами
        circles[0] = new Circle(3.0);
        circles[1] = new Circle(7.5);
        circles[2] = new Circle(2.0);
        circles[3] = new Circle(10.0);
        circles[4] = new Circle(4.5);

        // Находим круг с максимальной площадью
        Circle maxCircle = findCircleWithMaxArea(circles);

        System.out.println("Круг с максимальной площадью:");
        System.out.println("Радиус: " + maxCircle.getRadius());
        System.out.println("Площадь: " + maxCircle.getArea());
        System.out.println("Всего создано кругов: " + Circle.getNumberOfObjects());
    }

    public static Circle findCircleWithMaxArea(Circle[] circles) {
        if (circles == null || circles.length == 0) {
            return null;
        }

        Circle maxCircle = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > maxCircle.getArea()) {
                maxCircle = circles[i];
            }
        }
        return maxCircle;
    }
}

class Circle {
    private double radius;
    private static int numberOfObjects = 0;

    public Circle() {
        this(1.0);
    }

    public Circle(double radius) {
        this.radius = radius;
        numberOfObjects++;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }
}