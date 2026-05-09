package io.corp.calculator;

public class TracerImpl {

  public <T> void trace(T result) {
    System.out.println("TRACE: " + result);
  }
}
