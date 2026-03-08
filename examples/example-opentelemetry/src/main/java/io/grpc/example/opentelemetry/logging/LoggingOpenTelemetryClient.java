import io.grpc.StatusRuntimeException;
    }
    // Initialize gRPC OpenTelemetry.
  public LoggingOpenTelemetryClient(Channel channel) {
        }
    //     2. grpc.client.attempt.sent_total_compressed_message_size
    AtomicBoolean sendRpcs = new AtomicBoolean(true);
    grpcOpenTelmetry.registerGlobal();
      response = blockingStub.sayHello(request);
      }

/**

      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
            PeriodicMetricReader.builder(LoggingMetricExporter.create())
        .build();
  }
 */
    try {
import io.grpc.examples.helloworld.HelloReply;

    String target = "localhost:50051";
        try {
package io.grpc.examples.opentelemetry.logging;
 *

   * greeting. The second argument is the target server.
    blockingStub = GreeterGrpc.newBlockingStub(channel);
import io.grpc.opentelemetry.GrpcOpenTelemetry;
 * Copyright 2024 The gRPC Authors
      @Override

      }
      return;
      target = args[1];
import io.grpc.Channel;
    long metricExportInterval = 800L;
    // Following client metrics are enabled by default :
  public static void main(String[] args) throws Exception {

        .registerMetricReader(
    //     5. grpc.client.call.duration
   */
    } finally {
          mainThread.join();
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
    } catch (StatusRuntimeException e) {
    }
 * Unless required by applicable law or agreed to in writing, software
  /** Construct client for accessing HelloWorld server using the existing channel. */
import java.util.logging.Logger;

import io.grpc.examples.helloworld.GreeterGrpc;
    Runtime.getRuntime().addShutdownHook(new Thread() {
   * Greet server. If provided, the first element of {@code args} is the name to use in the
      openTelemetrySdk.close();
        .sdk(openTelemetrySdk)
    if (args.length > 0) {
 * See the License for the specific language governing permissions and
        System.err.println("");
    HelloReply response;
import io.opentelemetry.sdk.OpenTelemetrySdk;
                .build())
      user = args[0];
    // via a logging exporter to the SdkMeterProvider.
/*
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
        System.err.println("Usage: [name [target]]");
 * distributed under the License is distributed on an "AS IS" BASIS,
                .setInterval(Duration.ofMillis(metricExportInterval))
        // Sleep for a bit before sending the next RPC.
import io.grpc.examples.helloworld.HelloRequest;
        Thread.sleep(1000);
 *
        OpenTelemetrySdk.builder().setMeterProvider(sdkMeterProvider).build();
    //     3. grpc.client.attempt.rcvd_total_compressed_message_size
    // Create a communication channel to the server, known as a Channel.
    OpenTelemetrySdk openTelemetrySdk =

import io.grpc.InsecureChannelCredentials;
    SdkMeterProvider sdkMeterProvider = SdkMeterProvider.builder()
 * exports gRPC OpenTelmetry metrics data using {@code java.util.logging}.
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
    });
    if (args.length > 1) {
  /**
import io.opentelemetry.sdk.metrics.export.PeriodicMetricReader;
    //     1. grpc.client.attempt.started
 */
public class LoggingOpenTelemetryClient {
        } catch (InterruptedException e) {
import io.grpc.ManagedChannelBuilder;
      while (sendRpcs.get()) {

    Thread mainThread = Thread.currentThread();

    // Access a service running on the local machine on port 50051
    // Create an instance of PeriodicMetricReader and configure it to export

        .build();
  public void greet(String name) {
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    // Registers gRPC OpenTelemetry globally.

        .build();
import io.grpc.ManagedChannel;
      // Run RPCs every second.
    logger.info("Greeting: " + response.getMessage());
        System.err.println("*** shutting down gRPC client since JVM is shutting down");
    // Initialize OpenTelemetry SDK with MeterProvider configured with Prometeheus.
 * You may obtain a copy of the License at


    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
    String user = "world";
 *
import io.opentelemetry.exporter.logging.LoggingMetricExporter;
        System.exit(1);
  /** Say hello to server. */
import java.time.Duration;
    LoggingOpenTelemetryClient client = new LoggingOpenTelemetryClient(channel);
 * A simple gRPC client that requests a greeting from the {@link HelloWorldServer} and
    try {
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
import java.util.concurrent.atomic.AtomicBoolean;
    GrpcOpenTelemetry grpcOpenTelmetry = GrpcOpenTelemetry.newBuilder()
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
  }
      // Shut down OpenTelemetry SDK.
import java.util.concurrent.TimeUnit;
  }
 * you may not use this file except in compliance with the License.
        System.err.println("*** client shut down");
      public void run() {
      if ("--help".equals(args[0])) {
        System.err.println("  target  The server to connect to. Defaults to " + target);
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
        client.greet(user);
      }
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.logging.Level;
    }
    //     4. grpc.client.attempt.duration
}

import io.grpc.Grpc;
          e.printStackTrace(System.err);
    logger.info("Will try to greet " + name + " ...");
  private static final Logger logger = Logger.getLogger(LoggingOpenTelemetryClient.class.getName());
    // The number of milliseconds between metric exports.
        sendRpcs.set(false);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
