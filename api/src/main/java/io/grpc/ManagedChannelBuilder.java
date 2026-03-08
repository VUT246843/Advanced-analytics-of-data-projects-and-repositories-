
  }
   *
  }
  public T usePlaintext() {
   */
  protected T interceptWithTarget(InterceptorFactory factory) {
   * <ul>
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
   *   <li>{@code "dns://8.8.8.8/foo.googleapis.com"}</li>
    throw new UnsupportedOperationException();
   *            <td>object</td><td>{@link Map}</td>
   *
   * {@code serviceConfig} is a nested map representing a Json object in the most natural way:
   *   } else if (o instanceof Number && !(o instanceof Double)) {
public abstract class ManagedChannelBuilder<T extends ManagedChannelBuilder<T>> {
   * @throws UnsupportedOperationException if unsupported

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/3982")
 *
   * Provides a "custom" argument for the {@link NameResolver}, if applicable, replacing any 'value'
   */
   * notice when they are causing excessive load. Clients are strongly encouraged to use only as
    throw new UnsupportedOperationException();
   * Example authority strings:
   * TCP_USER_TIMEOUT, except as a signal to enable the feature. grpc-netty supports
   * @see <a href="https://github.com/grpc/proposal/blob/master/A8-client-side-keepalive.md">gRFC A8
   * @return this
   * defaults to 4 MiB. The default provides protection to clients who haven't considered the
   *   }
   *
   * @since 1.0.0
   *   <li>{@code "dns:///%5B2001:db8:85a3:8d3:1319:8a2e:370:7348%5D:443"}</li>
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/3982")
  /**
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4017")
   * @return this

package io.grpc;
  /**
   *
    throw new UnsupportedOperationException();
   * and may be unlimited.
   *
   * Interceptors run in the reverse order in which they are added, just as with consecutive calls
   *   <li>{@code "foo.googleapis.com:8080"}</li>
   * could retry at the moment, and in hedging case all hedges but one of the same RPC will cancel.
   */
 * A builder for {@link ManagedChannel} instances.

   * @param value the argument itself
   * documentation on {@link ProxyDetector}.
   * Disables the retry and hedging subsystem provided by the gRPC library. This is designed for the
   *   <li>{@code "zookeeper://zk.example.com:9900/example_service"}</li>
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1771")
   * Returns the correctly typed version of the builder.
  /**
   * the name resolver provides no service config or if the channel disables lookup service config
   */
   */
   * the given target.
   *            <td>string</td><td>{@link String}</td>
  }
   * @since 1.10.0
   *
   * the builder will try the providers registered in the default {@link NameResolverRegistry} for
   * @return this
   * <p>Note that there is an open JDK bug on {@link java.net.URI} class parsing an ipv6 scope ID:
   * <p>This method is advisory, and implementations may decide to not enforce this.  Currently,
    throw new UnsupportedOperationException();
   * usage.
   * @return this
   * Creates a channel with the target's address and port number.
   *

   * ClientInterceptors.intercept()}.
   */
   * Sets the default load-balancing policy that will be used if the service config doesn't specify
   * <p>This method may not work as expected for the current release because retry is not fully
   * not be implemented by custom channel builders, in which case this method will throw.
   *   return o;
   * Sets the maximum number of channel trace events to keep in the tracer for each channel or
   * Sets the time without read activity before sending a keepalive ping. An unreasonably small
   * to perform special optimizations.
   * <p>This is an advisory option. Do not rely on any specific behavior related to this option.
