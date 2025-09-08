package ast;

import environment.Environment;
import emitter.Emitter;



/**
 * Objects of Assignment class execute
 * an assignment of a value to a variable
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class Assignment extends Statement
{
    private String var;
    private Expression exp;

    /**
     * Constructor for object of class Assignment
     * @param var The variable name
     * @param exp the value to be assigned to the variable
     */
    public Assignment(String var, Expression exp)
    {
        this.var = var;
        this.exp = exp;
    }

    /**
     * Sets the value to the variable in the Environment
     * 
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env) 
    {
        env.setVariable(var, exp.eval(env));
    }

    /**
     * compiles this Assignment into a given emitter
     * 
     * @param e The given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        exp.compile(e);
        e.emit("la $t0 "+var);
        e.emit("sw $v0 0($t0)");
    }
}
