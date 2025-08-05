


class bank{
    public void rateOfIntrest (){
        System.out.println("the rate of intrest is 2%");

    }

}
class sbi extends bank{
    @Override
    public void rateOfIntrest (){
        System.out.println("rate of intrest for sbi bank is 4%");
    }
}

class pnb extends bank{
    @Override
    public void rateOfIntrest (){
        System.out.println("rate of intrest for pnb bank is 6%");
    }
}
    public class constructor{
        public static void main(String[]args){
            bank obj = new bank();
            obj.rateOfIntrest();
            sbi obj1 = new sbi();
            obj1.rateOfIntrest();
            pnb obj2 = new pnb();
            obj2.rateOfIntrest();
        }
    }