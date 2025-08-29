public class TestCheckType {
    public static void main(String[] args) {
        SymbolTable table = new SymbolTable();
        table.declare("x", new Symbol("x", "int", false, null));
        table.declare("y", new Symbol("y", "float", false, null));
        table.declare("z", new Symbol("z", "boolean", false, null));

        ASTNode intLit = new IntLiteralNode(1, 1, 5);
        ASTNode floatLit = new FloatLiteralNode(1, 2, 3.14f);
        ASTNode idX = new IdentNode(2, 1, "x");
        ASTNode idY = new IdentNode(2, 2, "y");

        ASTNode expr1 = new BinaryExprNode(3, 1, idX, "+", intLit);   // int + int → int
        ASTNode expr2 = new BinaryExprNode(4, 1, idX, "*", idY);      // int * float → float
        ASTNode expr3 = new BinaryExprNode(5, 1, idY, "+", floatLit); // float + float → float

        System.out.println("expr1 type: " + expr1.getType(table)); // int
        System.out.println("expr2 type: " + expr2.getType(table)); // float
        System.out.println("expr3 type: " + expr3.getType(table)); // float

        ASTNode errorExpr = new BinaryExprNode(6, 1, idX, "*", new IdentNode(6, 3, "z"));
        System.out.println("errorExpr type: " + errorExpr.getType(table)); // type_error or boolean
    }
}
