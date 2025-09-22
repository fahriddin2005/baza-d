//import java.util.Scanner;
//
//public class Main{
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Бірінші санды енгізіңіз: ");
//        int a = input.nextInt();
//        System.out.print("Екінші санды енгізіңіз: ");
//        int b = input.nextInt();
//        int min;
//        if (a < b) {
//            min = a;
//        } else {
//            min = b;
//        }
//        System.out.println("Кіші сан: " + min);
//    }
//}
//import java.util.Scanner;
//
//public class Main{
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Сан енгізіңіз: ");
//        int number = input.nextInt();
//        if (number % 2 == 0) {
//            System.out.println("Бұл сан ЖҰП.");
//        } else {
//            System.out.println("Бұл сан ТАҚ.");
//        }
//    }
//}
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("N санын енгізіңіз: ");
//        int N = input.nextInt();
//        int sum = 0;
//        for (int i = 1; i <= N; i++) {
//            sum = sum + i; // немесе sum += i;
//        }
//        System.out.println("1-ден " + N + "-ге дейінгі сандардың қосындысы: " + sum);
//    }
//}
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Кестесін шығару үшін сан енгізіңіз: ");
//        int N = input.nextInt();
//        for (int i = 1; i <= 10; i++) {
//            int result = N * i;
//            System.out.println(N + " x " + i + " = " + result);
//        }
//    }
//}
//import java.util.Scanner;
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("N санын енгізіңіз: ");
//        int N = input.nextInt();
//        long factorial = 1; // Факториалды сақтау үшін (үлкен сандарға long қолданамыз)
//        // Цикл арқылы факториалды табу
//        for (int i = 1; i <= N; i++) {
//            factorial = factorial * i; // немесе factorial *= i;
//        }
//        System.out.println(N + " санының факториалы: " + factorial);
//    }
//}
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        // Жол енгізу
//        System.out.print("Мәтін енгізіңіз: ");
//        String text = input.nextLine();
//        int count = 0;
//        for (int i = 0; i < text.length(); i++) {
//            char ch = Character.toLowerCase(text.charAt(i)); // Әріпті кіші әріпке айналдырамыз
//            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
//                    ch == 'ә' || ch == 'е' || ch == 'і' || ch == 'ө' || ch == 'ү' || ch == 'ұ' || ch == 'ы' || ch == 'о' || ch == 'а') {
//                count++;
//            }
//        }
//        System.out.println("Дауысты әріптер саны: " + count);
//    }
//}
//
//
//import java.util.Scanner;
//public class Main{
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Мәтін енгізіңіз: ");
//        String text = input.nextLine();
//        String reversed = "";
//        for (int i = text.length() - 1; i >= 0; i--) {
//            reversed = reversed + text.charAt(i);
//        }
//        System.out.println("Кері жол: " + reversed);
//    }
//}
//
//import java.util.Scanner;
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        // Массив элементтерін енгізу (бір жолға)
//        System.out.print("Сандарды бос орын арқылы енгізіңіз: ");
//        String line = input.nextLine();
//        // Жолды бөлу және массивке айналдыру
//        String[] parts = line.split(" ");
//        int[] numbers = new int[parts.length];
//        for (int i = 0; i < parts.length; i++) {
//            numbers[i] = Integer.parseInt(parts[i]);
//        }
//        // Максимумды табу
//        int max = numbers[0]; // алғашқы элементті максимум деп аламыз
//        for (int i = 1; i < numbers.length; i++) {
//            if (numbers[i] > max) {
//                max = numbers[i];
//            }
//        }
//        System.out.println("Массивтегі ең үлкен сан: " + max);
//    }
//}
//import java.util.Scanner;
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Сандарды бос орын арқылы енгізіңіз: ");
//        String line = input.nextLine();
//        // Жолды массивке бөлу
//        String[] parts = line.split(" ");
//        int[] numbers = new int[parts.length];
//        for (int i = 0; i < parts.length; i++) {
//            numbers[i] = Integer.parseInt(parts[i]);
//        }
//        // Барлық элементтердің қосындысын табу
//        int sum = 0;
//        for (int i = 0; i < numbers.length; i++) {
//            sum += numbers[i];
//        }
//        System.out.println("Массив элементтерінің қосындысы: " + sum);
//    }
//}
//import java.util.Scanner;
//public class Main {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Сандарды бос орын арқылы енгізіңіз: ");
//        String line = input.nextLine();
//        // Жолды массивке бөлу
//        String[] parts = line.split(" ");
//        int[] numbers = new int[parts.length];
//        for (int i = 0; i < parts.length; i++) {
//            numbers[i] = Integer.parseInt(parts[i]);
//        }
//        // Ізделетін санды енгізу
//        System.out.print("Ізделетін санды енгізіңіз: ");
//        int x = input.nextInt();
//        boolean found = false; // табылды ма деген белгі
//        // Массивтен іздеу
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] == x) {
//                found = true;
//                break; // табылған соң циклды тоқтатамыз
//            }
//        }
//        // Нәтижені шығару
//        if (found) {
//            System.out.println(x + " саны массивте бар!");
//        } else {
//            System.out.println(x + " саны массивте жоқ.");
//        }
//    }
//}

