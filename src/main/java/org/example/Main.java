package org.example;

import org.antlr.v4.runtime.tree.*;
import org.example.pipeline.CodegenFacade;
import org.example.pipeline.CompilerService;
import org.example.pipeline.RunnerService;
import org.example.pipeline.ParserFacade;

public class Main {

  private static final String INPUT_FILE = "src/main/resources/input.txt";
  private static final String CLASS_NAME = "GeneratedProgram";

  public static void main(String[] args) throws Exception {
    var parser = new ParserFacade();
    var tree = parser.parse(INPUT_FILE);

    var codegen = new CodegenFacade();
    String javaCode = codegen.generate(tree);

    var compiler = new CompilerService();
    boolean success = compiler.compile(CLASS_NAME, javaCode);

    if (!success) {
      System.out.println("Compilation failed.");
      return;
    }

    System.out.println("Compilation successful!");

    var runner = new RunnerService();
    runner.run(CLASS_NAME);
  }
}