  @Override
import javax.net.ssl.KeyManager;
   *
import io.grpc.internal.ServerImplBuilder;
    } else if (creds instanceof InsecureServerCredentials) {
  OkHttpServerBuilder(
package io.grpc.okhttp;
    keepAliveTimeoutNanos = KeepAliveManager.clampKeepAliveTimeoutInNanos(keepAliveTimeoutNanos);
  public OkHttpServerBuilder maxConnectionAge(long maxConnectionAge, TimeUnit timeUnit) {
        throw new IOException(
    }
import java.net.InetAddress;
    HandshakerSocketFactoryResult result = handshakerSocketFactoryFrom(creds);
      EnumSet.of(
  }
      SSLContext sslContext;
      return apply(socketFactory.createSocket(host, port));
   */
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Sets the flow control window in bytes. If not called, the default value is 64 KiB.
      return HandshakerSocketFactoryResult.error(
        } catch (GeneralSecurityException gse) {
}
   * <p>Even though a default is defined that allows some keep-alives, clients must not use
    return forPort(new InetSocketAddress(port), creds);

  int maxInboundMessageSize = GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
    maxConnectionAgeInNanos = timeUnit.toNanos(maxConnectionAge);

  /**

import javax.net.ServerSocketFactory;
    }
  static HandshakerSocketFactoryResult handshakerSocketFactoryFrom(ServerCredentials creds) {
  }
      maxConnectionIdleInNanos = MIN_MAX_CONNECTION_IDLE_NANO;
        }
    return this;
   * possibility of receiving large messages while trying to be large enough to not be hit in normal


      } // else use system default
 */
   *
      this.transportExecutorPool = new FixedObjectPool<>(transportExecutor);
  static final long MAX_CONNECTION_IDLE_NANOS_DISABLED = Long.MAX_VALUE;
    return serverImplBuilder;
  long keepAliveTimeNanos = GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIME_NANOS;
  }
    @Override public Socket createSocket(Socket s, String host, int port, boolean autoClose)
   */
   * limit.
    if (maxConnectionIdleInNanos < MIN_MAX_CONNECTION_IDLE_NANO) {
    } else if (creds instanceof SslSocketFactoryServerCredentials.ServerCredentials) {
      return new HandshakerSocketFactoryResult(

 * @since 1.49.0
        Preconditions.checkNotNull(scheduledExecutorService, "scheduledExecutorService"));
import io.grpc.Internal;
  ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool =
    this.transportTracerFactory = transportTracerFactory;
   * Specify the most aggressive keep-alive time clients are permitted to configure. The server will
import com.google.errorprone.annotations.DoNotCall;

   * RPCs on the connection. Defaults to {@code false}.
      return socketFactory.getDefaultCipherSuites();
   * cancelled, allowing the connection to terminate. {@code Long.MAX_VALUE} nano seconds or an
    return this;
import java.util.logging.Logger;
   * Override the default {@link ServerSocketFactory} used to listen. If the socket factory is not

    keepAliveTimeoutNanos = timeUnit.toNanos(keepAliveTimeout);
  public OkHttpServerBuilder keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
    @Override public String[] getDefaultCipherSuites() {
  final SocketAddress listenAddress;
  long maxConnectionAgeInNanos = MAX_CONNECTION_AGE_NANOS_DISABLED;
   * what they use and accept.
   * max connection age.
  private static final long MIN_MAX_CONNECTION_AGE_NANO = TimeUnit.SECONDS.toNanos(1L);
      SocketAddress address, HandshakerSocketFactory handshakerSocketFactory) {
          break;
  }
    }
      this.factory = factory;
  }
   * @return this
import io.grpc.InsecureServerCredentials;
  /**
    @Override public Socket createSocket(
  @CanIgnoreReturnValue
      maxConnectionAgeInNanos = MAX_CONNECTION_AGE_NANOS_DISABLED;
    }
  @Internal
   * <p>The implementation does not currently limit memory usage; this value is checked only after
  static final class ClientCertRequestingSocketFactory extends SSLSocketFactory {
      return HandshakerSocketFactoryResult.factory(new TlsServerHandshakerSocketFactory(
 * limitations under the License.
  protected ServerBuilder<?> delegate() {
        } catch (GeneralSecurityException gse) {
          (SslSocketFactoryServerCredentials.ServerCredentials) creds;
    private final SSLSocketFactory socketFactory;
    public static HandshakerSocketFactoryResult error(String error) {
          // NOOP; this is the SSLContext default
      SslSocketFactoryServerCredentials.ServerCredentials factoryCreds =
  static final long MAX_CONNECTION_AGE_NANOS_DISABLED = Long.MAX_VALUE;
  }


  public OkHttpServerBuilder flowControlWindow(int flowControlWindow) {
    keepAliveTimeNanos = KeepAliveManager.clampKeepAliveTimeInNanos(keepAliveTimeNanos);
      this.socketFactory = socketFactory;
  }

import io.grpc.internal.SharedResourcePool;
      this.required = required;
import io.grpc.internal.GrpcUtil;
    maxInboundMessageSize = bytes;
          new TlsServerHandshakerSocketFactory(factoryCreds));
   */
  }
          tm = createTrustManager(tlsCreds.getRootCertificates());
