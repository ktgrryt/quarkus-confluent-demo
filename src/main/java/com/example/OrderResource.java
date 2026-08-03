package com.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.smallrye.reactive.messaging.MutinyEmitter;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.reactive.messaging.Channel;

@Path("/orders")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    @Channel("orders-out")
    MutinyEmitter<String> emitter;

    @Inject
    ObjectMapper objectMapper;

    @POST
    public Response createOrder(OrderEvent order) throws JsonProcessingException {
        String json = objectMapper.writeValueAsString(order);

        emitter.sendAndAwait(json);

        return Response.accepted(order).build();
    }
}
