package org.example;

import org.example.antlr.EduLangBaseVisitor;
import org.example.antlr.EduLangParser;

public class CodeGenerator extends EduLangBaseVisitor<String> {

  @Override
  public String visitProgram(EduLangParser.ProgramContext ctx) {
    var sb = new StringBuilder();

    sb.append("public class GeneratedProgram {\n");
    sb.append("public static void main(String[] args) {\n");

    for (var stmt : ctx.statement()) {
      sb.append(visit(stmt));
    }

    sb.append("}\n}");
    return sb.toString();
  }

  @Override
  public String visitVarDecl(EduLangParser.VarDeclContext ctx) {
    String id = ctx.ID().getText();
    String type = ctx.type().getText();

    if (type.equals("int")) {
      type = "int";
    }
    if (type.equals("float")) {
      type = "float";
    }

    return type + " " + id + ";\n";
  }

  @Override
  public String visitAssignment(EduLangParser.AssignmentContext ctx) {
    return ctx.ID().getText() + " = " + visit(ctx.expr()) + ";\n";
  }

  @Override
  public String visitPrintStmt(EduLangParser.PrintStmtContext ctx) {
    return "System.out.println(" + visit(ctx.expr()) + ");\n";
  }

  @Override
  public String visitWhileLoop(EduLangParser.WhileLoopContext ctx) {
    var sb = new StringBuilder();
    sb.append("while(").append(visit(ctx.expr())).append(") {\n");

    for (var stmt : ctx.statement()) {
      sb.append(visit(stmt));
    }

    sb.append("}\n");
    return sb.toString();
  }

  @Override
  public String visitNumber(EduLangParser.NumberContext ctx) {
    return ctx.NUMBER().getText();
  }

  @Override
  public String visitString(EduLangParser.StringContext ctx) {
    return ctx.STRING().getText();
  }

  @Override
  public String visitId(EduLangParser.IdContext ctx) {
    return ctx.ID().getText();
  }

  @Override
  public String visitParenExpr(EduLangParser.ParenExprContext ctx) {
    return "(" + visit(ctx.expr()) + ")";
  }

  @Override
  public String visitUnaryMinus(EduLangParser.UnaryMinusContext ctx) {
    return "-" + visit(ctx.expr());
  }

  @Override
  public String visitMulDiv(EduLangParser.MulDivContext ctx) {
    return visit(ctx.expr(0)) + " " + ctx.op.getText() + " " + visit(ctx.expr(1));
  }

  @Override
  public String visitAddSub(EduLangParser.AddSubContext ctx) {
    return visit(ctx.expr(0)) + " " + ctx.op.getText() + " " + visit(ctx.expr(1));
  }

  @Override
  public String visitRelational(EduLangParser.RelationalContext ctx) {
    return visit(ctx.expr(0)) + " " + ctx.op.getText() + " " + visit(ctx.expr(1));
  }

  @Override
  public String visitCast(EduLangParser.CastContext ctx) {
    var cast = ctx.castExpr();
    return "(" + cast.type().getText() + ")" + visit(cast.expr());
  }
}