import java.net.SocketAddress;
        keepAliveTime);

      if (tlsCreds.getKeyManagers() != null) {
  int maxInboundMetadataSize = GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE;
        InetAddress host, int port, InetAddress localAddress, int localPort) throws IOException {
   * the future if the service becomes more restrictive. When unthrottled, keep-alives can cause a

   * @see #permitKeepAliveWithoutCalls(boolean)
   *
  /**
        try {
      } else if (tlsCreds.getRootCertificates() != null) {
      }
  }
      SSLSocket sslSocket = (SSLSocket) s;
      return apply(socketFactory.createSocket(s, host, port, autoClose));
    }
  final HandshakerSocketFactory handshakerSocketFactory;
  @CanIgnoreReturnValue
      ChoiceServerCredentials choiceCreds = (ChoiceServerCredentials) creds;
      this.transportExecutorPool = DEFAULT_TRANSPORT_EXECUTOR_POOL;
      ScheduledExecutorService scheduledExecutorService) {
        Preconditions.checkNotNull(handshakerSocketFactory, "handshakerSocketFactory");
        }
import io.grpc.internal.InternalServer;
  }

    }
  int maxConcurrentCallsPerConnection = MAX_CONCURRENT_STREAMS;
  @Override
public final class OkHttpServerBuilder extends ForwardingServerBuilder<OkHttpServerBuilder> {
    }
    return this;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1785")
   * gracefully terminated. Idleness duration is defined since the most recent time the number of
   * significant amount of traffic and CPU usage, so clients and servers should be conservative in
      for (ServerCredentials innerCreds : choiceCreds.getCredentialsList()) {
    public static HandshakerSocketFactoryResult factory(HandshakerSocketFactory factory) {
    Preconditions.checkArgument(keepAliveTimeout > 0L, "keepalive timeout must be positive");

  public OkHttpServerBuilder maxConnectionAgeGrace(long maxConnectionAgeGrace, TimeUnit timeUnit) {
        HandshakerSocketFactoryResult result = handshakerSocketFactoryFrom(innerCreds);
   * value might be increased, and {@code Long.MAX_VALUE} nano seconds or an unreasonably large
   * @deprecated Use {@link #forPort(int, ServerCredentials)} instead
          return HandshakerSocketFactoryResult.error(
   * Override the default executor necessary for internal transport use.
  @Override
  static final long MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE = Long.MAX_VALUE;
    keepAliveTimeNanos = timeUnit.toNanos(keepAliveTime);
    checkArgument(maxConnectionAgeGrace >= 0L, "max connection age grace must be non-negative: %s",
          TlsServerCredentials.Feature.MTLS, TlsServerCredentials.Feature.CUSTOM_MANAGERS);
    }
          log.log(Level.FINE, "Exception loading private key from credential", gse);
      StringBuilder error = new StringBuilder();
  }
  /**
    } else {
   * Always throws, to shadow {@code ServerBuilder.forPort()}.
import io.grpc.ServerBuilder;
   */
  static final int MAX_CONCURRENT_STREAMS = Integer.MAX_VALUE;

    return new OkHttpServerBuilder(address, result.factory);
import io.grpc.ServerCredentials;
      SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
          log.log(Level.FINE, "Exception loading root certificates from credential", gse);
  public OkHttpServerBuilder keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
    }
   * @throws IllegalArgumentException if bytes is non-positive
   */
    }
   *
    @Override public String[] getSupportedCipherSuites() {
      if (required) {
import static com.google.common.base.Preconditions.checkArgument;
   *
        maxConnectionIdle);
    } else {
/**

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.security.GeneralSecurityException;
      maxConnectionAgeInNanos = MIN_MAX_CONNECTION_AGE_NANO;
              "Unable to load root certificates: " + gse.getMessage());
        error.append(", ");
 * Copyright 2022 The gRPC Authors
  }
  }
 * Licensed under the Apache License, Version 2.0 (the "License");



    @Override public Socket createSocket(InetAddress host, int port) throws IOException {
   */
    checkArgument(maxConnectionAge > 0L, "max connection age must be positive: %s",
    if (socketFactory == null) {
      if (!(s instanceof SSLSocket)) {
   * unreasonably large value are considered infinite.
      return apply(socketFactory.createSocket(host, port, localHost, localPort));
  TransportTracer.Factory transportTracerFactory = TransportTracer.getDefaultFactory();
              + "unsupported. Use unencrypted file or KeyManager");
   * the channel is built, the builder will use a static thread pool.
        case NONE:
      Set<TlsServerCredentials.Feature> incomprehensible =
import io.grpc.ForwardingServerBuilder;
    }
   *
  long maxConnectionAgeGraceInNanos = MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;
  int flowControlWindow = DEFAULT_FLOW_CONTROL_WINDOW;
   * defaults to 4 MiB. The default provides protection to servers who haven't considered the
          sslSocketFactory = new ClientCertRequestingSocketFactory(sslSocketFactory, false);
 *     http://www.apache.org/licenses/LICENSE-2.0

    if (maxConnectionAgeGraceInNanos >= AS_LARGE_AS_INFINITE) {
    this.scheduledExecutorServicePool = new FixedObjectPool<>(
  long keepAliveTimeoutNanos = GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS;
  final ServerImplBuilder serverImplBuilder = new ServerImplBuilder(this::buildTransportServers);
    checkArgument(keepAliveTime >= 0, "permit keepalive time must be non-negative: %s",
 */
   * added to it. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value will disable
      OkHttpChannelBuilder.DEFAULT_TRANSPORT_EXECUTOR_POOL;
  public OkHttpServerBuilder permitKeepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
    return this;
  static final class HandshakerSocketFactoryResult {
    Preconditions.checkState(flowControlWindow > 0, "flowControlWindow must be positive");
import io.grpc.internal.ObjectPool;
  public static OkHttpServerBuilder forPort(SocketAddress address, ServerCredentials creds) {
    maxConnectionIdleInNanos = timeUnit.toNanos(maxConnectionIdle);
    @Override public Socket createSocket(String host, int port) throws IOException {
   *
      this.error = error;
   * to shutdown the executor when appropriate.
  public OkHttpServerBuilder maxConcurrentCallsPerConnection(int maxConcurrentCallsPerConnection) {

      return apply(socketFactory.createSocket(host, port, localAddress, localPort));
 *
      } else {
   */
    }

import io.grpc.ServerStreamTracer;

   * value will disable keepalive. Defaults to two hours.
    if (result.error != null) {
   * small value might be increased. Defaults to 20 seconds.
  }
        sslSocket.setNeedClientAuth(true);
    private Socket apply(Socket s) throws IOException {
  /**
import javax.net.ssl.SSLContext;
   */
  }
  private static final int DEFAULT_FLOW_CONTROL_WINDOW = 65535;
   */
    }
      if (!incomprehensible.isEmpty()) {
import java.util.concurrent.Executor;
        sslSocket.setWantClientAuth(true);
  private static final ObjectPool<Executor> DEFAULT_TRANSPORT_EXECUTOR_POOL =
      SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);
    Preconditions.checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
      switch (tlsCreds.getClientAuth()) {
import java.net.Socket;
    return this;
      return new HandshakerSocketFactoryResult(
   * try to detect clients exceeding this rate and when detected will forcefully close the
      List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
  public static OkHttpServerBuilder forPort(int port) {
   */
      throw new IllegalArgumentException(result.error);
    return this;
    public final HandshakerSocketFactory factory;

  @Override
    return this;
   * usage.
  /**

    return this;

import javax.net.ssl.SSLSocket;
          break;
    }
  InternalServer buildTransportServers(

   * @param bytes the maximum number of bytes a single message can be.
   * @throws IllegalArgumentException if time is not positive
        case REQUIRE:
      return sslSocket;
   * <p>This value should be at least multiple times the RTT to allow for lost packets.
    this.maxConcurrentCallsPerConnection = maxConcurrentCallsPerConnection;

    return this;
   * @throws IllegalArgumentException if timeout is not positive
  }
    if (maxConnectionAgeInNanos < MIN_MAX_CONNECTION_AGE_NANO) {
        km = tlsCreds.getKeyManagers().toArray(new KeyManager[0]);
  long maxConnectionIdleInNanos = MAX_CONNECTION_IDLE_NANOS_DISABLED;
   * Sets the time without read activity before sending a keepalive ping. An unreasonably small

    this.flowControlWindow = flowControlWindow;
          return HandshakerSocketFactoryResult.error("byte[]-based private key with password "
    this.listenAddress = Preconditions.checkNotNull(address, "address");
    this.maxInboundMetadataSize = bytes;

      KeyManager[] km = null;
  /**
          return HandshakerSocketFactoryResult.error(
  /**
   * keep-alive without approval from the service owner. Otherwise, they may experience failures in
      return HandshakerSocketFactoryResult.factory(new PlaintextHandshakerSocketFactory());

        case OPTIONAL:
        default:

      if (tlsCreds.getTrustManagers() != null) {

  }
        return HandshakerSocketFactoryResult.error(
      this.socketFactory = ServerSocketFactory.getDefault();
   *
  private static final long AS_LARGE_AS_INFINITE = TimeUnit.DAYS.toNanos(1000L);
    return this;
  }
  private static final Logger log = Logger.getLogger(OkHttpServerBuilder.class.getName());
   * application.
      } catch (GeneralSecurityException gse) {
        maxConnectionAge);
 *
   * @see #maxConnectionAge(long, TimeUnit)
  private static final long MIN_MAX_CONNECTION_IDLE_NANO = TimeUnit.SECONDS.toNanos(1L);
          sslSocketFactory = new ClientCertRequestingSocketFactory(sslSocketFactory, true);
    Preconditions.checkArgument(bytes >= 0, "negative max bytes");
import java.util.logging.Level;
    throw new UnsupportedOperationException("Use forPort(int, ServerCredentials) instead");
import javax.net.ssl.TrustManager;
      return apply(socketFactory.createSocket(host, port));
          "Unsupported credential type: " + creds.getClass().getName());
   */
   * Sets a custom max connection age, connection lasting longer than which will be gracefully
    permitKeepAliveTimeInNanos = timeUnit.toNanos(keepAliveTime);
import io.grpc.okhttp.internal.Platform;
   * be increased. {@code Long.MAX_VALUE} nano seconds or an unreasonably large value will disable
              "Unable to load private key: " + gse.getMessage());
      return socketFactory.getSupportedCipherSuites();
   */
  @Override
   * max connection idle.
      this.socketFactory = Preconditions.checkNotNull(socketFactory, "socketFactory");
          new SslSocketFactoryServerCredentials.ServerCredentials(sslSocketFactory)));
  public OkHttpServerBuilder maxInboundMessageSize(int bytes) {
   *
    if (maxConnectionIdleInNanos >= AS_LARGE_AS_INFINITE) {
    return this;
   * Sets the maximum message size allowed to be received on the server. If not called, defaults to
import java.util.EnumSet;
   * Sets a custom grace time for the graceful connection termination. Once the max connection age
      }
 *
  @Override
  /**
   * @param bytes the maximum size of received metadata
  void setStatsEnabled(boolean value) {
        tm = tlsCreds.getTrustManagers().toArray(new TrustManager[0]);
    return new OkHttpServer(this, streamTracerFactories, serverImplBuilder.getChannelz());
  /**
              "Unknown TlsServerCredentials.ClientAuth value: " + tlsCreds.getClientAuth());

    }
   * Sets whether to allow clients to send keep-alive HTTP/2 PINGs even if there are no outstanding

   * Creates a builder for a server listening on {@code address}.
import java.util.List;
    }

import java.net.InetSocketAddress;
          return HandshakerSocketFactoryResult.error(
  @Override
        if (result.error == null) {
   * is reached, RPCs have the grace time to complete. RPCs that do not complete in time will be
  /**

import java.util.Set;
   * @return this
  @Override
        "max must be positive: %s", maxConcurrentCallsPerConnection);
      }
    this.handshakerSocketFactory =
  @Deprecated
    Preconditions.checkArgument(keepAliveTime > 0L, "keepalive time must be positive");
      try {
    }
   * Creates a builder for a server listening on {@code port}.
        if (tlsCreds.getPrivateKeyPassword() != null) {
      } // else don't have a client cert
        try {
        }
   * Sets a custom max connection idle time, connection being idle for longer than which will be
    @Override public Socket createSocket(
          tlsCreds.incomprehensible(understoodTlsFeatures);

      }
    if (transportExecutor == null) {
   * @throws IllegalArgumentException if bytes is negative.
  /**
          Preconditions.checkNotNull(factory, "factory"), null);
      return HandshakerSocketFactoryResult.factory(
 *

   */
   * set or set to null, a default one will be used.
  @CanIgnoreReturnValue
  public OkHttpServerBuilder permitKeepAliveWithoutCalls(boolean permit) {
  }
    return this;
              tlsCreds.getCertificateChain(), tlsCreds.getPrivateKey());
import io.grpc.ChoiceServerCredentials;

  }
 * You may obtain a copy of the License at
            "TLS features not understood: " + incomprehensible);
  long permitKeepAliveTimeInNanos = TimeUnit.MINUTES.toNanos(5);
   * terminated. An unreasonably small value might be increased.  A random jitter of +/-10% will be
import javax.net.ssl.SSLSocketFactory;
import java.io.IOException;
      maxConnectionAgeGraceInNanos = MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;
 * See the License for the specific language governing permissions and
      // Bump keepalive time to infinite. This disables keepalive.
        maxConnectionAgeGrace);
   */
    return this;
    }
import com.google.errorprone.annotations.CanIgnoreReturnValue;
  public OkHttpServerBuilder maxConnectionIdle(long maxConnectionIdle, TimeUnit timeUnit) {
  OkHttpServerBuilder setTransportTracerFactory(TransportTracer.Factory transportTracerFactory) {
    } else {
      TlsServerCredentials tlsCreds = (TlsServerCredentials) creds;
 * you may not use this file except in compliance with the License.
   * without any read activity on the connection, the connection is considered dead. An unreasonably
import java.util.concurrent.TimeUnit;
  public OkHttpServerBuilder scheduledExecutorService(
        String host, int port, InetAddress localHost, int localPort) throws IOException {
      TrustManager[] tm = null;
   *
   *
 * Unless required by applicable law or agreed to in writing, software
  @DoNotCall("Always throws. Use forPort(int, ServerCredentials) instead")

   */
    }
import com.google.common.base.Preconditions;
    checkArgument(maxConcurrentCallsPerConnection > 0,
    private final boolean required;
   *
   * Sets a time waiting for read activity after sending a keepalive ping. If the time expires
  /**
    private HandshakerSocketFactoryResult(HandshakerSocketFactory factory, String error) {
    this.serverImplBuilder.setStatsEnabled(value);
        sslContext.init(km, tm, null);
          break;

import static io.grpc.internal.CertificateUtils.createTrustManager;
  /**
import io.grpc.ExperimentalApi;
import io.grpc.internal.FixedObjectPool;
  @Override
/*
      return HandshakerSocketFactoryResult.error(error.substring(2));
        throw new RuntimeException("TLS Provider failure", gse);
    public ClientCertRequestingSocketFactory(SSLSocketFactory socketFactory, boolean required) {
import io.grpc.internal.KeepAliveManager;
  public OkHttpServerBuilder socketFactory(ServerSocketFactory socketFactory) {
  }


   * <p>The channel does not take ownership of the given executor. It is the caller' responsibility
  /**

    if (keepAliveTimeNanos >= AS_LARGE_AS_INFINITE) {
  public static OkHttpServerBuilder forPort(int port, ServerCredentials creds) {
   *
  public OkHttpServerBuilder transportExecutor(Executor transportExecutor) {
  boolean permitKeepAliveWithoutCalls;
  }
   * Sets the maximum size of metadata allowed to be received. Defaults to 8 KiB.
import io.grpc.internal.TransportTracer;
    } else if (creds instanceof ChoiceServerCredentials) {
    checkArgument(maxConnectionIdle > 0L, "max connection idle must be positive: %s",
    }
          km = OkHttpChannelBuilder.createKeyManager(
        }
    if (maxConnectionAgeInNanos >= AS_LARGE_AS_INFINITE) {
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.TlsServerCredentials;

    permitKeepAliveWithoutCalls = permit;
   * Provides a custom scheduled executor service.
   * outstanding RPCs became zero or the connection establishment. An unreasonably small value might


        error.append(result.error);
   * connection. The default is 5 minutes.
   * @return this
   * the metadata is decoded from the wire. It does prevent large metadata from being passed to the
    return this;
  @Override
      }
  ServerSocketFactory socketFactory = ServerSocketFactory.getDefault();
  /**

          null, Preconditions.checkNotNull(error, "error"));
      keepAliveTimeNanos = GrpcUtil.KEEPALIVE_TIME_NANOS_DISABLED;
          return result;
    public final String error;
    maxConnectionAgeGraceInNanos = timeUnit.toNanos(maxConnectionAgeGrace);
    return this;
  /**
  public OkHttpServerBuilder maxInboundMetadataSize(int bytes) {

   */
  }
        sslContext = SSLContext.getInstance("TLS", Platform.get().getProvider());

            "SocketFactory " + socketFactory + " did not produce an SSLSocket: " + s.getClass());
      }
        throws IOException {
      maxConnectionIdleInNanos = MAX_CONNECTION_IDLE_NANOS_DISABLED;
   * The maximum number of concurrent calls permitted for each incoming connection. Defaults to no


   *
    }
  // @VisibleForTesting
    }
   */
   * <p>It's an optional parameter. If the user has not provided a scheduled executor service when
      } else if (tlsCreds.getPrivateKey() != null) {
 * Build servers with the OkHttp transport.
   * @see #permitKeepAliveTime(long, TimeUnit)
  ObjectPool<Executor> transportExecutorPool = DEFAULT_TRANSPORT_EXECUTOR_POOL;
  private static final EnumSet<TlsServerCredentials.Feature> understoodTlsFeatures =
  }
    if (creds instanceof TlsServerCredentials) {
