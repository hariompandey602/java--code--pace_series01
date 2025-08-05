




/*
  class person{
    String name;
    int age;

}
public class our_custom_class{
    public static void main(String[] args) {
        person p = new person ();
        p.name = "hariom";
        p.age = 21;

        System.out.println(p.name + " " + p.age);
    }


}
*/


/*
class pen2 {
    String color;
    String type;

}
public class our_custom_class{
    public static void main(String [] args){
        pen2 k = new pen2();
      k.color= "red";
       k.type = "gel";
      
       System.out.println("pen color" + " " +k.color  );
        System.out.println("pen type" + " " +k.type  );
    }
}
*/


// EXAMPLE OF CLASS CONTAINING A METHOD


/*

class employee1{
    String name ;
    int income ;

    public void printDetails(){
        System.out.println("my name is " + " " );
        System.out.println("my income is"  + " ") ;
    }

}
public class our_custom_class{
    public static void main(String [] args){
        employee1 e = new employee1();
        e.name = "hariom";
        e.income = 100000;
        

        e.printDetails();
        System.out.println(e.name +" " + e.income);

    }
}
*/

// EXAMPLE OF A CLASS CONTAINING MULTIPLE METHOD 

class employeeen{
    String name;
   int salary;

    public int getSalary (){
        return salary;

    }
    public String getName(){
        return name;
    }
    public void setname(String n){
        name = n;
    }
    public class our_custom_class{
        public static void main(String[] args) {
            employeeen hariom = new employeeen();
            hariom.setname("hariom");
            hariom.getSalary();

            
        }
    }
}
