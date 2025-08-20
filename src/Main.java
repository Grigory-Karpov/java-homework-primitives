public class Main {
    public static void main(String[] args) {

        // --- ЗАДАНИЕ 1: Расчет бонусных миль ---
        System.out.println("--- Задание 1: Расчет миль ---");

        // Исходные данные для первого задания
        int ticketPrice = 13676;

        // Расчет бонусных миль (1 миля за каждые 20 рублей)
        int bonusMiles = ticketPrice / 20;

        // Вывод результата первого задания
        System.out.println("За билет стоимостью " + ticketPrice + " рублей начислено " + bonusMiles + " миль.");


        System.out.println(); // Это просто пустая строка для красивого разделения


        // --- ЗАДАНИЕ 2: Расчет бонуса за пополнение ---
        System.out.println("--- Задание 2: Бонус за пополнение ---");

        // Исходные данные для второго задания
        int initialBalance = 100;
        int topUpAmount = 1100;
        int bonus = 0; // Изначально бонус равен нулю

        // Проверяем, нужно ли начислять бонус
        if (topUpAmount > 1000) {
            // Если да, то рассчитываем его (1 рубль за каждые 100 рублей пополнения)
            bonus = topUpAmount / 100;
        }

        // Рассчитываем итоговый баланс
        int finalBalance = initialBalance + topUpAmount + bonus;

        // Вывод результата второго задания
        System.out.println("Сумма пополнения: " + topUpAmount + " руб.");
        System.out.println("Начисленный бонус: " + bonus + " руб.");
        System.out.println("Итоговый баланс: " + finalBalance + " руб.");
    }
}