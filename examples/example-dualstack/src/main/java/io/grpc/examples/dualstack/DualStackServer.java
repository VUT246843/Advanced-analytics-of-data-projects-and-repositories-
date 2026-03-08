
import io.grpc.examples.helloworld.HelloRequest;
                .start());

    private void stop() throws InterruptedException {
 * you may not use this file except in compliance with the License.


                case 0:
import io.grpc.netty.NettyServerBuilder;
    }
    private static final Logger logger = Logger.getLogger(DualStackServer.class.getName());
        public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {

            servers.add(serverBuilder
            }

        }
        }
        InetSocketAddress inetSocketAddress;
                DualStackServer.this.stop();
                e.printStackTrace(System.err);
            System.err.println("*** server shut down");
 */
                .build()
            int port = serverPorts[i];

        }));
    private void blockUntilShutdown() throws InterruptedException {
                req.getName(), this.port, addressType);
public class DualStackServer {
        }
                    inetSocketAddress = new InetSocketAddress("::1", port);
                    throw new IllegalStateException("Unexpected value: " + i);
        for (Server server : servers) {
import java.net.InetSocketAddress;
 * Starts 3 different greeter services each on its own port, but all for localhost.
    private void start() throws IOException {
 * limitations under the License.
    }
                    addressType = "IPv4 only";
/*
        servers = new ArrayList<>();
import java.io.IOException;
            responseObserver.onNext(reply);
}

            System.err.println("*** shutting down gRPC server since JVM is shutting down");
                    serverBuilder = NettyServerBuilder.forAddress(inetSocketAddress);
            server.awaitTermination();
            responseObserver.onCompleted();
            String addressType;
                    serverBuilder = ServerBuilder.forPort(port); // bind to both IPv4 and IPv6
            this.addressType = addressType;
 * Copyright 2024 The gRPC Authors
                default:
            logger.info("Server started, listening on " + port);
            server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
import io.grpc.ServerBuilder;
    private List<Server> servers;
 */

                    break;
import java.util.ArrayList;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                    addressType = "both IPv4 and IPv6";
                case 1:
    }
        }
                .addService(new GreeterImpl(port, addressType))
import io.grpc.examples.helloworld.HelloReply;
            } catch (InterruptedException e) {
import io.grpc.Server;
 *
            HelloReply reply = HelloReply.newBuilder().setMessage(msg).build();
                case 2:
        @Override

 * Unless required by applicable law or agreed to in writing, software
import io.grpc.examples.helloworld.GreeterGrpc;
import java.util.concurrent.TimeUnit;
    }
                    inetSocketAddress = new InetSocketAddress("127.0.0.1", port);
            ServerBuilder<?> serverBuilder;
        for (int i = 0; i < serverPorts.length; i++ ) {
import java.util.logging.Logger;
        int[] serverPorts = ExampleDualStackNameResolver.SERVER_PORTS;
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc.examples.dualstack;
            switch (i) {
        String addressType;
                    serverBuilder = NettyServerBuilder.forAddress(inetSocketAddress);
    static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
 * The first service listens on both IPv4 and IPv6,
        server.start();
import io.grpc.stub.StreamObserver;
            this.port = port;
        for (Server server : servers) {


                    // bind to IPv4 only
        final DualStackServer server = new DualStackServer();
        public GreeterImpl(int port, String addressType) {
/**
                    break;
    public static void main(String[] args) throws IOException, InterruptedException {
        int port;
        }
 * the second on just IPv4, and the third on just IPv6.
    }
                    break;
            }
            try {
 *
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        server.blockUntilShutdown();
                    addressType = "IPv6 only";
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.List;
 * See the License for the specific language governing permissions and
                    // bind to IPv6 only
            String msg = String.format("Hello %s from server<%d> type: %s",
 *

