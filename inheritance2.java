class account{
    int acc_no;
    String name;
    double balance;

    
    account(int acc_no,String name,double balance){
        this.acc_no=acc_no;
        this.name=name;
        this.balance=balance;

    }
}
class savings extends account{
    double interest;
    int min=1000;
    

    savings(int acc_no,String name,double balance,double interest){
        super(acc_no,name,balance);
        this.interest=interest;


    }
    void interest(){
        balance=balance+(balance*interest)/100;
        System.out.println(balance);

    }
    void withdraw(int amt){
        if(min>balance-amt){
            System.out.println("invalid");
            System.out.println(balance);
        }
        else{
            balance-=amt;
            System.out.println("success");
            System.out.println(balance);
        }
    }


}

public class inheritance2 {
    public static void main(String[] args) {

        savings m1 = new savings(101, "Harish", 30000, 12);
        m1.interest();
        m1.withdraw(29000);

}
}