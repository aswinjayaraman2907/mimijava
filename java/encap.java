class student{
    public int id;
    public String name;
    public String dep;
    public void setid(int id){
        this.id = id;
    }
    public void setname(String name){
        this.name = name;
    }
    public void setdep(String dep){
        this.dep = dep;
    }
    public int getid(){
      return id;

    }
    public String getname(){
        return name;
    }
    public String getdep(){
        return dep;

    }
}
public class encap {
    public static void main(String[] args) {
        student s1 = new student();
        s1.setid(1);
        s1.setname("aswin");
        s1.setdep("MSC.IT");

        System.out.println("student id"+s1.getid());
        System.out.println("student name"+s1.getname());
        System.out.println("student dep"+s1.getdep());

    }
    
}
