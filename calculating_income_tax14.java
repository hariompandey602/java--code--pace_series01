
import java.util.*;

public class calculating_income_tax14{

public static void main(String[]args){
System.out.println("calculating income tax of each slab!mentioned ");

System.out.println("enter your income ,!(in lakn per annum)");

Scanner sc = new Scanner(System.in);
float income =sc.nextFloat();

float tax =0;

if(income >2.5f && tax<5f){
    tax =tax+0;
}
else if(income >2.5f && income <=5.0f){
    tax = tax + 0.05f*(5.0f - 2.5f);
}
else if (income>5.0f && income <=10.f){

    tax =tax +0.05f * (5.0f -2.5f);
}
else if (income > 10.0f){
     tax = tax + 0.05f*(5.0f - 2.5f);
     tax = tax + 0.3f*(income - 10.0f);

}

System.out.println("the total tax paid by the employee" + tax);








}









}