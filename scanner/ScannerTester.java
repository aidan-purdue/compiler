package scanner;
import java.io.*;

/**
 * Tester for objects of class Scanner.
 * 
 * @author Aidan Wang
 * @version January 26, 2024
 */
public class ScannerTester
{
    /**
     * Tests the objects of class Scanner
     * using test files given by the school.
     * It does so by reading these files 
     * into a Scanner.
     * @param args information from the command line
     */
    public static void main(String [ ] args) 
        throws FileNotFoundException, IOException, ScanErrorException
    {
        FileInputStream inStream = new FileInputStream( new File("/Users/aidanwang"+
                "/Documents/School/ATCS Compilers 2023-2024/"+
                "Compilers_25AidanW/parser/parserTest0.txt"));
        Scanner s = new Scanner(inStream);
        // Scanner s = new Scanner("int a = 1 + 2;");
        while (s.hasNext())
        {
            String token = s.nextToken();
            System.out.println(token);
        }
        System.out.println("hasNext()= " + s.hasNext());
    }
}