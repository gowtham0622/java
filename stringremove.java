import java.util.*;

public class stringremove {
    public static void main(String[] args) {
        String str = "Hello Raja, Hello World!";
        String charactersToRemove = "Helra";
        
        // Use regex to replace all specified characters with an empty string
        String result = str.replaceAll("[" + charactersToRemove + "]", "");
        StringBuilder sb=new StringBuilder();
        sb.append(result);
        System.out.println(sb);  // Output will be "o J, o Wold!"
    }
}
