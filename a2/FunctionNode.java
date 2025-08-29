import java.util.List;

class FunctionNode extends ASTNode {
    private String returnType;
    private String functionName;
    private List<ParamNode> params;
    private List<VarDec1Node> declarations;
    private List<ASTNode> statements;

    public FunctionNode(int line, int column, String returnType, String name, List<ParamNode> params,
                        List<VarDec1Node> decls, List<ASTNode> stmts) {
        super(line, column, "function");
        this.returnType = returnType;
        this.functionName = name;
        this.params = params;
        this.declarations = decls;
        this.statements = stmts;
    }

    public String getReturnType() {
        return returnType;
    }

    public String getFunctionName() {
        return functionName;
    }

    public List<ParamNode> getParams() {
        return params;
    }

    public List<VarDec1Node> getVarDecls() {
        return declarations;
    }

    public List<ASTNode> getBody() {
        return statements;
    }

    public void print() {
        System.out.print(returnType + " " + functionName + "(");
        for (int i = 0; i < params.size(); i++) {
            params.get(i).print();
            if (i < params.size() - 1) System.out.print(", ");
        }
        System.out.println(")");
        System.out.println("{");
        for (VarDec1Node decl : declarations) decl.print();
        if (!declarations.isEmpty()) System.out.println();
        for (ASTNode stmt : statements) stmt.print();
        System.out.println("}");
    }
}