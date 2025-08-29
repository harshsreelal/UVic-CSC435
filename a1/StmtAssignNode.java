class StmtAssignNode extends ASTNode {
    private IdentNode lhs;
    private ASTNode rhs;

    public StmtAssignNode(IdentNode lhs, ASTNode rhs) {
        super(0, 0, "assign");
        this.lhs = lhs;
        this.rhs = rhs;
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