class StmtAssignNode extends ASTNode {
    private IdentNode lhs;
    private ASTNode rhs;

    public StmtAssignNode(int line, int column, IdentNode lhs, ASTNode rhs) {
        super(line, column, "assign");
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public IdentNode getLHS() {
        return lhs;
    }

    public ASTNode getRHS() {
        return rhs;
    }

    @Override
    public void print() {
        System.out.print("    ");
        lhs.print();
        System.out.print("=");
        rhs.print();
        System.out.println(";");
    }
}