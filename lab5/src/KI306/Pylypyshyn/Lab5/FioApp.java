package lab5.src.KI306.Pylypyshyn.Lab5;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Driver for Lab5 testing text/binary I/O
 */
public class FioApp {

    public static void main(String[] args) throws FileNotFoundException, IOException {

        CalcWFio obj = new CalcWFio();
        Scanner s = new Scanner(System.in);

        System.out.print("Enter x: ");
        double x = s.nextDouble();

        obj.calculate(x);
        System.out.println("Result = " + obj.getResult());

        obj.writeResTxt("Result.txt");
        obj.writeResBin("Result.bin");

        obj.readResTxt("Result.txt");
        System.out.println("Read from text: " + obj.getResult());

        obj.readResBin("Result.bin");
        System.out.println("Read from binary: " + obj.getResult());
    }
}
