import io.grpc.ProxyDetector;

import java.util.ArrayList;
  @Override
        }

import io.grpc.DecompressorRegistry;
  NameResolverRegistry nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
      this.nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
        parsedList.add(checkListEntryTypes((List<?>) value));
  public static class UnsupportedClientTransportFactoryBuilder implements
  public ManagedChannelImplBuilder decompressorRegistry(DecompressorRegistry registry) {
              .setHost("")
import java.util.LinkedHashMap;
    return GrpcUtil.checkAuthority(authority);
  }
  @Deprecated
import java.net.URISyntaxException;
      // scheme from the registry.
  /** Disable the check whether the authority is valid. */
    this.clientTransportFactoryBuilder = checkNotNull(clientTransportFactoryBuilder,
  @Override
  public void setStatsRecordRealTimeMetrics(boolean value) {
    if (registry != null) {
  /**
  boolean lookUpServiceConfig = true;
  }
  @VisibleForTesting
    if (nameResolverCustomArgs == null) {
  static ResolvedNameResolver getNameResolverProviderRfc3986(
  }

  private boolean recordRealTimeMetrics = false;

   */
    }
    }
  }
            provider.getProducedSocketAddressTypes();
    if (provider == null && !URI_PATTERN.matcher(target).matches()) {

  public ManagedChannelImplBuilder intercept(ClientInterceptor... interceptors) {
      if (value == null) {
  /**
                null,
  ProxyDetector proxyDetector;
  }
    return Collections.unmodifiableMap(parsedMap);
    NameResolverProvider provider = null;
            : getNameResolverProvider(target, nameResolverRegistry);
   * An idle timeout larger than this would disable idle mode.
    } catch (ClassNotFoundException e) {
      this.provider = checkNotNull(provider, "provider");
  public ManagedChannelImplBuilder executor(Executor executor) {
  }
   */
        parsedList.add(value);
  ObjectPool<? extends Executor> executorPool = DEFAULT_EXECUTOR_POOL;
  }
    if (provider == null) {
  }
        Method getClientInterceptroMethod =
    }
import static com.google.common.base.Preconditions.checkArgument;
import io.grpc.ManagedChannel;
  String userAgent;
  public void setStatsRecordFinishedRpcs(boolean value) {
    return this;
  // Matching this pattern means the target string is a URI target or at least intended to be one.
  @Override
    // during build().
        "clientTransportFactoryBuilder");
        parsedMap.put(key, checkListEntryTypes((List<?>) value));
        parsedList.add(value);
  /**
        parsedMap.put(key, value);
                recordStartedRpcs,
  @VisibleForTesting

      this.nameResolverRegistry = reg;

        clientTransportFactoryBuilder.buildClientTransportFactory();
    public ClientTransportFactory buildClientTransportFactory() {
  private static final DecompressorRegistry DEFAULT_DECOMPRESSOR_REGISTRY =

    // "dns:///".
      this.compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
import static com.google.common.base.Preconditions.checkNotNull;
    if (registry != null) {
   * Disable or enable stats features. Enabled by default.
    }
   */
  }
    checkArgument(bytes > 0L, "per RPC buffer limit must be positive");
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
  private static final long DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES = 1L << 24;  // 16M


      }
                      StatusOr.fromValue(
          Uri.newBuilder()

      return new URI(DIRECT_ADDRESS_SCHEME, "", "/" + address, null).toString();
  private final ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider;
    }
    }
    return this;

  @Nullable
    return this;
      } else if (value instanceof Boolean) {

import static io.grpc.internal.UriWrapper.wrap;
    int getDefaultPort();
import java.net.URI;
        "directServerAddress is set (%s), which forbids the use of load-balancing policy",
    } else {
    recordRetryMetrics = value;
  @VisibleForTesting
          throw new IllegalArgumentException(
    recordFinishedRpcs = value;

    }
  private static final Logger log = Logger.getLogger(ManagedChannelImplBuilder.class.getName());
import javax.annotation.Nullable;
        log.log(Level.FINE, "Unable to apply census stats", e);
  /**
  }
      this.factory = checkNotNull(factory, "factory");
  }
import java.util.concurrent.TimeUnit;
        // First interceptor runs last (see ClientInterceptors.intercept()), so that no
    this.maxTraceEvents = maxTraceEvents;
  }
  private boolean recordFinishedRpcs = true;
        this,
    } catch (NoSuchMethodException e) {
  }

      }

      @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
        effectiveInterceptors.add(0, tracingInterceptor);
      SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);

import io.grpc.InternalChannelz;
    if (channelBuilderDefaultPortProvider != null) {

    return this;
      return null;
  @Override
import io.grpc.ClientInterceptor;
      targetUri =
  }
  }
   * default implementation returns {@link GrpcUtil#DEFAULT_PORT_SSL}.
  public ManagedChannelImplBuilder idleTimeout(long value, TimeUnit unit) {
    return effectiveInterceptors;
        parsedMap.put(key, checkMapEntryTypes((Map<?, ?>) value));
      if (resolverFactory instanceof NameResolverProvider) {
  public static final class FixedPortProvider implements ChannelBuilderDefaultPortProvider {
  int maxHedgedAttempts = 5;
  public ManagedChannelImplBuilder(SocketAddress directServerAddress, String authority,
              .setScheme(nameResolverRegistry.getDefaultScheme())
  }
    } else {
      ClientTransportFactoryBuilder clientTransportFactoryBuilder,
                + "', which is not supported");

    final InterceptorFactory factory;

  public ManagedChannelImplBuilder offloadExecutor(Executor executor) {
  @Override
   * io.grpc.NameResolver}-compliant URI, or an authority string. Transport implementors must
  public void setStatsEnabled(boolean value) {
 * See the License for the specific language governing permissions and
   * Disable or enable real-time metrics recording.  Effective only if {@link #setStatsEnabled} is
        directServerAddress);

  }
import java.util.List;
    @Override

      // It doesn't look like a URI target. Maybe it's an authority string. Try with the default
  }

  }
    checkArgument(bytes > 0L, "retry buffer size must be positive");
   * Creates a new managed channel builder with a target string, which can be either a valid {@link
    return new ResolvedNameResolver(wrap(targetUri), provider);
  }
    }
  /**
    this.interceptors.add(new InterceptorFactoryWrapper(factory));
  private static final CompressorRegistry DEFAULT_COMPRESSOR_REGISTRY =
    }
              boolean.class,
 *
    } else {
  }
      DecompressorRegistry.getDefaultInstance();
    for (Object value : list) {
   * #setStatsEnabled} is set to true.  Enabled by default.
    try {
    return this;
   */
      try {


    }

      } else {
      ClientInterceptor statsInterceptor = null;
    return executor(MoreExecutors.directExecutor());
      } else if (value instanceof Map) {
    this.interceptors.addAll(interceptors);
      // Can happen with ip addresses like "[::1]:1234" or 127.0.0.1:1234.
        log.log(Level.FINE, "Unable to apply census stats", e);
    final SocketAddress address;
        reg.register((NameResolverProvider) resolverFactory);
        authority));
      }

    protected int priority() {
        Class<?> censusTracingAccessor =
      checkArgument(
  /**
  public ManagedChannelImplBuilder directExecutor() {
          target, uriSyntaxErrors.length() > 0 ? " (" + uriSyntaxErrors + ")" : ""));
        log.log(Level.FINE, "Unable to apply census stats", e);
        }
        interceptor = factory.newInterceptor(computedTarget);


  /**
        parsedList.add(checkMapEntryTypes((Map<?, ?>) value));
  }
    @Override

   *     creating derivative channels.
import com.google.common.annotations.VisibleForTesting;
      @Nullable ChannelCredentials channelCreds, @Nullable CallCredentials callCreds,
  @Override
import io.grpc.MethodDescriptor;
        @Override
   */

   * An idle timeout smaller than this would be capped to it.
      }
        parsedList.add(null);

    this.target = checkNotNull(target, "target");
  @Nullable
    } else {

import io.grpc.InternalConfiguratorRegistry;
    }
