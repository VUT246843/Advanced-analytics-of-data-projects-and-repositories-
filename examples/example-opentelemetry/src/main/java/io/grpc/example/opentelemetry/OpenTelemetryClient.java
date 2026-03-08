    }
import io.grpc.Channel;
 * generates gRPC OpenTelmetry metrics data based on the configuration.
  }
  /**
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
    blockingStub = GreeterGrpc.newBlockingStub(channel);
import io.grpc.opentelemetry.GrpcOpenTelemetry;
    // Initialize gRPC OpenTelemetry.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /** Say hello to server. */
    HelloReply response;
 */
import java.util.concurrent.atomic.AtomicBoolean;
    try {
 *
    }
        } catch (InterruptedException e) {
        System.exit(1);
        System.err.println("*** shutting down gRPC client since JVM is shutting down");
    String target = "localhost:50051";
      while (sendRpcs.get()) {
    grpcOpenTelmetry.registerGlobal();

 *

      return;
    String user = "world";
        client.greet(user);
 *     http://www.apache.org/licenses/LICENSE-2.0
    AtomicBoolean sendRpcs = new AtomicBoolean(true);
import io.grpc.examples.helloworld.GreeterGrpc;
   * Greet server. If provided, the first element of {@code args} is the name to use in the
      @Override
    // Registers gRPC OpenTelemetry globally.

 * See the License for the specific language governing permissions and

      openTelemetrySdk.close();

        Thread.sleep(1000);
import io.grpc.examples.helloworld.HelloReply;
    //     4. grpc.client.attempt.duration
import io.opentelemetry.exporter.prometheus.PrometheusHttpServer;
 * Unless required by applicable law or agreed to in writing, software
    if (args.length > 1) {
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
      }
import io.grpc.ManagedChannel;
  /** Construct client for accessing HelloWorld server using the existing channel. */

      if ("--help".equals(args[0])) {
import io.grpc.examples.helloworld.HelloRequest;

        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
        .registerMetricReader(
    OpenTelemetryClient client = new OpenTelemetryClient(channel);

    // expose these via a HttpServer exporter to the SdkMeterProvider.
  }
        System.err.println("");
import io.grpc.StatusRuntimeException;
import io.opentelemetry.sdk.OpenTelemetrySdk;
/**
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
      }
    if (args.length > 0) {
        .build();
        System.err.println("*** client shut down");
 * Copyright 2024 The gRPC Authors

}
    logger.info("Will try to greet " + name + " ...");
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())

   * greeting. The second argument is the target server.
      // Shut down OpenTelemetry SDK.
      target = args[1];
    // Create a communication channel to the server, known as a Channel.
        System.err.println("  target  The server to connect to. Defaults to " + target);
    });
        .sdk(openTelemetrySdk)
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);

        sendRpcs.set(false);
        try {
        .build();
 * You may obtain a copy of the License at
    try {
 * you may not use this file except in compliance with the License.
import io.grpc.Grpc;
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
    } finally {
    GrpcOpenTelemetry grpcOpenTelmetry = GrpcOpenTelemetry.newBuilder()
      // Run RPCs every second.
 * Licensed under the Apache License, Version 2.0 (the "License");
    Runtime.getRuntime().addShutdownHook(new Thread() {
    // Access a service running on the local machine on port 50051
    }
    //     5. grpc.client.call.duration
        .build();
package io.grpc.examples.opentelemetry;
 * distributed under the License is distributed on an "AS IS" BASIS,
        // Sleep for a bit before sending the next RPC.
            PrometheusHttpServer.builder().setPort(prometheusPort).build())
import io.grpc.ManagedChannelBuilder;
   */
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
      }
    //     1. grpc.client.attempt.started
    }
import io.grpc.InsecureChannelCredentials;

    //     2. grpc.client.attempt.sent_total_compressed_message_size
    int prometheusPort = 9465;
    if (args.length > 2) {
        System.err.println("  prometheusPort  The port to expose prometheus metrics. Defaults to " + prometheusPort);
          e.printStackTrace(System.err);
        System.err.println("Usage: [name [target [prometheusPort]]]");
    }
    logger.info("Greeting: " + response.getMessage());
import java.util.concurrent.TimeUnit;

 */
    OpenTelemetrySdk openTelemetrySdk =
  public void greet(String name) {
    // Following client metrics are enabled by default :
      user = args[0];
 * A simple gRPC client that requests a greeting from the {@link HelloWorldServer} and
        }
          mainThread.join();
/*
      response = blockingStub.sayHello(request);
  }
      public void run() {

import java.util.logging.Level;
 * limitations under the License.
  private static final Logger logger = Logger.getLogger(OpenTelemetryClient.class.getName());
    Thread mainThread = Thread.currentThread();
    // The port on which prometheus metrics are exposed.
    SdkMeterProvider sdkMeterProvider = SdkMeterProvider.builder()
    // Adds a PrometheusHttpServer to convert OpenTelemetry metrics to Prometheus format and
import java.util.logging.Logger;
    //     3. grpc.client.attempt.rcvd_total_compressed_message_size
      prometheusPort = Integer.parseInt(args[2]);
    // Initialize OpenTelemetry SDK with MeterProvider configured with Prometeheus.
        OpenTelemetrySdk.builder().setMeterProvider(sdkMeterProvider).build();
    } catch (StatusRuntimeException e) {

 *
  public OpenTelemetryClient(Channel channel) {
public class OpenTelemetryClient {
  public static void main(String[] args) throws Exception {
