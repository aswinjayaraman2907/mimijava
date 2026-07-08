class books{
    String title;
    String author;
    double price;
    int pages;
  
    void show(){
        System.out.println("TITLE :"+title);
        System.out.println("AUTHOR :"+author);
        System.out.println("PRICE :"+price );
        System.out.println("PAGES :"+pages);
    }
}
public class book {
 
public static void main(String[] args){
        books book1 = new books();
        book1.title= "java";
        book1.author="selva";
        book1.price=3000;
        book1.pages=200;

        books book2 = new books();
        book2.title="c";
        book2.author="mani";
        book2.price=30000;
        book2.pages=100;

        books book3 = new books();
        book3.title="s";
        book3.author="sheik";
        book3.price=40000;
        book3.pages=200;

        book1.show();
        book2.show();
        book3.show();


        
}
}
