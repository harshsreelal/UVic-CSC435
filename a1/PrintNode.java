class PrintNode extends ASTNode {
    private boolean isPrintln;
    private ASTNode expr;

    public PrintNode(boolean isPrintln, ASTNode expr) {
        super(0, 0, isPrintln ? "println" : "print");
        this.isPrintln = isPrintln;
        this.expr = expr;
    }

    @Override
    public void print() {
        System.out.print("    " + (isPrintln ? "println " : "print "));
        expr.print();
        System.out.println(";");
    }
}