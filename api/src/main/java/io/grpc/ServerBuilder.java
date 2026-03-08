/*
  }
  public T maxInboundMetadataSize(int bytes) {
   * @throws IllegalArgumentException if idle is not positive
 * limitations under the License.
   * @return this
   *
   *
   * {@link ServerCallExecutorSupplier#getExecutor(ServerCall, Metadata)} per RPC.
   */
   *     Server-side Connection Management</a>
   * @throws UnsupportedOperationException if unsupported
   * @throws UnsupportedOperationException if unsupported
   *
   * @see <a href="https://github.com/grpc/proposal/blob/master/A9-server-side-conn-mgt.md">gRFC A9
 * Licensed under the Apache License, Version 2.0 (the "License");
 * A builder for {@link Server} instances.
    throw new UnsupportedOperationException();

   * RPCs on the connection. Defaults to {@code false} when supported.
   * gracefully terminated. Idleness duration is defined since the most recent time the number of
   *
 */
   * outstanding RPCs became zero or the connection establishment. An unreasonably small value might
   * @since 1.47.0
  /**
    return thisT();
   *
   *
   *     Server-side Connection Management</a>
   * Provides a custom executor.
   * HTTP/2's SETTINGS_MAX_HEADER_LIST_SIZE</a>. It sums the bytes from each entry's key and value,
    @SuppressWarnings("unchecked")
  public abstract T addService(BindableService bindableService);
   * <p>It's an optional parameter. If it is provided, the {@link #executor(Executor)} would still
   * @param bytes the maximum size of received metadata

  }
import com.google.common.base.Preconditions;
  }
  /**
   * @param executorSupplier the server call executor provider

  public abstract T executor(@Nullable Executor executor);
  public T setBinaryLog(BinaryLog binaryLog) {
   *     Server-side Connection Management</a>
   * Set the compression registry for use in the channel.  This is an advanced API call and
   * @throws UnsupportedOperationException if unsupported
import static com.google.common.base.Preconditions.checkNotNull;

  /**
   *
   * @since 1.0.0
   * @since 1.13.0
  /**
   * @throws IllegalArgumentException if bytes is negative.
   * @since 1.47.0
  public T permitKeepAliveWithoutCalls(boolean permit) {
   * @return this
   * Sets a time waiting for read activity after sending a keepalive ping. If the time expires
   * is reached, RPCs have the grace time to complete. RPCs that do not complete in time will be
 * you may not use this file except in compliance with the License.
   * @return this
   */

   * <a href="http://httpwg.org/specs/rfc7540.html#rfc.section.6.5.2">
 * @since 1.0.0
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * @since 1.0.0
   *     Server-side Connection Management</a>
   * @since 1.47.0
