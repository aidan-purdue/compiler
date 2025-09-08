package scanner;
import java.io.*;
/*
 * @notebook
 * 
 * Scanner Lab: Some Hints: 
 * 
 * Hint #1:
 * we can use the code "return currentChar >= '0' && currentChar <= '9';"
 * to determine if currentChar is a letter by swapping
 * the 0 and 9 with the beginning and ending letters of the alphabet (a and z).
 * We would do this twice, for upper and lower case like below:
 * return (currentChar >= 'a' && currentChar <= 'z')||(currentChar >= 'A' && currentChar <= 'Z');
 * 
 * Hint #4
 * The parameter passed into eat should be a character which is the  expected character. 
 * This will be compared with the current character. 
 * If the two characters are the same, then the eat method will function;
 * Otherwise, a ScanErrorException will be thrown.
 * 
 * Lab: Lexical Analysis
 * Stop:
 * A new line would be considered as a white space, 
 * and an open parenthesis would be saved as an operator.
 * 
 */

/**
 * Scanner is a simple scanner for Compilers and Interpreters (2014-2015) lab exercise 1.
 * It scans a given string and reads through it, saving tokens/lexemes 
 * of either numbers, operators, or identifiers.
 * It will disregard blank spaces and ";".
 * 
 * Usage:
 * FileInputStream inStream = new FileInputStream(new File(<file name>);
 * Scanner scan = new Scanner(inStream);
 *  while (scan.hasNext())
 *  {
 *      String token = scan.nextToken();
 *      System.out.println(token);
 *  }
 * 
 * 
 * 
 * @author Aidan Wang
 * @version January 26, 2024
 */
public class Scanner
{
    private BufferedReader in;
    private char currentChar;
    private boolean eof;

    /**
     * Scanner constructor for construction of a scanner that 
     * uses an InputStream object for input.  
     * Usage: 
     * FileInputStream inStream = new FileInputStream(new File(<file name>);
     * Scanner lex = new Scanner(inStream);
     * @param inStream the input stream to use
     */
    public Scanner(InputStream inStream)
    {
        in = new BufferedReader(new InputStreamReader(inStream));
        eof = false;
        getNextChar();
    }

    /**
     * Scanner constructor for constructing a scanner that 
     * scans a given input string.  It sets the end-of-file flag an then reads
     * the first character of the input string into the instance field currentChar.
     * Usage: Scanner lex = new Scanner(input_string);
     * @param inString the string to scan
     */
    public Scanner(String inString)
    {
        in = new BufferedReader(new StringReader(inString));
        eof = false;
        getNextChar();
    }

    /**
     * The getNextChar method attempts to get the next character from the input
     * stream.  It sets the eof flag true if the end of file is reached on
     * the input stream.  Otherwise, it reads the next character from the stream
     * and converts it to a Java String object.
     * @postcondition The input stream is advanced one character if it is not at
     * end of file and the currentChar instance field is set to the String 
     * representation of the character read from the input stream.  The flag
     * eof is set true if the input stream is exhausted.
     */
    private void getNextChar()
    {
        try
        {
            int inp = in.read();
            if(inp == -1) 
                eof = true;
            else 
                currentChar = (char) inp;
        }
        catch (IOException e)
        {
            e.printStackTrace();
            System.exit(-1);
        }
    }

    /**
     * The eat method compares the value of the given expected char
     * to currentChar and if they are the same, it advances the input stream one character by 
     * calling getNextChar.  If the values differ, the method throws a 
     * ScanErrorException with a message.
     * @param expected  the expected character to be compared with currentChar
     * @throws ScanErrorException if expected character is not currentChar
     */
    private void eat(char expected) throws ScanErrorException
    {
        if(expected == currentChar)
        {
            getNextChar();
        }
        else
        {
            throw new ScanErrorException("Illegal character: expected "
            + expected + " and found " + currentChar);
        }
    }

    /**
     * Checks if there are more characters left
     * in the string that have not been scanned yet.
     * @return  true    if the scanner hasn't reached the end of the string. Otherwise;
     *          false
     */
    public boolean hasNext()
    {
        return !eof;
    }

    /** 
     * Checks if a given character is a numerical digit.
     * @param digit the character to check 
     * @return  true    if digit is between '1' to '9'; Otherwise,
     *          false
     */
    public static boolean isDigit(char digit)
    {
        return digit >= '0' && digit <= '9';
    }

    /** 
     * Checks if a given character is an upper or lower case letter.
     * @param letter the character to check 
     * @return  true    if letter is between 'a' to 'z' or 'A' to 'Z'; Otherwise,
     *          false
     */
    public static boolean isLetter(char letter)
    {
        return (letter >= 'a' && letter <= 'z')||(letter >= 'A' && letter <= 'Z');
    }

