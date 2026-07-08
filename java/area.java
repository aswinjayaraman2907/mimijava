public class area {
    public static void main(String[] args) {
        double length=10.5;
        double width=10.5;

        double area=length*width;
        double perimeter=2*(length+ width);

        boolean issquare=(length==width);

        System.out.println("length:"+length);
        System.out.println("width"+width);
        System.out.println("area"+area);
        System.out.println("perimeter"+perimeter);
        System.out.println("condition"+issquare);
    }
}
