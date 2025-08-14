import java.util.Scanner;

/**
 * Программа для расчёта количества пробок (мягких прокладок)
 * в зависимости от высоты и количества стёкол в позиции.
 * 
 * Версия: 1.4
 * Автор: Acheron
 */
public class Main {

    // Количество пробок на одно стекло в зависимости от высоты
    static int plugs350to700 = 4;
    static int plugs701to1300 = 6;
    static int plugs1301to1900 = 7;
    static int plugs1901to2500 = 12;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите кол-во позиций в очереди: ");
        int positions = readPositiveInt(sc);

        // Массивы для хранения данных
        int[] glassCount = new int[positions];       // Кол-во стёкол в каждой позиции
        int[] glassHeight = new int[positions];      // Высота стекла (мм)
        int[] plugsPerGlass = new int[positions];    // Пробки на одно стекло
        int[] plugsPerPosition = new int[positions]; // Всего пробок на позицию

        int totalPlugs = 0; // Общее количество пробок в очереди

        // Ввод количества стёкол для каждой позиции
        for (int i = 0; i < positions; i++) {
            System.out.print("Введите кол-во стёкол в позиции " + (i + 1) + ": ");
            glassCount[i] = readPositiveInt(sc);
        }

        System.out.println();

        // Ввод высоты стекла и расчет пробок
        for (int i = 0; i < positions; i++) {
            while (true) {
                System.out.print("Введите высоту стекла (мм) в позиции " + (i + 1) + ": ");
                int height = readPositiveInt(sc);

                // Проверка диапазона
                if (height < 350) {
                    System.out.println("Ошибка: Некорректная высота стекла (" + height + " мм). Минимум 350 мм.");
                    continue; // повторяем ввод
                }
                if (height > 2500) {
                    System.out.println("Ошибка: Слишком большое стекло (" + height + " мм). Максимум 2500 мм.");
                    continue; // повторяем ввод
                }

                glassHeight[i] = height;
                break; // корректный ввод — выходим из цикла
            }

            // Определяем количество пробок на стекло
            plugsPerGlass[i] = getPlugsPerGlass(glassHeight[i]);

            // Считаем пробки на позицию
            plugsPerPosition[i] = plugsPerGlass[i] * glassCount[i];

            // Добавляем в общий счетчик
            totalPlugs += plugsPerPosition[i];
        }

        // Вывод результата
        System.out.println("\n==================================");
        for (int i = 0; i < positions; i++) {
            System.out.printf("%d) КПнС: %d; СКПнП: %d;%n", 
                    (i + 1), plugsPerGlass[i], plugsPerPosition[i]);
        }
        System.out.println("\nСуммарное кол-во пробок на очередь: " + totalPlugs);
    }

    /**
     * Определяет количество пробок на стекло по его высоте.
     *
     * @param height Высота стекла (мм)
     * @return Количество пробок
     */
    private static int getPlugsPerGlass(int height) {
        if (height >= 350 && height <= 700) return plugs350to700;
        else if (height >= 701 && height <= 1300) return plugs701to1300;
        else if (height >= 1301 && height <= 1900) return plugs1301to1900;
        else if (height >= 1901 && height <= 2500) return plugs1901to2500;
        else return 0; // если высота вне диапазона
    }

    /**
     * Читает положительное целое число с консоли.
     * Если введено что-то некорректное, запрашивает ввод снова.
     */
    private static int readPositiveInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Ошибка: введите целое число: ");
            sc.next(); // пропускаем неправильный ввод
        }
        int value = sc.nextInt();
        if (value <= 0) {
            System.out.print("Ошибка: число должно быть положительным. Повторите ввод: ");
            return readPositiveInt(sc);
        }
        return value;
    }
}
