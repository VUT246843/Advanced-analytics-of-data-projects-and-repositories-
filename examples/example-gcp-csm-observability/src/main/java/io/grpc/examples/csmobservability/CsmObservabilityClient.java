      return;
        // Sleep for a bit before sending the next RPC.
import io.grpc.ManagedChannel;
    });
      // Run RPCs every second.
    if (args.length > 2) {
    logger.info("Greeting: " + response.getMessage());
    }
      }
  private static final Logger logger = Logger.getLogger(CsmObservabilityClient.class.getName());
    OpenTelemetrySdk openTelemetrySdk =
        .sdk(openTelemetrySdk)
        System.exit(1);
      public void run() {
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.util.concurrent.TimeUnit;
    CsmObservability observability = CsmObservability.newBuilder()
      }
        } catch (InterruptedException e) {
  }
   * Greet server. If provided, the first element of {@code args} is the name to use in the
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.

    CsmObservabilityClient client = new CsmObservabilityClient(channel);
    } catch (StatusRuntimeException e) {
   * greeting. The second argument is the target server.
public class CsmObservabilityClient {
        System.err.println("");
    SdkMeterProvider sdkMeterProvider = SdkMeterProvider.builder()
        System.err.println("Usage: [name [target [prometheusPort]]]");
 * You may obtain a copy of the License at
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
 * Unless required by applicable law or agreed to in writing, software
    }
        .registerMetricReader(
 *

import io.grpc.Channel;
 * See the License for the specific language governing permissions and
import io.opentelemetry.sdk.OpenTelemetrySdk;
  /** Say hello to server. */

        Grpc.newChannelBuilder(


    // Registers CSM observabiity globally.
      response = blockingStub.sayHello(request);
 * Copyright 2024 The gRPC Authors
    }
      if ("--help".equals(args[0])) {
 *
        sendRpcs.set(false);
 * limitations under the License.
    if (args.length > 0) {
    int prometheusPort = 9464;
        System.err.println("  prometheusPort  The port to expose prometheus metrics. Defaults to " + prometheusPort);
        System.err.println("  target  The server to connect to. Defaults to " + target);
            .build();
/*

    AtomicBoolean sendRpcs = new AtomicBoolean(true);
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    blockingStub = GreeterGrpc.newBlockingStub(channel);
    // Initialize OpenTelemetry SDK with MeterProvider configured with Prometeheus.
    logger.info("Will try to greet " + name + " ...");
        .build();
    // Initialize CSM Observability.
    // Adds a PrometheusHttpServer to convert OpenTelemetry metrics to Prometheus format and
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
      prometheusPort = Integer.parseInt(args[2]);
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
/**
      while (sendRpcs.get()) {
      // Shut down CSM Observability.

import java.util.logging.Level;
import io.grpc.gcp.csm.observability.CsmObservability;
        OpenTelemetrySdk.builder().setMeterProvider(sdkMeterProvider).build();
      observability.close();
    // expose these via a HttpServer exporter to the SdkMeterProvider.
   */
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
import io.opentelemetry.exporter.prometheus.PrometheusHttpServer;
      openTelemetrySdk.close();
    String user = "world";
 *
import io.grpc.Grpc;
                target, XdsChannelCredentials.create(InsecureChannelCredentials.create()))
    String target = "xds:///helloworld:50051";
import io.grpc.examples.helloworld.HelloRequest;
        System.err.println("*** shutting down gRPC client since JVM is shutting down");
    }

 */
import io.grpc.StatusRuntimeException;
import java.util.logging.Logger;
      }
    } finally {
  public void greet(String name) {
    try {


 * A simple CSM observability client that requests a greeting from the {@link HelloWorldServer} and
  public CsmObservabilityClient(Channel channel) {
    // Use xDS to establish contact with the server "helloworld:50051".
      user = args[0];
      target = args[1];
          e.printStackTrace(System.err);
    Runtime.getRuntime().addShutdownHook(new Thread() {
 * distributed under the License is distributed on an "AS IS" BASIS,


  }
          mainThread.join();

            PrometheusHttpServer.builder().setPort(prometheusPort).build())
  /** Construct client for accessing HelloWorld server using the existing channel. */
    HelloReply response;
    if (args.length > 1) {
    }
 */
  /**
        client.greet(user);
    try {
        }

 *     http://www.apache.org/licenses/LICENSE-2.0
    // Create a communication channel to the server, known as a Channel.
import io.grpc.xds.XdsChannelCredentials;
    ManagedChannel channel =
}
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
      @Override
package io.grpc.examples.csmobservability;
import io.grpc.InsecureChannelCredentials;
import io.grpc.examples.helloworld.GreeterGrpc;
import io.grpc.examples.helloworld.HelloReply;
  public static void main(String[] args) throws Exception {
        try {
import java.util.concurrent.atomic.AtomicBoolean;
    observability.registerGlobal();
        Thread.sleep(1000);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        System.err.println("*** client shut down");
    // The port on which prometheus metrics will be exposed.
      // Shut down OpenTelemetry SDK.
 * generates CSM telemetry data based on the configuration.
    Thread mainThread = Thread.currentThread();
 * you may not use this file except in compliance with the License.
        .build();
