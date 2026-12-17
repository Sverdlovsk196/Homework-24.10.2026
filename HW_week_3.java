public class HW_week_3 {
    void main() {
        BankAccount acc = new BankAccount("123456789");
        IO.println("Номер счёта: " + acc.getAccountNumber());
        //acc.accountNumber = "999999999";
        //Изменить значение accountNumber() после инициализации нельзя, т.к. он в BankAccount является финальным.

        Parent P = new Parent();//Работает
        P.displayMessage();

        Child C = new Child();//Работает
        C.displayMessage();
    }

    static class BankAccount {
        final String accountNumber;

        BankAccount(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        String getAccountNumber() {
            return accountNumber;
        }
    }

    static class Parent {
        final void displayMessage() {
            IO.println("This is a final method");
        }
    }

    static class Child extends Parent {
        /*public final void displayMessage() {
            IO.println("This is a final method");
        }
        */
        //Переопределить displayMessage() нельзя, т.к. он в Parent является финальным.
    }

}
