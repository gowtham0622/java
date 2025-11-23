public class HelloWorld {
    public static void main(String[] args) {
        int n = 10; // Adjust this value to change the size of the heart
        
        // First part: the upper curves of the heart
        for (int i = n / 2; i <= n; i += 2) {
            // Print leading spaces
            for (int j = 1; j < n - i; j += 2) {
                System.out.print(" ");
            }
            
            // Print the first part of the outline
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) {
                    System.out.print("K");
                } else {
                    System.out.print(" ");
                }
            }
            
            // Print the gap between the two arcs of the heart
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            // Print the second part of the outline
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) {
                    System.out.print("K");
                } else {
                    System.out.print(" ");
                }
            }
            
            // Move to the next line
            System.out.println();
        }
        
        // Second part: the bottom triangle of the heart
        for (int i = n; i >= 1; i--) {
            // Print leading spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            
            // Print the outline of the triangle
            for (int j = 1; j <= (i * 2) - 1; j++) {
                if (j == 1 || j == (i * 2) - 1) {
                    System.out.print("K");
                } else {
                    System.out.print(" ");
                }
            }
            
            // Move to the next line
            System.out.println();
        }
    }
}
