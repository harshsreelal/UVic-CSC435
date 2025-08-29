class ParamNode extends ASTNode {
    private String type;
    private String name;

    public ParamNode(int line, int column, String type, String name) {
        super(line, column, "param");
        this.type = type;
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    @Override
    public void print() {
        System.out.print(type + " " + name);
    }
}