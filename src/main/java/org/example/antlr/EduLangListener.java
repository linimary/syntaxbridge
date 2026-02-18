// Generated from java-escape by ANTLR 4.11.1

package org.example.antlr;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link EduLangParser}.
 */
public interface EduLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link EduLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(EduLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(EduLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(EduLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(EduLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(EduLangParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(EduLangParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(EduLangParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(EduLangParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(EduLangParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(EduLangParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void enterWhileLoop(EduLangParser.WhileLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void exitWhileLoop(EduLangParser.WhileLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(EduLangParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(EduLangParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#functionDecl}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDecl(EduLangParser.FunctionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#functionDecl}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDecl(EduLangParser.FunctionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(EduLangParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(EduLangParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#paramList}.
	 * @param ctx the parse tree
	 */
	void enterParamList(EduLangParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#paramList}.
	 * @param ctx the parse tree
	 */
	void exitParamList(EduLangParser.ParamListContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(EduLangParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(EduLangParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(EduLangParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(EduLangParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(EduLangParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(EduLangParser.ArgListContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintStmt(EduLangParser.PrintStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintStmt(EduLangParser.PrintStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code cast}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterCast(EduLangParser.CastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code cast}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitCast(EduLangParser.CastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code number}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumber(EduLangParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code number}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumber(EduLangParser.NumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code string}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterString(EduLangParser.StringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code string}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitString(EduLangParser.StringContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unaryMinus}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterUnaryMinus(EduLangParser.UnaryMinusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unaryMinus}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitUnaryMinus(EduLangParser.UnaryMinusContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSub(EduLangParser.AddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSub(EduLangParser.AddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relational}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterRelational(EduLangParser.RelationalContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relational}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitRelational(EduLangParser.RelationalContext ctx);
	/**
	 * Enter a parse tree produced by the {@code id}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterId(EduLangParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by the {@code id}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitId(EduLangParser.IdContext ctx);
	/**
	 * Enter a parse tree produced by the {@code equality}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterEquality(EduLangParser.EqualityContext ctx);
	/**
	 * Exit a parse tree produced by the {@code equality}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitEquality(EduLangParser.EqualityContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(EduLangParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(EduLangParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulDiv(EduLangParser.MulDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulDiv(EduLangParser.MulDivContext ctx);
	/**
	 * Enter a parse tree produced by {@link EduLangParser#castExpr}.
	 * @param ctx the parse tree
	 */
	void enterCastExpr(EduLangParser.CastExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link EduLangParser#castExpr}.
	 * @param ctx the parse tree
	 */
	void exitCastExpr(EduLangParser.CastExprContext ctx);
}