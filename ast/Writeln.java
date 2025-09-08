package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of WriteLn class print out a given value
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class Writeln extends Statement
{
    private Expression exp;
    
    /**
     * constructs objects of class WriteLn
     * @param exp the value to output
     */
    public Writeln(Expression exp)
    {
        this.exp = exp;
    }

    /**
     * outputs the value stored in the class
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env)
    {
        System.out.println(exp.eval(env));
    }

    /**
     * Compiles this writeln command into a given emitter
     * 
     * @param e the given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        exp.compile(e);
        e.emit("move $a0 $v0");
        e.emit("li $v0 1");
        e.emit("syscall");
        e.emit("la $a0 newLine");
        e.emit("li $v0 4");
        e.emit("syscall");
    }
}
