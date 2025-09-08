package parser;
import java.io.*;

//import environment.Environment;
import scanner.*;

/**
 * Tester for objects of class Parser.
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class ParserTester
{
    /**
     * Tests the objects of class Parser
     * using test files given by the school.
     * It does so by reading these files 
     * into a Scanner and then creating Parser
     * using the Scanner.
     * @param args information from the command line
     */
    public static void main(String [] args) 
        throws FileNotFoundException, IOException, ScanErrorException
    {
        FileInputStream inStream = new FileInputStream( new File("/Users/aidanwang"+
                "/Documents/School/ATCS Compilers 2023-2024/"+
                "Compilers_25AidanW/parser/parserTest9.txt"));
        Scanner s = new Scanner(inStream);
        Parser p = new Parser(s);
        //Environment env = new Environment();
        // Scanner s = new Scanner("int a = 1 + 2;");
        if(s.hasNext())
        {
            p.parseProgram().compile("OutputAidan.asm");
        }
    }
}