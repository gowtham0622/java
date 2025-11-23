
import java.util.HashSet;

public class dup {
    public static void main(String[] args) {
        int[] a={2,1,3,2,1,4,5};
        HashSet<Integer> seen=new HashSet<>();
        HashSet<Integer> duplicate=new HashSet<>();
        for(int i=0;i<a.length;i++){
            if(seen.contains(a[i])){
                duplicate.add(a[i]);
            }
            else{
                seen.add(a[i]);
            }
        }
        System.out.println(duplicate);

    }
}
