class bankdetail {
    String Name;
    long accno;
    int balance;
    String IFSC;

    bankdetail(String n ,long a, int b, String i){
        Name =n;
        accno =a;
        balance =b;
        IFSC =i;

    }
    void show(){
        System.out.println("NAME:"+Name);
        System.out.println("ACCONT NO:"+accno);
        System.out.println("BALANCE :"+balance);
        System.out.println("IFSC :"+IFSC);
    }    

}

public class bank {
public static void main(String[] args) {
    bankdetail bank = new bankdetail("aswinj",23455486,5000,"WEHFEH");

    bank.show();
    

}
    
}