package com.example;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/received-orders")
@Produces(MediaType.APPLICATION_JSON)
public class ReceivedOrderResource {

    @Inject
    OrderConsumer orderConsumer;

    @GET
    public List<String> getReceivedOrders() {
        return orderConsumer.getReceivedOrders();
    }
}
