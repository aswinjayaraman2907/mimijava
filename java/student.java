class studentdetail{
    String Name;
    String reg;
    String dep;
    String email;
    long num;
    
    void show(){
        System.out.println("NAME :" +Name);
        System.out.println("REG NO :"+reg);
        System.out.println("DEP :"+dep);
        System.out.println("EMAIL ID :"+email);
        System.out.println("NUM : "+num);
    }
}
public class student{
public static void main(String[] args){
    studentdetail student = new studentdetail();
    student.Name ="ASWIN J";
    student.reg ="25MIT201";
    student.dep ="M.SC IT";
    student.email ="aswin123@gmail.com";
    student.num = 268835366L;

    studentdetail student2 = new studentdetail();
    student.Name ="SALMAN";
    student.reg ="25MIT001";
    student.dep ="M.SC IT";
    student.email="salman123@gmail.com";
    student.num= 98765433L;
    student.show();
    student2.show();

}
}