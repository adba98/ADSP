package org.adsp;

import org.adsp.patterns.structural.Proxy.Counting.OrderIF;
import org.adsp.patterns.structural.Proxy.Counting.OrderProxy;

import java.util.Vector;

public class Main {

    public static void main(String[] args) {
        OrderIF order = new OrderProxy();
        Vector<String> v = order.getAllOrders();
        v = order.getAllOrders();
        v = order.getAllOrders();
        v = order.getAllOrders();
    }
}
