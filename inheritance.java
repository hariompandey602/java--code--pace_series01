// Inheritance means the child class inherits the properties of the parent class.
// Superclass → Subclass inheritance is done using the 'extends' keyword.

class Base1 {
    int x;
    String man;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        System.out.println("I am setting x now");
        this.x = x;
    }

    public void printMe() {
        System.out.println("I am a constructor-like method from Base1");
    }
}

class Derived extends Base1 {
    int y;
    String monu;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

public class inheritance {
    public static void main(String[] args) {
        Derived d = new Derived();

        d.setX(10);   // from Base1
        d.setY(20);   // from Derived

        System.out.println("Value of x: " + d.getX());
        System.out.println("Value of y: " + d.getY());

        d.printMe();  // inherited from Base1
    }
}
