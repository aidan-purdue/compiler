package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of Statement class
 * execute a command
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public abstract class Statement 
{
    /**
     * executes a command for the Statement object
     * @param env   the environment used to store variable values
     */
    public abstract void exec(Environment env);

    /**
     * Compiles this Statement into a given emitter
     * 
     * @param e the given emitter
     */
    public void compile(Emitter e)
    {
    }
}
