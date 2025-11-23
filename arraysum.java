import java.util.*;
public class arraysum {
    public static void main(String[] args) {
        int[] a={1,2,3,4,2,6,9,7};
        int sum=10;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<a.length;i++){
            int key=sum-a[i];
            if(map.containsKey(a[i])){
                System.out.println("Pair :"+a[i]+" + "+map.get(a[i]));
            }
            else
               map.put(key,a[i]);
        }
    }
}
