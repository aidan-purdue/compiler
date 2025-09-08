package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of If class execute a Statement
 * if a condition is met
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class If extends Statement
{
    private BinOp cond;
    private Statement stmt;
    private boolean els;
    private Statement elstmt;

    
    /**
     * constructs objects of class If
     * @param condition the condition for executing
     * @param state the statement to execute
     * @param els   true if the if statement contains an else statement counterpart; otherwise,
     *              false
     * @param elstmt the statement to execute if there is an else statement
     */
    public If(BinOp condition, Statement state, boolean els, Statement elstmt)
    {
        cond = condition;
        stmt = state;
        this.els = els;
        this.elstmt = elstmt;
    }

    /**
     * executes the statement if the condition is met
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env)
    {
        if(cond.eval(env) == 1)
        {
            stmt.exec(env);
        }
        else if(els)
        {
            elstmt.exec(env);
        }
    }

    /**
     * Compiles this If conditional into a given emitter
     * 
     * @param e the given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        int label = e.getLabelID();
        cond.compile(e);
        stmt.compile(e);
        int label2 = e.getLabelID();
        if(els)
        {
            e.emit("j endif"+label2);
        }
        e.emit("endif"+label+":");
        if(els)
        {
            elstmt.compile(e);
            e.emit("endif"+label2+":");
        }
    }
}
