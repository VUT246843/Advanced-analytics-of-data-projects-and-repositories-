    return this;
   * @return this

   */
 */
 * </pre>

    serverImplBuilder = new ServerImplBuilder(new InProcessClientTransportServersBuilder());
  public InProcessServerBuilder useTransportSecurity(File certChain, File privateKey) {
   * Deadline}s.
    return new InProcessServer(this, streamTracerFactories);
   * @param name the identity of the server for clients to connect to
    this.maxInboundMetadataSize = bytes;
  public static InProcessServerBuilder forAddress(SocketAddress listenAddress) {

   */
import io.grpc.internal.ObjectPool;
      public InternalServer buildClientTransportServers(
 * The class "GrpcServerRule" (from "grpc-java/testing") is a JUnit TestRule that
 * <p>The server is intended to be fully-featured, high performance, and useful in testing.
  }
  void setStatsEnabled(boolean value) {
 *
   *
/*
 * its name.
import io.grpc.Internal;
    // In-process transport should not record its traffic to the stats module.
 */
   * @return a new builder
import io.grpc.ExperimentalApi;
import com.google.errorprone.annotations.DoNotCall;
  private final ServerImplBuilder serverImplBuilder;
        checkNotNull(scheduledExecutorService, "scheduledExecutorService"));
import io.grpc.internal.FixedObjectPool;
import java.net.SocketAddress;
  /**

   * Always fails.  Call {@link #forName} instead.
    this.serverImplBuilder.setStatsEnabled(value);
   */
    // Disable handshake timeout because it is unnecessary, and can trigger Thread creation that can
import java.util.List;
  }
  /**
    return new InProcessServerBuilder(listenAddress);
 * Unless required by applicable law or agreed to in writing, software
  /**
  int maxInboundMetadataSize = Integer.MAX_VALUE;
 *       TestServiceGrpc.newBlockingStub(channel);
   * the enforcement. Defaults to no limit ({@code Integer.MAX_VALUE}).
  @Override
   * <p>There is potential for performance penalty when this setting is enabled, as the Metadata
import io.grpc.ServerStreamTracer;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static String generateName() {
    return UUID.randomUUID().toString();
  @DoNotCall("Unsupported. Use forName() instead")
    this.listenAddress = checkNotNull(listenAddress, "listenAddress");
 *       .addService(&#47;* your code here *&#47;)
    // break some environments (like tests).
    }
 *       .build();
 *   Server server = InProcessServerBuilder.forName(uniqueName)

   * Sets the maximum size of metadata allowed to be received. {@code Integer.MAX_VALUE} disables
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
   * Create a server builder that will bind with the given name.

   */
import io.grpc.internal.GrpcUtil;
          List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
    return this;

import com.google.common.base.Preconditions;
  public static InProcessServerBuilder forPort(int port) {
  @Override
  }
  /**
    return forAddress(new InProcessSocketAddress(checkNotNull(name, "name")));
 * test rule contains the boilerplate code shown below. The classes "HelloWorldServerTest" and
        return buildTransportServers(streamTracerFactories);
   *
 * The channel can be used normally. A blocking stub example:
   *
   * @since 1.24.0
  final SocketAddress listenAddress;
import io.grpc.Deadline;
 *
  }
import java.util.concurrent.TimeUnit;
  /**
import io.grpc.internal.ServerImplBuilder.ClientTransportServersBuilder;
public final class InProcessServerBuilder extends ForwardingServerBuilder<InProcessServerBuilder> {
 * you may not use this file except in compliance with the License.
/**

 *     http://www.apache.org/licenses/LICENSE-2.0
    handshakeTimeout(Long.MAX_VALUE, TimeUnit.SECONDS);
import io.grpc.ServerBuilder;
    return serverImplBuilder;
      @Override
      ScheduledExecutorService scheduledExecutorService) {
 *       .build().start();
 * Builder for a server that services in-process requests. Clients identify the in-process server by
  /**
    serverImplBuilder.setDeadlineTicker(ticker);
  public InProcessServerBuilder maxInboundMetadataSize(int bytes) {
 *   String uniqueName = InProcessServerBuilder.generateName();
 *
    return this;
  public InProcessServerBuilder scheduledExecutorService(

   *
}
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1783")
    Preconditions.checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
 *
 *

    serverImplBuilder.setStatsRecordFinishedRpcs(false);
  }
 * limitations under the License.
import io.grpc.internal.SharedResourcePool;
  public InProcessServerBuilder deadlineTicker(Deadline.Ticker ticker) {
   * Create a server builder which listens on the given address.
   * @since 1.11.0
 * creates a {@link InProcessServer} and a {@link io.grpc.ManagedChannel ManagedChannel}. This
  /**
 * You may obtain a copy of the License at
 * <pre>
    // https://github.com/grpc/grpc-java/issues/2284
  protected ServerBuilder<?> delegate() {
   *
  }

  public static InProcessServerBuilder forName(String name) {
   * @param bytes the maximum size of received metadata
  }
   */
   * @return this
   * must actually be serialized. Since the current implementation of Metadata pre-serializes, it's
 * See the License for the specific language governing permissions and

  }
  InProcessServer buildTransportServers(
   * the channel is built, the builder will use a static cached thread pool.

   * currently negligible. But Metadata is free to change its implementation.
      }
package io.grpc.inprocess;
   * Provides a custom scheduled executor service.
   * @return this
import io.grpc.internal.ServerImplBuilder;
   * Generates a new server name that is unique each time.
   * @throws IllegalArgumentException if bytes is non-positive
import io.grpc.ForwardingServerBuilder;
   * Provides a custom deadline ticker that this server will use to create incoming {@link
 *   TestServiceGrpc.TestServiceBlockingStub blockingStub =
    schedulerPool = new FixedObjectPool<>(
 * </pre>

 * <h4>Usage in tests</h4>
import java.util.UUID;

  }

  @Override
   * @see Deadline#after(long, TimeUnit, Deadline.Ticker)
 * <pre>

    throw new UnsupportedOperationException("call forName() instead");
    throw new UnsupportedOperationException("TLS not supported in InProcessServer");

  private InProcessServerBuilder(SocketAddress listenAddress) {
   * @param listenAddress The SocketAddress this server will listen on.
    serverImplBuilder.setStatsRecordStartedRpcs(false);
 *
   * #scheduledExecutorService}. DO NOT use this in production.
   * @return a new builder
 * "HelloWorldClientTest" (from "grpc-java/examples") demonstrate basic usage.
      List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
   * <p>It's an optional parameter. If the user has not provided a scheduled executor service when
 *       .directExecutor() // directExecutor is fine for unit tests
import java.util.concurrent.ScheduledExecutorService;
    final class InProcessClientTransportServersBuilder implements ClientTransportServersBuilder {
   * ScheduledExecutorService} whose clock is synchronized with this ticker and set it to {@link
 * <h4>Server and client channel setup</h4>
   *
 *   ManagedChannel channel = InProcessChannelBuilder.forName(uniqueName)

import io.grpc.internal.InternalServer;
  @Internal
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @since 1.17.0
 *       .directExecutor()
 *
      SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);
   * <p>This is intended for unit tests that fake out the clock.  You should also have a fake {@link
   *
   */
import java.io.File;
  }
 * <h3>Using JUnit TestRule</h3>
 * Copyright 2015 The gRPC Authors
  ObjectPool<ScheduledExecutorService> schedulerPool =
   *
import static com.google.common.base.Preconditions.checkNotNull;
 * <h3>Usage example</h3>
   *
  }
