public class TestDate {
    public static void main(String[] args) {
        java.util.Date[] dates = new java.util.Date[10];
        System.out.println(dates[0]);  // Выведет null - массив создан, но элементы не инициализированы

        // ОШИБКА: NullPointerException - dates[0] равен null
        // System.out.println(dates[0].toString());

        // Исправленная версия:
        dates[0] = new java.util.Date();  // Сначала инициализируем элемент
        System.out.println(dates[0].toString());  // Теперь работает
    }
}