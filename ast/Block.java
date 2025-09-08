package ast;

import java.util.List;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of Block class execute
 * a list of Statements
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class Block extends Statement
{
    private List<Statement> statements;

    /**
     * constructs objects of class Block
     * @param statements the statements to execute
     */
    public Block(List<Statement> statements)
    {
        this.statements = statements;
    }

    /**
     * executes the list of statements
     * @param env   the environment used to store variable values
     */
    @Override
    public void exec(Environment env)
    {
        for(Statement stmt: statements)
        {
            stmt.exec(env);
        }
    }

    /**
     * compiles this Block of code into a given emitter
     * 
     * @param e The given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        for(Statement stmt: statements)
        {
            stmt.compile(e);
        }
    }
}
