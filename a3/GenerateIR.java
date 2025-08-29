import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.*;

public class GenerateIR {

    public static void main(String[] args) throws Exception {
        String inputFile = null;
        if (args.length > 0) {
            inputFile = args[0];
        }

        InputStream is = System.in;
        if (inputFile != null) {
            is = new FileInputStream(inputFile);
        }

        CharStream input = CharStreams.fromStream(is);
        CeelishLexer lexer = new CeelishLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        CeelishParser parser = new CeelishParser(tokens);

        parser.removeErrorListeners(); 
        parser.addErrorListener(new ConsoleErrorListener()); 
        ParseTree tree = parser.program();
        if (tree == null) {
            System.err.println("Parser returned null tree. Input may not match 'program' rule.");
            return;
        }
        
        IRVisitor irVisitor = new IRVisitor();
        irVisitor.visit(tree);
    }
}