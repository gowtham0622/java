import java.util.*;
public class revlist {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        LinkedList<Integer> List=new LinkedList<>();
        for(int i=0;i<10;i++){
            List.add(i);
        }   
        Collections.reverse(List);
        System.out.println(List);
    }
}
