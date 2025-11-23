import java.util.*;
/*public class rotarr {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        List<Integer>li = new ArrayList<>();
        for(int i=0;i<5;i++){
            li.add(i);
        }
        System.out.println(li);
        int m=s.nextInt();
        for(int i=0;i<m;i++){
            li.addFirst(li.getLast());
            li.removeLast();
            System.out.println(li);
        }
    }
}*/
public class rotarr{
    public static void main(String[] args) {
        int[] nums={1,3,-1,-3,5,3,6,7};
        int k=3;
        int[] result=maxslidingwindow(nums,k);
        System.out.println(Arrays.toString(result));
    }
    public static int[] maxslidingwindow(int[]nums,int k){
        if(nums==null || nums.length==0){
            return new int[0];
        }
        int n=nums.length;
        int[] result=new int[n-k+1];
        PriorityQueue<Integer> pk=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<n;i++){
            pk.add(nums[i]);
        
        if(pk.size()>k){
            pk.remove(nums[i-k]);
        }
        if(i>=k-1){
            result[i-k+1]=pk.peek();
        }
     }
     return result;
    }
}