import com.google.common.base.Preconditions;
  @VisibleForTesting
   * custom channel default port provider.

    }
    this(target, null, null, clientTransportFactoryBuilder, channelBuilderDefaultPortProvider);
   * io.grpc.NameResolver} for use in cases where the target string doesn't include a port. The
    return this;
    recordRealTimeMetrics = value;
      ClientTransportFactoryBuilder clientTransportFactoryBuilder,
    return this;

    for (Map.Entry<?, ?> entry : map.entrySet()) {
   * 
      } else if (value instanceof List) {

        getEffectiveInterceptors(resolvedResolver.targetUri.toString()),

      };
import io.grpc.ClientTransportFilter;
    if (statsEnabled) {
      provider = nameResolverRegistry.getProviderForScheme(targetUri.getScheme());

  public <X> ManagedChannelImplBuilder setNameResolverArg(NameResolver.Args.Key<X> key, X value) {
    this.binlog = binlog;
    // Finding a NameResolver. Try using the target string as the URI. If that fails, try prepending
      if (value == null) {
              .build();
    return channelBuilderDefaultPortProvider.getDefaultPort();
  }
    }
import io.grpc.Uri;


        log.log(Level.FINE, "Unable to apply census stats", e);

    return this;
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Enable previously disabled authority check. */
              .setPath("/" + target)
  static {
  }
    return this;
  @Override
   * custom channel default port provider.
 * You may obtain a copy of the License at
      effectiveInterceptors.add(interceptor);
 * you may not use this file except in compliance with the License.
    return new ManagedChannelOrphanWrapper(new ManagedChannelImpl(
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    this.maxHedgedAttempts = maxHedgedAttempts;
   * An interface for Transport implementors to provide a default port to {@link
  long perRpcBufferLimit = DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES;
   */
  /**
   * #setStatsEnabled} is set to true.  Enabled by default.
  static String makeTargetStringForDirectAddress(SocketAddress address) {
    resolvedResolver.checkAddressTypes(clientTransportFactory.getSupportedSocketAddressTypes());
        clientTransportFactory,
    }
    if (nameResolverCustomArgs != null) {
          "Could not find a NameResolverProvider for %s%s",
    public final NameResolverProvider provider;
    this.defaultLbPolicy = policy;
    authorityCheckerDisabled = false;
        throw new IllegalArgumentException(


   * include a port. The default implementation returns {@link GrpcUtil#DEFAULT_PORT_SSL}.
          censusStatsAccessor.getDeclaredMethod(
  boolean retryEnabled = true;
  @Nullable
import io.grpc.CompressorRegistry;
  @Override
      } else if (value instanceof String) {
  @Override
    InternalConfiguratorRegistry.configureChannelBuilder(this);

   * Creates a new managed channel builder with the given server address, authority string of the
    NameResolverRegistry reg = new NameResolverRegistry();
   * Returns a target string for the SocketAddress. It is only used as a placeholder, because
    ClientTransportFactory clientTransportFactory =
  public ManagedChannelImplBuilder disableCheckAuthority() {
      String target, NameResolverRegistry nameResolverRegistry) {
    private final int port;
  /**
    if (unit.toDays(value) >= IDLE_MODE_MAX_TIMEOUT_DAYS) {

  public ManagedChannelImplBuilder addTransportFilter(ClientTransportFilter hook) {
        try {
      this.channelBuilderDefaultPortProvider = channelBuilderDefaultPortProvider;
      this.offloadExecutorPool = new FixedObjectPool<>(executor);

  @Nullable
 * limitations under the License.
  @Nullable
  }
    Uri targetUri = null;


                  .build());
    public final UriWrapper targetUri;
              ResolutionResult.newBuilder()
import java.util.concurrent.Executor;
              boolean.class,
    authorityCheckerDisabled = true;
   * Returns a default port to {@link NameResolver} for use in cases where the target string doesn't
    }
  }
    this.maxRetryAttempts = maxRetryAttempts;
        @Override
    }
import io.grpc.MetricSink;
  static final Pattern URI_PATTERN = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
      this.channelBuilderDefaultPortProvider = channelBuilderDefaultPortProvider;

        resolvedResolver.targetUri,
  long idleTimeoutMillis = IDLE_MODE_DEFAULT_TIMEOUT_MILLIS;
        parsedMap.put(key, value);
        GrpcUtil.STOPWATCH_SUPPLIER,
      throw new RuntimeException(e);

                + "', which is not supported");
import java.util.Map;
    this.clientTransportFactoryBuilder = checkNotNull(clientTransportFactoryBuilder,
    return this;
    // TODO(dnvindhya): Move configurator to all the individual builders
  }
    defaultServiceConfig = checkMapEntryTypes(serviceConfig);
  private final List<ClientInterceptor> interceptors = new ArrayList<>();
          "The key of the entry '%s' is not of String type", entry);

   * Disable or enable tracing features.  Enabled by default.
   * Creates a new managed channel builder with a target string, which can be either a valid {@link
    StringBuilder uriSyntaxErrors = new StringBuilder();
  public ManagedChannelImplBuilder intercept(List<ClientInterceptor> interceptors) {

    if (provider == null) {
      log.log(Level.FINE, "Unable to apply census stats", e);
    } catch (URISyntaxException e) {
      }
      // For "localhost:8080" this would likely cause provider to be null, because "localhost" is
        Collection<Class<? extends SocketAddress>> channelTransportSocketAddressTypes) {
import java.lang.reflect.Method;
    URI targetUri = null;

  }

  String authorityOverride;
        Collection<Class<? extends SocketAddress>> nameResolverSocketAddressTypes =
        }
  int maxTraceEvents;
  public ManagedChannelImplBuilder maxRetryAttempts(int maxRetryAttempts) {
  public ObjectPool<? extends Executor> getOffloadExecutorPool() {
        directServerAddress);
   * DirectAddressNameResolverProvider will not actually try to use it. However, it must be a valid
      uriSyntaxErrors.append(e.getMessage());
  private boolean tracingEnabled = true;
      } catch (IllegalAccessException e) {
  // Temporarily disable retry when stats or tracing is enabled to avoid breakage, until we know
  @Override
    } else {
      targetUri = new URI(target);
    public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
    Preconditions.checkState(directServerAddress == null,
  }

  private static final class ManagedChannelDefaultPortProvider implements
  @Override
    retryEnabled = false;
  }
    }
  }
        "ClientTransportFactoryBuilder is required, use a constructor");
  }
                          Collections.singletonList(new EquivalentAddressGroup(address))))
   * Returns the internal offload executor pool for offloading tasks.
      if (interceptor instanceof InterceptorFactoryWrapper) {
        channelBuilderDefaultPortProvider);

  static class ResolvedNameResolver {
              "Could not find a NameResolverProvider for %s%s",
    return this;
      this.idleTimeoutMillis = Math.max(unit.toMillis(value), IDLE_MODE_MIN_TIMEOUT_MILLIS);


    reg.register(new DirectAddressNameResolverProvider(directServerAddress,
    // TODO(notcarl): use real parsing
  @VisibleForTesting

        reg.register(new NameResolverFactoryToProviderFacade(resolverFactory));
    Preconditions.checkState(directServerAddress == null,
    // Not using ImmutableMap.Builder because of extra guava dependency for Android.
  }

  /**
    transportFilters.add(checkNotNull(hook, "transport filter"));
  public void setStatsRecordStartedRpcs(boolean value) {

  // A URI target must be an absolute hierarchical URI.
  @Override
        @Override
      // scheme from the registry.
  }
              boolean.class);
    // We convert to the largest unit to avoid overflow
  public ManagedChannelImplBuilder perRpcBufferLimit(long bytes) {
  public ManagedChannelImplBuilder userAgent(@Nullable String userAgent) {
  private boolean recordRetryMetrics = true;
  }
  @Override
  final String target;
    return this;
   */
    Map<String, Object> parsedMap = new LinkedHashMap<>();
      }
 */
            ? getNameResolverProviderRfc3986(target, nameResolverRegistry)
    }
  public ManagedChannelImplBuilder enableRetry() {

    return new ResolvedNameResolver(wrap(targetUri), provider);

  }
      return producedSocketAddressTypes;
      ClientInterceptor tracingInterceptor = null;
      this.offloadExecutorPool = DEFAULT_EXECUTOR_POOL;
  @Override
      if (channelTransportSocketAddressTypes != null) {
/*
    return this;
    this.directServerAddress = directServerAddress;

        } catch (InvocationTargetException e) {
   */
    return Collections.unmodifiableList(parsedList);

    this.authorityOverride = checkAuthority(authority);
  int maxRetryAttempts = 5;
              target, uriSyntaxErrors.length() > 0 ? " (" + uriSyntaxErrors + ")" : ""));
import io.grpc.NameResolverRegistry;
    }
      } else if (value instanceof Double) {
    }

    return this;
