class ArrayAccessNode extends ASTNode {
    private IdentNode array;
    private ASTNode index;

    public ArrayAccessNode(int line, int column, IdentNode array, ASTNode index) {
        super(line, column, "array");
        this.array = array;
        this.index = index;
    }

    public IdentNode getArray() {
        return array;
    }

    public ASTNode getIndex() {
        return index;
    }

    @Override
    public void print() {
        array.print();
        System.out.print("[");
        index.print();
        System.out.print("]");
    }
}
