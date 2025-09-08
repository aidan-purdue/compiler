package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of For class execute a Statement
 * for a set number of times
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class For extends Statement
{
    private String varName;
    private int init;
    private int fin;
    private Statement stmt;
    
    /**
     * Constructs Objects of For Class
     * @param varName the name of the for loop variable
     * @param init the initial value of the variable
     * @param fin the final value for termination
     * @param stmt the statement that will be looped
     */
    public For(String varName, Number init, Number fin, Statement stmt)
    {
        this.varName = varName;
        this.init = init.eval(null);
        this.fin = fin.eval(null);
        this.stmt = stmt;
    }

    /**
     * executes the for loop
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env)
    {
        for(int i=init; i<=fin; i++)
        {
            env.setVariable(varName, i);
            stmt.exec(env);
        }
        env.deleteVariable(varName);
    }

    /**
     * Compiles this For loop into a given emitter
     * 
     * @param e the given emitter
     */
    @Override
    public void compile(Emitter e)
    {
    }
}
