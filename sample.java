/*public class sample{
    public static void main(String[] args) {
        int[] a={9,3,1,2,4,6,7,5};
        int n=a.length;
        int min=a[0];
        int point=0;
        for(int i=0;i<n;i++){
            if(a[i]<min){
                min=a[i];
                point=i;
            }
        }
        int max=a[point];
        for(int i=point;i<n;i++){
            if(a[i]>max){
                max=a[i];
            }

        }
        int profit=max-min;
        System.out.println("Max profit : "+profit);
    }
} */
import java.util.ArrayList;
import java.util.List;

public class sample {
    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int target = 10;
        List<List<Integer>> combinations = new ArrayList<>();
        findCombinations(coins, target, new ArrayList<>(), combinations, 0);
        
        System.out.println("Number of ways to get " + target + " is " + combinations.size());
        System.out.println("Combinations are: ");
        for (List<Integer> combination : combinations) {
            System.out.println(combination);
        }
    }

    public static void findCombinations(int[] coins, int target, List<Integer> current, List<List<Integer>> combinations, int start) {
        if (target == 0) {
            combinations.add(new ArrayList<>(current));
            return;
        }
        
        for (int i = start; i < coins.length; i++) {
            if (coins[i] <= target) {
                current.add(coins[i]);
                findCombinations(coins, target - coins[i], current, combinations, i); // Allow same coin to be used again
                current.remove(current.size() - 1); // Backtrack
            }
        }
    }
}
