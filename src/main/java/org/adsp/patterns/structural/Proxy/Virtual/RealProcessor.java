package org.adsp.patterns.structural.Proxy.Virtual;

public class RealProcessor extends IDEOperation {
    JavaDoc jdoc;

    public RealProcessor() {
        super();
        jdoc = new JavaDoc();
    }

    @Override
    public void generateDocs(String javaFile) {
        jdoc.generateDocs(javaFile);
    }
}
