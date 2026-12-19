public class Homework2 {
    void main() {
        IO.println("Введите значения квадратного уравнения a, b, c через enter:");
        int a = Integer.parseInt(IO.readln("a = "));
        int b = Integer.parseInt(IO.readln("b = "));
        int c = Integer.parseInt(IO.readln("c = "));
        IO.println(diskr(a, b, c));
        /*
        int d = b*b - 4*a*c;
        if (d < 0) IO.println("Корней нет");
        if (d == 0) IO.println("Ответ: " + (-b/(2*a)));
        if (d > 0) IO.println("Ответ: " + (-b + Math.sqrt(d))/(2*a) + "; " + (-b - Math.sqrt(d))/(2*a));
        */
    }

    public static String diskr(int a, int b, int c) {
        int d = b * b - 4 * a * c;
        if (d < 0) {
            return "Корней нет";
        }
        if (d == 0) {
            double x = -b / (2.0 * a);
            return "Ответ: x = " + x;
        }
        double x1 = (-b + Math.sqrt(d)) / (2.0 * a);
        double x2 = (-b - Math.sqrt(d)) / (2.0 * a);
        return "Ответ: x1 = " + x1 + "; x2 = " + x2;
    }
}
