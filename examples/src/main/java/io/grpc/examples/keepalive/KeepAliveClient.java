      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
      return;
 *
  /**

    // keepAliveTime: Send pings every 10 seconds if there is no activity. Set to an appropriate
    // Create a channel with the following keep alive configurations (demo only, you should set
    } catch (StatusRuntimeException e) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
    // frames.
 * distributed under the License is distributed on an "AS IS" BASIS,

    // keepAliveTimeout: Wait 1 second for ping ack before considering the connection dead. Set to a
   * Greet server.

  public KeepAliveClient(Channel channel) {
    try {
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
import io.grpc.examples.helloworld.HelloRequest;
    // Access a service running on the local machine on port 50051
import java.util.logging.Level;
    try {
    blockingStub = GreeterGrpc.newBlockingStub(channel);
      client.greet("Keep-alive Demo");
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
        .keepAliveWithoutCalls(true)// You should normally avoid enabling this.
      KeepAliveClient client = new KeepAliveClient(channel);
 * Unless required by applicable law or agreed to in writing, software
 */
    // value in reality, e.g. (5, TimeUnit.MINUTES).
package io.grpc.examples.keepalive;
        .keepAliveTimeout(1, TimeUnit.SECONDS) // Change to a larger value, e.g. 10s.
import io.grpc.Grpc;

  }
        .build();

    // Use JAVA_OPTS=-Djava.util.logging.config.file=logging.properties to see the keep alive ping
 * Copyright 2023 The gRPC Authors
 * limitations under the License.
 */
import io.grpc.Channel;
import io.grpc.StatusRuntimeException;
      Thread.sleep(30000);
    // shut it down.

    } finally {
  public void greet(String name) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.examples.helloworld.HelloReply;
      response = blockingStub.sayHello(request);
    HelloReply response;
    // More details see: https://github.com/grpc/proposal/blob/master/A8-client-side-keepalive.md
    }
import java.util.logging.Logger;
  }
 *
    // Passing Channels to code makes code easier to test and makes it easier to reuse Channels.
    String target = "localhost:50051";
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
  /** Construct client for accessing HelloWorld server using the existing channel. */

   */
 *
/**
 *     http://www.apache.org/licenses/LICENSE-2.0
    // keepAliveWithoutCalls: Send pings even without active streams. Normally disable it.
  /** Say hello to server. */
  private static final Logger logger = Logger.getLogger(KeepAliveClient.class.getName());
import java.util.concurrent.TimeUnit;
    }
    logger.info("Will try to greet " + name + " ...");
 * you may not use this file except in compliance with the License.

    // 'channel' here is a Channel, not a ManagedChannel, so it is not this code's responsibility to
 * A simple client that requests a greeting from the {@link KeepAliveServer}.
import io.grpc.ManagedChannel;
    // e.g. (1, TimeUnit.SECONDS) in certain low latency environments.
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
}
    // more appropriate values based on your environment):

  }
 * See the License for the specific language governing permissions and
  public static void main(String[] args) throws Exception {
        .keepAliveTime(10, TimeUnit.SECONDS) // Change to a larger value, e.g. 5min.
import io.grpc.InsecureChannelCredentials;
/*

    logger.info("Greeting: " + response.getMessage());
public class KeepAliveClient {
import io.grpc.examples.helloworld.GreeterGrpc;
    // larger value in reality, e.g. (10, TimeUnit.SECONDS). You should only set such a small value,
