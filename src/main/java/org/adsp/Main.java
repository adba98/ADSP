package org.adsp;

import org.adsp.patterns.structural.Proxy.Virtual.IDEOperation;
import org.adsp.patterns.structural.Proxy.Virtual.ProxyProcessor;

public class Main {

    public static void main(String[] args) {
        IDEOperation IDE = new ProxyProcessor();
        IDE.compile("test.java");
        IDE.run("test.class");
        IDE.generateDocs("test.java");
    }
}
