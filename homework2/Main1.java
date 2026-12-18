package homework2;
public class Main1{
    public static void main(String[] args){
        BankAccount account=new BankAccount("12345");
        // account.accountNumber = "52";
        System.out.println(account.getAccountNumber());
        Child child=new Child();
        child.displayMessage();
    }
}
