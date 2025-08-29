import java.util.*;

public class IRVisitor extends CeelishBaseVisitor<String> {
    private final TempManager tempManager = new TempManager();
    private final Map<String, String> paramMap = new HashMap<>();
    private final Map<String, String> tempTypeMap = new HashMap<>();
    private final String INDENT = "    ";

    @Override
    public String visitProgram(CeelishParser.ProgramContext ctx) {
        for (CeelishParser.FunctionContext func : ctx.function()) {
            visit(func);
        }
        return null;
    }

    @Override
    public String visitFunction(CeelishParser.FunctionContext ctx) {
        String name = ctx.functionDec1().ID().getText();
        String retType = typeToIRType(ctx.functionDec1().compoundType().type().getText());
        List<String> paramTypes = new ArrayList<>();

        paramMap.clear();
        tempTypeMap.clear();
        int paramIndex = 0;
        if (ctx.functionDec1().formalParameters() != null) {
            CeelishParser.FormalParametersContext params = ctx.functionDec1().formalParameters();
            String firstType = compoundTypeToIRType(params.compoundType());
            paramMap.put(params.ID().getText(), "P" + paramIndex);
            paramTypes.add(firstType);
            paramIndex++;
            for (CeelishParser.MoreFormalsContext mf : params.moreFormals()) {
                String type = compoundTypeToIRType(mf.compoundType());
                paramMap.put(mf.ID().getText(), "P" + paramIndex);
                paramTypes.add(type);
                paramIndex++;
            }
        }

        System.out.println("FUNC " + name + "(" + String.join(",", paramTypes) + ")" + retType);
        System.out.println("{");

        tempManager.reset();
        visit(ctx.functionBody());
        tempManager.emitAll();

        System.out.println("}");
        return null;
    }


    @Override
    public String visitFunctionBody(CeelishParser.FunctionBodyContext ctx) {
        for (CeelishParser.StatementContext stmt : ctx.statement()) {
            visit(stmt);
        }
        return null;
    }

    @Override
    public String visitStatementPrint(CeelishParser.StatementPrintContext ctx) {
        String value = visit(ctx.expr());
        String type = tempTypeMap.getOrDefault(value, "?");
        if ("U".equals(type)) {
            tempManager.addIR(INDENT + "PRINTU " + value + ";");
        } else {
            tempManager.addIR(INDENT + "PRINT " + value + ";");
        }
        return null;
    }

    @Override
    public String visitStatementPrintln(CeelishParser.StatementPrintlnContext ctx) {
        String value = visit(ctx.expr());
        String type = tempTypeMap.getOrDefault(value, "?");
        if ("U".equals(type)) {
            tempManager.addIR(INDENT + "PRINTLNU " + value + ";");
        } else {
            tempManager.addIR(INDENT + "PRINTLN " + value + ";");
        }
        return null;
    }

    @Override
    public String visitStatementReturn(CeelishParser.StatementReturnContext ctx) {
        if (ctx.expr() != null) {
            String value = visit(ctx.expr());
            tempManager.addIR(INDENT + "RETURN " + value + ";");
        } else {
            tempManager.addIR(INDENT + "RETURN;");
        }
        return null;
    }

    @Override
    public String visitStatementAssign(CeelishParser.StatementAssignContext ctx) {
        String value = visit(ctx.expr());
        tempManager.addIR(INDENT + ctx.ID().getText() + " := " + value + ";");
        return null;
    }

    @Override
    public String visitStatementIf(CeelishParser.StatementIfContext ctx) {
        String cond = visit(ctx.expr());
        String labelEnd = tempManager.newLabel("L");
        tempManager.addIR(INDENT + "IF " + cond + " GOTO " + labelEnd + ";");
        visit(ctx.block());
        tempManager.addIR(labelEnd + ":;");
        return null;
    }

    @Override
    public String visitStatementIfElse(CeelishParser.StatementIfElseContext ctx) {
        String cond = visit(ctx.expr());
        String labelElse = tempManager.newLabel("L");
        String labelEnd = tempManager.newLabel("L");

        tempManager.addIR(INDENT + "IF " + cond + " GOTO " + labelElse + ";");
        visit(ctx.block(0));
        tempManager.addIR(INDENT + "GOTO " + labelEnd + ";");
        tempManager.addIR(labelElse + ":;");
        visit(ctx.block(1));
        tempManager.addIR(labelEnd + ":;");
        return null;
    }

    @Override
    public String visitStatementWhile(CeelishParser.StatementWhileContext ctx) {
        String labelStart = tempManager.newLabel("L");
        String labelEnd = tempManager.newLabel("L");

        tempManager.addIR(labelStart + ":;");
        String cond = visit(ctx.expr());
        tempManager.addIR(INDENT + "IF " + cond + " GOTO " + labelEnd + ";");
        visit(ctx.block());
        tempManager.addIR(INDENT + "GOTO " + labelStart + ";");
        tempManager.addIR(labelEnd + ":;");
        return null;
    }

    @Override
    public String visitExprTop(CeelishParser.ExprTopContext ctx) {
        return visit(ctx.equalityExpr());
    }

