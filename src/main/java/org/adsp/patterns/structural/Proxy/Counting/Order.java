package org.adsp.patterns.structural.Proxy.Counting;

import org.adsp.utils.FileUtil;

import java.util.Vector;

public class Order implements OrderIF {
    @Override
    public Vector<String> getAllOrders() {
        FileUtil fileUtil = new FileUtil();
        return fileUtil.fileToVector("src/main/resources/orders.txt");
    }
}
