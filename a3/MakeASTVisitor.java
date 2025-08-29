import java.util.ArrayList;
import java.util.List;

public class MakeASTVisitor extends CeelishBaseVisitor<ASTNode> {
    ASTNode root = null;

    public ASTNode visitProgram(CeelishParser.ProgramContext ctx) {
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();

        ProgramNode new_node = new ProgramNode(line, column, "program");
        for (CeelishParser.FunctionContext func : ctx.function()) {
            ASTNode functionNode = visit(func);
            new_node.addFunction(functionNode);
        }

        root = new_node;
        return root;
    }

    public ASTNode visitFunction(CeelishParser.FunctionContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        String returnType = ctx.functionDec1().compoundType().getText();
        String functionName = ctx.functionDec1().ID().getText();

        List<ParamNode> params = new ArrayList<>();
        CeelishParser.FormalParametersContext fparams = ctx.functionDec1().formalParameters();
        if (fparams != null) {
            // First parameter (required)
            String firstType = fparams.compoundType().getText();
            String firstName = fparams.ID().getText();
            params.add(new ParamNode(line, col, firstType, firstName));

            // Remaining parameters (from moreFormals)
            for (CeelishParser.MoreFormalsContext more : fparams.moreFormals()) {
                String type = more.compoundType().getText();
                String name = more.ID().getText();
                params.add(new ParamNode(line, col, type, name));
            }
        }

        List<ASTNode> bodyStatements = new ArrayList<>();
        for (CeelishParser.StatementContext s : ctx.functionBody().statement()) {
            bodyStatements.add(visit(s));
        }

        List<VarDec1Node> declarations = new ArrayList<>();
        for (CeelishParser.VarDec1Context v : ctx.functionBody().varDec1()) {
            declarations.add((VarDec1Node) visit(v));
        }


       return new FunctionNode(line, col,returnType, functionName, params, declarations, bodyStatements);
    }
    
    public ASTNode visitVarDec1(CeelishParser.VarDec1Context ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        String type = ctx.compoundType().getText();
        String name = ctx.ID().getText();
        return new VarDec1Node(line, col, type, name);
    }

    public ASTNode visitStatementAssign(CeelishParser.StatementAssignContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        IdentNode lhs = new IdentNode(line, col, ctx.ID().getText());
        ASTNode rhs = visit(ctx.expr());
        return new StmtAssignNode(line, col, lhs, rhs);
    }

    public ASTNode visitStatementExpr(CeelishParser.StatementExprContext ctx) {
        return visit(ctx.expr());
    }

    public ASTNode visitStatementReturn(CeelishParser.StatementReturnContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        if (ctx.expr() != null)
            return new ReturnNode(line, col, visit(ctx.expr()));
        else
            return new ReturnNode(line, col, null);
    }

    public ASTNode visitStatementPrint(CeelishParser.StatementPrintContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new PrintNode(line, col, false, visit(ctx.expr()));
    }

    public ASTNode visitStatementPrintln(CeelishParser.StatementPrintlnContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new PrintNode(line, col, true, visit(ctx.expr()));
    }

    public ASTNode visitStatementIf(CeelishParser.StatementIfContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        ASTNode cond = visit(ctx.expr());
        ASTNode thenBlock = visit(ctx.block());
        return new IfNode(line, col, cond, thenBlock, null);
    }

    public ASTNode visitStatementIfElse(CeelishParser.StatementIfElseContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        ASTNode cond = visit(ctx.expr());
        ASTNode thenBlock = visit(ctx.block(0));
        ASTNode elseBlock = visit(ctx.block(1));
        return new IfNode(line, col, cond, thenBlock, elseBlock);
    }

    public ASTNode visitStatementWhile(CeelishParser.StatementWhileContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new WhileNode(line, col, visit(ctx.expr()), visit(ctx.block()));
    }


    public ASTNode visitExprEq(CeelishParser.ExprEqContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        ASTNode lhs = visit(ctx.relationalExpr(0));
        for (int i = 1; i < ctx.relationalExpr().size(); i++) {
            ASTNode rhs = visit(ctx.relationalExpr(i));
            lhs = new BinaryExprNode(line, col, lhs, "==", rhs);
        }
        return lhs;
    }

    public ASTNode visitExprLt(CeelishParser.ExprLtContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        ASTNode lhs = visit(ctx.addSubExpr(0));
        for (int i = 1; i < ctx.addSubExpr().size(); i++) {
            ASTNode rhs = visit(ctx.addSubExpr(i));
            lhs = new BinaryExprNode(line, col, lhs, "<", rhs);
        }
        return lhs;
    }

    public ASTNode visitExprAddSub(CeelishParser.ExprAddSubContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        ASTNode lhs = visit(ctx.multExpr(0));
        for (int i = 1; i < ctx.multExpr().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            ASTNode rhs = visit(ctx.multExpr(i));
            lhs = new BinaryExprNode(line, col, lhs, op, rhs);
        }
        return lhs;
    }

    public ASTNode visitExprMult(CeelishParser.ExprMultContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        ASTNode lhs = visit(ctx.restExpr(0));
        for (int i = 1; i < ctx.restExpr().size(); i++) {
            ASTNode rhs = visit(ctx.restExpr(i));
            lhs = new BinaryExprNode(line, col, lhs, "*", rhs);
        }
        return lhs;
    }

    public ASTNode visitExprParen(CeelishParser.ExprParenContext ctx) {
        return visit(ctx.expr());
    }

    public ASTNode visitExprId(CeelishParser.ExprIdContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new IdentNode(line, col, ctx.ID().getText());
    }

    public ASTNode visitExprLiteral(CeelishParser.ExprLiteralContext ctx) {
        return visit(ctx.literal());
    }

    public ASTNode visitLiteralInt(CeelishParser.LiteralIntContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new IntLiteralNode(line, col, Integer.parseInt(ctx.INTEGER_CONSTANT().getText()));
    }

    public ASTNode visitLiteralString(CeelishParser.LiteralStringContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        String s = ctx.STRING_CONSTANT().getText();
        return new StringLiteralNode(line, col, s.substring(1, s.length() - 1));
    }

    public ASTNode visitLiteralChar(CeelishParser.LiteralCharContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new CharLiteralNode(line, col, ctx.CHAR_CONSTANT().getText().charAt(1));
    }

    public ASTNode visitLiteralFloat(CeelishParser.LiteralFloatContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new FloatLiteralNode(line, col, Float.parseFloat(ctx.FLOAT_CONSTANT().getText()));
    }

    public ASTNode visitLiteralTrue(CeelishParser.LiteralTrueContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new BoolLiteralNode(line, col, true);
    }

    public ASTNode visitLiteralFalse(CeelishParser.LiteralFalseContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new BoolLiteralNode(line, col, false);
    }

    public ASTNode visitExprFuncCall(CeelishParser.ExprFuncCallContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        String funcName = ctx.ID().getText();
        List<ASTNode> args = new ArrayList<>();

        CeelishParser.ListExprContext list = (CeelishParser.ListExprContext) ctx.exprList();
        if (list != null) {
            for (CeelishParser.ExprContext e : list.expr()) {
                args.add(visit(e));
            }
        }

        return new FuncCallNode(line, col, funcName, args);
    }


    public ASTNode visitExprArrayAccess(CeelishParser.ExprArrayAccessContext ctx) {
        int line = ctx.getStart().getLine();
        int col = ctx.getStart().getCharPositionInLine();
        return new ArrayAccessNode(line, col, new IdentNode(line, col, ctx.ID().getText()), visit(ctx.expr()));
    }
}
