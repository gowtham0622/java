import java.util.*;
class Books{
    Scanner s;
    HashMap<String,Integer> books;
    Books(Scanner s,HashMap<String,Integer> books){
        this.s=s;
        this.books=books;
    }
    void booksadd(){
        boolean continueopearation=true;
        while(continueopearation){
        System.out.println("Choose the option:\n1.add\n2.Remove\n3.Search\n4.Show\n5.Main Menu");
        int op=s.nextInt();
        switch(op){
            case 1:
                System.out.println("Enter the no of books");
                int n=s.nextInt();
                s.nextLine();
                for(int i=0;i<n;i++){
                    System.out.println("Enter The Book name along with no of copies");
                    String name=s.nextLine();
                    int no=s.nextInt();
                    s.nextLine();
                    books.put(name,no);
                    System.out.println(name+" added sucessfully with "+no+" copies");
                }
                break;
            case 2:
               System.out.println("Enter the bookname to remove");
               s.nextLine();
               String br=s.nextLine();
               if(books.containsKey(br)){
                books.remove(br);
                System.out.println(br+" was sucessfully removed!");
               }
               else{
                System.out.println(br+" was not available");
               }
               break;
            case 3:
               System.out.println("Enter the book name to search");
               s.nextLine();
               String bs=s.nextLine();
               if(books.containsKey(bs)){
                System.out.println(bs+" was available!");
               }
               else{
                System.out.println(bs+" was not available");
               }
               break;
            case 4:
                for(String a:books.keySet()){
                    System.out.println(a+" "+books.get(a));
                }
                break;
            case 5:
                 continueopearation=false;
                 break;
            default:{
                System.out.println("Choose the correct option");
            }
        }
        
    }
  }
}
public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Books \n");
        int n=sc.nextInt();
        switch(n){
            case 1:
                HashMap<String,Integer> book =new HashMap<>();
                Books bo=new Books(sc,book);
                bo.booksadd();
                break;
        }
        
    }
}

