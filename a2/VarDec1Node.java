class VarDec1Node extends ASTNode {
    private String type;
    private String name;

    public VarDec1Node(int line, int column, String type, String name) {
        super(line, column, "vardec1");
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
        System.out.println("    " + type + " " + name + ";");
    }
}