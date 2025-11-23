import java.util.*;
class sum{
    List<Integer> lists;
    sum(List<Integer> lists){
        this.lists=lists;
    }
    int calc(){
        int tot=0;
        for(int i=0;i<lists.size();i++){
            int n=lists.get(i);
            tot +=n;
        }
        return tot;
    }
}
public class sam {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<10;i++){
            list.add(i);
        }
        sum su=new sum(list);
        int n=su.calc();
        System.out.println(n);
    }
}
