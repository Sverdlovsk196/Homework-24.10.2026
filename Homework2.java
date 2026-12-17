public class Homework2 {
    void main() {
        IO.println("Введите значения квадратного уравнения a, b, c через enter:");
        int a = Integer.parseInt(IO.readln("a = "));
        int b = Integer.parseInt(IO.readln("b = "));
        int c = Integer.parseInt(IO.readln("c = "));
        int d = b*b - 4*a*c;
        if (d < 0) IO.println("Корней нет");
        if (d == 0) IO.println("Ответ: " + (-b/(2*a)));
        if (d > 0) IO.println("Ответ: " + (-b + Math.sqrt(d))/(2*a) + "; " + (-b - Math.sqrt(d))/(2*a));
    }
}
