package lab5.src.KI306.Pylypyshyn.Lab5;

import java.io.*;
import java.util.Scanner;

/**
 * Class for reading/writing result to text and binary files
 */
public class CalcWFio {

    private double result;

    public void writeResTxt(String fName) throws FileNotFoundException {
        PrintWriter f = new PrintWriter(fName);
        f.printf("%f", result);
        f.close();
    }

    public void readResTxt(String fName) {
        try {
            File f = new File(fName);
            if (f.exists()) {
                Scanner s = new Scanner(f);
                result = s.nextDouble();
                s.close();
            } else {
                throw new FileNotFoundException("File " + fName + " not found");
            }
        } catch (Exception ex) {
            System.out.println("Error reading text file: " + ex.getMessage());
        }
    }

    public void writeResBin(String fName) throws IOException {
        DataOutputStream f = new DataOutputStream(new FileOutputStream(fName));
        f.writeDouble(result);
        f.close();
    }

    public void readResBin(String fName) throws IOException {
        DataInputStream f = new DataInputStream(new FileInputStream(fName));
        result = f.readDouble();
        f.close();
    }

    public void calculate(double x) {
        double rad = (2 * x - 4) * Math.PI / 180.0;
        result = 7 * x / Math.tan(rad);
    }

    public double getResult() {
        return result;
    }
}
