  }
   */
import java.util.concurrent.Executor;
import io.grpc.ServerInterceptor;
import java.util.Collections;
  CallTracer.Factory callTracerFactory = CallTracer.getDefaultFactory();
    return this;
  ObjectPool<? extends Executor> executorPool = DEFAULT_EXECUTOR_POOL;

  public interface ClientTransportServersBuilder {
      } catch (InvocationTargetException e) {
                boolean.class);
   * is meant for Transport implementors and should not be used by normal users.
    this.executorSupplier = checkNotNull(executorSupplier);
  final InternalHandlerRegistry.Builder registryBuilder =
        Context.ROOT);
  }

    return this;
        log.log(Level.FINE, "Unable to apply census stats", e);
    throw new UnsupportedOperationException("TLS not supported in ServerImplBuilder");

import io.grpc.Context;
  private final ClientTransportServersBuilder clientTransportServersBuilder;
  }
  DecompressorRegistry decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
        log.log(Level.FINE, "Unable to apply census stats", e);
        log.log(Level.FINE, "Unable to apply census stats", e);
   * Disable or enable tracing features.  Enabled by default.
  }

  HandlerRegistry fallbackRegistry = DEFAULT_FALLBACK_REGISTRY;
package io.grpc.internal;
    if (statsEnabled) {
  private final List<ServerStreamTracer.Factory> streamTracerFactories = new ArrayList<>();
      } catch (NoSuchMethodException e) {
  @Override
      } catch (InvocationTargetException e) {
  @VisibleForTesting
  public ServerImplBuilder addTransportFilter(ServerTransportFilter filter) {

      }
  public void setDeadlineTicker(Deadline.Ticker ticker) {
  @Override
    this.compressorRegistry = registry != null ? registry : DEFAULT_COMPRESSOR_REGISTRY;

  private static final HandlerRegistry DEFAULT_FALLBACK_REGISTRY = new DefaultFallbackRegistry();
   */
    // TODO(dnvindhya): Move configurator to all the individual builders
    return this;
 * Copyright 2020 The gRPC Authors
  @Override
  public ServerImplBuilder executor(@Nullable Executor executor) {
import io.grpc.ServerCallExecutorSupplier;
      CompressorRegistry.getDefaultInstance();
 *
    @Override
      if (censusStatsTracerFactory != null) {
    InternalConfiguratorRegistry.configureServerBuilder(this);
 *

    }
                    null,

      } catch (NoSuchMethodException e) {
      return streamTracerFactories;
 *
  @Nullable BinaryLog binlog;
import io.grpc.BindableService;
        // Replace these separate catch statements with multicatch when Android min-API >= 19

  CompressorRegistry compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
  /**
  }
        List<? extends ServerStreamTracer.Factory> streamTracerFactories);
        "ClientTransportServersBuilder is required, use a constructor");
        clientTransportServersBuilder.buildClientTransportServers(getTracerFactories()),
   */
    }
    recordRealTimeMetrics = value;
 * Unless required by applicable law or agreed to in writing, software
    return this;
      try {
   * #setStatsEnabled} is set to true.  Enabled by default.
 * you may not use this file except in compliance with the License.
  @Override
    return this.executorPool;

  @Override
    return this;
  @Override
                boolean.class,

 */
import io.grpc.ServerStreamTracer;
                .invoke(
        tracerFactories.add(censusStatsTracerFactory);
   * Returns the internal ExecutorPool for offloading tasks.
   */
    recordFinishedRpcs = value;

      }
  private static final long DEFAULT_HANDSHAKE_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(120);
 * See the License for the specific language governing permissions and
  public ServerImplBuilder directExecutor() {
  }
import static com.google.common.base.Preconditions.checkNotNull;

    return Collections.unmodifiableList(tracerFactories);
                "getServerStreamTracerFactory",
    return this;
  public ServerImplBuilder addService(ServerServiceDefinition service) {
  }
   * Disable or enable stats recording for RPC upstarts.  Effective only if {@link
   * #setStatsEnabled} is set to true.  Enabled by default.
  public ServerImplBuilder addStreamTracerFactory(ServerStreamTracer.Factory factory) {
   */
            (ServerStreamTracer.Factory) getServerStreamTracerFactoryMethod.invoke(null);
        log.log(Level.FINE, "Unable to apply census stats", e);
 * You may obtain a copy of the License at
        log.log(Level.FINE, "Unable to apply census stats", e);
        Class<?> censusStatsAccessor =
   * Disable or enable real-time metrics recording.  Effective only if {@link #setStatsEnabled} is
      return null;
import javax.annotation.Nullable;
    ArrayList<ServerStreamTracer.Factory> tracerFactories = new ArrayList<>();
   * set to true.  Disabled by default.
                    recordRealTimeMetrics);
        log.log(Level.FINE, "Unable to apply census stats", e);
import java.lang.reflect.Method;
  public Server build() {
  public ServerImplBuilder(ClientTransportServersBuilder clientTransportServersBuilder) {
    this.handshakeTimeoutMillis = checkNotNull(unit, "unit").toMillis(timeout);
import io.grpc.DecompressorRegistry;
  }
/*
  @Override
  private static final class DefaultFallbackRegistry extends HandlerRegistry {
   */
        Class<?> censusTracingAccessor =
  /**
    return executor(MoreExecutors.directExecutor());
    this.statsEnabled = value;
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Nullable
  @Override
  public static ServerBuilder<?> forPort(int port) {
    this.executorPool = executor != null ? new FixedObjectPool<>(executor) : DEFAULT_EXECUTOR_POOL;

  }
   * Disable or enable stats recording for RPC completions.  Effective only if {@link
    this.fallbackRegistry = registry != null ? registry : DEFAULT_FALLBACK_REGISTRY;
import io.grpc.InternalConfiguratorRegistry;
    checkArgument(timeout > 0, "handshake timeout is %s, but must be positive", timeout);
        String methodName, @Nullable String authority) {
      } catch (IllegalAccessException e) {
  /**
import io.grpc.Deadline;
    recordStartedRpcs = value;
            Class.forName("io.grpc.census.InternalCensusTracingAccessor");
  // defaults
  public void setStatsRecordStartedRpcs(boolean value) {
  @Override
  @Override
import java.io.File;
        // Replace these separate catch statements with multicatch when Android min-API >= 19
  InternalChannelz channelz = InternalChannelz.instance();
import static com.google.common.base.Preconditions.checkArgument;
   * Sets a custom deadline ticker.  This should only be called from InProcessServerBuilder.
      } catch (ClassNotFoundException e) {

  }
  private boolean tracingEnabled = true;
      try {
    return new ServerImpl(this,
      ServerStreamTracer.Factory tracingStreamTracerFactory = null;
}
  }
      new InternalHandlerRegistry.Builder();
  private static final ObjectPool<? extends Executor> DEFAULT_EXECUTOR_POOL =
  public void setStatsEnabled(boolean value) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.concurrent.TimeUnit;
    transportFilters.add(checkNotNull(filter, "filter"));
    return this;
import io.grpc.BinaryLog;
                    recordFinishedRpcs,
import java.util.ArrayList;
    if (tracingEnabled) {
  private boolean recordStartedRpcs = true;
        tracingStreamTracerFactory =
  public ServerImplBuilder intercept(ServerInterceptor interceptor) {
  // mutable state
  @Override
        "clientTransportServersBuilder");

    interceptors.add(checkNotNull(interceptor, "interceptor"));
  public ServerImplBuilder handshakeTimeout(long timeout, TimeUnit unit) {

  public ServerImplBuilder setBinaryLog(@Nullable BinaryLog binaryLog) {
      } catch (ClassNotFoundException e) {
        censusStatsTracerFactory =
    throw new UnsupportedOperationException(
  }
    this.clientTransportServersBuilder = checkNotNull(clientTransportServersBuilder,
  /**
    streamTracerFactories.add(checkNotNull(factory, "factory"));
  }
    registryBuilder.addService(checkNotNull(service, "service"));
  /**
 */
  }
  public ServerImplBuilder compressorRegistry(@Nullable CompressorRegistry registry) {
import com.google.common.annotations.VisibleForTesting;
    tracerFactories.trimToSize();
  public ServerImplBuilder addService(BindableService bindableService) {
  @Nullable
    return this;
import io.grpc.ServerTransportFilter;
 * limitations under the License.
 * Default builder for {@link io.grpc.Server} instances, for usage in Transport implementations.
      ServerStreamTracer.Factory censusStatsTracerFactory = null;

    tracerFactories.addAll(streamTracerFactories);
  @Override
  public ServerImplBuilder callExecutor(ServerCallExecutorSupplier executorSupplier) {
            censusTracingAccessor.getDeclaredMethod("getServerStreamTracerFactory");


   * An interface to provide transport specific information for the server. This method

    tracingEnabled = value;
  private boolean statsEnabled = true;
import io.grpc.ServerBuilder;
    return addService(checkNotNull(bindableService, "bindableService").bindService());
import java.util.List;
  public void setStatsRecordFinishedRpcs(boolean value) {
    }
    this.binlog = binaryLog;
    boolean disableImplicitCensus = InternalConfiguratorRegistry.wasSetConfiguratorsCalled();
  }
      }
   */
        Method getServerStreamTracerFactoryMethod =
  private static final CompressorRegistry DEFAULT_COMPRESSOR_REGISTRY =


      SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);
  ServerCallExecutorSupplier executorSupplier;
   * Disable or enable stats features.  Enabled by default.
      }
import java.util.logging.Logger;
  }
    public ServerMethodDefinition<?, ?> lookupMethod(
  private boolean recordRealTimeMetrics = false;
        Method getServerStreamTracerFactoryMethod =
  /**
  private static final DecompressorRegistry DEFAULT_DECOMPRESSOR_REGISTRY =

   */
        log.log(Level.FINE, "Unable to apply census stats", e);
  List<? extends ServerStreamTracer.Factory> getTracerFactories() {
  @Override
  public ObjectPool<? extends Executor> getExecutorPool() {
  /**

 *     http://www.apache.org/licenses/LICENSE-2.0
  public void setTracingEnabled(boolean value) {
  Deadline.Ticker ticker = Deadline.getSystemTicker();
    this.ticker = checkNotNull(ticker, "ticker");

import com.google.common.util.concurrent.MoreExecutors;
  public InternalChannelz getChannelz() {

    return this;
import io.grpc.Server;
  }
    this.decompressorRegistry = registry != null ? registry : DEFAULT_DECOMPRESSOR_REGISTRY;
      if (tracingStreamTracerFactory != null) {
            Class.forName("io.grpc.census.InternalCensusStatsAccessor");

    }
  long handshakeTimeoutMillis = DEFAULT_HANDSHAKE_TIMEOUT_MILLIS;
  final List<ServerInterceptor> interceptors = new ArrayList<>();
  public ServerImplBuilder useTransportSecurity(File certChain, File privateKey) {
  }
  /**


import io.grpc.ServerMethodDefinition;

    return this;
/**
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
  private static final Logger log = Logger.getLogger(ServerImplBuilder.class.getName());
  @DoNotCall("ClientTransportServersBuilder is required, use a constructor")
  final List<ServerTransportFilter> transportFilters = new ArrayList<>();
  }
  }
  }
  public ServerImplBuilder fallbackHandlerRegistry(@Nullable HandlerRegistry registry) {
    return this;
  }
  }
  /**
    if (disableImplicitCensus) {
      DecompressorRegistry.getDefaultInstance();
  }
  public ServerImplBuilder decompressorRegistry(@Nullable DecompressorRegistry registry) {
  }
    }
                boolean.class,
import io.grpc.CompressorRegistry;
      return Collections.emptyList();
      } catch (IllegalAccessException e) {
import com.google.errorprone.annotations.DoNotCall;
public final class ServerImplBuilder extends ServerBuilder<ServerImplBuilder> {
   * Creates a new server builder with given transport servers provider.
  public void setStatsRecordRealTimeMetrics(boolean value) {
  }
import io.grpc.HandlerRegistry;
import io.grpc.ServerServiceDefinition;
    return channelz;
  }

        log.log(Level.FINE, "Unable to apply census stats", e);
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            (ServerStreamTracer.Factory) getServerStreamTracerFactoryMethod
  @Override
  private boolean recordFinishedRpcs = true;
    InternalServer buildClientTransportServers(
  }
import io.grpc.InternalChannelz;
    public List<ServerServiceDefinition> getServices() {
            censusStatsAccessor.getDeclaredMethod(
                    recordStartedRpcs,


   */

    @Override
        tracerFactories.add(tracingStreamTracerFactory);

