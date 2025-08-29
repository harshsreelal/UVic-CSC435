import java.util.*;

public class CheckVisitor {
    private final SymbolTable table;
    private int errorCount = 0;

    public CheckVisitor(SymbolTable table) {
        this.table = table;
    }

    public int getErrorCount() {
        return errorCount;
    }

    private void error(ASTNode node, String msg) {
        System.err.println("Line " + node.getLine() + ", Col " + node.getColumn() + ": " + msg);
        errorCount++;
    }


    public void visit(ASTNode node) {
        if (node instanceof ProgramNode p) {
            for (ASTNode func : p.getFunctions()) visit(func);
        } else if (node instanceof FunctionNode f) {
            visitFunction(f);
        } else if (node instanceof VarDec1Node v) {
            declareVar(v.getName(), v.getType(), v);
        } else if (node instanceof StmtAssignNode a) {
            visitAssign(a);
        } else if (node instanceof ReturnNode r) {
            if (r.getValue() != null) visit(r.getValue());
        } else if (node instanceof PrintNode p) {
            visit(p.getExpr());
        } else if (node instanceof IfNode i) {
            visit(i.getCondition());
            checkBoolean(i.getCondition());
            table.enterScope();
            visit(i.getThenBlock());
            table.exitScope();
            if (i.getElseBlock() != null) {
                table.enterScope();
                visit(i.getElseBlock());
                table.exitScope();
            }
        } else if (node instanceof WhileNode w) {
            visit(w.getCondition());
            checkBoolean(w.getCondition());
            table.enterScope();
            visit(w.getBody());
            table.exitScope();
        } else if (node instanceof BinaryExprNode b) {
            visit(b.getLeft());
            visit(b.getRight());
            checkBinaryTypes(b);
        } else if (node instanceof FuncCallNode f) {
            checkFuncCall(f);
        } else if (node instanceof IdentNode i) {
            checkIdent(i);
        } else if (node instanceof ArrayAccessNode a) {
            checkIdent(a.getArray());
            visit(a.getIndex());
        }
    }

    private void visitFunction(FunctionNode f) {
        if (!table.declare(f.getFunctionName(), new Symbol(f.getFunctionName(), f.getReturnType(), true, getParamTypes(f)))) {
            error(f, "Function '" + f.getFunctionName() + "' already declared.");
        }
        table.enterScope();
        for (ParamNode p : f.getParams()) {
            declareVar(p.getName(), p.getType(), p);
        }
        for (VarDec1Node decl : f.getVarDecls()) visit(decl);
        for (ASTNode stmt : f.getBody()) visit(stmt);
        table.exitScope();
    }

    private void declareVar(String name, String type, ASTNode context) {
        if (!table.declare(name, new Symbol(name, type, false, null))) {
            error(context, "Variable '" + name + "' already declared in this scope.");
        }
    }

    private void visitAssign(StmtAssignNode a) {
        String name = a.getLHS().getName();
        Symbol sym = table.lookup(name);
        if (sym == null) {
            error(a.getLHS(), "Undeclared variable '" + name + "'.");
            return;
        }
        String expected = sym.type;
        String actual = a.getRHS().getType(table);
        if (!expected.equals(actual)) {
            error(a, "Type mismatch: cannot assign " + actual + " to " + expected + ".");
        }
        visit(a.getRHS());
    }

    private void checkIdent(IdentNode id) {
        if (table.lookup(id.getName()) == null) {
            error(id, "Undeclared identifier '" + id.getName() + "'.");
        }
    }

    private void checkBoolean(ASTNode cond) {
        String type = cond.getType(table);
        if (!type.equals("boolean")) {
            error(cond, "Condition must be boolean, found: " + type);
        }
    }

    private void checkBinaryTypes(BinaryExprNode b) {
        String lt = b.getLeft().getType(table);
        String rt = b.getRight().getType(table);
        if (!lt.equals(rt)) {
            error(b, "Binary operands must match types: left = " + lt + ", right = " + rt);
        }
    }

    private void checkFuncCall(FuncCallNode call) {
        Symbol sym = table.lookup(call.getName());
        if (sym == null || !sym.isFunction) {
            error(call, "Call to undeclared function '" + call.getName() + "'.");
            return;
        }
        if (sym.argTypes != null && call.getArgs().size() != sym.argTypes.size()) {
            error(call, "Function '" + call.getName() + "' expects " + sym.argTypes.size() + " arguments, got " + call.getArgs().size());
            return;
        }
        for (int i = 0; i < call.getArgs().size(); i++) {
            String expected = sym.argTypes.get(i);
            String actual = call.getArgs().get(i).getType(table);
            if (!expected.equals(actual)) {
                error(call.getArgs().get(i), "Argument " + (i + 1) + " of function '" + call.getName() + "': expected " + expected + ", got " + actual);
            }
            visit(call.getArgs().get(i));
        }
    }

    private List<String> getParamTypes(FunctionNode fn) {
        List<String> types = new ArrayList<>();
        for (ParamNode p : fn.getParams()) {
            types.add(p.getType());
        }
        return types;
    }
}
