public class max{
    public static void main(String[] args) {
        int[] a={2,3,9,5,6,8,7,0};
        int max1=-99999;
        int max2=-99999;
        for(int i=0;i<a.length;i++){
            if(a[i]>max2){
                if(a[i]>max1){
                    max2=max1;
                    max1=a[i];
                }
                else{
                    max2=a[i];
                }
            }
        }
        System.out.println("max1->"+max1+"\nmax2->"+max2);
    }
}