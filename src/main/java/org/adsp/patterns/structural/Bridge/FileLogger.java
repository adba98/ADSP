package org.adsp.patterns.structural.Bridge;

import org.adsp.utils.FileUtil;

public class FileLogger implements MessageLogger {

    @Override
    public void logMsg(String msg) {
        FileUtil futil = new FileUtil();
        futil.writeToFile("src/main/resources/log.txt", msg, true, true);
    }
}
