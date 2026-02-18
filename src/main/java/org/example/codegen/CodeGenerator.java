package org.example.codegen;

import org.example.antlr.EduLangBaseVisitor;
import org.example.antlr.EduLangParser;

public class CodeGenerator extends EduLangBaseVisitor<String> {

  private int indentLevel = 0;

  private String indent() {
    String INDENT = "    ";
    return INDENT.repeat(indentLevel);
  }

  @Override
  public String visitProgram(EduLangParser.ProgramContext ctx) {
    StringBuilder sb = new StringBuilder();
    sb.append("public class GeneratedProgram {\n");
    indentLevel++;

    StringBuilder classBodyBuilder = new StringBuilder();

    for (EduLangParser.StatementContext stmt : ctx.statement()) {
      if (stmt.getChild(0) instanceof EduLangParser.FunctionDeclContext) {
        classBodyBuilder.append(visit(stmt.getChild(0))).append("\n");
      }
    }

    sb.append(indent()).append("public static void main(String[] args) {\n");
    indentLevel++;
    for (EduLangParser.StatementContext stmt : ctx.statement()) {
      if (!(stmt.getChild(0) instanceof EduLangParser.FunctionDeclContext)) {
        sb.append(visit(stmt));
      }
    }
    indentLevel--;
    sb.append(indent()).append("}\n");

    sb.append(classBodyBuilder);

    indentLevel--;
    sb.append("}\n");
    return sb.toString();
  }

  @Override
  public String visitVarDecl(EduLangParser.VarDeclContext ctx) {
    return indent() + ctx.type().getText() + " " + ctx.ID().getText() + ";\n";
  }

  @Override
  public String visitAssignment(EduLangParser.AssignmentContext ctx) {
    return indent() + ctx.ID().getText() + " = " + visit(ctx.expr()) + ";\n";
  }

  @Override
  public String visitPrintStmt(EduLangParser.PrintStmtContext ctx) {
    return indent() + "System.out.println(" + visit(ctx.expr()) + ");\n";
  }

  @Override
  public String visitWhileLoop(EduLangParser.WhileLoopContext ctx) {
    StringBuilder sb = new StringBuilder();
    sb.append(indent()).append("while(").append(visit(ctx.expr())).append(") ");

    if (ctx.block() != null) {
      sb.append(visit(ctx.block()));
    } else {
      sb.append("{\n");
      indentLevel++;
      for (EduLangParser.StatementContext stmt : ctx.statement()) {
        sb.append(visit(stmt));
      }
      indentLevel--;
      sb.append(indent()).append("}\n");
    }

    return sb.toString();
  }

  @Override
  public String visitIfStmt(EduLangParser.IfStmtContext ctx) {
    StringBuilder sb = new StringBuilder();
    sb.append(indent()).append("if(").append(visit(ctx.expr())).append(") ");

    if (ctx.thenBlock != null) {
      sb.append(visit(ctx.thenBlock));
      if (ctx.elseBlock != null) {
        sb.append(indent()).append("else ");
        sb.append(visit(ctx.elseBlock));
      }
    } else {
      sb.append("{\n");
      indentLevel++;
      for (EduLangParser.StatementContext stmt : ctx.thenStmts) {
        sb.append(visit(stmt));
      }
      indentLevel--;
      sb.append(indent()).append("}\n");

      if (!ctx.elseStmts.isEmpty()) {
        sb.append(indent()).append("else {\n");
        indentLevel++;
        for (EduLangParser.StatementContext stmt : ctx.elseStmts) {
          sb.append(visit(stmt));
        }

        indentLevel--;
        sb.append(indent()).append("}\n");
      }
    }

    return sb.toString();
  }

  @Override
  public String visitFunctionDecl(EduLangParser.FunctionDeclContext ctx) {
    StringBuilder sb = new StringBuilder();
    sb.append(indent()).append("public static void ").append(ctx.ID().getText()).append("(");

    if (ctx.paramList() != null) {
      for (int i = 0; i < ctx.paramList().param().size(); i++) {
        var p = ctx.paramList().param(i);
        sb.append(p.type().getText()).append(" ").append(p.ID().getText());
        if (i < ctx.paramList().param().size() - 1) {
          sb.append(", ");
        }
      }
    }
    sb.append(") ");

    if (ctx.block() != null) {
      sb.append(visit(ctx.block()));
    } else {
      sb.append("{\n");
      indentLevel++;
      for (EduLangParser.StatementContext stmt : ctx.statement()) {
        sb.append(visit(stmt));
      }

      indentLevel--;
      sb.append(indent()).append("}\n");
    }

    return sb.toString();
  }

  @Override
  public String visitFunctionCall(EduLangParser.FunctionCallContext ctx) {
    StringBuilder sb = new StringBuilder();
    sb.append(indent()).append(ctx.ID().getText()).append("(");

    if (ctx.argList() != null) {
      sb.append(visit(ctx.argList()));
    }

    sb.append(");\n");
    return sb.toString();
  }

  @Override
  public String visitArgList(EduLangParser.ArgListContext ctx) {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < ctx.expr().size(); i++) {
      sb.append(visit(ctx.expr(i)));
      if (i < ctx.expr().size() - 1) {
        sb.append(", ");
      }
    }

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
  public String visitEquality(EduLangParser.EqualityContext ctx) {
    return visit(ctx.expr(0)) + " " + ctx.op.getText() + " " + visit(ctx.expr(1));
  }

  @Override
  public String visitCast(EduLangParser.CastContext ctx) {
    var cast = ctx.castExpr();
    return "(" + cast.type().getText() + ")" + visit(cast.expr());
  }
}