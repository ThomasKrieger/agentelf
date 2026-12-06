package org.agentelf.e2e;

import org.junit.jupiter.api.Test;

import java.io.File;

public class EndToEndTest {

     @Test
    public void getWorkingDir() {
         System.out.println("----------------------------------------");
         System.out.println("working dir" + new File(".").getAbsolutePath());
         System.out.println("----------------------------------------");
    }

}
