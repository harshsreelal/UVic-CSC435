// Generated from c:/Harsh/Uni/CSC 435/coursework-proglang/a3/Ceelish.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CeelishParser}.
 */
public interface CeelishListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CeelishParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(CeelishParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(CeelishParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#function}.
	 * @param ctx the parse tree
	 */
	void enterFunction(CeelishParser.FunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#function}.
	 * @param ctx the parse tree
	 */
	void exitFunction(CeelishParser.FunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#functionDec1}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDec1(CeelishParser.FunctionDec1Context ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#functionDec1}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDec1(CeelishParser.FunctionDec1Context ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameters(CeelishParser.FormalParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameters(CeelishParser.FormalParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#moreFormals}.
	 * @param ctx the parse tree
	 */
	void enterMoreFormals(CeelishParser.MoreFormalsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#moreFormals}.
	 * @param ctx the parse tree
	 */
	void exitMoreFormals(CeelishParser.MoreFormalsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(CeelishParser.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(CeelishParser.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#varDec1}.
	 * @param ctx the parse tree
	 */
	void enterVarDec1(CeelishParser.VarDec1Context ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#varDec1}.
	 * @param ctx the parse tree
	 */
	void exitVarDec1(CeelishParser.VarDec1Context ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#compoundType}.
	 * @param ctx the parse tree
	 */
	void enterCompoundType(CeelishParser.CompoundTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#compoundType}.
	 * @param ctx the parse tree
	 */
	void exitCompoundType(CeelishParser.CompoundTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link CeelishParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(CeelishParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link CeelishParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(CeelishParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementEmpty}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementEmpty(CeelishParser.StatementEmptyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementEmpty}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementEmpty(CeelishParser.StatementEmptyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementExpr}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementExpr(CeelishParser.StatementExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementExpr}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementExpr(CeelishParser.StatementExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementIf}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementIf(CeelishParser.StatementIfContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementIf}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementIf(CeelishParser.StatementIfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementIfElse}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementIfElse(CeelishParser.StatementIfElseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementIfElse}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementIfElse(CeelishParser.StatementIfElseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementWhile}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementWhile(CeelishParser.StatementWhileContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementWhile}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementWhile(CeelishParser.StatementWhileContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementPrint}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementPrint(CeelishParser.StatementPrintContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementPrint}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementPrint(CeelishParser.StatementPrintContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementPrintln}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementPrintln(CeelishParser.StatementPrintlnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementPrintln}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementPrintln(CeelishParser.StatementPrintlnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementReturn}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementReturn(CeelishParser.StatementReturnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementReturn}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementReturn(CeelishParser.StatementReturnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementAssign}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementAssign(CeelishParser.StatementAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementAssign}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementAssign(CeelishParser.StatementAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StatementArrayAssign}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatementArrayAssign(CeelishParser.StatementArrayAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StatementArrayAssign}
	 * labeled alternative in {@link CeelishParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatementArrayAssign(CeelishParser.StatementArrayAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionBlock}
	 * labeled alternative in {@link CeelishParser#block}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBlock(CeelishParser.FunctionBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionBlock}
	 * labeled alternative in {@link CeelishParser#block}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBlock(CeelishParser.FunctionBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprTop}
	 * labeled alternative in {@link CeelishParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprTop(CeelishParser.ExprTopContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprTop}
	 * labeled alternative in {@link CeelishParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprTop(CeelishParser.ExprTopContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprEq}
	 * labeled alternative in {@link CeelishParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprEq(CeelishParser.ExprEqContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprEq}
	 * labeled alternative in {@link CeelishParser#equalityExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprEq(CeelishParser.ExprEqContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprLt}
	 * labeled alternative in {@link CeelishParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprLt(CeelishParser.ExprLtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprLt}
	 * labeled alternative in {@link CeelishParser#relationalExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprLt(CeelishParser.ExprLtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprAddSub}
	 * labeled alternative in {@link CeelishParser#addSubExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprAddSub(CeelishParser.ExprAddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprAddSub}
	 * labeled alternative in {@link CeelishParser#addSubExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprAddSub(CeelishParser.ExprAddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprMult}
	 * labeled alternative in {@link CeelishParser#multExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprMult(CeelishParser.ExprMultContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprMult}
	 * labeled alternative in {@link CeelishParser#multExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprMult(CeelishParser.ExprMultContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprArrayAccess}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprArrayAccess(CeelishParser.ExprArrayAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprArrayAccess}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprArrayAccess(CeelishParser.ExprArrayAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprFuncCall}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprFuncCall(CeelishParser.ExprFuncCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprFuncCall}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprFuncCall(CeelishParser.ExprFuncCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprId}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprId(CeelishParser.ExprIdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprId}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprId(CeelishParser.ExprIdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprLiteral}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprLiteral(CeelishParser.ExprLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprLiteral}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprLiteral(CeelishParser.ExprLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprParen}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void enterExprParen(CeelishParser.ExprParenContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprParen}
	 * labeled alternative in {@link CeelishParser#restExpr}.
	 * @param ctx the parse tree
	 */
	void exitExprParen(CeelishParser.ExprParenContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListExpr}
	 * labeled alternative in {@link CeelishParser#exprList}.
	 * @param ctx the parse tree
	 */
	void enterListExpr(CeelishParser.ListExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListExpr}
	 * labeled alternative in {@link CeelishParser#exprList}.
	 * @param ctx the parse tree
	 */
	void exitListExpr(CeelishParser.ListExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralString}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteralString(CeelishParser.LiteralStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralString}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteralString(CeelishParser.LiteralStringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralInt}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteralInt(CeelishParser.LiteralIntContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralInt}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteralInt(CeelishParser.LiteralIntContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralFloat}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteralFloat(CeelishParser.LiteralFloatContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralFloat}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteralFloat(CeelishParser.LiteralFloatContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralChar}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteralChar(CeelishParser.LiteralCharContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralChar}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteralChar(CeelishParser.LiteralCharContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralTrue}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteralTrue(CeelishParser.LiteralTrueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralTrue}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteralTrue(CeelishParser.LiteralTrueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralFalse}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteralFalse(CeelishParser.LiteralFalseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralFalse}
	 * labeled alternative in {@link CeelishParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteralFalse(CeelishParser.LiteralFalseContext ctx);
}