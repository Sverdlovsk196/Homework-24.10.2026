public class HW_week_3 {
    void main() {
        BankAccount acc = new BankAccount("123456789");
        IO.println("Номер счёта: " + acc.getAccountNumber());
        //acc.accountNumber = "999999999";
        //Изменить значение accountNumber() после инициализации нельзя, т.к. он в BankAccount является финальным.

        Parent P = new Parent();//Работает
        P.displayMessage();

        Child C = new Child();
        //C.displayMessage();//Не работает
    }
}
