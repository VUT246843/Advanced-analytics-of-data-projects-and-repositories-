 * Copyright 2015 The gRPC Authors
        // interacting with the Builder.
        }

    public HelloWorldClientTls(Channel channel) {

     * Say hello to server.
        } finally {
import java.io.File;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        blockingStub = GreeterGrpc.newBlockingStub(channel);
            case 3:
 * limitations under the License.
 * you may not use this file except in compliance with the License.
import io.grpc.examples.helloworld.HelloRequest;
package io.grpc.examples.helloworldtls;
        HelloRequest request = HelloRequest.newBuilder().setName(name).build();
        try {
import io.grpc.examples.helloworld.GreeterGrpc;

            System.exit(0);
        logger.info("Will try to greet " + name + " ...");
import java.util.concurrent.TimeUnit;
 *
import io.grpc.TlsChannelCredentials;
        HelloReply response;
        }
                .overrideAuthority("foo.test.google.fr")
        ManagedChannel channel = Grpc.newChannelBuilderForAddress(host, port, tlsBuilder.build())
                    "clientPrivateKeyFilePath are only needed if mutual auth is desired.");
import io.grpc.examples.helloworld.HelloReply;
        // If only defaults are necessary, you can use TlsChannelCredentials.create() instead of

                /* Only for using provided test certs. */
        if (args.length < 2 || args.length == 4 || args.length > 5) {
            case 5:
        String host = args[0];
    /**
 * You may obtain a copy of the License at
        logger.info("Greeting: " + response.getMessage());
    private final GreeterGrpc.GreeterBlockingStub blockingStub;
    /**
import io.grpc.ManagedChannel;
            return;

            logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
                // fallthrough
            client.greet(host);
    /**
import java.util.logging.Level;
 */
    public void greet(String name) {
        try {
            default:
import java.util.logging.Logger;
                    "[clientCertChainFilePath clientPrivateKeyFilePath]]\n  Note: clientCertChainFilePath and " +
 * See the License for the specific language governing permissions and

                .build();
     * greeting.
            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
 *
                tlsBuilder.trustManager(new File(args[2]));
 * Licensed under the Apache License, Version 2.0 (the "License");

     * Construct client for accessing RouteGuide server using the existing channel.
     */
    private static final Logger logger = Logger.getLogger(HelloWorldClientTls.class.getName());
    }
        int port = Integer.parseInt(args[1]);
import io.grpc.Channel;
 * Unless required by applicable law or agreed to in writing, software
    }
     * Greet server. If provided, the first element of {@code args} is the name to use in the
        } catch (StatusRuntimeException e) {
public class HelloWorldClientTls {
        TlsChannelCredentials.Builder tlsBuilder = TlsChannelCredentials.newBuilder();

     */
 */
            System.out.println("USAGE: HelloWorldClientTls host port [trustCertCollectionFilePath " +
            response = blockingStub.sayHello(request);
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
 * A simple client that requests a greeting from the {@link HelloWorldServerTls} with TLS.
                tlsBuilder.keyManager(new File(args[3]), new File(args[4]));
                // fallthrough
/**
/*

        switch (args.length) {
        }
 *     http://www.apache.org/licenses/LICENSE-2.0
     */
        }
import io.grpc.StatusRuntimeException;
    public static void main(String[] args) throws Exception {
 *
}
import io.grpc.Grpc;
            HelloWorldClientTls client = new HelloWorldClientTls(channel);
