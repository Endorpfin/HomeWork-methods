//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //метод для задачи 1
    public static void leapYearDefinition(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
    }

    //метод для задачи 2
    public static void getClientOs(int clientOs, int clientDeviceYear) {
        String operationSystem = (clientOs == 0) ? "iOS" : "Android";
        if (clientOs == 0) {
            operationSystem = "iOS";
        } else {
            operationSystem = "Android";
        }
        if (clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для " +
                    operationSystem + " по ссылке");
        } else {
            System.out.println("Установите версию приложения для " +
                    operationSystem + " по ссылке");
        }
    }

    //метод для задачи 3
    public static int calculateDeliveryDays(int deliveryDistance) {
        int days = 1;
        if (deliveryDistance <= 20) {
            return days;
        } else if (deliveryDistance <= 60) {
            return days + 1;
        } else if (deliveryDistance <= 100) {
            return days + 2;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("Задача 1");
        //#1
        int year = 2023;
        leapYearDefinition(year);

        System.out.println("Задача 2");
        //#2
        int clientOS = 0; //0=ios. 1=Android
        int clientDeviceYear = 2014;
        getClientOs(clientOS, clientDeviceYear);

        System.out.println("Задача 3");
        //#3
        int deliveryDistance = 95;
        int days = calculateDeliveryDays(deliveryDistance);

        if (days > 0) {
            System.out.println("Потребуется дней: " + days);
        } else {
            System.out.println("доставки нет");
        }

    }
}
