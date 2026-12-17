public class Homework3 {
    void main () {
        IO.println("Числа от 1 до 500:");
        for (int i = 1; i <= 500; i++) {
            if (Sum(i) > 10 && Palin(i) == true) {
                IO.println("Число является палиндромом (цифры которого в сумме более 10): " + i);
            }
        }
    }
    public static int Sum (int num) {
        num = Math.abs(num);
        int sum = 0;
        while (num > 0) {
            sum += num%10;
            num /= 10;
        }
        return sum;
    }
    public static boolean Palin (int num) {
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
