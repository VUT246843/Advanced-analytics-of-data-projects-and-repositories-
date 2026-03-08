    // Initialize OpenTelemetry SDK with MeterProvider configured with Logging metrics exporter
    gRPCServer = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
import io.grpc.opentelemetry.GrpcOpenTelemetry;
    server.start(port);
    @Override
import io.grpc.examples.helloworld.GreeterGrpc;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Following client metrics are enabled by default :
          server.stop();
   * Await termination on the main thread since the grpc library uses daemon threads.
  }
        openTelemetrySdk.close();
    //     2. grpc.server.call.sent_total_compressed_message_size
        .start();
 * You may obtain a copy of the License at
      if ("--help".equals(args[0])) {
}


 *
 * See the License for the specific language governing permissions and
        try {
      }

      @Override
        }
  private static final Logger logger = Logger.getLogger(LoggingOpenTelemetryServer.class.getName());
    // The number of milliseconds between metric exports.
import io.grpc.examples.helloworld.HelloRequest;
      }
  public static void main(String[] args) throws IOException, InterruptedException {
    // Initialize gRPC OpenTelemetry.
        } catch (InterruptedException e) {
    // via a logging exporter to the SdkMeterProvider.
    grpcOpenTelmetry.registerGlobal();
import io.opentelemetry.sdk.OpenTelemetrySdk;
        System.exit(1);
        System.err.println("*** server shut down");
import java.time.Duration;
 * limitations under the License.
    long metricExportInterval = 800L;
 * gRPC server that manages startup/shutdown of a {@code Greeter} server and exports
import io.opentelemetry.sdk.metrics.export.PeriodicMetricReader;
 * you may not use this file except in compliance with the License.

import io.opentelemetry.exporter.logging.LoggingMetricExporter;

  /**
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
        .build();
    //     3. grpc.server.call.rcvd_total_compressed_message_size
  }
    int port = 50051;
        System.err.println("");
    OpenTelemetrySdk openTelemetrySdk =
    // Registers gRPC OpenTelemetry globally.

 * Unless required by applicable law or agreed to in writing, software
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
import io.grpc.stub.StreamObserver;
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
      responseObserver.onCompleted();
    //     4. grpc.server.call.duration
 * gRPC OpenTelemetry metrics data using {@code java.util.logging}.
        // Shut down OpenTelemetry SDK.
    if (gRPCServer != null) {
  /**
  private Server gRPCServer;

import java.util.concurrent.TimeUnit;
import io.grpc.InsecureServerCredentials;
        System.err.println("Usage: [port]");
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
 *
    Runtime.getRuntime().addShutdownHook(new Thread() {
/**
import io.grpc.Grpc;
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
    SdkMeterProvider sdkMeterProvider = SdkMeterProvider.builder()
        .sdk(openTelemetrySdk)
/*
    }
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
    server.blockUntilShutdown();
   */
import io.grpc.Server;
    }
    GrpcOpenTelemetry grpcOpenTelmetry = GrpcOpenTelemetry.newBuilder()

import io.opentelemetry.sdk.metrics.SdkMeterProvider;
      gRPCServer.shutdown().awaitTermination(30, TimeUnit.SECONDS);
 */
public class LoggingOpenTelemetryServer {
  private void stop() throws InterruptedException {
import java.util.logging.Logger;
                .setInterval(Duration.ofMillis(metricExportInterval))
    // Create an instance of PeriodicMetricReader and configure it to export
        OpenTelemetrySdk.builder().setMeterProvider(sdkMeterProvider).build();
    int prometheusPort = 9464;
        .build();


   * Main launches the server from the command line.
      responseObserver.onNext(reply);

        .registerMetricReader(
  private void start(int port) throws IOException {
    // The port on which the server should run.
    final LoggingOpenTelemetryServer server = new LoggingOpenTelemetryServer();

   */

    if (gRPCServer != null) {

 * Copyright 2024 The gRPC Authors
  }
    }
package io.grpc.examples.opentelemetry.logging;
      port = Integer.parseInt(args[0]);
import io.grpc.examples.helloworld.HelloReply;
import java.io.IOException;
  private void blockUntilShutdown() throws InterruptedException {
          e.printStackTrace(System.err);
    });
        .addService(new GreeterImpl())
  }
                .build())
    //     1. grpc.server.call.started
        System.err.println("  port  The port on which server will run. Defaults to " + port);
  }

    if (args.length > 0) {

      gRPCServer.awaitTermination();
            PeriodicMetricReader.builder(LoggingMetricExporter.create())
      public void run() {
    logger.info("Server started, listening on " + port);
    // The port on which prometheus metrics are exposed.

 * distributed under the License is distributed on an "AS IS" BASIS,
        .build()
