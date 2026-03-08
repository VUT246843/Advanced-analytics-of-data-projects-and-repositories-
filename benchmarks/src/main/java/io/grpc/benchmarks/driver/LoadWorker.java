            // Shutdown the client if we can
        public void onError(Throwable t) {
  }
        responseObserver.onCompleted();
          try {
  private final Server driverServer;
import io.grpc.InsecureServerCredentials;
          onCompleted();
    }
        serverPort = Integer.valueOf(value);
        final StreamObserver<Control.ServerStatus> responseObserver) {
        usage = true;
              + "\n  --driver_port=<port>"
      }
    public void coreCount(Control.CoreRequest request,
          try {
          onCompleted();
  public static void main(String[] args) throws Exception {
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
                          StreamObserver<Control.CoreResponse> responseObserver) {
import io.grpc.benchmarks.proto.Control.ClientArgs;
            }
  public void start() throws Exception {
    }
    LoadWorker loadWorker = new LoadWorker(driverPort, serverPort);
      };
    int driverPort = 0;
        .bossEventLoopGroup(singleThreadGroup)

          }
        usage = true;
              responseObserver.onNext(Control.ClientStatus.newBuilder()
                  .build());
    @Override
            }
 *
            responseObserver.onError(Status.INTERNAL.withCause(t).asException());

        break;
            workerClient = null;
        driverPort = Integer.valueOf(value);
  /**
    this.driverServer = NettyServerBuilder.forPort(driverPort, InsecureServerCredentials.create())
        usage = true;
          }
import io.netty.channel.socket.nio.NioServerSocketChannel;
              workerServer.shutdownNow();

              }
                  .setCores(workerServer.getCores())

        }
            } else if (argTypeCase == ArgtypeCase.MARK && workerServer != null) {
      } catch (Throwable t) {
        public void onCompleted() {
        }
            } else {
 */
                value = builder.build();
