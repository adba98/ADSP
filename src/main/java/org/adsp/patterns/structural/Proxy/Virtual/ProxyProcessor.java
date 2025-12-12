package org.adsp.patterns.structural.Proxy.Virtual;

public class ProxyProcessor extends IDEOperation {
    private RealProcessor realProcessor;

    @Override
    public void generateDocs(String javaFile) {
        if (realProcessor == null) {
            realProcessor = new RealProcessor();
        }
        realProcessor.generateDocs(javaFile);
    }
}
