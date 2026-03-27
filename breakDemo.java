public class breakDemo {
    public static void main(String[] args){
        for(int i=1;i<=10;i++){
            System.out.println("its our 1st statement");
            if(i==5){
                System.out.println("we are in the if block");
                break;
            }
            System.out.println("its our 2nd statement");
        }
    }
    
}
