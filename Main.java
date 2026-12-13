import java.util.Scanner; 

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Создаем пустой массив на 7 дней
        int[] attendance = new int[7];
        int missedDays = 0; // Счетчик пропусков

        System.out.println("Введите данные о посещаемости за 7 дней (1 - был, 0 - пропустил):");

        // Цикл для ввода данных пользователем
        for (int i = 0; i < attendance.length; i++) {
            System.out.print("День " + (i + 1) + ": ");
            attendance[i] = scanner.nextInt(); // Считываем введенное число
        }

        // Цикл для подсчета пропущенных дней
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 0) {
                missedDays++;
            }
        }

        System.out.println("\nОбщее количество пропущенных дней: " + missedDays);

        // Ветвление if: если пропусков больше 3, выводим предупреждение
        if (missedDays > 3) {
            System.out.println("Студент не допущен к зачету автоматически!");
        } else {
            System.out.println("Студент допущен к зачету.");
        }

        // Строка из вашего шаблона
        System.out.println("Модуль успешно инициализирован в Git!");

        scanner.close(); // Закрываем сканер (хорошая практика)
    }
}
