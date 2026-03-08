    if (args.length > 0) {
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    blockingStub = GreeterGrpc.newBlockingStub(channel);
 * A simple xDS client that requests a greeting from {@code HelloWorldServer} or {@link
  }
    String target = "localhost:50051";
    logger.info("Greeting: " + response.getMessage());
 *
import io.grpc.Grpc;
 *
    }
    HelloReply response;
  /** Construct client for accessing HelloWorld server using the existing channel. */
import io.grpc.InsecureChannelCredentials;
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
        System.err.println("  NAME    The name you wish to be greeted by. Defaults to " + user);
        System.err.println("  TARGET  The server to connect to. Defaults to " + target);
    }
    String user = "xds world";
/**
  public XdsHelloWorldClient(Channel channel) {
    if (args.length > 0) {
      user = args[0];


 *
   */
import java.util.logging.Logger;
import io.grpc.Channel;
import java.util.concurrent.TimeUnit;
      client.greet(user);
        // The xDS credentials use the security configured by the xDS server when available. When
        // xDS is not used or when xDS does not provide security configuration, the xDS credentials
      return;
    // This uses the new ChannelCredentials API. Grpc.newChannelBuilder() is the same as
import io.grpc.examples.helloworld.HelloReply;
    ChannelCredentials credentials = InsecureChannelCredentials.create();
    try {
 * Unless required by applicable law or agreed to in writing, software
        System.out.println("Usage: [--xds-creds] [NAME [TARGET]]");
import io.grpc.examples.helloworld.HelloRequest;
  /** Say hello to server. */

    try {
}
      target = args[1];
import io.grpc.StatusRuntimeException;
import io.grpc.xds.XdsChannelCredentials;
   * greeting. The second argument is the target server. A {@code --xds-creds} flag is also accepted.
    ManagedChannel channel = Grpc.newChannelBuilder(target, credentials)
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
    // ManagedChannelBuilder.forTarget(), except that it is passed credentials. When using this API,
    } finally {
  }
        .build();
        args = Arrays.copyOfRange(args, 1, args.length);
        System.out.println("");
  /**
        credentials = XdsChannelCredentials.create(InsecureChannelCredentials.create());


import io.grpc.ManagedChannel;
    logger.info("Will try to greet " + name + " ...");
/*
import java.util.Arrays;


import java.util.logging.Level;
import io.grpc.ChannelCredentials;
 */
import io.grpc.examples.helloworld.GreeterGrpc;
package io.grpc.examples.helloworldxds;
 *     http://www.apache.org/licenses/LICENSE-2.0
      } else if ("--xds-creds".equals(args[0])) {
      response = blockingStub.sayHello(request);
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
    }
    // "xds:"-prefixed string as the target.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      XdsHelloWorldClient client = new XdsHelloWorldClient(channel);
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
 * XdsHelloWorldServer}.

        System.err.println("  --xds-creds  Use credentials provided by xDS. Defaults to insecure");
  private static final Logger logger = Logger.getLogger(XdsHelloWorldClient.class.getName());
    // The example defaults to the same behavior as the hello world example. To enable xDS, pass an
        System.out.println("");
    if (args.length > 1) {
    } catch (StatusRuntimeException e) {
public class XdsHelloWorldClient {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
    // you don't use methods like `managedChannelBuilder.usePlaintext()`, as that configuration is
  public void greet(String name) {
      }
        // fall back to other credentials (in this case, InsecureChannelCredentials).
 * Copyright 2020 The gRPC Authors
  }
    // provided by the ChannelCredentials.
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
 * limitations under the License.
      if ("--help".equals(args[0])) {
    }
    }
  public static void main(String[] args) throws Exception {
   * Greet server. If provided, the first element of {@code args} is the name to use in the
        System.exit(1);
