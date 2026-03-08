    internalBuilder.setInboundParcelablePolicy(inboundParcelablePolicy);
   */

    return super.build();
 * See the License for the specific language governing permissions and
   * @param listenAddress an Android Service and binding Intent associated with this server.
 * Unless required by applicable law or agreed to in writing, software
  }
  }
public final class BinderServerBuilder extends ForwardingServerBuilder<BinderServerBuilder> {
  }
   */
    internalBuilder.setExecutorPool(serverImplBuilder.getExecutorPool());
 *
   *
      AndroidComponentAddress listenAddress, IBinderReceiver receiver) {
/** Builder for a server that services requests from an Android Service. */
  }
   * Creates a server builder that will listen for bindings to the specified address.

   */
  @Override
   * @param receiver an "out param" for the new {@link Server}'s listening {@link IBinder}
    serverImplBuilder.setStatsEnabled(false);
  /** Enable tracing using census. */

   * binderReceiver} upon {@link #build()}. Callers should return it from {@link
   * Service#onBind(Intent)} when the binding intent matches {@code listenAddress}.
import java.util.concurrent.ScheduledExecutorService;
   *
    // Since we install a final interceptor here, we need to ensure we're only built once.

  public static BinderServerBuilder forPort(int port) {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
/*
    serverImplBuilder.setTracingEnabled(true);
   * IBinderReceiver)}.
}
    serverImplBuilder.setTracingEnabled(false);
   *
        new FixedObjectPool<>(checkNotNull(scheduledExecutorService, "scheduledExecutorService")));
   * IBinder} in the {@link IBinderReceiver} passed to {@link #forAddress(AndroidComponentAddress,

    BinderTransportSecurity.installAuthInterceptor(this);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
   * <p>It's an optional parameter. If the user has not provided a scheduled executor service when
   *
  private BinderServerBuilder(
  public BinderServerBuilder useTransportSecurity(File certChain, File privateKey) {
    internalBuilder.setListenAddress(listenAddress);
      InboundParcelablePolicy inboundParcelablePolicy) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    // Disable stats and tracing by default.

              return server;

    return this;
      ScheduledExecutorService scheduledExecutorService) {
  public BinderServerBuilder securityPolicy(ServerSecurityPolicy securityPolicy) {
import static com.google.common.base.Preconditions.checkNotNull;
  /** Always fails. TLS is not supported in BinderServer. */
  public BinderServerBuilder scheduledExecutorService(
import java.io.File;
  public BinderServerBuilder enableTracing() {
    return new BinderServerBuilder(listenAddress, receiver);
  public BinderServerBuilder inboundParcelablePolicy(
   *

    internalBuilder.setServerSecurityPolicy(securityPolicy);
        new ServerImplBuilder(



   * <p>The listening {@link IBinder} associated with new {@link Server}s will be stored in {@code
 * You may obtain a copy of the License at
    throw new UnsupportedOperationException("TLS not supported in BinderServer");
import io.grpc.Server;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
  }
   * Provides a custom security policy.
    return serverImplBuilder;
 * you may not use this file except in compliance with the License.

  /** Sets the policy for inbound parcelable objects. */
    serverImplBuilder =
   * @return a new builder
   * Provides a custom scheduled executor service.
  /**
    isBuilt = true;

import com.google.errorprone.annotations.DoNotCall;
  /**
 * limitations under the License.
            streamTracerFactories -> {
 */
  private final BinderServer.Builder internalBuilder = new BinderServer.Builder();
   * Builds a {@link Server} according to this builder's parameters and stores its listening {@link
 * Copyright 2020 The gRPC Authors
  }
    return this;

 *
  @DoNotCall("Unsupported. Use forAddress() instead")

      AndroidComponentAddress listenAddress, IBinderReceiver binderReceiver) {
   * <p>This is optional. If the user has not provided a security policy, the server will default to
  }
   * @return the new Server
  /**
    checkState(!isBuilt, "BinderServerBuilder can only be used to build one server instance.");
   * only accepting calls from the same application UID.
import io.grpc.internal.ServerImplBuilder;
import android.app.Service;
              BinderServer server = internalBuilder.build();
  protected ServerBuilder<?> delegate() {
import android.os.IBinder;
    throw new UnsupportedOperationException("call forAddress() instead");
    // We install the security interceptor last, so it's closest to the transport.
  }
import io.grpc.ExperimentalApi;
  }
    serverImplBuilder.setStatsEnabled(true);
  public static BinderServerBuilder forAddress(
    return this;
   * the channel is built, the builder will use a static cached thread pool.
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
import io.grpc.internal.FixedObjectPool;
  @Override
  /** Enable stats collection using census. */
            });
 *
  }
   * @return this
  }
import io.grpc.binder.internal.BinderTransportSecurity;
import static com.google.common.base.Preconditions.checkState;
   *
   */
  /** Always fails. Call {@link #forAddress(AndroidComponentAddress, IBinderReceiver)} instead. */
import io.grpc.ForwardingServerBuilder;
    return this;
 * distributed under the License is distributed on an "AS IS" BASIS,
    internalBuilder.setExecutorServicePool(
  public BinderServerBuilder enableStats() {
              BinderInternal.setIBinder(binderReceiver, server.getHostBinder());
   * @return this

  private boolean isBuilt;
              internalBuilder.setStreamTracerFactories(streamTracerFactories);
import io.grpc.ServerBuilder;
package io.grpc.binder;
  @Override

  public Server build() {

  private final ServerImplBuilder serverImplBuilder;
import io.grpc.binder.internal.BinderServer;
    return this;
