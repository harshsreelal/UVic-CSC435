class VarDec1Node extends ASTNode {
    private String type;
    private String name;

    public VarDec1Node(String type, String name) {
        super(0, 0, "vardec1");
        this.type = type;
        this.name = name;
    }

    @Override
    public void print() {
        System.out.println("    " + type + " " + name + ";");
    }
}