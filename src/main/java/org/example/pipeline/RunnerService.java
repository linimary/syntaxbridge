package org.example.pipeline;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RunnerService {

  private static final String JAVA_CMD_PREFIX = "java -cp ";
  private static final String OUTPUT_DIR = "out/generated";

  public void run(String className) throws Exception {

    var process =
        Runtime.getRuntime().exec(
            JAVA_CMD_PREFIX + OUTPUT_DIR + " " + className
        );

    var reader =
        new BufferedReader(
            new InputStreamReader(process.getInputStream()));

    String line;
    while ((line = reader.readLine()) != null) {
      System.out.println(line);
    }

    process.waitFor();
  }
}
