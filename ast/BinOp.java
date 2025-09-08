package ast;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of BinOp represent two expressions and an operator
 * a list of Statements
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class BinOp extends Expression
{
    private String op;
    private Expression exp1;
    private Expression exp2;

    /**
     * constructs objects of class BinOp
     * 
     * @param op the given operator
     * @param exp1 the first expression
     * @param exp2 the second expression
     */
    public BinOp(String op, Expression exp1, Expression exp2)
    {
        this.op = op;
        this.exp1 = exp1;
        this.exp2 = exp2;
    }

    /**
     * evaluates the two expressions and the operator by either 
     * adding, subtracting, dividing, multiplying, or comparing 
     * the two expressions.
     * 
     * @param env   the environment used to store variable values
     * @return the evaluated result
     */
    @Override
    public int eval(Environment env) 
    {
        int exprOne = exp1.eval(env);
        int exprTwo = exp2.eval(env);
        int num;
        if(op.equals("*"))
        {
            num = exprOne * exprTwo;
        }
        else if(op.equals("/"))
        {
            num = exprOne / exprTwo;
        }
        else if(op.equals("+"))
        {
            num = exprOne + exprTwo;
        }
        else if(op.equals("-"))
        {
            num = exprOne - exprTwo;
        }
        else
        {
            if(op.equals("<>"))
            {
                if(exprOne>exprTwo||exprOne<exprTwo)
                {
                    num = 1;
                }
                else
                {
                    num = 0;
                }
            }
            else if(op.equals("="))
            {
                if(exprOne == exprTwo)
                {
                    num = 1;
                }
                else
                {
                    num = 0;
                }
            }
            else if(op.equals(">"))
            {
                if(exprOne > exprTwo)
                {
                    num = 1;
                }
                else
                {
                    num = 0;
                }
            }
            else if(op.equals("<"))
            {
                if(exprOne < exprTwo)
                {
                    num = 1;
                }
                else
                {
                    num = 0;
                }
            }
            else if(op.equals("<="))
            {
                if(exprOne <= exprTwo)
                {
                    num = 1;
                }
                else
                {
                    num = 0;
                }
            }
            else
            {
                if(exprOne >= exprTwo)
                {
                    num = 1;
                }
                else
                {
                    num = 0;
                }
            }
        }
        return num;
    }

    /**
     * compiles this BinOp into a given emitter
     * 
     * @param e The given emitter
     */
    @Override
    public void compile(Emitter e)
    {
        exp1.compile(e);
        e.emitPush();
        exp2.compile(e);
        e.emitPop();
        if(op.equals("*"))
        {
            e.emit("mult $v0 $t0");
            e.emit("mflo $v0");
        }
        else if(op.equals("/"))
        {
            e.emit("div $t0 $v0");
            e.emit("mflo $v0");
        }
        else if(op.equals("+"))
        {
            e.emit("addu $v0 $t0 $v0");
        }
        else if(op.equals("-"))
        {
            e.emit("subu $v0 $t0 $v0");
        }
        else
        {
            if(op.equals("<>"))
            {
                e.emit("beq $t0 $v0 endif"+e.getLabelID());
                e.nextLabelID();
            }
            else if(op.equals("="))
            {
                e.emit("bne $t0 $v0 endif"+e.getLabelID());
                e.nextLabelID();
            }
            else if(op.equals(">"))
            {
                e.emit("ble $t0 $v0 endif"+e.getLabelID());
                e.nextLabelID();
            }
            else if(op.equals("<"))
            {
                e.emit("bge $t0 $v0 endif"+e.getLabelID());
                e.nextLabelID();
            }
            else if(op.equals("<="))
            {
                e.emit("bgt $t0 $v0 endif"+e.getLabelID());
                e.nextLabelID();
            }
            else
            {
                e.emit("blt $t0 $v0 endif"+e.getLabelID());
                e.nextLabelID();
            }
        }
    }
}
