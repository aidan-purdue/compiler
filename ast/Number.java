package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of Number class represent a number
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class Number extends Expression
{
    private int value;

    /**
     * constructs objects of class Number
     * @param val the value of the number
     */
    public Number(int val)
    {
        value = val;
    }

    /**
     * gets the value of this number
     * @param env   the environment used to store variable values
     * @return the value of this number
     */
    @Override
    public int eval(Environment env) 
    {
        return value;
    }

     /**
     * Compiles this Number into a given emitter
     * 
     * @param e the given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        e.emit("li $v0 "+eval(null));
    }
}
