import java.io.IOException;

import java.net.InetAddress;
      return InetAddress.getLocalHost().getHostName();
 * you may not use this file except in compliance with the License.
import java.util.Random;
    HelloReply reply = HelloReply.newBuilder()
    // Strange. Well, let's make an identifier for ourselves.
    }
      logger.log(Level.INFO, "Failed to determine hostname. Will generate one", ex);


import java.util.logging.Level;
}
 *
        .setMessage("Hello " + req.getName() + ", from " + serverName)
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

      serverName = determineHostname();
 */
 *
/*

 * Copyright 2020 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.serverName = serverName;
    responseObserver.onNext(reply);
    try {
  }
import io.grpc.examples.helloworld.HelloRequest;
 *
public final class HostnameGreeter extends GreeterGrpc.GreeterImplBase {
import io.grpc.examples.helloworld.GreeterGrpc;
    responseObserver.onCompleted();
        .build();
 * limitations under the License.
package io.grpc.examples.hostname;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/** Greeter implementation which replies identifying itself with its hostname. */
import io.grpc.stub.StreamObserver;
  private static final Logger logger = Logger.getLogger(HostnameGreeter.class.getName());
  public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
    } catch (IOException ex) {
import io.grpc.examples.helloworld.HelloReply;
 * See the License for the specific language governing permissions and
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (serverName == null) {
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at

  private static String determineHostname() {
  public HostnameGreeter(String serverName) {
    return "generated-" + new Random().nextInt();
import java.util.logging.Logger;

    }
  private final String serverName;
  @Override
