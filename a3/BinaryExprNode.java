class BinaryExprNode extends ASTNode {
    private ASTNode left, right;
    private String operator;

    public BinaryExprNode(int line, int column, ASTNode left, String op, ASTNode right) {
        super(line, column, "binexpr");
        this.left = left;
        this.operator = op;
        this.right = right;
    }

    public ASTNode getLeft() {
        return left;
    }

    public ASTNode getRight() {
        return right;
    }

    public String getType(SymbolTable table) {
        String lt = left.getType(table);
        String rt = right.getType(table);

        // Simple type compatibility logic
        if (lt.equals("int") && rt.equals("int")) {
            return "int";
        }
        if ((lt.equals("int") || lt.equals("float")) &&
            (rt.equals("int") || rt.equals("float"))) {
            return "float"; // mixed numeric → float
        }
        if (lt.equals("boolean") && rt.equals("boolean") && operator.equals("==")) {
            return "boolean"; // allow comparisons
        }

        return "type_error";
    }
    
    @Override
    public void print() {
        left.print();
        System.out.print(operator);
        right.print();
    }
}