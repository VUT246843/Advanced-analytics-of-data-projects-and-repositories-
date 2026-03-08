import io.grpc.ServerBuilder;
            } catch (InterruptedException e) {


 * distributed under the License is distributed on an "AS IS" BASIS,
                    .build()

    static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
            try {
}
            }
    private void stop() throws InterruptedException {
                servers[i].awaitTermination();
            if (servers[i] != null) {
        server.blockUntilShutdown();

        for (int i = 0; i < serverCount; i++) {
        servers = new Server[serverCount];
            servers[i] = ServerBuilder.forPort(port)
public class NameResolveServer {

                servers[i].shutdown().awaitTermination(30, TimeUnit.SECONDS);
import io.grpc.examples.helloworld.HelloRequest;
/*
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
        }

            responseObserver.onCompleted();
    public static void main(String[] args) throws IOException, InterruptedException {
    private static final Logger logger = Logger.getLogger(NameResolveServer.class.getName());
        }
    }
            responseObserver.onNext(reply);
            System.err.println("*** server shut down");
        public GreeterImpl(int port) {
                    .addService(new GreeterImpl(port))
import io.grpc.examples.helloworld.GreeterGrpc;
 */

                    .start();
import io.grpc.stub.StreamObserver;
 * Unless required by applicable law or agreed to in writing, software
import java.io.IOException;
            logger.info("Server started, listening on " + port);
    private void start() throws IOException {

                NameResolveServer.this.stop();
            if (servers[i] != null) {
 * Copyright 2022 The gRPC Authors

 * you may not use this file except in compliance with the License.
 *
        public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
    }
        int port;
        for (int i = 0; i < serverCount; i++) {
        }));
    private Server[] servers;
        server.start();
    }
        final NameResolveServer server = new NameResolveServer();
            }

        }
import io.grpc.Server;
    private void blockUntilShutdown() throws InterruptedException {
    }
 * You may obtain a copy of the License at
package io.grpc.examples.nameresolve;
        for (int i = 0; i < serverCount; i++) {
    }
    static public final int startPort = 50051;
        }
 *

 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            }
import java.util.logging.Logger;
 * limitations under the License.

import io.grpc.examples.helloworld.HelloReply;
    static public final int serverCount = 3;
            System.err.println("*** shutting down gRPC server since JVM is shutting down");
            this.port = port;
            int port = startPort + i;
        }
import java.util.concurrent.TimeUnit;
            HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName() + " from server<" + this.port + ">").build();
                e.printStackTrace(System.err);
        @Override
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
