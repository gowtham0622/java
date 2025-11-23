import java.util.*;
public class sort {
    public static void main(String[] args) {
        int[] a={2,5,4,1,7,8,9,3,0};
        int n=a.length;
        /*insertion sort
        for(int i=1;i<n;i++){
            int key=a[i];
            int j=i-1;
            while(j>=0&& a[j]>key){
                a[j+1]=a[j];
                j-=1;
            }
            a[j+1]=key;
            for(int m:a)
        System.out.print(m+" ");
        System.out.println("");
        }*/

        //Selectionsort
        for(int i=0;i<n;i++){
           int key=i;
           for(int j=i+1;j<n;j++){
                if(a[key]>a[j]){
                    key=j;
                }
           }
           int temp=a[i];
           a[i]=a[key];
           a[key]=temp;
           for(int ik:a)
            System.out.print(ik+" ");
            System.out.println(" ");
        
        }
    }
}
