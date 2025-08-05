// Custom class example using OOP
/*
class Pen {
    String color;
    String type;

    public void write() {
        System.out.println("Writing something...");
    }

    public void printColor() {
        System.out.println("Color: " + color);
    }
}

public class custom_classs {
    public static void main(String[] args) {
        Pen pen1 = new Pen();
        pen1.color = "blue";
        pen1.type = "gel";
        pen1.write();
        pen1.printColor();
    }
}


class Modifier{
    public int x=23;
    private int y=98;
    int z=23;
      protected int a = 12;
}
public void met1(){
    System.out.println(x);
    System.out.println(y);
    System.out.println(z);
    System.out.println(a);


}
public class custom_classs{
    public static void main(String[] args) {
        Modifier m = new Modifier();
        m.met1();
    }
}
*/
class Modifier {
    public int x = 23;
    private int y = 98;
    int z = 23;           // default access
    protected int a = 12;

    public void met1() {
        // Can access all members inside the same class
        System.out.println("x (public): " + x);
        System.out.println("y (private): " + y);
        System.out.println("z (default): " + z);
        System.out.println("a (protected): " + a);
    }
}

public class custom_classs {
    public static void main(String[] args) {
        Modifier m = new Modifier();
        m.met1();  // ✅ method inside Modifier class handles access properly
    }
}
