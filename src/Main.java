import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            System.out.println(args[i]);
        }

//
//        System.out.println("Привет " + userName );
//
//        // --------------------
//        int sint = 42;
//        Integer oint = 42;
//
//        boolean b = false;
//        boolean b2 = true;
//        byte a = 3; // 1 byte (-128, 127)
//        short sh = 4; // 2 byte (-32 768, 32 767)
//        int in = 76; // 4 byte (-2147483668, 2147483667)
//        long l = 152; // 8 byte (-9 223 372 036 854 775 808, 9 223 372 036 854 775 807)
//
//        in = 0xFF; // 255
//        in = 0b1111; // 16
//        in = 071; // 9
//        float fl = 8.5F; // 4 byte
//        double dbl = 8.5; // 8 byte
//        sh = (short) l;
//
//        char ch = 64;
//        ch = 'a';
//        ch = '\n';
//        ch = '\t';
//        ch = '\r';
//        ch = '\u4210';
//
//        String str = "\"This is string\" \u5836 \n";
//        System.out.println("""
//               +
//               +
//               +
//
//               """);
//
//        // ----------------------
//
//        // &
//        // &&
//        // /
//        // //
//
//        // ----------------------
//        while (sint > 0)
//        {
//
//        }
//        do {
//
//        }while(sint > 0);
//
//        for (int i = 0; i < sint; i++)
//        {
//
//        }
//
//        // ----------------------
//        int[] arr = new int[4];
//        int arr2[] = new int[] {1,2,3,4,5};


        Scanner scannerInput = new Scanner(System.in);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String userName = scannerInput.nextLine();
        System.out.println("Введите время: ");
        int num = scannerInput.nextInt();
        if (num >= 6 && num <= 12) {
            System.out.println("Доброе утро " + userName);
        } else if (num >= 13 && num <= 17) {
            System.out.println("Добрый день " + userName);
        } else if (num >= 18 && num <= 22) {
            System.out.println("Добрый вечер " + userName);
        } else {
            System.out.println("Доброй ночи " + userName);
        }

        int arr[] = new int[]{1, 2, 3, 4, 5};
        double sum = 0.0;
        for (int i = 0; i < 5; i++) {

            System.out.println("Номер элемента " + i + " Элемент " + arr[i]);
            sum += arr[i];

        }
        System.out.println("Сумма элементов " + sum);
        System.out.println("Среднее арифметическое " + sum / 5);


        System.out.println("Калькулятор ");
        System.out.println("Введите первое вещ число ");
        double num1 = scannerInput.nextInt();
        System.out.println("Выбор операции: \n1 - +\n2 - -\n3 - *\n4 - /");
        int number = scannerInput.nextInt();
        System.out.println("Введите второе вещ число ");
        double num2 = scannerInput.nextInt();
        if (number == 1.0) {
            System.out.println("Ответ " + (num1 + num2));
        } else if (number == 2.0) {
            System.out.println("Ответ " + (num1 - num2));
        } else if (number == 3.0) {
            System.out.println("Ответ " + (num1 * num2));
        } else if (number == 4.0) {
            System.out.println("Ответ " + (num1 / num2));
        } else {
            System.out.println("Ошибка ");
        }

        while (true) {
            System.out.println("Введите число n или 0 для выхода ");
            int n = scannerInput.nextInt();
            if (n <= 0) {
                System.out.println("Программа завершена");
                break;
            }
            System.out.println("Обратный отчёт\n");
            for (int i = n; i >= 1; i--) {
                System.out.println(i);
            }
            System.out.println("Хотите найти числа кратные 3 в этом диапазоне? Да или Нет");
            String answer = scanner.nextLine();
            if (answer.equals("Да")) {
                System.out.println("Числа кратные 3: ");
                for (int i = n; i >= 1; i--) {
                    if (i % 3 == 0) {
                        System.out.println(i + " ");
                    }
                }

            }

        }

    }
}