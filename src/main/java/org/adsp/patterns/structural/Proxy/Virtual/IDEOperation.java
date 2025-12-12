package org.adsp.patterns.structural.Proxy.Virtual;

public abstract class IDEOperation {
    private final Compiler cmp;
    private final Runtime rtime;

    public void compile(String javaFile) {
        cmp.compile(javaFile);
    }

    public void run(String classFile) {
        rtime.run(classFile);
    }

    public abstract void generateDocs(String javaFile);

    public IDEOperation() {
        cmp = new Compiler();
        rtime = new Runtime();
    }
}
