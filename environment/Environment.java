package environment;

import java.util.Map;
import java.util.HashMap;
import ast.*;

/**
 * Objects of class environment contain variables and their values
 * for a Parser to access.
 * 
 * @author Aidan Wang
 * @version March 20, 2024
 */
public class Environment 
{

    Map<String, Integer> vars;
    Map<String, ProcedureDeclaration> procedures;
    Environment parent;

    /**
     * Constructor for objects of Environment class.
     */
    public Environment()
    {
        vars = new HashMap<String, Integer>();
        procedures = new HashMap<String, ProcedureDeclaration>();
        parent = null;
    }

    /**
     * Constructor for objects of Environment class except it 
     * also creates a parent environment this one is tied to.
     * 
     * @param parent the parent environment
     */
    public Environment(Environment parent)
    {
        vars = new HashMap<String, Integer>();
        procedures = new HashMap<String, ProcedureDeclaration>();
        this.parent = parent;
    }

    /**
     * sets or puts a variable's value into the Map to store. 
     * If the variable does not exist in this environment
     * but exists in parent environments, then it is changed in the parent one.
     * 
     * @param variable the given variable name to store
     * @param value the given variable value connected to the name to store
     */
    public void setVariable(String variable, int value)
    {
        if(parent == null || vars.containsKey(variable))
        {
            vars.put(variable, value);
            return;
        }
        if(parent.hasVar(variable))
        {
            parent.setVariable(variable, value);
            return;
        }
        vars.put(variable, value);
    }

    /**
     * declares the variable in this environment
     * @param variable the variable name
     * @param value the value the variable holds
     */
    public void declareVariable(String variable, int value)
    {
        vars.put(variable, value);
    }

    /**
     * gets the value of a given variable. If it does not exist in
     * this environment, it looks in parent environments.
     * 
     * @param variable the variable whose value the method gets
     * @return  the value associated with the given variable.
     */
    public int getVariable(String variable)
    {
        if(!vars.containsKey(variable))
        {
            if(parent == null)
            {
                return 0;
            }
            return parent.getVariable(variable);
        }
        return vars.get(variable);
    }

    /**
     * sets a procedure in the global environment
     * @param name the name of the procedure
     * @param proc the parts of the procedure
     */
    public void setProcedure(String name, ProcedureDeclaration proc)
    {
        if(parent == null)
        {
            procedures.put(name, proc);
            return;
        }
        parent.setProcedure(name, proc);
    }

    /**
     * gets a procedure
     * @param name the procedure name
     * @return the procedure that is being looked for
     */
    public ProcedureDeclaration getProcedure(String name)
    {
        if(parent == null)
        {
            return procedures.get(name);
        }
        return parent.getProcedure(name);
    }

    /**
     * checks if the environment or its parents has variable
     * @param name the name of the variable
     * @return  true if this environment or its parents contain the variable; otherwise,
     *          false
     */
    public boolean hasVar(String name)
    {
        if(parent == null)
        {
            return vars.containsKey(name);
        }
        return vars.containsKey(name)||parent.hasVar(name);
    }

    /**
     * deletes a given variable.
     * 
     * @param variable the variable to be deleted
     */
    public void deleteVariable(String variable)
    {
        vars.remove(variable);
    }
}