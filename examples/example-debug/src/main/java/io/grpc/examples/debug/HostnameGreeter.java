      return InetAddress.getLocalHost().getHostName();
/** Greeter implementation which replies identifying itself with its hostname. */
 * You may obtain a copy of the License at
  @Override
    // Send the response
    responseObserver.onNext(reply);
  }
import java.util.logging.Level;
    }
        .setMessage(String.format("Hello %s, from %s.  You are requester number %d.",
  }
  private static String determineHostname() {
 * distributed under the License is distributed on an "AS IS" BASIS,
      serverName = determineHostname();
    HelloReply reply = HelloReply.newBuilder()
 *
        .build();
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

/*
 *     http://www.apache.org/licenses/LICENSE-2.0
    responseObserver.onCompleted();
    this.serverName = serverName;
 *
    // Strange. Well, let's make an identifier for ourselves.
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.util.logging.Logger;
      logger.log(Level.INFO, "Failed to determine hostname. Will generate one", ex);
  private final String serverName;

import io.grpc.examples.helloworld.HelloRequest;
  public HostnameGreeter(String serverName) {
    // Add a pause so that there is time to run debug commands
 * Copyright 2023 The gRPC Authors
                req.getName(), serverName, curCount))
  }
    }
import java.io.IOException;
      int sleep_interval = (curCount % 10) * 100; // 0 - 1 second
    try {
  private AtomicInteger callCount = new AtomicInteger();


 * Unless required by applicable law or agreed to in writing, software
      Thread.sleep(sleep_interval);

    } catch (InterruptedException e) {
  private static final Logger logger = Logger.getLogger(HostnameGreeter.class.getName());
 *

import io.grpc.stub.StreamObserver;
    } catch (IOException ex) {
    if (serverName == null) {
import java.net.InetAddress;
import io.grpc.examples.helloworld.GreeterGrpc;
  public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
import io.grpc.examples.helloworld.HelloReply;
 * limitations under the License.
    return "generated-" + new Random().nextInt();
package io.grpc.examples.debug;

 */
public final class HostnameGreeter extends GreeterGrpc.GreeterImplBase {
import java.util.concurrent.atomic.AtomicInteger;
      responseObserver.onError(e);
import java.util.Random;
    try {
}
    int curCount = callCount.incrementAndGet();
