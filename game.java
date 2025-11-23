import java.util.*;
public class game {
    public static void main(String[] args) {
        int min=0;
        int max=28;
        int ran=0;
        do{
        ran=(int)(Math.random()*(max-min+1)+min);
        if(ran== 10){
            System.out.println("Happy Birthday Raja\t10-02-2003");
        }
        else if(ran==7){
            System.out.println("Happy Birthday \t07-02-2007");
        }
        else{
            System.out.println("Sorry");
        }
        ran++;
    }while(ran<=28);

    }
}
