package ast;

import environment.Environment;
import emitter.Emitter;

/**
 * Objects of Variable class represent a variable
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class Variable extends Expression
{
    private String name;
    
    /**
     * constructs objects of class Variable
     * @param name the name of the variable
     */
    public Variable(String name)
    {
        this.name = name;
    }

    /**
     * gets the value of this variable
     * @param env   the environment used to store variable values
     * @return the value of this variable
     */
    @Override
    public int eval(Environment env) 
    {
        return env.getVariable(name);
    }

    /**
     * compiles this Variable into a given emitter by 
     * emitting the variable name and value into the .data section
     * 
     * @param e The given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        e.emit("la $t0 "+ name);
        e.emit("lw $v0 ($t0)");
    }
}