import io.grpc.ChannelCredentials;
                  .setAttributes(Attributes.EMPTY)
   *
  }
        public void shutdown() {}
    // TODO(dnvindhya): Move configurator to all the individual builders
  }
    if (resolverFactory != null) {
  long retryBufferSize = DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES;
  @Override
      ChannelBuilderDefaultPortProvider {
    if (targetUri != null) {
        InternalFeatureFlags.getRfc3986UrisEnabled()

import io.grpc.EquivalentAddressGroup;
        // other interceptor can override the tracer factory we set in CallOptions.
    try {
   * Disable or enable stats recording for RPC upstarts.  Effective only if {@link

  

        parsedList.add(value);
      provider = nameResolverRegistry.getProviderForScheme(targetUri.getScheme());
  private boolean statsEnabled = true;
    statsEnabled = value;
      return GrpcUtil.DEFAULT_PORT_SSL;
  String defaultLbPolicy = GrpcUtil.DEFAULT_LB_POLICY;
      return new NameResolver() {
  }
    this.callCredentials = callCreds;
      throw new IllegalArgumentException(String.format(
   */
  public ManagedChannelImplBuilder(SocketAddress directServerAddress, String authority,
 *
  List<MetricSink> metricSinks = new ArrayList<>();
    public FixedPortProvider(int port) {
      this.targetUri = checkNotNull(targetUri, "targetUri");
  @Override
        public void start(Listener2 listener) {
   * provide client transport factory builder, and may set custom channel default port provider.
        parsedMap.put(key, value);
  @Override
  BinaryLog binlog;
    return intercept(Arrays.asList(interceptors));

    }


    public ResolvedNameResolver(UriWrapper targetUri, NameResolverProvider provider) {
      Class<?> censusStatsAccessor =
import java.lang.reflect.InvocationTargetException;
      } else if (value instanceof List) {
  public ManagedChannelImplBuilder disableServiceConfigLookUp() {
   *
      // This disables idle mode

  final CallCredentials callCredentials;
      } else if (value instanceof Map) {
  @Nullable
   * Verifies the authority is valid.
  public static ManagedChannelBuilder<?> forAddress(String name, int port) {
    }
 * Copyright 2020 The gRPC Authors
      if (GET_CLIENT_INTERCEPTOR_METHOD != null) {
    return this;

    Method getClientInterceptorMethod = null;
      }
import io.grpc.ManagedChannelBuilder;
import com.google.common.util.concurrent.MoreExecutors;

  Map<String, ?> defaultServiceConfig;
      // parsed as the scheme. Will hit the next case and try "dns:///localhost:8080".
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
        throw new IllegalArgumentException(
   * @param channelCreds The ChannelCredentials provided by the user. These may be used when
      this.executorPool = new FixedObjectPool<>(executor);
  final List<ClientTransportFilter> transportFilters = new ArrayList<>();
    if (channelBuilderDefaultPortProvider != null) {

   */
    ClientTransportFactory buildClientTransportFactory();
  }
      } else {
    return this.offloadExecutorPool;

import java.util.regex.Pattern;
    public String getDefaultScheme() {
    public NameResolver newNameResolver(URI notUsedUri, NameResolver.Args args) {
    StringBuilder uriSyntaxErrors = new StringBuilder();
  private static final class InterceptorFactoryWrapper implements ClientInterceptor {
import java.util.logging.Logger;
import java.net.SocketAddress;
import io.grpc.Channel;
    checkArgument(value > 0, "idle timeout is %s, but must be positive", value);
   * Creates a new managed channel builder with the given server address, authority string of the
    if (map == null) {

  }
  public ManagedChannelImplBuilder proxyDetector(@Nullable ProxyDetector proxyDetector) {
  /**
   */
      ClientTransportFactoryBuilder clientTransportFactoryBuilder,
        // Should not be possible.
import java.util.Arrays;
    public int getDefaultPort() {
    this.proxyDetector = proxyDetector;
   *     creating derivative channels.
  @DoNotCall("ClientTransportFactoryBuilder is required, use a constructor")
        } catch (IllegalAccessException e) {
    }
      provider = nameResolverRegistry.getProviderForScheme(targetUri.getScheme());
        new ExponentialBackoffPolicy.Provider(),
    }

    return this;
      } catch (NoSuchMethodException e) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public static ManagedChannelBuilder<?> forTarget(String target) {
    if (tracingEnabled) {
    } else {
    return this;
        InterceptorFactory factory = ((InterceptorFactoryWrapper) interceptor).factory;
   */
        parsedMap.put(key, null);
   * appropriate for the channel.
  public void setStatsRecordRetryMetrics(boolean value) {
                  "Address types of NameResolver '%s' for '%s' not supported by transport",

  IdentityHashMap<NameResolver.Args.Key<?>, Object> nameResolverCustomArgs;
        "clientTransportFactoryBuilder");
          String.format(
                  provider.getDefaultScheme(), targetUri));

  @DoNotCall("ClientTransportFactoryBuilder is required, use a constructor")
    }
    InternalConfiguratorRegistry.configureChannelBuilder(this);
  /**
      this.compressorRegistry = registry;
      // It should not happen.
    return this;
  private static final String DIRECT_ADDRESS_SCHEME = "directaddress";
      } else if (value instanceof Boolean) {
  public ManagedChannelImplBuilder maxTraceEvents(int maxTraceEvents) {
  public interface ClientTransportFactoryBuilder {
      if (statsInterceptor != null) {
import io.grpc.BinaryLog;
  }
          entry.getKey() instanceof String,
  @Override
      Object value = entry.getValue();
      @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
/**

  }
    this.target = makeTargetStringForDirectAddress(directServerAddress);
      // parsed as the scheme. Will hit the next case and try "dns:///localhost:8080".
  private static final ObjectPool<? extends Executor> DEFAULT_EXECUTOR_POOL =
  void copyAllNameResolverCustomArgsTo(NameResolver.Args.Builder dest) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      return 5;
  private static List<?> checkListEntryTypes(List<?> list) {
              String.format(
      this.decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
    @Override
    }
  public ManagedChannelImplBuilder enableCheckAuthority() {
   * Disable or enable stats recording for RPC completions.  Effective only if {@link

    @Override
  final ChannelCredentials channelCredentials;
    }

    }
      if (tracingInterceptor != null) {
              (ClientInterceptor) GET_CLIENT_INTERCEPTOR_METHOD
  // TODO(zdapeng): FIX IT

  }
  boolean fullStreamDecompression;
        }
    if (executor != null) {
      ClientTransportFactoryBuilder clientTransportFactoryBuilder,

    } else {
  @Nullable
   * An interface for Transport implementors to provide the {@link ClientTransportFactory}
    }

            Class.forName("io.grpc.census.InternalCensusTracingAccessor");
          statsInterceptor =
        SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR),
    throw new UnsupportedOperationException(
  ManagedChannelImplBuilder nameResolverRegistry(NameResolverRegistry resolverRegistry) {
            censusTracingAccessor.getDeclaredMethod("getClientInterceptor");
      // Replace these separate catch statements with multicatch when Android min-API >= 19
  public ManagedChannelImplBuilder(String target,
  @Override
      log.log(Level.FINE, "Unable to apply census stats", e);
  }
    void checkAddressTypes(
    }
  @Nullable
    try {
  DecompressorRegistry decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;

  String checkAuthority(String authority) {
  public ManagedChannelImplBuilder compressorRegistry(CompressorRegistry registry) {
    try {
    }
    Preconditions.checkArgument(policy != null, "policy cannot be null");
package io.grpc.internal;
      provider = nameResolverRegistry.getProviderForScheme(targetUri.getScheme());

    for (ClientInterceptor interceptor : this.interceptors) {
      // Can happen with ip addresses like "[::1]:1234" or 127.0.0.1:1234.
  public ManagedChannelImplBuilder(
  @Nullable
  }
  public void setTracingEnabled(boolean value) {
  @VisibleForTesting
          = Collections.singleton(address.getClass());
    List<Object> parsedList = new ArrayList<>(list.size());

    this.channelCredentials = channelCreds;

      NameResolverRegistry reg = new NameResolverRegistry();
   * @param channelCreds The ChannelCredentials provided by the user. These may be used when
  /**

  @Override

        effectiveInterceptors.add(0, statsInterceptor);
  }
   * channel. Transport implementors must provide client transport factory builder, and may set
   * The default idle timeout.
        targetUri = new URI(nameResolverRegistry.getDefaultScheme(), "", "/" + target, null);
        dest.setArg((NameResolver.Args.Key<Object>) entry.getKey(), entry.getValue());

  }
import io.grpc.CallOptions;
  @VisibleForTesting
    return this;
        // Replace these separate catch statements with multicatch when Android min-API >= 19
import io.grpc.StatusOr;
   */
        "ClientTransportFactoryBuilder is required, use a constructor");
import io.grpc.Attributes;
  /**
    @Override

  public ManagedChannelImplBuilder defaultLoadBalancingPolicy(String policy) {
  }
          throw new NullPointerException("Factory returned null interceptor: " + factory);
      String target, @Nullable ChannelCredentials channelCreds, @Nullable CallCredentials callCreds,
        if (interceptor == null) {
              .invoke(
  }
  @Override
      this.decompressorRegistry = registry;
    return this;
    // Finding a NameResolver. Try using the target string as the URI. If that fails, try prepending
      try {
import io.grpc.ClientCall;

  }
  @Override
    ResolvedNameResolver resolvedResolver =
    if (provider == null && !URI_PATTERN.matcher(target).matches()) {
  public ManagedChannelImplBuilder disableRetry() {

      this.channelBuilderDefaultPortProvider = new ManagedChannelDefaultPortProvider();
    } else {
  }
              boolean.class,
      return effectiveInterceptors;
        throw new IllegalArgumentException(e);
  static final long IDLE_MODE_MAX_TIMEOUT_DAYS = 30;
  protected ManagedChannelImplBuilder interceptWithTarget(InterceptorFactory factory) {
      throw new UnsupportedOperationException();

    if (targetUri != null) {
    this.userAgent = userAgent;
    boolean disableImplicitCensus = InternalConfiguratorRegistry.wasSetConfiguratorsCalled();
  ObjectPool<? extends Executor> offloadExecutorPool = DEFAULT_EXECUTOR_POOL;
   */

      ClientTransportFactoryBuilder {
import java.util.Collection;
    // "dns:///".
  protected ManagedChannelImplBuilder addMetricSink(MetricSink metricSink) {
    protected boolean isAvailable() {

    }
import java.util.IdentityHashMap;
      } catch (ClassNotFoundException e) {
  public ManagedChannelImplBuilder maxHedgedAttempts(int maxHedgedAttempts) {
    return this;
   * io.grpc.NameResolver}-compliant URI, or an authority string. Transport implementors must

    this(directServerAddress, authority, null, null, clientTransportFactoryBuilder,
  }
    return this;

  static final long IDLE_MODE_MIN_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(1);
  /**
    }
    tracingEnabled = value;
      return port;

  }
      this.address = address;

      String key = (String) entry.getKey();
    } catch (URISyntaxException e) {
    public int getDefaultPort() {
    return this;
        "directServerAddress is set (%s), which forbids the use of NameResolverFactory",
    return this;
  public ManagedChannelImplBuilder overrideAuthority(String authority) {
   * URI.
  @Override
  // what should be the desired behavior for retry + stats/tracing.
   * <p>For the current release, calling {@code setStatsEnabled(true)} may have a side effect that
      String target, NameResolverRegistry nameResolverRegistry) {
      } else if (value instanceof String) {
        resolvedResolver.provider,
          return authority;
    @Override
  /**
  /**
    // Add a placeholder instance to the interceptor list, and replace it with a real instance

import io.grpc.NameResolver;
   * channel. Transport implementors must provide client transport factory builder, and may set
import com.google.errorprone.annotations.DoNotCall;
        public String getServiceAuthority() {
  private final ClientTransportFactoryBuilder clientTransportFactoryBuilder;
    GET_CLIENT_INTERCEPTOR_METHOD = getClientInterceptorMethod;
      } catch (InvocationTargetException e) {
    final Collection<Class<? extends SocketAddress>> producedSocketAddressTypes;
    public InterceptorFactoryWrapper(InterceptorFactory factory) {
      } else {
      return true;
    NameResolverProvider provider = null;

   */
                recordRetryMetrics);
   */
          log.log(Level.FINE, "Unable to apply census stats", e);
  private static final long DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES = 1L << 20; // 1M
  public ManagedChannelImplBuilder nameResolverFactory(NameResolver.Factory resolverFactory) {
      throw new AssertionError("Should have been replaced with real instance");
                  .setAddressesOrError(
   * set to true.  Disabled by default.


  public ManagedChannelImplBuilder defaultServiceConfig(@Nullable Map<String, ?> serviceConfig) {
              "getClientInterceptor",
      return DIRECT_ADDRESS_SCHEME;
  @Override
   * Default implementation of {@link ChannelBuilderDefaultPortProvider} that returns a fixed port.
  }
                recordRealTimeMetrics,
      getClientInterceptorMethod =
      // For "localhost:8080" this would likely cause provider to be null, because "localhost" is

  }
import java.util.Collections;
    this.channelCredentials = channelCreds;
  }
 */
    retryBufferSize = bytes;
        tracingInterceptor = (ClientInterceptor) getClientInterceptroMethod.invoke(null);
  @Override
  public interface ChannelBuilderDefaultPortProvider {
      // It doesn't look like a URI target. Maybe it's an authority string. Try with the default
    } catch (URISyntaxException e) {
import java.util.logging.Level;
    @Override
      uriSyntaxErrors.append(e.getMessage());
  public ManagedChannelImplBuilder retryBufferSize(long bytes) {
  @Override
  // From RFC 2396: scheme = alpha *( alpha | digit | "+" | "-" | "." )
 * Default managed channel builder, for usage in Transport implementations.
      @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
    if (disableImplicitCensus) {
      this.idleTimeoutMillis = ManagedChannelImpl.IDLE_TIMEOUT_MILLIS_DISABLE;
   * Convenience ClientTransportFactoryBuilder, throws UnsupportedOperationException().
  @Nullable
  /**
  private boolean authorityCheckerDisabled;
    extends ManagedChannelBuilder<ManagedChannelImplBuilder> {
        }
  }
    this.nameResolverRegistry = resolverRegistry;

      throw new IllegalArgumentException(

    @Override
  @VisibleForTesting
    if (authorityCheckerDisabled) {
      targetUri = Uri.parse(target);
  private final SocketAddress directServerAddress;
    List<ClientInterceptor> effectiveInterceptors = new ArrayList<>(this.interceptors.size());
  private boolean recordStartedRpcs = true;
   */
public final class ManagedChannelImplBuilder
    }

    checkArgument(maxTraceEvents >= 0, "maxTraceEvents must be non-negative");
  List<ClientInterceptor> getEffectiveInterceptors(String computedTarget) {
        if (!channelTransportSocketAddressTypes.containsAll(nameResolverSocketAddressTypes)) {
  }
      }
    @Override



   * provide client transport factory builder, and may set custom channel default port provider.

      this.executorPool = DEFAULT_EXECUTOR_POOL;
  }
      this.authority = authority;
  static final long IDLE_MODE_DEFAULT_TIMEOUT_MILLIS = TimeUnit.MINUTES.toMillis(30);
    recordStartedRpcs = value;
    }
    return this;
  /**
  static ResolvedNameResolver getNameResolverProvider(
    }
import io.grpc.CallCredentials;

    if (executor != null) {
  public ManagedChannel build() {
}
  /**
    this.lookUpServiceConfig = false;
  @VisibleForTesting
      @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
    this.nameResolverRegistry = reg;

  @Override
      this.producedSocketAddressTypes
  }
  private static final Method GET_CLIENT_INTERCEPTOR_METHOD;
    this.callCredentials = callCreds;
    metricSinks.add(checkNotNull(metricSink, "metric sink"));
          log.log(Level.FINE, "Unable to apply census stats", e);
  public ManagedChannelImplBuilder setBinaryLog(BinaryLog binlog) {
    return this;
      this.port = port;
    }
  CompressorRegistry compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
      }
    }
  int getDefaultPort() {
          Class.forName("io.grpc.census.InternalCensusStatsAccessor");

    return this;
    perRpcBufferLimit = bytes;
    retryEnabled = true;
      CompressorRegistry.getDefaultInstance();
      } catch (URISyntaxException e) {
      }
      return authority;
   */
    }
  private static class DirectAddressNameResolverProvider extends NameResolverProvider {
   */
   */
    nameResolverCustomArgs.put(checkNotNull(key, "key"), checkNotNull(value, "value"));
  InternalChannelz channelz = InternalChannelz.instance();
                recordFinishedRpcs,
    }
import io.grpc.InternalFeatureFlags;
    throw new UnsupportedOperationException(

  @SuppressWarnings("unchecked") // This cast is safe because of setNameResolverArg()'s signature.
  @Override
          listener.onResult2(
      this.channelBuilderDefaultPortProvider = new ManagedChannelDefaultPortProvider();
            "The entry '" + value + "' is of type '" + value.getClass()
    DirectAddressNameResolverProvider(SocketAddress address, String authority) {
   * disables retry.
      }
    return this;
      nameResolverCustomArgs = new IdentityHashMap<>();
    final String authority;
  private static Map<String, ?> checkMapEntryTypes(@Nullable Map<?, ?> map) {

        TimeProvider.SYSTEM_TIME_PROVIDER));
 * Unless required by applicable law or agreed to in writing, software
  }
      } else if (value instanceof Double) {
import io.grpc.NameResolverProvider;
      for (Map.Entry<NameResolver.Args.Key<?>, Object> entry : nameResolverCustomArgs.entrySet()) {
    this.directServerAddress = null;
            "The value of the map entry '" + entry + "' is of type '" + value.getClass()
    }
