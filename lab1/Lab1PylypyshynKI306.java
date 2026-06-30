import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Клас Lab1PylypyshynKI306 - реалізація зубчастого масиву
 * з математичним розрахунком пробілів при виводі.
 * Автор: PylypyshynKI306
 */
public class Lab1PylypyshynKI306 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // ---------- ЕТАП 1: ВВЕДЕННЯ ТА ВАЛІДАЦІЯ ----------
            System.out.print("Введіть розмір квадратного масиву n (>= 8): ");
            int n = sc.nextInt();
            sc.nextLine();

            if (n < 8) {
                System.out.println("Помилка: n повинно бути >= 8");
                return;
            }

            System.out.print("Введіть символ-заповнювач: ");
            String inStr = sc.nextLine();
            if (inStr.length() != 1) {
                System.out.println("Помилка: потрібно вказати один символ!");
                return;
            }
            char fill = inStr.charAt(0);

            // ---------- ЕТАП 2: ВИЗНАЧЕННЯ ПАРАМЕТРІВ КІЛЬЦЯ ----------
            int start = 1;
            int end = n - 2;
            int numInLine = end - start + 1; // Кількість заповнювачів у горизонталі

            // ---------- ЕТАП 3: СТВОРЕННЯ СУВОРО ЗУБЧАСТОГО МАСИВУ ----------
            // В пам'яті будуть ТІЛЬКИ символи-заповнювачі
            char[][] arr = new char[n][];

            for (int i = 0; i < n; i++) {
                if (i == start || i == end) {
                    // Рядок-горизонталь: виділяємо пам'ять тільки під символи лінії
                    arr[i] = new char[numInLine];
                    for (int j = 0; j < numInLine; j++)
                        arr[i][j] = fill;
                } else if (i > start && i < end) {
                    // Рядок-вертикаль: виділяємо пам'ять ТІЛЬКИ під 2 символи
                    arr[i] = new char[2];
                    arr[i][0] = fill;
                    arr[i][1] = fill;
                } else {
                    // Порожні рядки (зубчаста структура)
                    arr[i] = new char[0];
                }
            }

            // ---------- ЕТАП 4: ВИВЕДЕННЯ ТА ЗАПИС У ФАЙЛ ----------
            // Використовуємо PrintWriter для зручного запису у файл
            try (PrintWriter fw = new PrintWriter(new FileWriter("output.txt"))) {
                System.out.println("\nРезультат (зубчастий масив у формі кільця):");

                for (int i = 0; i < n; i++) {
                    String outputLine = "";

                    if (arr[i].length == 0) {
                        outputLine = ""; // Порожній рядок
                    } else if (i == start || i == end) {
                        // Формуємо горизонтальну лінію через пробіл
                        StringBuilder sb = new StringBuilder(" ");
                        for (int j = 0; j < arr[i].length; j++) {
                            sb.append(arr[i][j]);
                            if (j < arr[i].length - 1)
                                sb.append(" ");
                        }
                        outputLine = sb.toString();
                    } else {
                        // Формуємо бокові стінки з математичним розрахунком пробілів
                        StringBuilder sb = new StringBuilder(" ");
                        sb.append(arr[i][0]); // Лівий символ

                        // Розрахунок пробілів: (Загальна ширина горизонталі) - 2
                        int totalWidth = numInLine + (numInLine - 1);
                        int innerSpaces = totalWidth - 2;

                        for (int s = 0; s < innerSpaces; s++)
                            sb.append(" ");

                        sb.append(arr[i][1]); // Правий символ
                        outputLine = sb.toString();
                    }

                    // Вивід на екран
                    System.out.println(outputLine);
                    // Запис у файл
                    fw.println(outputLine);
                }
                System.out.println("\nМасив збережено у файл output.txt");

                // Перевірка зубчастості для звіту
                System.out.println("--- Аналіз пам'яті ---");
                for (int i = 0; i < n; i++) {
                    System.out.println("Рядок " + i + ": елементів у пам'яті = " + arr[i].length);
                }
            }

        } catch (Exception e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}