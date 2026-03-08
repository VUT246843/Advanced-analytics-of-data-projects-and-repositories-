    final Server server = XdsServerBuilder.forPort(port, credentials)
        .addService(ProtoReflectionServiceV1.newInstance()) // convenient for command line tools
            // shutdownNow isn't instantaneous, so give a bit of time to clean resources up
    // checks
import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
      hostname = args[1];
      // The xDS credentials use the security configured by the xDS server when available. When xDS
        .addService(health.getHealthService()) // allow management servers to monitor health
        port = Integer.parseInt(args[0]);
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
        try {
        .start();
    // Since the main server may be using TLS, we start a second server just for plaintext health
/**
        // Start graceful shutdown
      }
 * You may obtain a copy of the License at
    int port = 50051;
    // TRANSIENT_FAILURE' we'd want to set NOT_SERVING. But HostnameGreeter has no dependencies, so
        .build()
    // used a Channel to contact a required service, then when 'channel.getState() ==
package io.grpc.examples.helloworldxds;


public class XdsHelloWorldServer {
        System.err.println("  --xds-creds  Use credentials provided by xDS. Defaults to insecure");
 * limitations under the License.
 * An xDS-managed Server for the {@code Greeter} service.
import io.grpc.InsecureServerCredentials;
      public void run() {
    // hard-coding SERVING is appropriate.
import io.grpc.Server;
 * Unless required by applicable law or agreed to in writing, software
    if (args.length >= 1) {
        System.err.println("  HOSTNAME  The name clients will see in greet responses. ");
      try {
import io.grpc.services.HealthStatusManager;
}
          if (!server.awaitTermination(30, TimeUnit.SECONDS)) {
  }
            server.awaitTermination(5, TimeUnit.SECONDS);
    System.out.println("Plaintext health service listening on port " + healthPort);
      } catch (NumberFormatException ex) {
 * you may not use this file except in compliance with the License.
        .addService(new HostnameGreeter(hostname))
import java.util.concurrent.TimeUnit;
            server.shutdownNow();
          }
            // That was plenty of time. Let's cancel the remaining RPCs
        .build()
          // Wait for RPCs to complete processing
 *
        System.err.println("Usage: [--xds-creds] [PORT [HOSTNAME]]");
          healthServer.awaitTermination(5, TimeUnit.SECONDS);
          server.shutdownNow();
          healthServer.shutdownNow();
        } catch (InterruptedException ex) {
        XdsServerBuilder.forPort(healthPort, InsecureServerCredentials.create())
    Runtime.getRuntime().addShutdownHook(new Thread() {
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.xds.XdsServerCredentials;
      }
    if (args.length >= 2) {
        }
        System.err.println("  PORT      The listen port. Defaults to " + port);
        System.err.println("");
import java.util.Arrays;
    ServerCredentials credentials = InsecureServerCredentials.create();
 * distributed under the License is distributed on an "AS IS" BASIS,
    final HealthStatusManager health = new HealthStatusManager();
            // gracefully. Normally this will be well under a second.
import io.grpc.ServerCredentials;
        System.exit(1);
      @Override
        System.err.println("");
import java.io.IOException;
    health.setStatus("", ServingStatus.SERVING);
 * Copyright 2020 The gRPC Authors
    String hostname = null;
    // This would normally be tied to the service's dependencies. For example, if HostnameGreeter
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .addService(health.getHealthService()) // allow management servers to monitor health

import io.grpc.protobuf.services.ProtoReflectionServiceV1;
    }
    if (args.length >= 1 && "--xds-creds".equals(args[0])) {
    int healthPort = port + 1;
        server.shutdown();
 * See the License for the specific language governing permissions and
/*
      // is not used or when xDS does not provide security configuration, the xDS credentials fall
    server.awaitTermination();
    final Server healthServer =
        health.setStatus("", ServingStatus.NOT_SERVING);
    }
 */
    }
    });
 *
      args = Arrays.copyOfRange(args, 1, args.length);
    System.out.println("Listening on port " + port);
          healthServer.shutdownNow();
  public static void main(String[] args) throws IOException, InterruptedException {
        System.err.println("            Defaults to the machine's hostname");
      // back to other credentials (in this case, InsecureServerCredentials).
      credentials = XdsServerCredentials.create(InsecureServerCredentials.create());
 *
        .start();
import io.grpc.xds.XdsServerBuilder;
