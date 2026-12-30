public class EncapsulationBank_Accont {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit(500);
        bankAccount.withdraw(300);
        System.out.println(bankAccount.getBalance());
    }
}


class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}
 class Student {
    String name ;
    int rollno;
    int age ;
    String college; 

    Student ( String name, int rollno, int age, String college){
         this.name = name;
         this.rollno = rollno;
         this.age = age;
         this.college = college;
    }

    // gtter 
    public String  getName(){
        return name;
    }
    public void setName(String name){
    this.name = name;
 }
 public int getRollno(){
    return rollno;
 }
 public void setRollNo(int rollno){
    this.rollno = rollno;
 }
 public String getCollege(){
    return college;
 }
 public void setCollege(String college){
    this.college  =  college;
 }
 public int getAge(){
    return age;
 }
 public void setAge(int age){
    this.age = age;
 }
}