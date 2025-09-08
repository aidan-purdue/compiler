package parser;

/**
 * Parser is a simple parser for Compilers and Interpreters lab.
 * It parses a given scanner's string and reads through it.
 * This Parser does so using an Abstract Syntax Tree.
 * It also parses high level language/code into MIPS code
 * 
 * Usage:
 * FileInputStream inStream = new FileInputStream( new File("/Users/aidanwang"+
                "/Documents/School/ATCS Compilers 2023-2024/"+
                "Compilers_25AidanW/parser/parserTest9.txt"));
    Scanner s = new Scanner(inStream);
    Parser p = new Parser(s);
    //Environment env = new Environment();
    // Scanner s = new Scanner("int a = 1 + 2;");
    if(s.hasNext())
    {
        p.parseProgram().compile("OutputAidan.asm");
    }
 * 
 * @author Aidan Wang
 * @version March 20, 2024
 */
import scanner.*;
import ast.*;
import ast.Number;
import java.util.List;
import java.util.ArrayList;

public class Parser 
{

    Scanner scan;
    String current;
    
    /**
     * Constructs objects of class Parser
     * 
     * @param scannah   a scanner to be used by the parser
     * @throws ScanErrorException when scanner doesn't have a next token
     */
    public Parser(Scanner scannah) throws ScanErrorException
    {
        scan = scannah;
        current = scan.nextToken();
    }

    /**
     * eats the current string if it has the same value as the expected string,
     * throws an error if it's not.
     * @param expected expected string
     * @throws ScanErrorException if the expected string is different from the current string
     */
    private void eat(String expected) throws ScanErrorException
    {
        //System.out.println(current);
        if(current.equals(expected))
        {
            current = scan.nextToken();
            return;
        }
        throw new ScanErrorException("Expected: " + expected + " Found: " + current);
    }

    private ArrayList<String> parseVars() throws ScanErrorException
    {
        eat("VAR");
        String varName = current;
        ArrayList<String> vars = new ArrayList<String>();
        vars.add(varName);
        eat(varName);
        while(current.equals(","))
        {
            eat(",");
            varName = current;
            vars.add(varName);
            eat(varName);
        }
        eat(";");
        return vars;
    }

    /**
    * Parses a number
    * @precondition current token is an integer
    * @postcondition number token has been eaten
    * @return the value of the parsed integer in the form of a Number object
    */
    private Number parseNumber() throws ScanErrorException
    {
        int num = Integer.parseInt(current);
        eat(current);
        return new Number(num);
    }

    /**
     * Parses the program into procedures and a single statement 
     * 
     * @return the parsed Program containing an arraylist of 
     *          all the procedures as well as the statement to be ran
     * @throws ScanErrorException
     */
    public Program parseProgram() throws ScanErrorException
    {
        ArrayList<String> vars = new ArrayList<String>();
        while(current.equals("VAR"))
        {
            for(String varName: parseVars())
            {
                vars.add(varName);
            }
        }
        ArrayList<ProcedureDeclaration> lapd = new ArrayList<ProcedureDeclaration>();
        while(current.equals("PROCEDURE"))
        {
            eat("PROCEDURE");
            String id = current;
            eat(id);
            eat("(");
            ArrayList<String> variables = new ArrayList<String>();
            if(!current.equals(")"))
            {
                while(true)
                {
                    String var = current;
                    eat(var);
                    variables.add(var);
                    if(current.equals(")"))
                    {
                        break;
                    }
                    eat(",");
                }
            }
            eat(")");
            eat(";");
            Statement stmt = parseStatement();
            ProcedureDeclaration proc = new ProcedureDeclaration(id, variables, stmt);
            lapd.add(proc);
        }
        Statement stmt = parseStatement();
        return new Program(vars, lapd, stmt);
    }

