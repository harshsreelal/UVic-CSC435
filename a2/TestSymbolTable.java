public class TestSymbolTable {
    public static void main(String[] args) {
        SymbolTable symbolTable = new SymbolTable();

        System.out.println("Declaring 'x' as int (global): " +
            symbolTable.declare("x", new Symbol("x", "int", false, null))); // true

        System.out.println("Trying to redeclare 'x' as float in same scope: " +
            symbolTable.declare("x", new Symbol("x", "float", false, null))); // false (duplicate)

        symbolTable.enterScope();
        System.out.println("Entering inner scope and declaring 'x' as float: " +
            symbolTable.declare("x", new Symbol("x", "float", false, null))); // true (new scope)

        System.out.println("Does 'x' exist? " + (symbolTable.lookup("x") != null)); // true
        System.out.println("Does 'y' exist? " + (symbolTable.lookup("y") != null)); // false

        symbolTable.exitScope();

        System.out.println("Back to global scope, 'x' is: " + symbolTable.lookup("x"));

        // Debug dump of the symbol table
        symbolTable.debugDump();
    }
    
}