package io.grpc.benchmarks.driver;
    int serverPort = 0;
                  .setPort(workerServer.getPort())
    loadWorker.start();

              responseObserver.onNext(Control.ServerStatus.newBuilder()
                  .setStats(workerClient.getStats())
import java.util.logging.Level;
        public void onNext(ClientArgs value) {
    @Override
        .addService(new WorkerServiceImpl())
        final StreamObserver<Control.ClientStatus> responseObserver) {
  private class WorkerServiceImpl extends WorkerServiceGrpc.WorkerServiceImplBase {
    this.serverPort = serverPort;
      try {
import io.grpc.benchmarks.proto.Control.ServerArgs;
              + "\n    Port to start load servers on, if not specified by the server config"
            workerServer = null;
            } else {
        public void onCompleted() {
    public void quitWorker(Control.Void request,
 * Copyright 2016 The gRPC Authors
              responseObserver.onNext(Control.ClientStatus.newBuilder().build());

        driverServer.shutdown();
/*
            responseObserver.onError(Status.INTERNAL.withCause(t).asException());
      }
        break;
          }
      String value = parts[1];
        }
    }
            .setNameFormat("load-worker-%d")
 * limitations under the License.
              .build());
    }
              if (serverPort != 0 && value.getSetup().getPort() == 0) {
 *     http://www.apache.org/licenses/LICENSE-2.0
            if (workerServer != null) {
    NioEventLoopGroup singleThreadGroup = new NioEventLoopGroup(1,
 *
import io.grpc.Server;
                  .withDescription("Client already started")
/**
            .setDaemon(true)
      System.exit(1);
   */
        break;
 */
      if (!arg.startsWith("--")) {
      responseObserver.onNext(
  private static final Logger log = Logger.getLogger(LoadWorker.class.getName());
import io.grpc.netty.NettyServerBuilder;
    }
                  .setStats(workerServer.getStats())
          } catch (Throwable t) {
      if (parts.length != 2) {
        System.err.println("All arguments must be of the form --arg=value");
    }
    driverServer.start();
              workerClient.start();
import io.netty.channel.nio.NioEventLoopGroup;
      } else {
  }
          if (status.getCode() != Status.Code.CANCELLED) {
 * Licensed under the Apache License, Version 2.0 (the "License");
        public void onError(Throwable t) {
              + "\n"
          if (status.getCode() != Status.Code.CANCELLED) {
              + "\n  --server_port=<port>"
import io.grpc.Status;
            if (argTypeCase == ClientArgs.ArgtypeCase.SETUP && workerClient == null) {
                  .build());
 * you may not use this file except in compliance with the License.
          } catch (Throwable t) {
                builder.getSetupBuilder().setPort(serverPort);
          Control.CoreResponse.newBuilder()
            log.log(Level.WARNING, "Error driving client", t);
import io.grpc.stub.StreamObserver;
                  .asRuntimeException());
          Status status = Status.fromThrowable(t);
import io.grpc.benchmarks.proto.WorkerServiceGrpc;

            log.log(Level.WARNING, "Error running server", t);
            // Shutdown server if we can
            } else if (argTypeCase == ClientArgs.ArgtypeCase.MARK && workerClient != null) {

    public StreamObserver<ClientArgs> runClient(
      String[] parts = arg.substring(2).split("=", 2);
        @Override

        @Override
          "Usage: [ARGS...]"
import java.util.logging.Logger;
          Status status = Status.fromThrowable(t);
        break;
  private final int serverPort;
        System.err.println("All arguments must start with '--': " + arg);

public class LoadWorker {
      if ("server_port".equals(key)) {
   * Implement the worker service contract which can launch clients and servers.
        }
          }
          } finally {
            onCompleted();
    Thread.sleep(3000);

                  .asRuntimeException());
            ClientArgs.ArgtypeCase argTypeCase = value.getArgtypeCase();
      }

        log.log(Level.INFO, "Received quitWorker request.");
              workerServer = new LoadServer(value.getSetup());
      }
        @Override
import io.grpc.benchmarks.proto.Control;
    // Allow enough time for quitWorker to deliver OK status to the driver.
            responseObserver.onCompleted();
    private LoadServer workerServer;
          }
   * Start the load worker process.
      String key = parts[0];
            if (argTypeCase == ServerArgs.ArgtypeCase.SETUP && workerServer == null) {
        }
            log.log(Level.WARNING, "Error running client", t);

        responseObserver.onNext(Control.Void.getDefaultInstance());
            onCompleted();
    if (usage || driverPort == 0) {
        .directExecutor()
        @Override
   */
  LoadWorker(int driverPort, int serverPort) throws Exception {
            ArgtypeCase argTypeCase = value.getArgtypeCase();


    @Override
  /**

                           StreamObserver<Control.Void> responseObserver) {
      return new StreamObserver<ClientArgs>() {
    private LoadClient workerClient;

        usage = true;
      };
              workerClient = new LoadClient(value.getSetup());
          } finally {
}
            responseObserver.onCompleted();
 * You may obtain a copy of the License at
    boolean usage = false;
                Control.ServerArgs.Builder builder = value.toBuilder();
      System.err.println(
    public StreamObserver<ServerArgs> runServer(
              workerServer.start();
    @Override
      } else if ("driver_port".equals(key)) {
        .channelType(NioServerSocketChannel.class)
              + "\n    Port to expose grpc.testing.WorkerService, used by driver to initiate work."
              .setCores(Runtime.getRuntime().availableProcessors())
        }
  }
        @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        @Override
            }
              responseObserver.onError(Status.ALREADY_EXISTS
          try {
import io.grpc.benchmarks.proto.Control.ServerArgs.ArgtypeCase;
 * implements the contract defined in 'control.proto'.
      responseObserver.onCompleted();
          try {
                  .build());
      if ("help".equals(key)) {
            .build());
      }
 * A load worker process which a driver can use to create clients and servers. The worker
import com.google.common.util.concurrent.ThreadFactoryBuilder;
    for (String arg : args) {
        .workerEventLoopGroup(singleThreadGroup)
              + "\n    message. Defaults to any available port.");
        System.err.println("Unknown argument: " + key);
              responseObserver.onError(Status.ALREADY_EXISTS

    loadWorker.driverServer.awaitTermination();
            log.log(Level.WARNING, "Error driving server", t);
        new ThreadFactoryBuilder()
  }
        public void onNext(ServerArgs value) {
    log.log(Level.INFO, "DriverServer has terminated.");
      return new StreamObserver<ServerArgs>() {
          }
        .build();
            if (workerClient != null) {
        log.log(Level.WARNING, "Error during shutdown", t);

                  .withDescription("Server already started")
            }
              workerClient.shutdownNow();
              responseObserver.onNext(Control.ServerStatus.newBuilder()
 * See the License for the specific language governing permissions and
