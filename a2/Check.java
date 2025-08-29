import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.*;

public class Check {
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

        parser.setBuildParseTree(true);
        ParseTree tree = parser.program();

        MakeASTVisitor astBuilder = new MakeASTVisitor();
        ASTNode ast = astBuilder.visit(tree);

        SymbolTable symbolTable = new SymbolTable();
        CheckVisitor checker = new CheckVisitor(symbolTable);
        checker.visit(ast);

        if (checker.getErrorCount() == 0) {
            System.out.println("Semantic analysis completed successfully.");
        } else {
            System.out.println("Semantic analysis found " + checker.getErrorCount() + " error(s).");
        }

        
    }
}
