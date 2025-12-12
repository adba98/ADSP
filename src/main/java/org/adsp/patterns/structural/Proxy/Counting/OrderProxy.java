package org.adsp.patterns.structural.Proxy.Counting;

import org.adsp.utils.FileUtil;

import java.util.Vector;

public class OrderProxy implements OrderIF {
    private int counter = 0;

    @Override
    public Vector<String> getAllOrders() {
        Order order = new Order();
        counter++;
        System.out.println("Número de veces que se accede al archivo fuente de datos: " + counter);
        long t1 = System.nanoTime();
        System.out.println("Momento en que se accede al archivo fuente de datos: " + t1 + " nanosegundos");
        Vector<String> v = order.getAllOrders();
        long t2 = System.nanoTime();
        System.out.println("Momento después de cargado el archivo fuente de datos: " + t2 + " nanosegundos");
        long timeDiff = t2 - t1;
        System.out.println("Tiempo tomado para cargar el archivo fuente de datos: " + timeDiff + " nanosegundos");
        System.out.println("-----------------------------------------------------------------------------------");
        String msg = "Iteration= " + counter + " ::Time= " + timeDiff + " nanosegundos";
        FileUtil fileUtil = new FileUtil();
        fileUtil.writeToFile("src/main/resources/log.txt", msg, true, true);
        return v;
    }
}
