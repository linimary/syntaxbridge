package org.example.pipeline;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.example.antlr.EduLangLexer;
import org.example.antlr.EduLangParser;

public class ParserFacade {

  public ParseTree parse(String filePath) throws Exception {

    var input = CharStreams.fromFileName(filePath);

    var lexer = new EduLangLexer(input);
    var tokens = new CommonTokenStream(lexer);
    var parser = new EduLangParser(tokens);

    return parser.program();
  }
}
