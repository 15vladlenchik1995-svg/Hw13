public class Main {

    // Метод 1: проверка високосного года
    public static void checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        if (isLeap) {
            System.out.println(year + " Год является високосным");
        } else {
            System.out.println(year + " Год не является високосным");
        }
    }

    // Метод 2: совместимость телефона и версия приложения
    public static void checkPhoneCompatibility(int deviceYear, int osType) {
        // 0 = iOS, 1 = Android
        String osName;
        String linkMessage;

        if (osType == 0) {
            osName = "iOS";
        } else if (osType == 1) {
            osName = "Android";
        } else {
            System.out.println("Ошибка: неверный тип ОС. Допустимые значения: 0 (iOS), 1 (Android).");
            return;
        }

        if (deviceYear < 2015) {
            linkMessage = "Установите облегченную версию приложения для " + osName + " по ссылке";
        } else {
            linkMessage = "Установите версию приложения для " + osName + " по ссылке";
        }

        System.out.println(linkMessage);
    }

    // Метод 3: расчёт дней доставки
    public static void deliverTheParcel(int deliveryDistance) {
        if (deliveryDistance <= 0) {
            System.out.println("Ошибка: расстояние должно быть положительным числом.");
            return;
        }

        int days;
        if (deliveryDistance <= 20) {
            days = 1;
        } else if (deliveryDistance <= 60) {
            days = 2;
        } else if (deliveryDistance <= 100) {
            days = 3;
        } else {
            System.out.println("Доставки нет");
            return;
        }

        System.out.println("Потребуется дней доставки: " + days);
    }

    public static void main(String[] args) {
        checkLeapYear(2026);
        System.out.println();

        checkPhoneCompatibility(2010, 1);
        System.out.println();

        deliverTheParcel(95);
    }
}