class IdentNode extends ASTNode {
    private String name;

    public IdentNode(int line, int column, String name) {
        super(line, column, "id");
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getType(SymbolTable table) {
        Symbol sym = table.lookup(name);
        if (sym != null) {
            return sym.type;
        }
        return "undeclared";
    }
    
    @Override
    public void print() {
        System.out.print(name);
    }
}