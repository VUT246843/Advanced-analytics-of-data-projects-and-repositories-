    logger.info("Server started, listening on " + port);
  /**
    if (args.length > 1) {
        System.err.println("*** server shut down");

    }
  private Server server;

import java.util.logging.Logger;
    if (server != null) {
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    }
 * Unless required by applicable law or agreed to in writing, software
        .sdk(openTelemetrySdk)
        System.exit(1);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Initialize gRPC OpenTelemetry.
        System.err.println("");
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Registers gRPC OpenTelemetry globally.
      responseObserver.onCompleted();
package io.grpc.examples.opentelemetry;
  private void start(int port) throws IOException {
import java.util.concurrent.TimeUnit;

    int prometheusPort = 9464;
    //     2. grpc.server.call.sent_total_compressed_message_size
        // Shut down OpenTelemetry SDK.
      }
  }
        .build()
            PrometheusHttpServer.builder().setPort(prometheusPort).build())
          e.printStackTrace(System.err);
        System.err.println("Usage: [port [prometheus_port]]");
      server.awaitTermination();
    grpcOpenTelmetry.registerGlobal();
 * You may obtain a copy of the License at

        System.err.println("*** shutting down gRPC server since JVM is shutting down");


    server.blockUntilShutdown();
 *
 * gRPC OpenTelemetry metrics data based on the configuration.
import io.opentelemetry.sdk.OpenTelemetrySdk;
  }

    });
        .registerMetricReader(
/*
        .build();
    }
      public void run() {
}
   */
 */
      }
      port = Integer.parseInt(args[0]);
   * Await termination on the main thread since the grpc library uses daemon threads.
      if ("--help".equals(args[0])) {
    int port = 50051;
 * See the License for the specific language governing permissions and
import io.grpc.examples.helloworld.HelloRequest;
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
    //     4. grpc.server.call.duration
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
    // Following client metrics are enabled by default :
        openTelemetrySdk.close();
 * gRPC server that manages startup/shutdown of a {@code Greeter} server and generates
import io.grpc.examples.helloworld.GreeterGrpc;
 * limitations under the License.
import java.io.IOException;
        OpenTelemetrySdk.builder().setMeterProvider(sdkMeterProvider).build();
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
   * Main launches the server from the command line.
 * you may not use this file except in compliance with the License.
    @Override
    // expose these via a HttpServer exporter to the SdkMeterProvider.
    if (server != null) {
import io.grpc.InsecureServerCredentials;
  private void blockUntilShutdown() throws InterruptedException {
/**
  private static final Logger logger = Logger.getLogger(OpenTelemetryServer.class.getName());
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
    // The port on which prometheus metrics are exposed.
    // Adds a PrometheusHttpServer to convert OpenTelemetry metrics to Prometheus format and
          server.stop();

  public static void main(String[] args) throws IOException, InterruptedException {
        .addService(new GreeterImpl())
        .build();
 *
import io.opentelemetry.exporter.prometheus.PrometheusHttpServer;
      prometheusPort = Integer.parseInt(args[1]);
    Runtime.getRuntime().addShutdownHook(new Thread() {
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
    GrpcOpenTelemetry grpcOpenTelmetry = GrpcOpenTelemetry.newBuilder()
import io.grpc.stub.StreamObserver;

    SdkMeterProvider sdkMeterProvider = SdkMeterProvider.builder()
    server.start(port);
import io.grpc.Server;
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
    if (args.length > 0) {

        System.err.println("  prometheusPort  The port to expose prometheus metrics. Defaults to " + prometheusPort);
    OpenTelemetrySdk openTelemetrySdk =
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.opentelemetry.GrpcOpenTelemetry;
        System.err.println("  port  The port on which server will run. Defaults to " + port);
    // The port on which the server should run.
        .start();


        try {
        } catch (InterruptedException e) {
      responseObserver.onNext(reply);
  }
    final OpenTelemetryServer server = new OpenTelemetryServer();
  private void stop() throws InterruptedException {
public class OpenTelemetryServer {
    //     3. grpc.server.call.rcvd_total_compressed_message_size
import io.grpc.Grpc;
 */
   */

        }
      @Override
 * Copyright 2024 The gRPC Authors
    }

    //     1. grpc.server.call.started

  }
  }

    // Initialize OpenTelemetry SDK with MeterProvider configured with Prometheus metrics exporter
