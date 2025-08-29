class IdentNode extends ASTNode {
    private String name;

    public IdentNode(String name) {
        super(0, 0, "id");
        this.name = name;
    }

    @Override
    public void print() {
        System.out.print(name);
    }
}