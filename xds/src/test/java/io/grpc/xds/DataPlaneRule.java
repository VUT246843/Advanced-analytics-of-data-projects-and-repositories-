import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
 * limitations under the License.
    XdsServerBuilder serverBuilder = XdsServerBuilder.forPort(
   */
            }
  /**
import io.grpc.Status;
        // Make a copy of the headers so that it can be read in a thread-safe manner when copying
      }
package io.grpc.xds;

  }
          public void close(Status status, Metadata trailers) {
    // Start up the server.
    channels.add(channel);
import io.grpc.stub.StreamObserver;
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.concurrent.TimeUnit;
  static final String ENDPOINT_HOST_NAME = "endpoint-host-name";
    // Provide the rest of the configuration to the control plane.
      }
/*
  /**
  public ManagedChannel getManagedChannel() {
        .intercept(metadataInterceptor)

            responseObserver.onCompleted();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        ControlPlaneRule.buildClusterLoadAssignment(edsInetSocketAddress.getHostName(),
import java.net.InetSocketAddress;
    SimpleServiceGrpc.SimpleServiceImplBase simpleServiceImpl =
   * Returns a newly created {@link ManagedChannel} to the server.
        // it to the response headers.

 * you may not use this file except in compliance with the License.
        throw new AssertionError("unable to shut down data plane server", e);
 * Licensed under the Apache License, Version 2.0 (the "License");

    controlPlane.setEdsConfig(
 *
import java.util.logging.Logger;
  private static final String SCHEME = "test-xds";
  }
    // Let the control plane know about our new server.
        }, requestHeaders);
import io.grpc.testing.protobuf.SimpleServiceGrpc;
                SimpleResponse.newBuilder().setResponseMessage(responseMsg).build();
    }

      try {
    this.controlPlane = controlPlane;
            super.sendHeaders(responseHeaders);
          Metadata requestHeaders, ServerCallHandler<ReqT, RespT> next) {
  private static final String SERVER_HOST_NAME = "test-server";
  protected void starting(Description description) {
  @Override
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
 *
      startServer(controlPlane.defaultBootstrapOverride());
        Metadata headersToReturn = new Metadata();
import io.grpc.ServerCall;
import java.util.logging.Level;
public class DataPlaneRule extends TestWatcher {
    server = serverBuilder.build().start();

  private void startServer(Map<String, ?> bootstrapOverride) throws Exception {
        .build();

      // Shut down any lingering open channels to the server.
import io.grpc.testing.protobuf.SimpleResponse;
import io.grpc.Metadata;
  private static final Logger logger = Logger.getLogger(DataPlaneRule.class.getName());
          @Override
   * Returns the server instance.

          logger.log(Level.SEVERE, "Timed out waiting for server shutdown");
        InsecureChannelCredentials.create())
              SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {
    return server;
          @Override
        authority[0] = call.getAuthority();
        logger.fine("Received following metadata: " + requestHeaders);

    return channel;
import io.grpc.testing.protobuf.SimpleRequest;
 * Copyright 2022 The gRPC Authors
  private HashSet<ManagedChannel> channels = new HashSet<>();
}
    }
    } catch (Exception e) {
  public Server getServer() {
        new SimpleServiceGrpc.SimpleServiceImplBase() {
        }
import io.grpc.InsecureChannelCredentials;

import org.junit.rules.TestWatcher;
        ControlPlaneRule.buildClientListener(SERVER_HOST_NAME)
      for (ManagedChannel channel : channels) {
          public void unaryRpc(
    );

            responseObserver.onNext(response);
            super.close(status, trailers);
    logger.log(Level.FINE, "data plane server started");
 *     http://www.apache.org/licenses/LICENSE-2.0

    ManagedChannel channel = Grpc.newChannelBuilder(SCHEME + ":///" + SERVER_HOST_NAME,
      throw new AssertionError("unable to start the data plane server", e);
              responseMsg += " Authority= " + authority[0];
          }
import org.junit.runner.Description;

import io.grpc.Server;
            if (authority[0] != null) {
 */
   */
        .addService(simpleServiceImpl)
 * You may obtain a copy of the License at
        headersToReturn.merge(requestHeaders);
    controlPlane.setCdsConfig(ControlPlaneRule.buildCluster());
        };
            0, InsecureServerCredentials.create())


            responseHeaders.merge(headersToReturn);
import io.grpc.InsecureServerCredentials;
  }
  protected void finished(Description description) {
  }
  }
      @Override
    ServerInterceptor metadataInterceptor = new ServerInterceptor() {
 * See the License for the specific language governing permissions and
   * Creates a new {@link DataPlaneRule} that is connected to the given {@link ControlPlaneRule}.
import java.util.HashSet;
    final String[] authority = new String[1];
      // Shut down the server itself.
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ManagedChannel;
   */
  }
            ENDPOINT_HOST_NAME, edsInetSocketAddress.getPort()));
 * This rule creates a new server instance in the "data plane" that is configured by a "control
          public void sendHeaders(Metadata responseHeaders) {
import io.grpc.Grpc;
      server.shutdownNow();
      } catch (InterruptedException e) {

  @Override
        if (!channel.isShutdown()) {
          }
          channel.shutdownNow();
    InetSocketAddress edsInetSocketAddress = (InetSocketAddress) server.getListenSockets().get(0);
  public DataPlaneRule(ControlPlaneRule controlPlane) {
      }
        return next.startCall(new SimpleForwardingServerCall<ReqT, RespT>(call) {
 *

    controlPlane.setLdsConfig(ControlPlaneRule.buildServerListener(),
/**
        }
import io.grpc.ServerInterceptor;
import java.util.Map;
          @Override
    if (server != null) {
 */
          }
        if (!server.awaitTermination(5, TimeUnit.SECONDS)) {
    };
import io.grpc.ServerCallHandler;
 * plane" xDS server.

  /**
  private final ControlPlaneRule controlPlane;
        .overrideBootstrapForTest(bootstrapOverride);
    try {
    controlPlane.setRdsConfig(ControlPlaneRule.buildRouteConfiguration(SERVER_HOST_NAME));
            String responseMsg = "Hi, xDS!";
  private Server server;
            SimpleResponse response =
