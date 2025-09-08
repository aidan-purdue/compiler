package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of While class execute a Statement
 * while a condition is met
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class While extends Statement
{
    private BinOp cond;
    private Statement stmt;
    
    /**
     * constructs objects of class While
     * @param condition the condition for looping
     * @param state the statement to execute
     */
    public While(BinOp condition, Statement state)
    {
        cond = condition;
        stmt = state;
    }

    /**
     * executes the loop while the condition is met
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env)
    {
        while(cond.eval(env) == 1)
        {
            stmt.exec(env);
        }
    }

    /**
     * Compiles this While loop into a given emitter
     * 
     * @param e the given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        int label1 = e.getLabelID();
        e.nextLabelID();
        int label2 = e.getLabelID();
        e.emit("while"+label1+":");
        cond.compile(e);
        stmt.compile(e);
        e.emit("j while"+label1);
        e.emit("endif"+label2+":");
    }
}
