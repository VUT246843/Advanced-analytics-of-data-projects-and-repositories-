        } catch (InterruptedException e) {


      Map<String, Double> utilization = ImmutableMap.of("util", random.nextDouble());
    server.blockUntilShutdown();
      responseObserver.onCompleted();
  private static Random random = new Random();
    // configuration to be as short as 1s, suitable for test demonstration.
        .addService(new GreeterImpl())
package io.grpc.examples.orca;
import io.grpc.xds.orca.OrcaMetricReportingServerInterceptor;
      server.awaitTermination();
import java.io.IOException;


 */
              "cpu: %s, memory: %s, utilization: %s\n",
  private void start() throws IOException {
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
      @Override
  private Server server;
    });
public class CustomBackendMetricsServer {


          .recordCallMetric("cost", requestCost.get("cost"))
      metricRecorder.setMemoryUtilizationMetric(memoryUtilization);
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
import com.google.common.collect.ImmutableMap;
  public static void main(String[] args) throws IOException, InterruptedException {
        .build()
      System.out.println(String.format("Hello World Server updates RPC metrics data:\n" +

          CustomBackendMetricsServer.this.stop();
  private void blockUntilShutdown() throws InterruptedException {
import io.grpc.examples.helloworld.GreeterGrpc;
 * you may not use this file except in compliance with the License.
        }

  private void stop() throws InterruptedException {
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
   */
    metricRecorder = MetricRecorder.newInstance();
    }
  }
    @Override
import io.grpc.services.CallMetricRecorder;
    }

          .recordUtilizationMetric("util", utilization.get("util"));

    logger.info("Server started, listening on " + port);
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
  private static final Logger logger = Logger.getLogger(CustomBackendMetricsServer.class.getName());
    server.start();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        OrcaServiceImpl.createService(executor, metricRecorder, 1, TimeUnit.SECONDS);
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
/**
import io.grpc.BindableService;
  }
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
import java.util.Random;
          .recordMemoryUtilizationMetric(memoryUtilization)
 * Server that manages startup/shutdown of a {@code Greeter} server.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
          cpuUtilization, memoryUtilization, utilization));
      double memoryUtilization = random.nextDouble();

  /**
      utilization = ImmutableMap.of("util", random.nextDouble());
      memoryUtilization = random.nextDouble();
import java.util.concurrent.ScheduledExecutorService;
  class GreeterImpl extends GreeterGrpc.GreeterImplBase {
      CallMetricRecorder.getCurrent()
 * You may obtain a copy of the License at
        System.err.println("*** server shut down");
        .intercept(OrcaMetricReportingServerInterceptor.create(metricRecorder))
 */
      // Sets OOB backend metrics to a random test report.
import java.util.concurrent.TimeUnit;
      }
   */
      System.out.println(String.format("Hello World Server updates OOB metrics data:\n" +
        .start();
          "cpu: %s, memory: %s, request cost: %s, utilization: %s\n",
import java.util.Map;
        // Enable per-query custom backend metrics reporting.
    /* The port on which the server should run */
import io.grpc.InsecureServerCredentials;
      public void run() {
import io.grpc.Grpc;
 * limitations under the License.
import io.grpc.services.MetricRecorder;
    int port = 50051;
      double cpuUtilization = random.nextDouble();
    }
import io.grpc.services.InternalCallMetricRecorder;
        try {
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.examples.helloworld.HelloRequest;
    ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
      metricRecorder.setAllUtilizationMetrics(utilization);
    Runtime.getRuntime().addShutdownHook(new Thread() {
    // Configure OOB metrics reporting minimum report interval to be 1s. This allows client
   * Main launches the server from the command line.
    if (server != null) {
          cpuUtilization, memoryUtilization, requestCost,  utilization));
import java.util.concurrent.Executors;
import io.grpc.Server;
 * Unless required by applicable law or agreed to in writing, software
      // Sets per-query backend metrics to a random test report.
 * Copyright 2022 The gRPC Authors
  }
      cpuUtilization = random.nextDouble();
      responseObserver.onNext(reply);
 *
    CustomBackendMetricsServer server = new CustomBackendMetricsServer();
import java.util.logging.Logger;
          .recordCpuUtilizationMetric(cpuUtilization)
import io.grpc.xds.orca.OrcaServiceImpl;
import io.grpc.stub.StreamObserver;
        .addService(orcaOobService)
          e.printStackTrace(System.err);
 *
  private MetricRecorder metricRecorder;
    if (server != null) {
/*
   * Await termination on the main thread since the grpc library uses daemon threads.
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
  /**
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

      Map<String, Double> requestCost = ImmutableMap.of("cost", random.nextDouble());
      metricRecorder.setCpuUtilizationMetric(cpuUtilization);
        // Enable OOB custom backend metrics reporting.
}
 *
    BindableService orcaOobService =
