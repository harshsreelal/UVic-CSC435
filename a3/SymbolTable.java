import java.util.*;

class SymbolTable {
    private Deque<Map<String, Symbol>> scopes;

    public SymbolTable() {
        scopes = new ArrayDeque<>();
        enterScope();
    }

    public void enterScope() {
        scopes.push(new HashMap<>());
    }

    public void exitScope() {
        if (!scopes.isEmpty()) {
            scopes.pop();
        } else {
            throw new IllegalStateException("No scope to exit");
        }
    }

    public boolean declare(String name, Symbol symbol) {
        Map<String, Symbol> current = scopes.peek();
        if (current.containsKey(name)) {
            return false; // already declared in current scope
        }
        current.put(name, symbol);
        return true;
    }

    public Symbol lookup(String name) {
        for (Map<String, Symbol> scope : scopes) {
            if (scope.containsKey(name)) {
                return scope.get(name);
            }
        }
        return null;
    }

    public Symbol lookupCurrentScope(String name) {
        Map<String, Symbol> current = scopes.peek();
        return current.getOrDefault(name, null);
    }

    public boolean isDeclaredInCurrentScope(String name) {
        return scopes.peek().containsKey(name);
    }

    public void debugDump() {
        int depth = scopes.size();
        for (Map<String, Symbol> scope : scopes) {
            System.out.println("Scope Level " + (depth--) + ":");
            for (Map.Entry<String, Symbol> entry : scope.entrySet()) {
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
            }
        }
    }
}


