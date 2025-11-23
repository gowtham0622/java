public class calc{
    public static void main(String[] args){
        StringBuilder result=new StringBuilder();
        String s="a1b10";
        int length=s.length();
        int i=0;
        while(i<length){
            char ch= s.charAt(i);
            i++;
            StringBuilder num=new StringBuilder();
            while(i<length && Character.isDigit(s.charAt(i))){
                num.append(s.charAt(i));
                i++;
            }
           
            int count=Integer.parseInt(num.toString());
            for(int j=0;j<count;j++){
                result.append(ch);
            }
        }
        System.out.println(result.toString());
    
    }
}