    /** 
     * Checks if a given character is a white space.
     * @param space the character to check 
     * @return  true    if space is either ' ', '\t', '\r', '\n', or ';'; Otherwise,
     *          false
     */
    public static boolean isWhiteSpace(char space)
    {
        char[] spaces = {' ', '\t', '\r', '\n'};
        for(int i=0; i<spaces.length; i++)
        {
            if(space == spaces[i])
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Scans the input and return a String representing the number found in 
     * the input stream, or throws a ScanErrorException if no number is recognized.
     * number := digit(digit)* .
     * 
     * @return  the scanned number in the form of a string
     * @throws ScanErrorException if eat's expected character is not currentChar
     */
    private String scanNumber() throws ScanErrorException
    {
        String str = "";
        while(hasNext() && isDigit(currentChar))
        {
            str += currentChar;
            eat(currentChar);
        }
        return str;
    }

    /**
     * Scans the input and return a String representing the Identifier found in 
     * the input stream, or throws a ScanErrorException if no Identifier is recognized.
     * identifier := letter (letter  | digit)* 
     * 
     * @return  the scanned identifier in the form of a string
     * @throws ScanErrorException if eat's expected character is not currentChar
     */
    private String scanIdentifier() throws ScanErrorException
    {
        String str = "";
        while(hasNext() && (isDigit(currentChar)||isLetter(currentChar)))
        {
            str += currentChar;
            eat(currentChar);
        }
        return str;
    }

    /**
     * Scans the input and return a String representing the operand found in 
     * the input stream, or throws a ScanErrorException if no operand is recognized.
     * operand := [‘=’ ‘+’ ‘-‘ ‘*’ ‘/’ ‘%’  ‘(‘ ‘)’ '<' '>' ':' '>=' '<=' '<>' ':=' ','] 
     * if the currentChar is '.', marks that it is the end of the file.
     * 
     * @return  the scanned identifier in the form of a string
     * @throws ScanErrorException if eat's expected character is not currentChar
     */
    private String scanOperand() throws ScanErrorException
    {
        if(currentChar == '.')
        {
            eof = true;
            return ".";
        }
        String str = "";
        char[] operands = {'=', '+', '-', '*', '/', '%', '(', ')', '<', '>', ':', '/', ';', ','};
        for(int i=0; i<operands.length; i++)
        {
            if(currentChar == operands[i])
            {
                str += currentChar;
                eat(currentChar);
                if(str.equals("<") && currentChar == '>')
                {
                    str += currentChar;
                    eat(currentChar);
                }
                else if(str.equals(">")||str.equals("<")||str.equals(":"))
                {
                    if(currentChar == '=')
                    {
                        str += currentChar;
                        eat(currentChar);
                    }
                }
                else if(str.equals("/") && currentChar == '/')
                {
                    str += currentChar;
                    eat(currentChar);
                }
                break;
            }
        }
        return str;
    }

    /**
     * Skips the line in the scanner.
     * Used for commented out lined
     * @throws ScanErrorException  if eat's expected character is not currentChar
     */
    private void skipLine() throws ScanErrorException
    { 
        if(eof)
        {
            return;
        }
        if(currentChar == '\n')
        {
            eat(currentChar);
            return;
        }
        eat(currentChar);
        skipLine();
    }
    
    /**
     * returns a String representing the lexeme found.
     * 
     * @return the next token/lexeme in the form of a string,
     *         or "END" if the input stream is at end-of-file
     * @throws ScanErrorException if eat's expected character is not currentChar,
    *                             or if token contains illegal character
     */
    public String nextToken() throws ScanErrorException
    {
        //System.out.println("eof:" + eof);
        //System.out.println("currentChar:" + currentChar);
        while(!eof && isWhiteSpace(currentChar))
        {
            //System.out.println("white space");
            eat(currentChar);
        }
        if(eof)
        {
            return "EOF";
        }
        if(isDigit(currentChar))
        {
            //System.out.println("number ");
            return scanNumber();
        }
        else if(isLetter(currentChar))
        {
            //System.out.println("identifier");
            return scanIdentifier();
        }
        else
        {
            //System.out.println("operand");
            String operand =  scanOperand();
            if (operand.equals(""))
            {
                throw new ScanErrorException("Illegal character: " + currentChar);
            }
            else if(operand.equals("."))
            {
                return "EOF";
            }
            else if(operand.equals("//"))
            {
                skipLine();
                return nextToken();
            }
            return operand;
        }
    }  
}