import com.google.common.base.Preconditions;
   * @since 1.7.0
   */
   */
   * @since 1.60.0
   * <a
   *
   * <p>This method is implemented by all stock channel builders that are shipped with gRPC, but may
  public T maxInboundMessageSize(int bytes) {
  public T setBinaryLog(BinaryLog binaryLog) {
    return ManagedChannelProvider.provider().builderForTarget(target);
   * exchanged is not sensitive.
   *

   * ClientInterceptor...)}, but while still having access to the original {@code ManagedChannel}.
   * possibility of receiving large messages while trying to be large enough to not be hit in normal
   *
  /**
   * subchannel. If set to 0, channel tracing is effectively disabled.
   *
 */
  /**
   *     ((List) o).replaceAll(YourClass::convertNumbers);
   * @return this
   * Overrides the authority used with TLS and HTTP virtual hosting. It does not change what host is

  /**
    throw new UnsupportedOperationException();
   * passing in a direct executor. However, this is the preferred way as it may allow the transport
   * Provides a service config to the channel. The channel will use the default service config when
   * the client.
import java.util.concurrent.TimeUnit;
 * Licensed under the Apache License, Version 2.0 (the "License");
   * <pre>{@code @SuppressWarnings("unchecked")
   * built, the builder will use a static cached thread pool.
   * Adds a {@link MetricSink} for channel to use for configuring and recording metrics.
   *

   * performance improvements. However, it also requires the application to not block under
   */
   * @since 1.17.0
   *
   * @since 1.0.0
   * HTTP/2's SETTINGS_MAX_HEADER_LIST_SIZE</a>. It sums the bytes from each entry's key and value,
   * @deprecated Most usages should use a globally-registered {@link NameResolverProvider} instead,
  }
    throw new UnsupportedOperationException();
   * the client.
  /**
   * implemented yet.
   *          <tr>
   * @since 1.0.0

   *            <td>number</td><td>{@link Double}</td>
   * Builds a channel using the given parameters.
   *
   * @since 1.13.0
   * @see <a href="https://github.com/grpc/proposal/blob/master/A18-tcp-user-timeout.md">gRFC A18
   */
   * @since 1.20.0
   * href="https://github.com/grpc/proposal/blob/master/A6-client-retries.md#transparent-retries">
   * @see <a href="https://github.com/grpc/proposal/blob/master/A8-client-side-keepalive.md">gRFC A8
 * Unless required by applicable law or agreed to in writing, software
   *
   * Creates a channel with a target string, which can be either a valid {@link
   * Defaults to 30 minutes.
   * transparent retries, which are safe for non-idempotent RPCs. Service config is ideally provided
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2022")
   *          <tr>
   */
   * <p>Clients must receive permission from the service owner before enabling this option.
   * @return this
   * <p>This method should rarely be used, as name resolvers should provide a {@code
    return thisT();
   * ownership of the object, and users are responsible for calling {@link BinaryLog#close()}.
   */
   * be executed
   * not perform HTTP/1.1 upgrades.
  public abstract T executor(Executor executor);
   *            <td>Json entry</td><td>Java Type</td>
   * instead of this method.
  /**
   */
   * implemented yet.
   * @return this
  public <X> T setNameResolverArg(NameResolver.Args.Key<X> key, X value) {


  /**
   * @since 1.9.0
   *
   * service config specifies a larger value it will be reduced to this value.
   *
   *
  public abstract T directExecutor();
   * <ul>
  }
   * issue, a work-around is to convert the scope ID to its numeric form (e.g. by using
  public T keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
   */
  }
  }
   * <p>If the channel builder overrides authority, any authority override from name resolution
   *   <li>{@code "localhost"}</li>
    return thisT();
   * @return this
   * <p>The channel won't take ownership of the given executor. It's caller's responsibility to
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4471")
   *
   * bugs.openjdk.org/browse/JDK-8199396. This method is exposed to this bug. If you experience an
   * <p>An authority string will be converted to a {@code NameResolver}-compliant URI, which has
  public T maxInboundMetadataSize(int bytes) {
  public T disableRetry() {
   * @return this
   *
   *
   * </ul>
    Preconditions.checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
   * @return this
  /**
  }
   * Disables service config look-up from the naming system, which is enabled by default.
   */
   *
  protected T addMetricSink(MetricSink metricSink) {
   *   <li>{@code "dns:///foo.googleapis.com:8080"}</li>
    @SuppressWarnings("unchecked")
  /**
   * <p>The channel won't take ownership of the given executor. It's caller's responsibility to shut
   *   <li>{@code "dns:///foo.googleapis.com"}</li>
  /**
   * Sets the maximum size of metadata allowed to be received. {@code Integer.MAX_VALUE} disables
   * @param bytes the maximum size of received metadata
   *
   *
  }
   *     ((Map) o).replaceAll((k,v) -> convertNumbers(v));
   * one.  If not set, the default will be the "pick_first" policy.

   * avoid blocking asynchronous code paths. For example, DNS queries and OAuth token fetching over
import javax.annotation.Nullable;
   * used instead of this option.
   * Provides a custom {@link NameResolver.Factory} for the channel. If this method is not called,
   */
 */

   *

   * bugs.openjdk.org/browse/JDK-8199396. This method is exposed to this bug. If you experience an
 * limitations under the License.
   * functionally equivalent to using {@link ClientInterceptors#intercept(Channel, List)}, but while
  public abstract T intercept(ClientInterceptor... interceptors);
  /**
  }

   */

   * <p>This assumes prior knowledge that the target of this channel is using plaintext.  It will
   * @since 1.11.0
  /**
  public abstract T compressorRegistry(CompressorRegistry registry);
   */
   * plus 32 bytes of overhead per entry.
   *
   * know which NameResolver will be default during runtime.
   *         of grpc library can not parse it gracefully. The state of the builder is unchanged if
    throw new UnsupportedOperationException();
   * @since 1.7.0
   * @return this
/*
   * <p>It is recommended to use the {@link ChannelCredentials} API
   *
   *   } else if (o instanceof List) {
  /**

  public abstract T nameResolverFactory(NameResolver.Factory resolverFactory);
   * <p>A {@code NameResolver}-compliant URI is an absolute hierarchical URI as defined by {@link
  public abstract T intercept(List<ClientInterceptor> interceptors);
   *
   */
   *          <tr>
   * Makes the client use TLS. Note: this is enabled by default.
   *     with either the SPI mechanism or {@link NameResolverRegistry#register}. Replacements for
  }
   *         an exception is thrown.
/**
   *
   *     TCP User Timeout</a>
   */
   * path. That allows application's configuration to easily choose the name resolver via the
   * <p>See {@link NameResolver.Args#getArg(NameResolver.Args.Key)} for more.
   *          </tr>
   * @return this
    // intentional noop rather than throw, this method is only advisory.

   * @return this
   * @throws IllegalArgumentException if bytes is negative.
   * @return this
   * @since 1.11.0
   * @since 1.0.0
import java.util.concurrent.Executor;
   * Sets the maximum number of hedged attempts that may be configured by the service config. If the
   *     Client-side Keepalive</a>
   *

  public T proxyDetector(ProxyDetector proxyDetector) {
   *     <a href="https://github.com/grpc/grpc-java/issues/7133">#7133</a>.
   *
  }
   * @throws UnsupportedOperationException if unsupported
   *
   * Sets the retry buffer size in bytes. If the buffer limit is exceeded, no RPC
   * @since 1.0.0
   * no authority, and the original authority string as its path after properly escaped.
   */
   * @since 1.0.0
   * by the name resolver, but may also be specified via {@link #defaultServiceConfig}.
   * Set the duration without ongoing RPCs before going to idle mode.
  public T keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
   *
   * @throws UnsupportedOperationException if transport security is not supported.
   * {@link LoadBalancerRegistry#getDefaultRegistry default LoadBalancerRegistry}.
   * @param key identifies the argument in a type-safe manner
  /**
  @Internal
  public static ManagedChannelBuilder<?> forAddress(String name, int port) {
   * @throws UnsupportedOperationException if unsupported
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
   * @return this
  /**
   * @since 1.0.0
   *
   * Sets the per RPC buffer limit in bytes used for retry. The RPC is not retriable if its buffer
  /**
   *            <td>null</td><td>{@code null}</td>
   * 
   * small value might be increased. Defaults to 20 seconds.
   * implemented yet.
  }
   *          </tr>
    throw new UnsupportedOperationException();
   * @return this
   * @return this
   * The implementation may only estimate the buffer size being used rather than count the
   */
   * @return this
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
   * value will disable keepalive. Defaults to infinite.
  public T addTransportFilter(ClientTransportFilter filter) {
  @Internal
   * @since 1.19.0
  private T thisT() {
   * <p>This method may not work as expected for the current release because retry is not fully
  protected interface InterceptorFactory {
  }
   * private static Object convertNumbers(Object o) {
   * to {@code ClientInterceptors.intercept()}.
  /**
   * Provides a custom executor that will be used for operations that block or are expensive, to
    throw new UnsupportedOperationException();
   *
   * HTTP could use this executor.
   * We recommend libraries to specify the schema explicitly if it is known, since libraries cannot
   *          <tr>
   * @return this
   * @since 1.20.0
   * @since 1.0.0
   *            <td>array</td><td>{@link List}</td>
   */
   * service config specifies a larger value it will be reduced to this value.  Setting this number
   * from name resolver (see {@link #disableServiceConfigLookUp()}). The argument
   */
   * @since 1.64.0
   * down the executor when it's desired.
   * @since 1.11.0
   * option. If provided, the given agent will prepend the library's user agent information.

   * @return this
   * implementation-dependent, but implementations are encouraged to follow the calculation used for
   * to zero is not effectively the same as {@code disableRetry()} because the former does not
   *
    // intentional noop rather than throw, this method is only advisory.
   * Sets whether keepalive will be performed when there are no outstanding RPC on a connection.
   * @since 1.0.0
   *
   * <p>This is cumulative size of the metadata. The precise calculation is
   * @since 1.11.0
   * per-method configuration</a>. If a method is unconfigured, it will be limited to
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/5189")
   * Provides a custom executor.
   * bandwidth and CPU. {@link ManagedChannelBuilder#idleTimeout idleTimeout()} should generally be
   *
   * value might be increased, and {@code Long.MAX_VALUE} nano seconds or an unreasonably large
   */
   *
   * functionally equivalent to using {@link ClientInterceptors#intercept(Channel,
  public T defaultLoadBalancingPolicy(String policy) {
   *     TCP User Timeout</a>
  public T enableRetry() {
    Preconditions.checkArgument(bytes >= 0, "bytes must be >= 0");
   *
   * @param bytes the maximum number of bytes a single message can be.
   *
   * transparent retry</a>.
   *
    throw new UnsupportedOperationException();
   * <p>Depending on the underlying transport, using a direct executor may lead to substantial
   * <p>This value should be at least multiple times the RTT to allow for lost packets.
  }
   * @throws UnsupportedOperationException if plaintext mode is not supported.
  public T maxRetryAttempts(int maxRetryAttempts) {
   * java.net.URI}. Example URIs:
   *
   *

  public abstract T decompressorRegistry(DecompressorRegistry registry);
  /** Internal-only. */
   * Sets the proxy detector to be used in addresses name resolution. If <code>null</code> is passed
   */
   */

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/3982")
   *
   * @since 1.0.0
   *            <td>boolean</td><td>{@link Boolean}</td>
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">
   * @return this
   * @return this
import java.util.Map;
  public abstract T idleTimeout(long value, TimeUnit unit);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1770")
   * the only known transport to not enforce this is {@code InProcessTransport}.
  public static ManagedChannelBuilder<?> forTarget(String target) {
    throw new UnsupportedOperationException();
   * alternative to DNS overrides.

   */
   * @see <a href="https://github.com/grpc/proposal/blob/master/A18-tcp-user-timeout.md">gRFC A18
   * <p>Calling this method is semantically equivalent to calling {@link #executor(Executor)} and
    throw new UnsupportedOperationException();
  /**
  }
   *          </tr>

   * in addition to Double:
   * Sets the maximum number of retry attempts that may be configured by the service config. If the
   * LoadBalancer. A new RPC would take the channel out of idle mode. A channel starts in idle mode.
   * limit is exceeded. The implementation may only estimate the buffer size being used rather than
  /**

   *
    ClientInterceptor newInterceptor(String target);
   * </ul>
  }
  /**
   */
   * This can be used to work around nameResolverFactory() changing the target string.
   *          <tr>
  /**
  @Internal

 * See the License for the specific language governing permissions and
   * @since 1.1.0
   * @return this
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/3982")
    return ManagedChannelProvider.provider().builderForAddress(name, port);
  public T maxHedgedAttempts(int maxHedgedAttempts) {
   *
   * built, the builder will use a static cached thread pool.
   * any circumstances.
   * Adds a {@link ClientTransportFilter}. The order of filters being added is the order they will
  public T retryBufferSize(long bytes) {
   * Sets the time waiting for read activity after sending a keepalive ping. If the time expires
  /**
   * isn't needed at all, your custom argument will be silently ignored.
   *   <li>{@code "dns://8.8.8.8/foo.googleapis.com:8080"}</li>
   *   <li>{@code "[2001:db8:85a3:8d3:1319:8a2e:370:7348]"}</li>
   * NameResolver}-compliant URI, or an authority string.
   * without any read activity on the connection, the connection is considered dead. An unreasonably
   *
   */
  /**
  }
   * <p>Policy implementations are looked up in the
  /**
   *
   * @since 1.18.0
  /**
  @Deprecated
  /**

   * <p>Note that there is an open JDK bug on {@link java.net.URI} class parsing an ipv6 scope ID:

   * @since 1.25.0
   *        </table>
   * result (via {@link EquivalentAddressGroup#ATTR_AUTHORITY_OVERRIDE}) will be discarded.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10652")
 *
   * compressors are in {@link CompressorRegistry#getDefaultInstance}.
    return thisT;
   *
 * @param <T> The concrete type of this builder.
   * <p>Should only be used for testing or for APIs where the use of such API or the data
    throw new UnsupportedOperationException();
    throw new UnsupportedOperationException();
   *
  public T keepAliveWithoutCalls(boolean enable) {
   * @see #keepAliveTime(long, TimeUnit)
   * @throws IllegalArgumentException When the given serviceConfig is invalid or the current version

   * <p>It's an optional parameter. The library will provide a user agent independent of this
   * @since 1.10.0

   * <p>It's an optional parameter. If the user has not provided an executor when the channel is
   *
   * @throws IllegalStateException if ChannelCredentials were provided when constructing the builder
    throw new UnsupportedOperationException();
   * issue, a work-around is to convert the scope ID to its numeric form (e.g. by using
   *
   *
   *
  }
  public abstract ManagedChannel build();
   *          <tr>
import java.util.List;
   * <p>Clients must receive permission from the service owner before enabling this option.
   * the default proxy detector will be used.  For how proxies work in gRPC, please refer to the
   *
    throw new UnsupportedOperationException();
  /**
   * @since 1.7.0
   */
    throw new UnsupportedOperationException();
   *
    throw new UnsupportedOperationException();
   * <p>It's an optional parameter. If the user has not provided an executor when the channel is
   *     all use-cases are not necessarily available yet. See
   * Sets the maximum message size allowed to be received on the channel. If not called,
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
   * }}</pre>
   *
   * shouldn't be used unless you are using custom message encoding. The default supported
   * implemented yet.
   * <p>This method may not work as expected for the current release because retry is not fully

   * the scheme from the name resolver with the highest priority (e.g. {@code "dns"}),
   * <p>NB: If the selected {@link NameResolver} does not understand 'key', or target URI resolution
   *          </tr>
  public T perRpcBufferLimit(long bytes) {
   * 'target' string passed to {@link ManagedChannelBuilder#forTarget(String)}.
  /**
   * Keepalives can increase the load on services and are commonly "invisible" making it hard to
  }
   *
   *   <li>{@code "[2001:db8:85a3:8d3:1319:8a2e:370:7348]:443"}</li>
   * a TCP acknowledgement before the keepalive timeout. The keepalive time is not used for
   * <p>This method is intended for testing, but may safely be used outside of tests as an
  }
   *          </tr>
  }
 * You may obtain a copy of the License at
   *          <tr>
    throw new UnsupportedOperationException();
   * @return this

   *   if (o instanceof Map) {
   * Adds interceptors that will be called before the channel performs its real work. This is
   * actually connected to. Is commonly in the form {@code host:port}.
   * Internal-only: Adds a factory that will construct an interceptor based on the channel's target.
   */

  public abstract T userAgent(String userAgent);
   * <a href="https://github.com/grpc/proposal/blob/master/A6-client-retries.md#integration-with-service-config">

   * Inet6Address.getScopeId()) before calling this method.
 *
   * previously provided for 'key'.
    T thisT = (T) this;
   * decompressors are in {@link DecompressorRegistry#getDefaultInstance}.

   * @return this
  }
   */
   * disable
  /**

  /**
   * @see <a href="https://github.com/grpc/proposal/blob/master/A8-client-side-keepalive.md">gRFC A8

  public T useTransportSecurity() {
 * you may not use this file except in compliance with the License.
  }
   * @throws UnsupportedOperationException if unsupported
   *   <li>{@code "127.0.0.1"}</li>
  /**
   * @since 1.13.0
   */
   *
   * enable TCP_USER_TIMEOUT for the connection. This requires <em>all</em> sent packets to receive
   *
   * Execute application code directly in the transport thread.
   * the enforcement. The default is implementation-dependent, but is not generally less than 8 KiB
  }
   * @throws IllegalArgumentException if bytes is non-positive
   * @since 1.11.0
   * @return this
   * <p>In idle mode the channel shuts down all connections, the NameResolver and the
   * shut down the executor when it's desired.
  }
   * Adds interceptors that will be called before the channel performs its real work. This is
   * Provides a custom {@code User-Agent} for the application.
  /**
   * shouldn't be used unless you are using custom message encoding.   The default supported
   * <p>This method may not work as expected for the current release because retry is not fully
   *
   *   <li>{@code "127.0.0.1:8080"}</li>
   *          </tr>
    throw new UnsupportedOperationException();

   * NameResolverProvider} and users rely on service loading to find implementations in the class
   * Use of a plaintext connection to the server. By default a secure connection mechanism
   *
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
   *     Client-side Keepalive</a>
   * place simultaneously with the gRPC library layer retry.
   * Keepalives on unused connections can easilly accidentally consume a considerable amount of

   */
   *
}

   *
   * small of a value as necessary.
  /**
  public abstract T overrideAuthority(String authority);
   * @throws IllegalStateException if ChannelCredentials were provided when constructing the builder
   */
   * @return this
  public T offloadExecutor(Executor executor) {
   * @return this
   *   <li>{@code "localhost:8080"}</li>
   * Set the decompression registry for use in the channel. This is an advanced API call and
   * @return this
   * @return this
   *
   * <p>Your preferred JSON parser may not produce results in the format expected. For such cases,
  /**
   * still having access to the original {@code ManagedChannel}. Interceptors run in the reverse
   * @param binaryLog the object to provide logging.
  /**

   * exact physical memory allocated. The method does not have any effect if retry is disabled by
   * order in which they are added, just as with consecutive calls to {@code
   * @see #forTarget(String)
  }
   *

   *        <table border="1">
  /**
   * Inet6Address.getScopeId()) before calling this method.
   * @since 1.0.0
   *          </tr>
   *     o = ((Number) o).doubleValue();
  public T disableServiceConfigLookUp() {
   * Set the compression registry for use in the channel.  This is an advanced API call and
 * Copyright 2015 The gRPC Authors
   * case when users have their own retry implementation and want to avoid their own retry taking
   *
   *     Client-side Keepalive</a>
   * count the exact physical memory allocated. It does not have any effect if retry is disabled by
   * such as TLS will be used.
    throw new UnsupportedOperationException();
   * TCP_USER_TIMEOUT on Linux platforms supported by netty-transport-native-epoll.
  }
   * <p>When the channel implementation supports TCP_USER_TIMEOUT, enabling keepalive will also
   * Sets the BinaryLog object that this channel should log to. The channel does not take
   *
  public T defaultServiceConfig(@Nullable Map<String, ?> serviceConfig) {
   * <p>If null is passed, then there will be no default service config.
   * @since 1.0.0
   * @since 1.0.0
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/5189")
   * you can convert its output. For example, if your parser produces Integers and other Numbers
   *
   * Enables the retry and hedging subsystem which will use
    throw new UnsupportedOperationException();
  public T maxTraceEvents(int maxTraceEvents) {
   * Defaults to {@code false}.
   */
