package com.proof.inditex_hex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.proof.inditex_hex", "com.proof.inditex_hex.rest"})
public class InditexApplication {

  public static void main(String[] args) {
    SpringApplication.run(InditexApplication.class, args);
  }

}
