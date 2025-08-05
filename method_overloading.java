public class method_overloading{
    public static void  change(int [] arr){
        arr [0] =54;
        
        
    }
    public static void main(String[] args) {
        int [] marks = {23,34,43, 34 ,76};
        int x =54;
        change (marks);
        System.out.println("the value of x after changing" +"" + marks[]);
    }


}