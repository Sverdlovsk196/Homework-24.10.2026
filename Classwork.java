/* //            КЛАССНАЯ ЗАДАЧА №1  (24.10.2026)
public class Main {
    void main(){
        double price = Integer.parseInt(IO.readln());
        int age = Integer.parseInt(IO.readln());
        IO.println(price(price, age));
    }
    public static double price(double price, int age) {
        if (price < 0) {
            return -1;
        } else if (age <= 7) {
            return 0;
        } else if (age <= 17) {
            return price / 2;
        } else if (age >= 65) {
            return price * 0.7;
        } else {
            return price;
        }
    }
}
*/


//            КЛАССНАЯ ЗАДАЧА №2  (24.10.2026)
public class Classwork {
    void main(){
        int number = Integer.parseInt(IO.readln());
        IO.println("Сумма цифр числа " + number + ": " + Digits(number));
        IO.println("Число палиндром: " + Palindrom(number));
    }
    public static int Digits(int num) {
        num = Math.abs(num);
        int sum = 0;
        while (num > 0) {
            sum += num%10;
            num /= 10;
        }
        return sum;
    }
    public static boolean Palindrom(int num) {
        int orig = num;
        int rev = 0;
        if (num < 0) return false;
        while (num > 0) {
            int last = num % 10;
            rev = rev * 10 + last;
            num /= 10;
        }
        return orig == rev;
    }
}


/*
//            КЛАССНАЯ ЗАДАЧА №3  (24.10.2026)
public class Main {
    void main() {
        IO.println("Простые числа от 2 до 100:");
        for (int i = 2; i <= 100; i++) {
            if (Prosto(i)) {
                IO.print(i + " ");
            }
        }
        IO.println();
        IO.println();
        int number1 = Integer.parseInt(IO.readln("Проверка на простое число: "));
        int number2 = Integer.parseInt(IO.readln("Пирамидка: "));
        IO.println();
        IO.println("Простое число " + number1 + ": " + Prosto(number1));
        IO.println("Пирамидка: " + number2);
        Piramida(number2);
    }

    public static boolean Prosto(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void Piramida(int num) {
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num - i; j++) {
                IO.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                IO.print("*");
            }
            IO.println();
        }
    }
}
*/
