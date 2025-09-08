package ast;

import java.util.ArrayList;

import environment.Environment;

/**
 * Objects of ProcedureDeclaration class declare a procedure
 * which is stored inside an environment
 * @author Aidan Wang
 * @version April 24, 2024
 */
public class ProcedureDeclaration extends Statement
{
    String name;
    ArrayList<String> variables;
    Statement stmt;

    /**
     * construts objects of class ProcedureDeclaration
     * @param name the name of the procedure to be declared
     * @param variables the variables in the procedure to be declared
     * @param stmt the statement the declared procedure executes
     */
    public ProcedureDeclaration(String name, ArrayList<String> variables, Statement stmt)
    {
        this.name = name;
        this.variables = variables;
        this.stmt = stmt;
    }

    /**
     * executes the ProcedureDeclaration by declaring it in a given environment
     * @param env the environment to set the procedure in
     */
    @Override
    public void exec(Environment env) 
    {
        env.setProcedure(name, this);
    }

    /**
     * gives the list of variables in the procedure
     * @return the variables in the procedure
     */
    public ArrayList<String> getVariableNames()
    {
        return variables;
    }

    /**
     * gets the statement this procedure executes
     * @return the statement the procedure executes
     */
    public Statement getStatement()
    {
        return stmt;
    }
}
