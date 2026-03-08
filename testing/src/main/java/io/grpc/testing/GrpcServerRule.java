   */
      channelBuilder.directExecutor();
    try {
    } finally {
  }
    if (useDirectExecutor) {
 * Copyright 2016 The gRPC Authors

 * types other than in-process, multiple channels per server, custom channel or server builder
  }
 * GrpcServerRule}, but new code is better served by explicit channel and server creation with
   * {@link Server}. This can only be called at the rule instantiation.
import java.util.concurrent.TimeUnit;
    server.shutdown();
   * (e.g. {@link BindableService} or {@link ServerServiceDefinition} to the server.
  @Override


  private boolean useDirectExecutor;
      Thread.currentThread().interrupt();
 * you may not use this file except in compliance with the License.
  private ManagedChannel channel;
  private String serverName;
  /**
  }
import io.grpc.util.MutableHandlerRegistry;
  /**
   */
      channel = null;
import io.grpc.Server;
  public final MutableHandlerRegistry getServiceRegistry() {

    server = serverBuilder.build().start();

import static com.google.common.base.Preconditions.checkState;
   * Before the test has started, create the server and channel.
   */
    InProcessChannelBuilder channelBuilder = InProcessChannelBuilder.forName(serverName);
  private MutableHandlerRegistry serviceRegistry;
   */
      server.awaitTermination(1, TimeUnit.MINUTES);
   */
/*
  /**

 * because {@code GrpcServerRule} does not support useful features such as transport

        .fallbackHandlerRegistry(serviceRegistry);
 * options, and configuration inside individual test methods, users would end up to a difficult
    return channel;

 *
    }
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,


  /**

  public final ManagedChannel getChannel() {

      throw new RuntimeException(e);
    return server;
   * After the test has completed, clean up the channel and server.
}
   */
  protected void after() {
    channel.shutdown();
import io.grpc.inprocess.InProcessChannelBuilder;
package io.grpc.testing;
      serverBuilder.directExecutor();
   * Returns {@code this} configured to use a direct executor for the {@link ManagedChannel} and
  public final GrpcServerRule directExecutor() {
import io.grpc.BindableService;

    }
  }
  }

 *
   * Returns the service registry for this service. The registry is used to add service instances
 * Licensed under the Apache License, Version 2.0 (the "License");
   */


 * situation when later they want to make extensions to their tests that were using {@code
      server.shutdownNow();
 * a {@link MutableHandlerRegistry} for adding services. Prefer {@link GrpcCleanupRule} in new code.
import io.grpc.stub.AbstractStub;
import java.util.UUID;
      channel.shutdownNow();
import org.junit.rules.TestRule;
  @Override
public final class GrpcServerRule extends ExternalResource {

  }
 */
    } catch (InterruptedException e) {
  private Server server;
 * See the License for the specific language governing permissions and
    return serverName;
    }
 * <p>{@code GrpcServerRule} is useful for testing gRPC-based clients and services. However,
  public final Server getServer() {

 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
import io.grpc.ManagedChannel;
import io.grpc.inprocess.InProcessServerBuilder;
  }
 */


    checkState(serverName == null, "directExecutor() can only be called at the rule instantiation");
 *
    channel = channelBuilder.build();
 * You may obtain a copy of the License at
/**
   * Returns the underlying gRPC {@link Server} for this service.
    return serviceRegistry;
 *
    if (useDirectExecutor) {
    InProcessServerBuilder serverBuilder = InProcessServerBuilder.forName(serverName)
      channel.awaitTermination(1, TimeUnit.MINUTES);
 * {@code GrpcServerRule} is a JUnit {@link TestRule} that starts an in-process gRPC service with
      server = null;
 * limitations under the License.
  /**
    serverName = null;
    serviceRegistry = new MutableHandlerRegistry();
    serverName = UUID.randomUUID().toString();
import org.junit.rules.ExternalResource;
 * {@link ManagedChannel} provided by {@link GrpcServerRule#getChannel()}.

import io.grpc.ServerServiceDefinition;
 * GrpcServerRule}. Little benefit comes from proactively migrating existing code from {@code
   * Returns a {@link ManagedChannel} connected to this service.
  public final String getServerName() {
    serviceRegistry = null;

    return this;
 * <p>An {@link AbstractStub} can be created against this service by using the
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Returns the randomly generated server name for this service.
  protected void before() throws Throwable {
 * {@code GrpcCleanupRule} managing resource lifetimes.
 * Unless required by applicable law or agreed to in writing, software
    useDirectExecutor = true;
