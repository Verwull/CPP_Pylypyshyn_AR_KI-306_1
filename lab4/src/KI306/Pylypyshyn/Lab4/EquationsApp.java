package lab4.src.KI306.Pylypyshyn.Lab4;

import java.util.Scanner;
import java.io.*;
import static java.lang.System.out;

/**
 * Driver for Lab4 – computes expression by variant 16
 */
public class EquationsApp {

    public static void main(String[] args) {
        try {
            out.print("Enter output file name: ");
            Scanner in = new Scanner(System.in);
            String fName = in.nextLine();
            PrintWriter fout = new PrintWriter(new File(fName));

            try {
                try {
                    Equations eq = new Equations();
                    out.print("Enter X: ");
                    int x = in.nextInt();
                    fout.print(eq.calculate(x));

                    // вивід у консоль
                    out.println("Result: " + eq.calculate(x));

                } finally {
                    fout.flush();
                    fout.close();
                }

            } catch (CalcException ex) {
                out.println(ex.getMessage());
            }

        } catch (FileNotFoundException ex) {
            out.println("Error: wrong file path");
        }
    }
}
