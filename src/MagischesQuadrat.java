import java.util.Scanner;
class MagischesQuadrat{
    public static int[][] eingabe ()
    {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
            while (n <= 1) {
                System.out.println("Gibt ein zahl ein: ");
                n = scanner.nextInt();
            }
            int [][] feld = new int[n][n];
            for (int i = 0; i < n ; i++)
            {
                System.out.println("Zeile " + (i+1) + ": ");
                for (int j = 0; j < n; j++)
                    feld [i][j] = scanner.nextInt();
            }
            return feld;
    }
        public static boolean pruefe (int[][] feld) {
            int diag1 =0, diag2=0;
            int n = feld.length;
         for (int i = 0; i < n ; i++)
         {
             diag1 += feld[i][i];
             diag2 += feld[i][n-i-1];
         }
         if (diag1 != diag2) return false;
         boolean magisch = true;
         for ( int i =0; i<n; i++)
         {
             int zeile = 0;
             int spalte =0;
             for (int j = 0; j<n; j++)
             {
                 zeile += feld[i][j];
                 spalte += feld[j][i];
             }
             if (zeile != diag1 || spalte != diag1) return false;
         }
         return true;
        }
public static void main (String[] args)
            {
                int[][]feld = eingabe();
                System.out.print("Das Feld ist ");
                if (pruefe (feld))
                    System.out.println("ein magisches Quadrat");
                else
                    System.out.println("kein magisches Quadrat");
            }

}