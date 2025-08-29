class ParamNode extends ASTNode {
    private String type;
    private String name;

    public ParamNode(String type, String name) {
        super(0, 0, "param");
        this.type = type;
        this.name = name;
    }

    @Override
    public void print() {
        System.out.print(type + " " + name);
    }
}