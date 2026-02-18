// Generated from java-escape by ANTLR 4.11.1

package org.example.antlr;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link EduLangParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface EduLangVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link EduLangParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(EduLangParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(EduLangParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(EduLangParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(EduLangParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(EduLangParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#whileLoop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileLoop(EduLangParser.WhileLoopContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#ifStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(EduLangParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#functionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDecl(EduLangParser.FunctionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(EduLangParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(EduLangParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam(EduLangParser.ParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(EduLangParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(EduLangParser.ArgListContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#printStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStmt(EduLangParser.PrintStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code cast}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCast(EduLangParser.CastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code number}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumber(EduLangParser.NumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code string}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitString(EduLangParser.StringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unaryMinus}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryMinus(EduLangParser.UnaryMinusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSub(EduLangParser.AddSubContext ctx);
	/**
	 * Visit a parse tree produced by the {@code relational}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelational(EduLangParser.RelationalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code id}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId(EduLangParser.IdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code equality}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEquality(EduLangParser.EqualityContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(EduLangParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link EduLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulDiv(EduLangParser.MulDivContext ctx);
	/**
	 * Visit a parse tree produced by {@link EduLangParser#castExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCastExpr(EduLangParser.CastExprContext ctx);
}