public abstract class ServerBuilder<T extends ServerBuilder<T>> {
   * @throws IllegalArgumentException if time is not positive
   *
   * @since 1.17.0
 *
  }
   *
   */
   *
    throw new UnsupportedOperationException();
   *

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2132")
  public T handshakeTimeout(long timeout, TimeUnit unit) {
   * @since 1.0.0
   * @since 1.47.0
   * @see #permitKeepAliveTime(long, TimeUnit)
   */
import java.util.concurrent.TimeUnit;
   * @throws IllegalArgumentException if timeout is negative
   * @since 1.5.0
   *

   * @throws UnsupportedOperationException if the server does not support TLS, or does not support
   *
   * passing in a direct executor. However, this is the preferred way as it may allow the transport
   */
   */
   * @return this
   * @param bytes the maximum number of bytes a single message can be.
   * @return this

   * @since 1.0.0

    throw new UnsupportedOperationException();
   * Set the decompression registry for use in the channel.  This is an advanced API call and
  public abstract T useTransportSecurity(File certChain, File privateKey);
  /**
   * Makes the server use TLS.

   * <p>Calling this method is semantically equivalent to calling {@link #executor(Executor)} and
   * the enforcement. The default is implementation-dependent, but is not generally less than 8 KiB
   * defaults to 4 MiB. The default provides protection to servers who haven't considered the
   * <p>It's an optional parameter. If the user has not provided an executor when the server is
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
   * @throws IllegalArgumentException if grace is negative

import java.io.InputStream;
    }
    for (ServerServiceDefinition service : services) {
  /**
   * @see #permitKeepAliveWithoutCalls(boolean)
   * @return this
   * <p>The server won't take ownership of the given executor. It's caller's responsibility to
   * time and load services on-demand.
   *
   */
   * @since 1.47.0
   *
   * implementation-dependent, but implementations are encouraged to follow the calculation used for
   * significant amount of traffic and CPU usage, so clients and servers should be conservative in
   * max connection idle.

 *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
   * @since 1.0.0
   *
   * Sets the maximum connection age, connections lasting longer than which will be gracefully
  }
   * @since 1.0.0
    throw new UnsupportedOperationException();
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")
   * be added.
   */
  /**
   *
   * @throws UnsupportedOperationException if unsupported
   *
import java.util.List;
package io.grpc;
   */
    throw new UnsupportedOperationException();
  /**
   * Sets the BinaryLog object that this server should log to. The server does not take
   * @param binaryLog the object to provide logging.
   *
  public T addTransportFilter(ServerTransportFilter filter) {
 * Copyright 2015 The gRPC Authors
   * @since 1.8.0
   * ownership of the object, and users are responsible for calling {@link BinaryLog#close()}.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
   * plus 32 bytes of overhead per entry.
   * ServerInterceptors}.  Interceptors run in the reverse order in which they are added, just as
   * terminated. An unreasonably small value might be increased. A random jitter of +/-10% will be
   */
   * @since 1.12.0
   */
    throw new UnsupportedOperationException();
   * @param privateKey InputStream containing the private key
   * @see <a href="https://github.com/grpc/proposal/blob/master/A8-client-side-keepalive.md">gRFC A8
  /**
   * with {@link Server#start()}.
   * <p>This method is advisory, and implementations may decide to not enforce this.  Currently,
   *
  public T maxInboundMessageSize(int bytes) {
   *     Server-side Connection Management</a>
   * @throws UnsupportedOperationException if unsupported
   */
   * <p>This value should be at least multiple times the RTT to allow for lost packets.
   *
   * Sets the permitted time for new connections to complete negotiation handshakes before being
  public abstract T decompressorRegistry(@Nullable DecompressorRegistry registry);


   * with consecutive calls to {@code ServerInterceptors.intercept()}.
  /**
   * cancelled, allowing the connection to terminate. {@code Long.MAX_VALUE} nano seconds or an
   * @since 1.0.0
    throw new UnsupportedOperationException();

  /**
   */
 */
   * @param services the list of ServerServiceDefinition objects
  public static ServerBuilder<?> forPort(int port) {
   *
   *
  public T addStreamTracerFactory(ServerStreamTracer.Factory factory) {

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4017")
   */
   * value might be increased, and {@code Long.MAX_VALUE} nano seconds or an unreasonably large
   * @since 1.13.0
   * possibility of receiving large messages while trying to be large enough to not be hit in normal
   * Sets the grace time for the graceful connection termination. Once the max connection age
    return thisT();

  public T callExecutor(ServerCallExecutorSupplier executorSupplier) {

  /**
    Preconditions.checkArgument(bytes >= 0, "bytes must be >= 0");
   */

   * call is still handled by the default {@link #executor(Executor)} as a fallback.
   * decompressors are in {@code DecompressorRegistry.getDefaultInstance}.
    // intentional noop rather than throw, this method is only advisory.
   * compressors are in {@code CompressorRegistry.getDefaultInstance}.
  }
  public abstract T compressorRegistry(@Nullable CompressorRegistry registry);
    return thisT();
    throw new UnsupportedOperationException();
   * any circumstances.
   *
  public abstract T addService(ServerServiceDefinition service);
    T thisT = (T) this;
import javax.annotation.Nullable;
   *
   * immutable. The fallback registry is more flexible and allows implementations to mutate over
   * @return this
   * @throws IllegalArgumentException if time is negative
   * This executor is the result of calling

  }
   * @since 1.39.0
 * Unless required by applicable law or agreed to in writing, software
  /**
   * @throws IllegalArgumentException if timeout is not positive
   * Specify the most aggressive keep-alive time clients are permitted to configure. The server will
   * */
   * <p>This is cumulative size of the metadata. The precise calculation is
  }
   * @return this
  public T maxConnectionAgeGrace(long maxConnectionAgeGrace, TimeUnit timeUnit) {
   * shouldn't be used unless you are using custom message encoding.   The default supported
   * built, the builder will use a static cached thread pool.
   * @throws UnsupportedOperationException if unsupported
import java.util.concurrent.Executor;
   * @param interceptor the all-service interceptor
  }
  /**
   * @throws IllegalArgumentException if age is not positive
   * @return a new Server
   * @return this
   * @throws UnsupportedOperationException if unsupported.
   *
   * @return this

   * @return this
  public T intercept(ServerInterceptor interceptor) {
  }
    throw new UnsupportedOperationException();
   *
   * Execute application code directly in the transport thread.
  /**
   * @return this
   * @return this
  public T maxConnectionIdle(long maxConnectionIdle, TimeUnit timeUnit) {
   * @see <a href="https://github.com/grpc/proposal/blob/master/A9-server-side-conn-mgt.md">gRFC A9
   * Sets the maximum message size allowed to be received on the server. If not called,
   */
  private T thisT() {

   * it switches over. But if calling {@link ServerCallExecutorSupplier} returns null, the server
   *     Client-side Keepalive</a>
   */
  public T keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
   * max connection age.
   * Adds a {@link ServerInterceptor} that is run for all services on the server.  Interceptors

   * @since 1.47.0
   * Adds a service implementation to the handler registry.
   * and may be unlimited.
   * Sets whether to allow clients to send keep-alive HTTP/2 PINGs even if there are no outstanding

   * @return this
    throw new UnsupportedOperationException();
   * what they use and accept.
      addService(service);
}
   * @param service ServerServiceDefinition object

  /**
   * Makes the server use TLS.
   *
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
   * Adds a {@link ServerStreamTracer.Factory} to measure server-side traffic.  The order of

   * Builds a server using the given parameters.
   * keep-alive without approval from the service owner. Otherwise, they may experience failures in
   * Adds a {@link ServerTransportFilter}. The order of filters being added is the order they will
   * @see <a href="https://github.com/grpc/proposal/blob/master/A9-server-side-conn-mgt.md">gRFC A9
  /**
   * added through this method always run before per-service interceptors added through {@link
   * Sets the maximum size of metadata allowed to be received. {@code Integer.MAX_VALUE} disables
   */
   */
   * @return this
   * performance improvements. However, it also requires the application to not block under
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
  public T keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
   * primary registry. The primary registry (configured via {@code addService()}) is faster but
   * @since 1.3.0
  }
   * unreasonably large value are considered infinite.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")

   *         reading these files from an InputStream.
   *

   *
