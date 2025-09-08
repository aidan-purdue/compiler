package emitter;

import java.io.*;

/**
 * Objects of class emitter emit code from a high level language into 
 * a MIPS readable file with format .asm
 * 
 * @author Aidan Wang
 * @version May 24, 2024
 */
public class Emitter
{
    private PrintWriter out;
    private int counter;

	//creates an emitter for writing to a new file with given name
    public Emitter(String outputFileName)
    {
        try
        {
            out = new PrintWriter(new FileWriter(outputFileName), true);
            counter = 1;
        }
        catch(IOException e)
        {
            throw new RuntimeException(e);
        }
    }

	//prints one line of code to file (with non-labels indented)
    public void emit(String code)
    {
        if (!code.endsWith(":"))
            code = "\t" + code;
        out.println(code);
    }

	//closes the file.  should be called after all calls to emit.
    public void close()
    {
        out.close();
    }

    public void emitPush()
    {
        emit("subu $sp $sp 4");
        emit("sw $v0 ($sp) # push $v0");
    }

    public void emitPop()
    {
        emit("lw $t0 ($sp) # pop $v0");
        emit("addu $sp $sp 4");
    }

    public int getLabelID()
    {
        return counter;
    }
    public void nextLabelID()
    {
        counter++;
    }
}