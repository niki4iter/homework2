class BankAccount{
    final String accountNumber="12345";
}
class Parent{
    final void displayMessage(){
        System.out.println("This is a final method");
    }
}
class Child extends Parent{
//     extends типо подкласс (не обращайте внимания на пометки._.)
//     выведет оибку так как при перезаписывании у метода родителя у которого стоит замок final что равно "заморозке" его поведения.
//     void displayMessage(){
//         System.out.println("охае семпай >.<>");
//     }
}
public class Main1 {
    public static void main(String[] args) {
        BankAccount account=new BankAccount();
//      тоже ошибка потому что используем метод final котораый работает как const.
//      account.accountNumber = "69";
        System.out.println(account.accountNumber);
        Child child=new Child();
        child.displayMessage();
    }
}