/**
    return thisT();
  }
   * be increased. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value will disable
  /**
   * run necessary tasks before the {@link ServerCallExecutorSupplier} is ready to be called, then
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
   * @throws UnsupportedOperationException if unsupported
 * distributed under the License is distributed on an "AS IS" BASIS,
   * small value might be increased. Defaults to 20 seconds when supported.
   * connection. The typical default is 5 minutes when supported.
   * be executed.
   * @param certChain file containing the full certificate chain
  public T maxConnectionAge(long maxConnectionAge, TimeUnit timeUnit) {
   * convenience - equivalent to repeatedly calling addService() with different services.
  /**
   *     Client-side Keepalive</a>
   * shut down the executor when it's desired.
   * Adds a list of service implementations to the handler registry together. This exists for

   *
   * factories being added is the order they will be executed.
  }
   *
   * @since 1.37.0
   * @since 1.0.0
  public T useTransportSecurity(InputStream certChain, InputStream privateKey) {
   * Sets the maximum connection idle time, connections being idle for longer than which will be
   */
   * value will disable keepalive. The typical default is two hours when supported.
   * the future if the service becomes more restrictive. When unthrottled, keep-alives can cause a
    return ServerProvider.provider().builderForPort(port);
   *
  public abstract Server build();
   * Allows for defining a way to provide a custom executor to handle the server call.
   * killed. The default value is 2 minutes.
   *
 * @param <T> The concrete type of this builder.

   * @throws UnsupportedOperationException if the server does not support TLS.

  public abstract T fallbackHandlerRegistry(@Nullable HandlerRegistry fallbackRegistry);
    checkNotNull(services, "services");
    Preconditions.checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
   * added to it. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value will disable
   * @throws UnsupportedOperationException if unsupported
   */
  /**
  }
   * @return this
   *
   * @since 1.47.0
   * @see <a href="https://github.com/grpc/proposal/blob/master/A8-client-side-keepalive.md">gRFC A8
   */
 *
    throw new UnsupportedOperationException();

 * You may obtain a copy of the License at
  public T permitKeepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
   * @see <a href="https://github.com/grpc/proposal/blob/master/A9-server-side-conn-mgt.md">gRFC A9
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8274")
    throw new UnsupportedOperationException();
   * <p>The returned service will not been started or be bound a port. You will need to start it
  }
    return thisT;
  /**
   *
   *
   *
   * without any read activity on the connection, the connection is considered dead. An unreasonably
  public abstract T directExecutor();
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
   * Adds a service implementation to the handler registry.
  /**
   * shouldn't be used unless you are using custom message encoding.   The default supported
   */
   * <p>Even though a default is defined that allows some keep-alives, clients must not use
   * @param certChain InputStream containing the full certificate chain
   * @param privateKey file containing the private key
  /**
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
   */
 *
   * Returns the correctly typed version of the builder.
   *
   * usage.
   * @since 1.0.0
   */
  }
   * @param bindableService BindableService object
    throw new UnsupportedOperationException();
   * @see #maxConnectionAge(long, TimeUnit)

   * Static factory for creating a new ServerBuilder.
   * @param port the port to listen on
    // intentional noop rather than throw, this method is only advisory.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9009")
  }
  /**
   * the only known transport to not enforce this is {@code InProcessServer}.
  /**
   * @see <a href="https://github.com/grpc/proposal/blob/master/A9-server-side-conn-mgt.md">gRFC A9
  /**
   * Sets the time without read activity before sending a keepalive ping. An unreasonably small
   * <p>Depending on the underlying transport, using a direct executor may lead to substantial
   * @since 1.0.0
   * @since 1.2.0

   * Sets a fallback handler registry that will be looked up in if a method is not found in the
  }
  /**
   * If multiple services on the list use the same name, only the last one on the list will
   * @return this
   */
  }
   * @throws IllegalArgumentException if bytes is non-positive
   * try to detect clients exceeding this rate and when detected will forcefully close the
   */
  public final T addServices(List<ServerServiceDefinition> services) {
   * to perform special optimizations.
import java.io.File;
   * @return this
