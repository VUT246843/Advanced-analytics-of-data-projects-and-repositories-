      return this;

 * Copyright 2024 The gRPC Authors
    }
import io.grpc.Internal;
  public void close() {
  }
     *   <li>Waiting for the remote Service to be created and handle onBind().
    closed = true;
  private boolean closed;
    BindServiceFlags bindServiceFlags = BindServiceFlags.DEFAULTS;
    mainThreadExecutor =
  ScheduledExecutorService executorService;
 * See the License for the specific language governing permissions and
  }
      SocketAddress addr, ClientTransportOptions options, ChannelLogger channelLogger) {
import io.grpc.binder.BindServiceFlags;
  @Override
    }

 * Licensed under the Apache License, Version 2.0 (the "License");
  final ObjectPool<? extends Executor> offloadExecutorPool;

 *
      this.useLegacyAuthStrategy = useLegacyAuthStrategy;
        builder.mainThreadExecutor != null
    }

     *   <li>Exchanging handshake transactions according to the wire protocol.
      return this;
      return new BinderClientTransportFactory(this);

    /** Whether to check server addresses against the SecurityPolicy *before* binding to them. */
public final class BinderClientTransportFactory implements ClientTransportFactory {

      this.binderDecorator = checkNotNull(binderDecorator, "binderDecorator");
  @Override
    Context sourceContext;
import io.grpc.binder.AndroidComponentAddress;
    preAuthorizeServers = builder.preAuthorizeServers;
    if (closed) {
    public Builder setBinderDecorator(OneWayBinderProxy.Decorator binderDecorator) {
  }
  /** Allows fluent construction of ClientTransportFactory. */
      return this;
    executorService = scheduledExecutorPool.getObject();

    offloadExecutor = offloadExecutorPool.returnObject(offloadExecutor);
      this.preAuthorizeServers = preAuthorizeServers;
      return this;
    BinderChannelCredentials channelCredentials = BinderChannelCredentials.forDefault();

import io.grpc.internal.ClientTransportFactory;


import androidx.core.content.ContextCompat;

    return Collections.singleton(AndroidComponentAddress.class);
    public Context getSourceContext() {
    public Builder setReadyTimeoutMillis(long readyTimeoutMillis) {
    public Builder setMainThreadExecutor(Executor mainThreadExecutor) {
  public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
/** Creates new binder transports. */
    boolean useLegacyAuthStrategy = true; // TODO(jdcormie): Default to false.
    /**
     * </ul>

import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
  }
     */
import io.grpc.internal.ObjectPool;
import io.grpc.binder.InboundParcelablePolicy;
import io.grpc.binder.BinderChannelCredentials;
     * that gRPC features like <a
    scheduledExecutorPool = checkNotNull(builder.scheduledExecutorPool);
     * <p>Optional but enabled by default. Use a negative value to wait indefinitely.
  public SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds) {
     * href="https://github.com/grpc/grpc/blob/master/doc/load-balancing.md">load balancing</a> and
     *
      this.sourceContext = checkNotNull(sourceContext);
    readyTimeoutMillis = builder.readyTimeoutMillis;
  final Executor mainThreadExecutor;
    ObjectPool<? extends Executor> offloadExecutorPool;

      return this;
     * as expected despite certain edge cases that could otherwise stall the transport indefinitely.
      this.channelCredentials = checkNotNull(channelCredentials, "channelCredentials");

  public static final class Builder implements ClientTransportFactoryBuilder {
    public Builder setInboundParcelablePolicy(InboundParcelablePolicy inboundParcelablePolicy) {
      return this;
 *
  }
    // Optional.
    public Builder setBindServiceFlags(BindServiceFlags bindServiceFlags) {
     *
    channelCredentials = checkNotNull(builder.channelCredentials);
import io.grpc.internal.GrpcUtil;
     * <a href="https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md">fail-fast</a> work

    }
    bindServiceFlags = checkNotNull(builder.bindServiceFlags);
      this.bindServiceFlags = checkNotNull(bindServiceFlags, "bindServiceFlags");
    @Override
      this.inboundParcelablePolicy =
     *
  final Context sourceContext;
  @Override
    InboundParcelablePolicy inboundParcelablePolicy = InboundParcelablePolicy.DEFAULT;
    boolean preAuthorizeServers;
    /**
      return this;
    public Builder setSecurityPolicy(SecurityPolicy securityPolicy) {

import java.util.concurrent.ScheduledExecutorService;
    public Builder setChannelCredentials(BinderChannelCredentials channelCredentials) {
import java.util.concurrent.Executor;
    public Builder setScheduledExecutorPool(
     * Limits how long it can take to for a new transport to become ready after being started.
    public BinderClientTransportFactory buildClientTransportFactory() {
  final boolean useLegacyAuthStrategy;

    executorService = scheduledExecutorPool.returnObject(executorService);
import io.grpc.ChannelCredentials;
          checkNotNull(inboundParcelablePolicy, "inboundParcelablePolicy");
    binderDecorator = checkNotNull(builder.binderDecorator);
    long readyTimeoutMillis = 60_000;
  final SecurityPolicy securityPolicy;
    }

    public Builder setUseLegacyAuthStrategy(boolean useLegacyAuthStrategy) {
     *   <li>Evaluating a {@link SecurityPolicy} on both sides.
     * <p>This process currently includes:
      this.offloadExecutorPool = checkNotNull(offloadExecutorPool, "offloadExecutorPool");
import java.util.Collections;
 * you may not use this file except in compliance with the License.
     * Decorates both the "endpoint" and "server" binders, for fault injection.
    }
        ObjectPool<ScheduledExecutorService> scheduledExecutorPool) {
    }
  Executor offloadExecutor;
  private BinderClientTransportFactory(Builder builder) {
  final InboundParcelablePolicy inboundParcelablePolicy;
  final long readyTimeoutMillis;

import java.util.Collection;
    sourceContext = checkNotNull(builder.sourceContext);
    offloadExecutor = offloadExecutorPool.getObject();
    }
    }
    OneWayBinderProxy.Decorator binderDecorator = OneWayBinderProxy.IDENTITY_DECORATOR;
     * <p>Optional. If absent, these objects will go undecorated.
    public Builder setOffloadExecutorPool(ObjectPool<? extends Executor> offloadExecutorPool) {
import io.grpc.binder.SecurityPolicies;
      return this;
            ? builder.mainThreadExecutor
    offloadExecutorPool = checkNotNull(builder.offloadExecutorPool);
    inboundParcelablePolicy = checkNotNull(builder.inboundParcelablePolicy);
      return sourceContext;
  final boolean preAuthorizeServers; // TODO(jdcormie): Default to true.
/*
    useLegacyAuthStrategy = builder.useLegacyAuthStrategy;
@Internal
     */
    }
    Executor mainThreadExecutor; // Default filled-in at build time once sourceContext is decided.
}

    public Builder setPreAuthorizeServers(boolean preAuthorizeServers) {
import io.grpc.internal.SharedResourcePool;
     *   <li>Waiting for Android to create the server process.
  final BinderChannelCredentials channelCredentials;
  final OneWayBinderProxy.Decorator binderDecorator;
import static com.google.common.base.Preconditions.checkNotNull;
      return this;

 * distributed under the License is distributed on an "AS IS" BASIS,
      this.scheduledExecutorPool = checkNotNull(scheduledExecutorPool, "scheduledExecutorPool");
import io.grpc.binder.SecurityPolicy;
     *
            : ContextCompat.getMainExecutor(sourceContext);
    }

      throw new IllegalStateException("The transport factory is closed.");
import java.net.SocketAddress;

      return this;

      this.mainThreadExecutor = checkNotNull(mainThreadExecutor, "mainThreadExecutor");
    // Required.
  public ScheduledExecutorService getScheduledExecutorService() {
 * You may obtain a copy of the License at
 * limitations under the License.
package io.grpc.binder.internal;

     *   <li>Creating an Android binding.
    ObjectPool<ScheduledExecutorService> scheduledExecutorPool =
import io.grpc.ChannelLogger;
  }
    SecurityPolicy securityPolicy = SecurityPolicies.internalOnly();
    }

     * <ul>
  public BinderClientTransport newClientTransport(
        SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);
    return executorService;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
     * <p>This setting doesn't change the need for deadlines at the call level. It merely ensures
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return null;
    /** Specifies which version of the client handshake to use. */
  final BindServiceFlags bindServiceFlags;
      return this;
    }

 * Unless required by applicable law or agreed to in writing, software
      this.readyTimeoutMillis = readyTimeoutMillis;
      return this;
  }
 *
  final ObjectPool<ScheduledExecutorService> scheduledExecutorPool;
    securityPolicy = checkNotNull(builder.securityPolicy);
     *
  @Override
      this.securityPolicy = checkNotNull(securityPolicy, "securityPolicy");
    public Builder setSourceContext(Context sourceContext) {
    return new BinderClientTransport(this, (AndroidComponentAddress) addr, options);
    }
 */
    }
import android.content.Context;
