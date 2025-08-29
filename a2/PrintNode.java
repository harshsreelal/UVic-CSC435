class PrintNode extends ASTNode {
    private boolean isPrintln;
    private ASTNode expr;

    public PrintNode(int line, int column, boolean isPrintln, ASTNode expr) {
        super(line, column, isPrintln ? "println" : "print");
        this.isPrintln = isPrintln;
        this.expr = expr;
    }

    public ASTNode getExpr() {
        return expr;
    }
    
    @Override
    public void print() {
        System.out.print("    " + (isPrintln ? "println " : "print "));
        expr.print();
        System.out.println(";");
    }
}