    @Override
    public String visitExprLt(CeelishParser.ExprLtContext ctx) {
        String left = visit(ctx.addSubExpr(0));
        if (ctx.addSubExpr().size() == 1) return left;
        String right = visit(ctx.addSubExpr(1));
        String temp = tempManager.newTemp("Z");
        tempManager.addIR(INDENT + temp + " := " + left + " I< " + right + ";");
        return temp;
    }

    @Override
    public String visitExprLiteral(CeelishParser.ExprLiteralContext ctx) {
        return visit(ctx.literal());
    }

    @Override
    public String visitExprId(CeelishParser.ExprIdContext ctx) {
        String id = ctx.ID().getText();
        return paramMap.getOrDefault(id, id);
    }

    @Override
    public String visitExprAddSub(CeelishParser.ExprAddSubContext ctx) {
        String left = visit(ctx.multExpr(0));
        if (ctx.multExpr().size() == 1) return left;
        String right = visit(ctx.multExpr(1));
        String op = "I" + ctx.getChild(1).getText();
        String temp = tempManager.newTemp("I");
        tempManager.addIR(INDENT + temp + " := " + left + " " + op + " " + right + ";");
        return temp;
    }

    @Override
    public String visitExprMult(CeelishParser.ExprMultContext ctx) {
        String left = visit(ctx.restExpr(0));
        if (ctx.restExpr().size() == 1) return left;
        String right = visit(ctx.restExpr(1));
        String op = "I" + ctx.getChild(1).getText();
        String temp = tempManager.newTemp("I");
        tempManager.addIR(INDENT + temp + " := " + left + " " + op + " " + right + ";");
        return temp;
    }

    @Override
    public String visitExprEq(CeelishParser.ExprEqContext ctx) {
        String left = visit(ctx.relationalExpr(0));
        if (ctx.relationalExpr().size() == 1) return left;
        String right = visit(ctx.relationalExpr(1));
        String temp = tempManager.newTemp("Z");
        tempManager.addIR(INDENT + temp + " := " + left + " I== " + right + ";");
        return temp;
    }

    @Override
    public String visitExprFuncCall(CeelishParser.ExprFuncCallContext ctx) {
        List<String> args = new ArrayList<>();
        if (ctx.exprList() != null) {
            for (CeelishParser.ExprContext arg : ((CeelishParser.ListExprContext) ctx.exprList()).expr()) {
                args.add(visit(arg));
            }
        }
        String temp = tempManager.newTemp("I");
        tempTypeMap.put(temp, "I");
        tempManager.addIR(INDENT + temp + " := CALL " + ctx.ID().getText() + "(" + String.join(",", args) + ");");
        return temp;
    }

    @Override
    public String visitExprArrayAccess(CeelishParser.ExprArrayAccessContext ctx) {
        String arrayName = ctx.ID().getText();
        String index = visit(ctx.expr());
        String temp = tempManager.newTemp("I");
        tempTypeMap.put(temp, "I");
        tempManager.addIR(INDENT + temp + " := " + arrayName + "AI[" + index + "];");
        return temp;
    }

    private String compoundTypeToIRType(CeelishParser.CompoundTypeContext ctx) {
        String base = typeToIRType(ctx.type().getText());
        if (ctx.INTEGER_CONSTANT() != null) return "A" + base;
        return base;
    }


    @Override
    public String visitLiteralInt(CeelishParser.LiteralIntContext ctx) {
        String temp = tempManager.newTemp("I");
        tempTypeMap.put(temp, "I");
        tempManager.addIR(INDENT + temp + " := " + ctx.INTEGER_CONSTANT().getText() + ";");
        return temp;
    }

    @Override
    public String visitLiteralFloat(CeelishParser.LiteralFloatContext ctx) {
        String temp = tempManager.newTemp("F");
        tempTypeMap.put(temp, "F");
        tempManager.addIR(INDENT + temp + " := " + ctx.FLOAT_CONSTANT().getText() + ";");
        return temp;
    }

    @Override
    public String visitLiteralString(CeelishParser.LiteralStringContext ctx) {
        String temp = tempManager.newTemp("U");
        tempTypeMap.put(temp, "U");
        tempManager.addIR(INDENT + temp + " := " + ctx.STRING_CONSTANT().getText() + ";");
        return temp;
    }

    @Override
    public String visitLiteralTrue(CeelishParser.LiteralTrueContext ctx) {
        String temp = tempManager.newTemp("Z");
        tempTypeMap.put(temp, "Z");
        tempManager.addIR(INDENT + temp + " := true;");
        return temp;
    }

    @Override
    public String visitLiteralFalse(CeelishParser.LiteralFalseContext ctx) {
        String temp = tempManager.newTemp("Z");
        tempTypeMap.put(temp, "Z");
        tempManager.addIR(INDENT + temp + " := false;");
        return temp;
    }

    private String typeToIRType(String type) {
        return switch (type) {
            case "int" -> "I";
            case "float" -> "F";
            case "char" -> "C";
            case "boolean" -> "Z";
            case "string" -> "U";
            case "void" -> "V";
            default -> "?";
        };
    }
}
