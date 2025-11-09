public class StopWatch {
    private long startTime;
    private long endTime;

    // Безаргументный конструктор
    public StopWatch() {
        startTime = System.currentTimeMillis();
    }

    // Getter для startTime
    public long getStartTime() {
        return startTime;
    }

    // Getter для endTime
    public long getEndTime() {
        return endTime;
    }

    // Метод start() - сбрасывает startTime до текущего времени
    public void start() {
        startTime = System.currentTimeMillis();
    }

    // Метод stop() - устанавливает endTime текущим временем
    public void stop() {
        endTime = System.currentTimeMillis();
    }

    // Метод getElapsedTime() - возвращает прошедшее время в миллисекундах
    public long getElapsedTime() {
        return endTime - startTime;
    }
}

// Тестовый класс для StopWatch
public class StopWatchTest {
    public static void main(String[] args) {
        StopWatch stopWatch = new StopWatch();

        // Тестируем методы
        System.out.println("Start time: " + stopWatch.getStartTime());

        // Имитируем некоторую работу
        try {
            Thread.sleep(1000); // Пауза 1 секунда
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        stopWatch.stop();
        System.out.println("End time: " + stopWatch.getEndTime());
        System.out.println("Elapsed time: " + stopWatch.getElapsedTime() + " ms");

        // Тестируем перезапуск
        stopWatch.start();

        try {
            Thread.sleep(500); // Пауза 0.5 секунды
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        stopWatch.stop();
        System.out.println("Elapsed time after restart: " + stopWatch.getElapsedTime() + " ms");
    }
}