package org.example;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.example.antlr.EduLangLexer;
import org.example.antlr.EduLangParser;

public class Main {

  public static void main(String[] args) throws Exception {

    var input = CharStreams.fromFileName("src/main/resources/input.txt");

    var lexer = new EduLangLexer(input);
    var tokens = new CommonTokenStream(lexer);
    var parser = new EduLangParser(tokens);

    var tree = parser.program();

    var generator = new CodeGenerator();
    String javaCode = generator.visit(tree);

    System.out.println(javaCode);
  }
}