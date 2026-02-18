package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.example.antlr.EduLangLexer;
import org.example.antlr.EduLangParser;
import org.example.codegen.CodeGenerator;
import org.example.pipeline.CompilerService;
import org.example.pipeline.ParserFacade;
import org.junit.jupiter.api.Test;

class SyntaxBridgeTest {

  private static ParseTree parseString(String program) {
    var input = CharStreams.fromString(program);
    var lexer = new EduLangLexer(input);
    var tokens = new CommonTokenStream(lexer);
    var parser = new EduLangParser(tokens);
    return parser.program();
  }

  private static String generateJava(String source) {
    ParseTree tree = parseString(source);
    return new CodeGenerator().visit(tree);
  }

  @Test
  void parsesAndGeneratesJava_forWhileEndStyle() {
    String src = String.join("\n",
        "var T: int;",
        "var K: float;",
        "K:=0; T:=2;",
        "while ((float) K < T)",
        "    print(\"K=\" + K);",
        "    K := K + 1;",
        "end;",
        "print(\"End\");"
    );

    String java = generateJava(src);

    assertNotNull(java);
    assertTrue(java.contains("class GeneratedProgram"));
    assertTrue(java.contains("while("));
    assertTrue(java.contains("System.out.println"));
  }

  @Test
  void parsesAndGeneratesJava_forIfElseEndStyle() {
    String src = String.join("\n",
        "var A: int;",
        "A := 2;",
        "if (A == 2)",
        "    print(\"Halfway\");",
        "else",
        "    print(\"Keep going\");",
        "end;",
        "print(\"Done\");"
    );

    String java = generateJava(src);

    assertTrue(java.contains("if("));
    assertTrue(java.contains("else"));
    assertTrue(java.contains("Halfway"));
  }

  @Test
  void parsesAndGeneratesJava_forLessOrEqualOperator() {
    String src = String.join("\n",
        "var X: int;",
        "X := 1;",
        "while (X <= 3)",
        "  print(\"X=\" + X);",
        "  X := X + 1;",
        "end;",
        "print(\"End\");"
    );

    String java = generateJava(src);

    assertTrue(java.contains("X <= 3"), "Expected <= to be preserved in Java output");
  }

  @Test
  void compilesGeneratedJava_forFunctionAndCall() throws Exception {
    String src = String.join("\n",
        "var A: int;",
        "A := 0;",
        "func inc(y: int)",
        "    print(\"y=\" + y);",
        "    y := y + 1;",
        "end;",
        "inc(A);",
        "print(\"End\");"
    );

    String java = generateJava(src);

    boolean ok = new CompilerService().compile("GeneratedProgram", java);
    assertTrue(ok, "Expected generated Java to compile");

    Path generated = Path.of("out", "generated", "GeneratedProgram.java");
    assertTrue(Files.exists(generated), "Expected GeneratedProgram.java to be written");

    String written = Files.readString(generated, StandardCharsets.UTF_8);
    assertTrue(written.contains("public static void inc"));
    assertTrue(written.contains("inc(A)"));
  }

  @Test
  void smoke_compilesBundledInputProgram() throws Exception {
    ParseTree tree = new ParserFacade().parse("src/main/resources/input.txt");
    String java = new CodeGenerator().visit(tree);

    boolean ok = new CompilerService().compile("GeneratedProgram", java);
    assertTrue(ok, "Expected bundled input.txt program to compile after generation");
  }

  @Test
  void fibonacciExample_parsesGeneratesAndCompiles() throws Exception {
    String src = String.join("\n",
        "print(\"-- fib --\");",
        "var n: int;",
        "var a: int;",
        "var b: int;",
        "var i: int;",
        "var t: int;",
        "n := 10;",
        "a := 0;",
        "b := 1;",
        "i := 0;",
        "while (i < n)",
        "    print(a);",
        "    t := a + b;",
        "    a := b;",
        "    b := t;",
        "    i := i + 1;",
        "end;",
        "print(\"done\");"
    );

    String java = generateJava(src);
    assertTrue(new CompilerService().compile("GeneratedProgram", java));
  }

  @Test
  void factorialExample_parsesGeneratesAndCompiles() throws Exception {
    String src = String.join("\n",
        "print(\"-- fact --\");",
        "var n: int;",
        "var i: int;",
        "var result: int;",
        "n := 6;",
        "i := 1;",
        "result := 1;",
        "while (i <= n)",
        "    result := result * i;",
        "    i := i + 1;",
        "end;",
        "print(\"fact=\" + result);"
    );

    String java = generateJava(src);
    assertTrue(new CompilerService().compile("GeneratedProgram", java));
  }

  @Test
  void fizzBuzzLikeExample_withoutModulo_parsesGeneratesAndCompiles() throws Exception {
    String src = String.join("\n",
        "print(\"-- fizzbuzz-ish --\");",
        "var i: int;",
        "var c3: int;",
        "var c5: int;",
        "i := 1;",
        "c3 := 1;",
        "c5 := 1;",
        "while (i <= 15)",
        "    if (c3 == 3)",
        "        if (c5 == 5)",
        "            print(\"FizzBuzz\");",
        "            c5 := 0;",
        "        else",
        "            print(\"Fizz\");",
        "        end;",
        "        c3 := 0;",
        "    else",
        "        if (c5 == 5)",
        "            print(\"Buzz\");",
        "            c5 := 0;",
        "        else",
        "            print(i);",
        "        end;",
        "    end;",
        "    c3 := c3 + 1;",
        "    c5 := c5 + 1;",
        "    i := i + 1;",
        "end;",
        "print(\"done\");"
    );

    String java = generateJava(src);
    assertTrue(new CompilerService().compile("GeneratedProgram", java));
  }
}
