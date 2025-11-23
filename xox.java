import java.util.*;

public class xox {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        char[][] a = new char[3][3];
        int n = 3;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = '.';
            }
        }
        int r = 0;
        boolean win = false; 
        while (r < 5 && !win) { 
            System.out.println("X's Turn, Enter coordinate!");
            int x = s.nextInt();
            int y = s.nextInt();
            if (a[x][y] != 'X' && a[x][y] != 'O') {
                a[x][y] = 'X';
            } else {
                System.out.println("No space, try again");
                continue; 
            }

            if (checkWinner(a, 'X')) {
                System.out.println("X wins!");
                win = true;
                print(a, n);
                break;
            }
            if (r < 4) { 
                System.out.println("O's Turn, Enter coordinate!");
                int u = s.nextInt();
                int v = s.nextInt();
                if (a[u][v] != 'X' && a[u][v] != 'O') {
                    a[u][v] = 'O';
                } else {
                    System.out.println("No space, try again");
                    continue;
                }
                if (checkWinner(a, 'O')) {
                    System.out.println("O wins!");
                    win = true;
                    print(a, n);
                    break;
                }
            }
            print(a,n);
            r++;
        }
        if (!win) {
            System.out.println("It's a draw!");
        }
    }
    public static boolean checkWinner(char[][] a, char player) {
        for (int i = 0; i < 3; i++) {
            if ((a[i][0] == player && a[i][1] == player && a[i][2] == player) || 
                (a[0][i] == player && a[1][i] == player && a[2][i] == player)) { 
                return true;
            }
        }
        if ((a[0][0] == player && a[1][1] == player && a[2][2] == player) || 
            (a[0][2] == player && a[1][1] == player && a[2][0] == player)) { 
            return true;
        }

        return false;
    }
    public static void print(char[][] a,int n) {
        System.out.println(" ----------------");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(" | ");
                    System.out.print(" " + a[i][j]);
                }
                System.out.print(" |\n");
                System.out.print(" ----------------");
                System.out.print("\n");
            }
    }

}
