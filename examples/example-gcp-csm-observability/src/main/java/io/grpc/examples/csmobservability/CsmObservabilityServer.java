import io.opentelemetry.exporter.prometheus.PrometheusHttpServer;
    });

            .build()
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
        .build();

        } catch (InterruptedException e) {

    final CsmObservabilityServer server = new CsmObservabilityServer();
        openTelemetrySdk.close();
        System.err.println("Usage: [port [prometheus_port]]");
    SdkMeterProvider sdkMeterProvider = SdkMeterProvider.builder()
 * Unless required by applicable law or agreed to in writing, software

    // The port on which prometheus metrics will be exposed.
      public void run() {
  private void blockUntilShutdown() throws InterruptedException {
    // expose these via a HttpServer exporter to the SdkMeterProvider.
    if (server != null) {
        // Shut down CSM observability.
      if ("--help".equals(args[0])) {
 * you may not use this file except in compliance with the License.
      port = Integer.parseInt(args[0]);
package io.grpc.examples.csmobservability;
    @Override
    }
import io.grpc.stub.StreamObserver;
  }
        System.err.println("");

    if (args.length > 1) {
        .registerMetricReader(
                port, XdsServerCredentials.create(InsecureServerCredentials.create()))
            .start();
    Runtime.getRuntime().addShutdownHook(new Thread() {

    server.start(port);
    int port = 50051;
          e.printStackTrace(System.err);

        // Shut down OpenTelemetry SDK.
      @Override

  public static void main(String[] args) throws IOException, InterruptedException {
    CsmObservability observability = CsmObservability.newBuilder()
        XdsServerBuilder.forPort(
import io.grpc.gcp.csm.observability.CsmObservability;
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import io.opentelemetry.sdk.OpenTelemetrySdk;
    }
  private static final Logger logger = Logger.getLogger(CsmObservabilityServer.class.getName());
import java.util.concurrent.TimeUnit;
 * Copyright 2024 The gRPC Authors
      server.awaitTermination();

 */
 */

            .addService(new GreeterImpl())
   */
 *
    // Registers CSM observabiity globally
  }
        System.err.println("  port  The port on which server will run. Defaults to " + port);
  /**
    // Adds a PrometheusHttpServer to convert OpenTelemetry metrics to Prometheus format and
      }
  private void start(int port) throws IOException {
        observability.close();
 * CSM telemetry based on the configuration.
 *     http://www.apache.org/licenses/LICENSE-2.0
    // Initialize CSM Observability

  }
import io.grpc.examples.helloworld.GreeterGrpc;
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
import io.grpc.xds.XdsServerCredentials;
    if (server != null) {
import io.grpc.Grpc;
    if (args.length > 0) {
}
    // The port on which the server should run.
        }
   * Await termination on the main thread since the grpc library uses daemon threads.
            PrometheusHttpServer.builder().setPort(prometheusPort).build())
    }
      responseObserver.onCompleted();
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
import io.grpc.Server;

    server =
  }
      prometheusPort = Integer.parseInt(args[1]);
        System.exit(1);
import io.grpc.xds.XdsServerBuilder;
        System.err.println("*** server shut down");
 * You may obtain a copy of the License at

import io.grpc.examples.helloworld.HelloReply;
    logger.info("Server started, listening on " + port);
public class CsmObservabilityServer {
        System.err.println("  prometheusPort  The port to expose prometheus metrics. Defaults to " + prometheusPort);
        OpenTelemetrySdk.builder().setMeterProvider(sdkMeterProvider).build();
        try {
          server.stop();
import io.opentelemetry.sdk.metrics.SdkMeterProvider;

    }
    }
    observability.registerGlobal();
  }
 *
  private void stop() throws InterruptedException {
        .build();
 * limitations under the License.
import io.grpc.examples.helloworld.HelloRequest;

import java.io.IOException;

   * Main launches the server from the command line.
  private Server server;
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
/*
 * CSM Observability server that manages startup/shutdown of a {@code Greeter} server and generates
    // Initialize OpenTelemetry SDK with MeterProvider configured with Prometheus metrics exporter
    server.blockUntilShutdown();
import io.grpc.InsecureServerCredentials;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    int prometheusPort = 9464;
  /**
      responseObserver.onNext(reply);
   */
        .sdk(openTelemetrySdk)
/**
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    OpenTelemetrySdk openTelemetrySdk =
 * See the License for the specific language governing permissions and

import java.util.logging.Logger;
