package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of Expression class
 * express a value
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public abstract class Expression 
{
    /**
     * evaluates the value of this Expression
     * @param env   the environment used to store variable values
     * @return the value of this Expression
     */
    public abstract int eval(Environment env);

    /**
     * compiles this expression into a given emitter
     * 
     * @param e The given emitter
     */
    public void compile(Emitter e)
    {

    }
}
