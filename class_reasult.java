import java.util.*;

public class class_reasult{
public static void main(String[]args){
System.out.println("i,am gonna declare your class reasult !");

Scanner sc = new Scanner(System.in);
byte m1 , m2 , m3;
 
 System.out.println("enter your physics marks");
 m1 = sc.nextByte();

  System.out.println("enter your chemistry marks");
 m2 = sc.nextByte();

 System.out.println("enter your mathmetics marks");
 m3 = sc.nextByte();
 float avg =(m1+m2+m3)/3.0f;

 if(avg>= 40 && m1>=33 && m2>=33 && m3>=33){

    System.out.println("congrtuletion buddy, you are promoted !");
 }
 else{

    System.out.println(" sorry ,student , you'have to try again");
 }










}


}