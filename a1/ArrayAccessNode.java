class ArrayAccessNode extends ASTNode {
    private IdentNode array;
    private ASTNode index;

    public ArrayAccessNode(IdentNode array, ASTNode index) {
        super(0, 0, "array");
        this.array = array;
        this.index = index;
    }

    @Override
    public void print() {
        array.print();
        System.out.print("[");
        index.print();
        System.out.print("]");
    }
}
