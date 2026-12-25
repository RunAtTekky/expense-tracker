package com.runattekky.java;

import picocli.CommandLine;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "test")
public class Test implements Callable<Integer> {

  @CommandLine.Option(names = {"--text"}, description = "text you want to print")
  private String text = "Hello World";

  @Override
  public Integer call() throws Exception {
    System.out.println("You want to print " + text);
    return 0;
  }

  static void main(String[] args) {
    int exitCode = new CommandLine(new Test()).execute(args);
    System.exit(exitCode);
  }
}
