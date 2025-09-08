package ast;

import java.util.ArrayList;

import emitter.Emitter;
import environment.Environment;

/**
 * Objects of program class contain a statement to be executed
 * as well as multiple procedures that can be used
 * 
 * @author Aidan Wang
 * @version April 24, 2024
 */
public class Program 
{
    ArrayList<ProcedureDeclaration> procedures;
    Statement stmt;
    ArrayList<String> varis;
    
    /**
     * Constructs objects of class program
     * @param varis the variables in the program
     * @param procedures the list of viable procedures
     * @param stmt the statement the program executes
     */
    public Program(ArrayList<String> varis,
                         ArrayList<ProcedureDeclaration> procedures, Statement stmt)
    {
        this.procedures = procedures;
        this.stmt = stmt;
        this.varis = varis;
    }

    /**
     * executed the program
     * @param env the environment of the program
     */
    public void exec(Environment env)
    {
        for(int i=0; i<procedures.size(); i++)
        {
            procedures.get(i).exec(env);
        }
        stmt.exec(env);
    }

    public void compile(String filename)
    {
        Emitter emit = new Emitter(filename);
        emit.emit(".data");
        emit.emit("newLine: .asciiz \"\\n\"");
        for(String str: varis)
        {
            emit.emit(str + ": .word 0");
        }
        emit.emit(".text");
        emit.emit(".globl main");
        emit.emit("main: #QTSPIM will automatically look for main");
        // for(int i=0; i<procedures.size(); i++)
        // {
        //     procedures.get(i).compile(emit);
        // }
        stmt.compile(emit);
        emit.emit("li $v0 10");
        emit.emit("syscall # halt");
        emit.close();
    }
}
