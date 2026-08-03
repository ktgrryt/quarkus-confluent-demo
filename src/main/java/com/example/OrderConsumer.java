package com.example;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class OrderConsumer {

    private static final Logger LOG = Logger.getLogger(OrderConsumer.class);

    private final List<String> receivedOrders = new CopyOnWriteArrayList<>();

    @Incoming("orders-in")
    public void consume(String orderJson) {
        LOG.infof("注文イベントを受信しました: %s", orderJson);
        receivedOrders.add(orderJson);
    }

    public List<String> getReceivedOrders() {
        return List.copyOf(receivedOrders);
    }
}