    /**
     * Parses a statement. 
     * A statement is defined by either
     * WRITELN(expr);
     * BEGIN statement END
     * id := expr
     * IF condition THEN Statement
     * WHILE condition DO Statement
     * @throws ScanErrorException
     * @return the parsed statement in the form of a Statement object
     */
    public Statement parseStatement() throws ScanErrorException
    {
        if(current.equals("WRITELN"))
        {
            eat("WRITELN");
            eat("(");
            Expression expr = parseExpr();
            eat(")");
            eat(";");
            return new Writeln(expr);
        }
        else if(current.equals("READLN"))
        {
            eat("READLN");
            eat("(");
            String varName = current;
            eat(varName);
            eat(")");
            eat(";");
            return new Readln(varName);
        }
        else if (current.equals("BEGIN"))
        {
            List<Statement> stmts = new ArrayList<Statement>();
            eat("BEGIN");
            while(!current.equals("END"))
            {
                stmts.add(parseStatement());
            }
            eat("END");
            eat(";");
            return new Block(stmts);
        }
        else if(current.equals("IF"))
        {
            eat("IF");
            Expression exp1 = parseExpr();
            String relop = current;
            eat(relop);
            Expression exp2 = parseExpr();
            BinOp cond = new BinOp(relop, exp1, exp2);
            eat("THEN");
            Statement stmt = parseStatement();
            if(current.equals("ELSE"))
            {
                eat("ELSE");
                Statement elstmt = parseStatement();
                return new If(cond, stmt, true, elstmt);
            }
            else
            {
                return new If(cond, stmt, false, null);
            }
        }
        else if(current.equals("WHILE"))
        {
            eat("WHILE");
            Expression exp1 = parseExpr();
            String relop = current;
            eat(relop);
            Expression exp2 = parseExpr();
            BinOp cond = new BinOp(relop, exp1, exp2);
            eat("DO");
            Statement stmt = parseStatement();
            return new While(cond, stmt);
        }
        else if(current.equals("FOR"))
        {
            eat("FOR");
            String varName = current;
            eat(varName);
            eat(":=");
            Number init = parseNumber();
            eat("TO");
            Number fin = parseNumber();
            eat("DO");
            Statement stmt = parseStatement();
            return new For(varName, init, fin, stmt);
        }
        else
        {
            String varName = current;
            eat(varName);
            eat(":=");
            Expression num = parseExpr();
            eat(";");
            return new Assignment(varName, num);
        }
    }

    /**
     * Parses a factor.
     * A factor is defined by either
     * (expr)
     * -factor
     * a procedure call
     * num
     * id
     * @return the factor as an Expression, either as a BinOp, Variable, or Number object.
     * @throws ScanErrorException
     */
    private Expression parseFactor() throws ScanErrorException
    {
        if(current.equals("-"))
        {
            eat("-");
            return new BinOp("-",new Number(0), parseFactor());
        }
        else if(current.equals("("))
        {
            eat("(");
            Expression num = parseExpr();
            eat(")");
            return num;
        }
        else if(!isNumber())
        {
            String varName = current;
            eat(current);
            if(current.equals("("))
            {
                eat("(");
                ArrayList<Expression> vars = new ArrayList<Expression>();
                if(!current.equals(")"))
                {
                    while(true)
                    {
                        Expression var = parseExpr();
                        vars.add(var);
                        if(current.equals(")"))
                        {
                            break;
                        }
                        eat(",");
                    }
                }
                eat(")");
                return new ProcedureCall(varName, vars);
            }
            return new Variable(varName);
        }
        else
        {
            return parseNumber();
        }
    }

    /**
     * checks if the current token is a number
     * @return  true if the current token starts with a digit, otherwise;
     *          false
     */
    private boolean isNumber()
    {
        Character digit = current.charAt(0);
        return digit >= '0' && digit <= '9';
    }

    /**
     * Parses a term
     * A term can be defined by either 
     * term * factor
     * term / factor
     * factor
     * @return the Term as a Number or BinOP object
     * @throws ScanErrorException
     */
    private Expression parseTerm() throws ScanErrorException
    {
        Expression num = parseFactor();
        while(current.equals("*")||current.equals("/"))
        {
            if(current.equals("*"))
            {
                eat("*");
                num = new BinOp("*", num, parseFactor());
            }
            else if(current.equals("/"))
            {
                eat("/");
                num = new BinOp("/", num, parseFactor());
            }
        }
        return num;
    }

    /**
     * Parses an expression
     * An expression can be defined as either
     * expr + term
     * expr - term
     * term
     * @return the parsed expression as a Number or a BinOp object
     * @throws ScanErrorException
     */
    private Expression parseExpr() throws ScanErrorException
    {
        Expression num = parseTerm();
        while(current.equals("+")||current.equals("-"))
        {
            if(current.equals("+"))
            {
                eat("+");
                num = new BinOp("+", num, parseTerm());
            }
            else if(current.equals("-"))
            {
                eat("-");
                num = new BinOp("-", num, parseTerm());
            }
        }
        return num;
    }
}
