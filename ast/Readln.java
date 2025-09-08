package ast;

import environment.Environment;
import java.util.Scanner;

/**
 * Objects of Readln class assignes an inputed value to a given variable
 * 
 * @author Aidan Wang
 * @version March 20, 2024
 */
public class Readln extends Statement
{
    private String str;
    
    /**
     * constructs objects of class Readln
     * @param str the name of the variable
     */
    public Readln(String str)
    {
        this.str = str;
    }

    /**
     * Gets the value of the variable and creates the variable.
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env)
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("Input a value for "+str+" : ");
        String inp = scan.next();
        scan.close();
        Number num = new Number(Integer.parseInt(inp));
        Assignment ass = new Assignment(str, num);
        ass.exec(env);
    }
}
