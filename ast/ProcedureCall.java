package ast;

import java.util.ArrayList;

import environment.Environment;

/**
 * Objects of class ProcedureCall execute a procedure when it is 
 * called and evaluates the return value
 * 
 * @author Aidan Wang
 * @version April 24, 2024
 */
public class ProcedureCall extends Expression
{
    ArrayList<Expression> values;
    String name;
    
    /**
     * constructs object of class ProcedureCall
     * 
     * @param name the name of the procedure
     * @param values the values to be passed into the procedure
     */
    public ProcedureCall(String name, ArrayList<Expression> values)
    {
        this.values = values;
        this.name = name;
    }

    /**
     * evaluates the Procedure call
     * 
     * @param env    the environment the procedure was called in
     * @return the calculated return value of the procedure
     */
    @Override
    public int eval(Environment env) 
    {
        ProcedureDeclaration proc = env.getProcedure(name);
        Environment innerenv = new Environment(env);
        ArrayList<String> variableNames = proc.getVariableNames();
        Statement stmt = proc.getStatement();
        innerenv.declareVariable(name, 0);
        for(int i=0; i<variableNames.size(); i++)
        {
            innerenv.declareVariable(variableNames.get(i), values.get(i).eval(env));
            //System.out.println( variableNames.get(i) +
            //    ": "+ innerenv.getVariable(variableNames.get(i)));
        }
        stmt.exec(innerenv);
        return innerenv.getVariable(name);
    }

    
}
