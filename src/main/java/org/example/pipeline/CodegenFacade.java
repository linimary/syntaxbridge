package org.example.pipeline;

import org.antlr.v4.runtime.tree.ParseTree;
import org.example.codegen.CodeGenerator;

public class CodegenFacade {

  public String generate(ParseTree tree) {
    var generator = new CodeGenerator();
    return generator.visit(tree);
  }
}
