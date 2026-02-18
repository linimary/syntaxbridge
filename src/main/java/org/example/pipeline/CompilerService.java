package org.example.pipeline;

import java.io.File;
import java.io.FileWriter;
import javax.tools.ToolProvider;

public class CompilerService {

  private static final String FILE_NAME = ".java";
  private static final String OUTPUT_DIR = "out/generated";

  public boolean compile(String className, String code) throws Exception {
    var dir = new File(OUTPUT_DIR);
    if (!dir.exists()) {
      dir.mkdirs();
    }

    String filePath = OUTPUT_DIR + "/" + className + FILE_NAME;

    try (var writer = new FileWriter(filePath)) {
      writer.write(code);
    }

    var compiler = ToolProvider.getSystemJavaCompiler();

    int result =
        compiler.run(
            null,
            null,
            null,
            "-d", OUTPUT_DIR,
            filePath
        );

    return result == 0;
  }
}
