}

      serverName = determineHostname();

    responseObserver.onCompleted();
import java.util.Random;
    HelloReply reply = HelloReply.newBuilder()

 *
 *
 * Copyright 2020 The gRPC Authors
  private static final Logger logger = Logger.getLogger(HostnameGreeter.class.getName());
      return InetAddress.getLocalHost().getHostName();
package io.grpc.examples.helloworldxds;
  public HostnameGreeter(String serverName) {
import io.grpc.examples.helloworld.HelloRequest;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
        .setMessage("Hello " + req.getName() + ", from " + serverName)
    return "generated-" + new Random().nextInt();
    this.serverName = serverName;
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (serverName == null) {

      logger.log(Level.INFO, "Failed to determine hostname. Will generate one", ex);
  private static String determineHostname() {
    // Strange. Well, let's make an identifier for ourselves.
import java.net.InetAddress;
 * Unless required by applicable law or agreed to in writing, software
/*
 * you may not use this file except in compliance with the License.
    try {
/** Greeter implementation which replies identifying itself with its hostname. */

 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    responseObserver.onNext(reply);
  public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
import java.io.IOException;
 * You may obtain a copy of the License at
    }
        .build();
  @Override
 * See the License for the specific language governing permissions and
  }
import java.util.logging.Level;
public final class HostnameGreeter extends GreeterGrpc.GreeterImplBase {
import io.grpc.examples.helloworld.GreeterGrpc;
import io.grpc.stub.StreamObserver;

    }
import java.util.logging.Logger;
    } catch (IOException ex) {
import io.grpc.examples.helloworld.HelloReply;
  private final String serverName;

 */
  }
