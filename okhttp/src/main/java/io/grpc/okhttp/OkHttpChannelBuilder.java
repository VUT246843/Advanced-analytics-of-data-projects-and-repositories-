    keepAliveTimeoutNanos = KeepAliveManager.clampKeepAliveTimeoutInNanos(keepAliveTimeoutNanos);
import javax.net.ssl.KeyManagerFactory;
   *
  }

          .withCallCredentials(compCreds.getCallCredentials());
 *
  @VisibleForTesting
   * Provides a custom scheduled executor service.
  private ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool =

   * to provide.</p>
    return this;
  }
import javax.annotation.Nullable;
        }
        new OkHttpChannelTransportFactoryBuilder(),
          tooManyPingsRunnable,
   * {@link io.grpc.NameResolver}.

        new OkHttpChannelTransportFactoryBuilder(),
    try {
      new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS)
   */

   *
    Preconditions.checkState(!freezeSecurityConfiguration,
  }
      if (closed) {
            sslSocketFactory = sslContext.getSocketFactory();

    @CheckReturnValue
          return sslSocketFactory;

    Preconditions.checkArgument(keepAliveTime > 0L, "keepalive time must be positive");
        boolean enableKeepAlive,
import io.grpc.okhttp.internal.Platform;
import io.grpc.CompositeCallCredentials;
          keepAliveTimeNanosState.backoff();
   */
          connectionSpec,
      };

   *
  public OkHttpChannelBuilder sslSocketFactory(SSLSocketFactory factory) {
import io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider;
      TlsChannelCredentials tlsCreds = (TlsChannelCredentials) creds;
    } catch (IOException ex) {
   * {@inheritDoc}
          (SslSocketFactoryChannelCredentials.ChannelCredentials) creds;
  private NegotiationType negotiationType = NegotiationType.TLS;
      this.keepAliveTimeoutNanos = keepAliveTimeoutNanos;
 * you may not use this file except in compliance with the License.
            .cipherSuites(cipherSuites)
      } else if (tlsCreds.getRootCertificates() != null) {
   *
  private HostnameVerifier hostnameVerifier;
  public static OkHttpChannelBuilder forAddress(String host, int port) {
   * is {@link #DEFAULT_FLOW_CONTROL_WINDOW}).
    }
  public static OkHttpChannelBuilder forTarget(String target) {
    Preconditions.checkState(!freezeSecurityConfiguration,
import com.google.common.base.Preconditions;
  static KeyManager[] createKeyManager(byte[] certChain, byte[] privateKey)
      if (this.callCredentials != null) {
          .cipherSuites(
    private final ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool;
import io.grpc.ChannelCredentials;
    this.freezeSecurityConfiguration = false;
  /**
    InputStream certChainStream = new ByteArrayInputStream(certChain);
   * @since 1.6.0
    final ConnectionSpec connectionSpec;
    return this;
    }
    }

  }
    @Nullable final SSLSocketFactory sslSocketFactory;
          socketFactory,
  }
   *


          tm = createTrustManager(tlsCreds.getRootCertificates());

        @Nullable SocketFactory socketFactory,
  /**
     * directly without an upgrade.
          options.getAuthority(),
        @Override
        @Override
import io.grpc.ForwardingChannelBuilder2;
        "Cannot change security when using ChannelCredentials");

    KeyManagerFactory keyManagerFactory =
    final Executor executor;
      SslSocketFactoryResult result = sslSocketFactoryFrom(channelCreds);
    try {
      case TLS:

  }
    this.maxInboundMetadataSize = bytes;
   *
        hostnameVerifier,
      String target, ChannelCredentials channelCreds, CallCredentials callCreds,
    this.negotiationType = factory == null ? NegotiationType.PLAINTEXT : NegotiationType.TLS;
  @Override

      return new SslSocketFactoryResult(factory, callCreds, null);
        return null;
  private final ManagedChannelImplBuilder managedChannelImplBuilder;
        new FixedObjectPool<>(checkNotNull(scheduledExecutorService, "scheduledExecutorService"));
      } else if (tlsCreds.getPrivateKey() != null) {
        transportTracerFactory,
    @Override
  public OkHttpChannelBuilder socketFactory(@Nullable SocketFactory socketFactory) {
   *
  public OkHttpChannelBuilder maxInboundMessageSize(int max) {
  private static final long AS_LARGE_AS_INFINITE = TimeUnit.DAYS.toNanos(1000L);
import javax.net.ssl.SSLContext;
    private final long keepAliveTimeNanos;
    try {
   *
  /**
   * @since 1.11.0

    if (transportExecutor == null) {
   */
   * {@inheritDoc}
            true, keepAliveTimeNanosState.get(), keepAliveTimeoutNanos, keepAliveWithoutCalls);

          "Unsupported credential type: " + creds.getClass().getName());
        return SslSocketFactoryResult.error(
      this.maxMessageSize = maxMessageSize;
 *
    return new OkHttpChannelBuilder(target);
  }
          flowControlWindow,
import io.grpc.internal.TransportTracer;
          keepAliveTimeoutNanos,
import io.grpc.okhttp.internal.ConnectionSpec;
          options.getHttpConnectProxiedSocketAddress(),
   * </p>
        return null;
        }
      return SslSocketFactoryResult.plaintext();
import io.grpc.internal.ManagedChannelImplBuilder;
   */
  static final ConnectionSpec INTERNAL_DEFAULT_CONNECTION_SPEC =
import java.util.Collections;
      this.connectionSpec = connectionSpec;
   *
    public static SslSocketFactoryResult error(String error) {
import javax.net.SocketFactory;
  private int flowControlWindow = DEFAULT_FLOW_CONTROL_WINDOW;

   * @throws IllegalArgumentException if bytes is non-positive
        ChannelCredentials channelCredentials) {

        sslContext.init(km, tm, null);
   * Sets the connection specification used for secure connections.

    Preconditions.checkArgument(bytes > 0, "maxInboundMetadataSize must be > 0");
        throw new RuntimeException("TLS Provider failure", gse);
  }
   *         If {@code connectionSpec} is not with TLS
  }
   * <p>With TLS enabled, a default {@link SSLSocketFactory} is created using the best {@link
    }
      try {
    return this;
      }
          options.getUserAgent(),
   */
  protected ManagedChannelBuilder<?> delegate() {
   * Set the hostname verifier to use when using TLS negotiation. The hostnameVerifier is only used
    Preconditions.checkState(!freezeSecurityConfiguration,
   * request body in the query params.
    try {
      }
        km = tlsCreds.getKeyManagers().toArray(new KeyManager[0]);
    final boolean useGetForSafeMethods;
        } catch (GeneralSecurityException gse) {

   * to override the socket factory used.


    this.channelCredentials = channelCreds;
  }
          .tlsVersions(/*TlsVersion.TLS_1_3,*/ TlsVersion.TLS_1_2)
import javax.net.ssl.TrustManager;
        boolean keepAliveWithoutCalls,
      // Bump keepalive time to infinite. This disables keepalive.
  static TrustManager[] createTrustManager(byte[] rootCerts) throws GeneralSecurityException {
   * Creates a new builder for the given target that will be resolved by
  }
      this.channelCredentials = channelCredentials;

  // @VisibleForTesting
import java.util.Set;
  private boolean keepAliveWithoutCalls;

import java.util.logging.Level;
  private int maxInboundMessageSize = GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
        createSslSocketFactory(),

          TlsChannelCredentials.Feature.MTLS, TlsChannelCredentials.Feature.CUSTOM_MANAGERS);
      ks.load(null, null);
  public OkHttpChannelBuilder transportExecutor(@Nullable Executor transportExecutor) {
  private SSLSocketFactory sslSocketFactory;
   */

   * {@inheritDoc}
  /**
    final ScheduledExecutorService scheduledExecutorService;
    this.freezeSecurityConfiguration = true;
     */
    final TransportTracer.Factory transportTracerFactory;
   * @since 1.3.0

      default:
    } else if (creds instanceof InsecureChannelCredentials) {
  public static OkHttpChannelBuilder forAddress(String host, int port, ChannelCredentials creds) {
   * If true, indicates that the transport may use the GET method for RPCs, and may include the
            "TLS features not understood: " + incomprehensible);
  /**
import io.grpc.InsecureChannelCredentials;
          .supportsTlsExtensions(true)
        SslSocketFactoryResult result = sslSocketFactoryFrom(innerCreds);

      case PLAINTEXT:
    return this;
import java.util.Collection;
 * Unless required by applicable law or agreed to in writing, software
    @Override
import java.net.InetSocketAddress;
      this.error = error;
      EnumSet.of(
        keepAliveTimeNanos,
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @return this
              // TLS 1.3 does not work so far. See issues:
  }
    @Nullable
    public ScheduledExecutorService getScheduledExecutorService() {
 *     http://www.apache.org/licenses/LICENSE-2.0
      this.hostnameVerifier = hostnameVerifier;
    /**
    Preconditions.checkState(flowControlWindow > 0, "flowControlWindow must be positive");
    return new OkHttpChannelBuilder(host, port);
   *
    public SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds) {
  private long keepAliveTimeNanos = KEEPALIVE_TIME_NANOS_DISABLED;
              + "Use unencrypted file or KeyManager");
        TransportTracer.Factory transportTracerFactory,
    return this;
  }
   * used.
  }
          scheduledExecutorServicePool,
package io.grpc.okhttp;
   * <p>By default a modern, HTTP/2-compatible spec will be used.
        }

              //
    return this;
        "Cannot change security when using ChannelCredentials");
      implements ChannelBuilderDefaultPortProvider {
public final class OkHttpChannelBuilder extends ForwardingChannelBuilder2<OkHttpChannelBuilder> {
   * connection, use {@link #usePlaintext()} instead.
      return io.grpc.internal.CertificateUtils.createTrustManager(rootCertsStream);
  }
    keepAliveTimeNanos = KeepAliveManager.clampKeepAliveTimeInNanos(keepAliveTimeNanos);
    SslSocketFactoryResult result = sslSocketFactoryFrom(creds);
  OkHttpTransportFactory buildTransportFactory() {
    negotiationType = NegotiationType.TLS;
  void setStatsEnabled(boolean value) {
  }
      return new SwapChannelCredentialsResult(factory, result.callCredentials);
   */
import io.grpc.internal.ClientTransportFactory;
   * @return this
        } catch (GeneralSecurityException gse) {
        }
  private static final Resource<Executor> SHARED_EXECUTOR =
    if (result.error != null) {
    public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
      }
  }
        public Executor create() {
      this.keepAliveWithoutCalls = keepAliveWithoutCalls;
   * the metadata is decoded from the wire. It does prevent large metadata from being passed to the
   * RESOURCE_EXHAUSTED.
import java.security.GeneralSecurityException;
  public static final int DEFAULT_FLOW_CONTROL_WINDOW = 65535;
        }

    this.managedChannelImplBuilder.enableCheckAuthority();
      return OkHttpChannelBuilder.this.getDefaultPort();
   * @throws IllegalArgumentException
   * @param tlsVersions List of tls versions.
      this.enableKeepAlive = enableKeepAlive;
    }
   * <p>This method is only used when building a secure connection. For plaintext
          .build();
    TLS,
      SslSocketFactoryChannelCredentials.ChannelCredentials factoryCreds =
  @Internal
import java.io.InputStream;
          enableKeepAlive,
              //CipherSuite.TLS_AES_256_GCM_SHA384,
      return scheduledExecutorService;
    private OkHttpTransportFactory(
  private TransportTracer.Factory transportTracerFactory = TransportTracer.getDefaultFactory();
   *
import java.security.KeyStore;
      TrustManager[] tm = null;
      this.executor = executorPool.getObject();
  @Internal
    private SslSocketFactoryResult(SSLSocketFactory factory, CallCredentials creds, String error) {

  }
        boolean useGetForSafeMethods,
    }
  private final class OkHttpChannelDefaultPortProvider
  @Override
      }
          if (sslSocketFactory == null) {
      Runnable tooManyPingsRunnable = new Runnable() {
          maxMessageSize,
   * <p>The implementation does not currently limit memory usage; this value is checked only after
        } catch (GeneralSecurityException gse) {
        int maxMessageSize,
  private ObjectPool<Executor> transportExecutorPool = DEFAULT_TRANSPORT_EXECUTOR_POOL;
        throw new AssertionError(negotiationType + " not handled");

    negotiationType = NegotiationType.TLS;
      } // else use system default
      if (error != null) {

   */
   * {@link java.security.Provider} available and is NOT based on
    public final String error;
import java.util.concurrent.ExecutorService;
  private OkHttpChannelBuilder(String host, int port) {
      if (tlsCreds.getTrustManagers() != null) {
    public ClientTransportFactory buildClientTransportFactory() {
  private final boolean freezeSecurityConfiguration;
   * @since 1.20.0

   *
  public OkHttpChannelBuilder tlsConnectionSpec(
        new OkHttpChannelDefaultPortProvider());
    } else if (creds instanceof SslSocketFactoryChannelCredentials.ChannelCredentials) {
              // https://github.com/grpc/grpc-java/issues/7765
        return GrpcUtil.DEFAULT_PORT_SSL;
  /** Sets the negotiation type for the HTTP/2 connection to plaintext. */
      if (closed) {
   * @param cipherSuites List of cipher suites.
  public OkHttpChannelBuilder hostnameVerifier(@Nullable HostnameVerifier hostnameVerifier) {
 * Copyright 2014 The gRPC Authors
  /** Creates a new builder with the given host and port. */
    return keyManagerFactory.getKeyManagers();
  @Nullable
      }
          inetSocketAddr,
  }
      return buildTransportFactory();
  private enum NegotiationType {
import javax.net.ssl.KeyManager;
              //CipherSuite.TLS_CHACHA20_POLY1305_SHA256
      executorPool.returnObject(executor);
  /**
   * @since  1.43.0
            .tlsVersions(tlsVersions)
        throw new AssertionError("Unknown negotiation type: " + type);
          log.log(Level.FINE, "Exception loading private key from credential", gse);
  public OkHttpChannelBuilder keepAliveWithoutCalls(boolean enable) {
import io.grpc.internal.FixedObjectPool;
   *
   * <p>If TLS is enabled a default {@link SSLSocketFactory} is created using the best
      implements ClientTransportFactoryBuilder {
      return SslSocketFactoryResult.error(error.substring(2));
        keepAliveWithoutCalls,
   *
    keyManagerFactory.init(ks, new char[0]);
 *
  SSLSocketFactory createSslSocketFactory() {
      OkHttpClientTransport transport = new OkHttpClientTransport(
    return this;
  private long keepAliveTimeoutNanos = DEFAULT_KEEPALIVE_TIMEOUT_NANOS;
   * <p>It's an optional parameter. If the user has not provided a scheduled executor service when
   * @since 1.3.0
      this.flowControlWindow = flowControlWindow;
      case TLS:
    /** Uses TLS ALPN/NPN negotiation, assumes an SSL connection. */
  }
              // TLS 1.3
    managedChannelImplBuilder = new ManagedChannelImplBuilder(
    KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
  OkHttpChannelBuilder setTransportTracerFactory(TransportTracer.Factory transportTracerFactory) {
  /**

          options.getEagAttributes(),
        error.append(result.error);
    public static SslSocketFactoryResult factory(
        KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
      case PLAINTEXT:
        ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool,
  /**
   *
   * <p>The channel does not take ownership of the given executor. It is the caller' responsibility
   * the channel is built, the builder will use a static cached thread pool.
import io.grpc.CallCredentials;
        error.append(", ");
   * Creates OkHttp transports. Exposed for internal use, as it should be private.
    @Nullable

import static com.google.common.base.Preconditions.checkNotNull;
      // TODO(carl-mastrangelo): Pass channelLogger in.
    return this;
   *
   *
          hostnameVerifier,
    if (keepAliveTimeNanos >= AS_LARGE_AS_INFINITE) {
   *
    this.transportTracerFactory = transportTracerFactory;
        if (result.error == null) {
  }
import java.security.cert.X509Certificate;
    this.managedChannelImplBuilder.setStatsEnabled(value);
   *
import java.io.ByteArrayInputStream;
    }
   * {@link SSLSocketFactory#getDefault}. To more precisely control the TLS configuration call
    } else if (creds instanceof CompositeChannelCredentials) {
        callCreds = new CompositeCallCredentials(this.callCredentials, callCreds);
  public OkHttpChannelBuilder useTransportSecurity() {
  @Deprecated
        if (tlsCreds.getPrivateKeyPassword() != null) {
  /**
        negotiationType = NegotiationType.PLAINTEXT;
    final SocketFactory socketFactory;
      StringBuilder error = new StringBuilder();
  @Override
   */

    final int maxInboundMetadataSize;
    }
import io.grpc.ManagedChannelBuilder;
              )
import io.grpc.util.CertificateUtils;
    }
  static SslSocketFactoryResult sslSocketFactoryFrom(ChannelCredentials creds) {
        SocketAddress addr, ClientTransportOptions options, ChannelLogger channelLogger) {
          executorPool,
import javax.net.ssl.SSLSocketFactory;
    final int maxMessageSize;
   */

   * if using TLS negotiation. If the hostname verifier is not set, a default hostname verifier is
    private final AtomicBackoff keepAliveBackoff;
      }
  public OkHttpChannelBuilder keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
   * @deprecated use {@link #usePlaintext()} or {@link #useTransportSecurity()} instead.
      GrpcUtil.closeQuietly(rootCertsStream);
      return SslSocketFactoryResult.error(
            .build();
      return new SslSocketFactoryResult(

import io.grpc.internal.KeepAliveManager;

import io.grpc.TlsChannelCredentials;
    this.managedChannelImplBuilder.disableCheckAuthority();
          result.factory,
        try {
   */

    }
        @Override
          return SslSocketFactoryResult.error("Unable to load private key: " + gse.getMessage());
  /** Creates a new builder for the given server host and port. */
      SSLContext sslContext;
      com.squareup.okhttp.ConnectionSpec connectionSpec) {

  /**
    Preconditions.checkState(!freezeSecurityConfiguration,
      throws GeneralSecurityException {
    /** {@code null} implies plaintext if {@code error == null}. */
  }
      };
   *
    } finally {
  }
        long keepAliveTimeNanos,

    return new OkHttpTransportFactory(
  OkHttpChannelBuilder disableCheckAuthority() {
    @Override
import io.grpc.ExperimentalApi;
        return this;
    return this;
    public ConnectionClientTransport newClientTransport(
import io.grpc.internal.AtomicBackoff;
      for (ChannelCredentials innerCreds : choiceCreds.getCredentialsList()) {
  }

      GrpcUtil.closeQuietly(privateKeyStream);

    }
   */
      KeyManager[] km = null;
import io.grpc.internal.ConnectionClientTransport;

              CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256,
     * Just assume the connection is plaintext (non-SSL) and the remote endpoint supports HTTP/2
      throws GeneralSecurityException {
      if (tlsCreds.getKeyManagers() != null) {

   *
import io.grpc.ChoiceChannelCredentials;
  }
      case PLAINTEXT:

        scheduledExecutorServicePool,
import com.google.common.annotations.VisibleForTesting;
              CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384,
   * set or set to null, a default one will be used.
    return this;
   * Sets the negotiation type for the HTTP/2 connection to TLS (this is the default).
  public OkHttpChannelBuilder scheduledExecutorService(
   * Creates a new builder for the given target that will be resolved by
}
  private final class OkHttpChannelTransportFactoryBuilder
    }
   * Sets the negotiation type for the HTTP/2 connection.
    return this;
      return OkHttpChannelBuilder.getSupportedSocketAddressTypes();
    PrivateKey key;
   */
    }
      } // else don't have a client cert
import java.net.SocketAddress;
    InputStream privateKeyStream = new ByteArrayInputStream(privateKey);
  }
        public void run() {
  public static OkHttpChannelBuilder forTarget(String target, ChannelCredentials creds) {
    return this;
  private static final EnumSet<TlsChannelCredentials.Feature> understoodTlsFeatures =
    }
  public OkHttpChannelBuilder connectionSpec(
      }

  public OkHttpChannelBuilder maxInboundMetadataSize(int bytes) {
        }
    Preconditions.checkState(!freezeSecurityConfiguration,
        new OkHttpChannelDefaultPortProvider());
 * See the License for the specific language governing permissions and
    @Override
        negotiationType = NegotiationType.TLS;
          keepAliveTimeNanos,
        keepAliveTimeoutNanos,
import java.util.logging.Logger;
    return this;
      key = CertificateUtils.getPrivateKey(privateKey);

      this.useGetForSafeMethods = useGetForSafeMethods;
  }
        transport.enableKeepAlive(
    managedChannelImplBuilder = new ManagedChannelImplBuilder(target,
        break;
    }
        flowControlWindow,
    X509Certificate[] chain = CertificateUtils.getX509Certificates(certChain);
  private int maxInboundMetadataSize = Integer.MAX_VALUE;
          useGetForSafeMethods,
  }
  static final class OkHttpTransportFactory implements ClientTransportFactory {
      SharedResourcePool.forResource(SHARED_EXECUTOR);
  public OkHttpChannelBuilder keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
  /**
          return result;
      scheduledExecutorServicePool.returnObject(scheduledExecutorService);
  static KeyManager[] createKeyManager(InputStream certChain, InputStream privateKey)
      throw new IllegalArgumentException(result.error);
      this.transportExecutorPool = DEFAULT_TRANSPORT_EXECUTOR_POOL;
  OkHttpChannelBuilder(
        tm = tlsCreds.getTrustManagers().toArray(new TrustManager[0]);
  }
import io.grpc.ChannelLogger;
 * You may obtain a copy of the License at
          Preconditions.checkNotNull(transportTracerFactory, "transportTracerFactory");
   * {@link #overrideAuthority} is a safer alternative as it does not disable any security checks.
      return new SslSocketFactoryResult(
        "Cannot change security when using ChannelCredentials");
    }
  static final ObjectPool<Executor> DEFAULT_TRANSPORT_EXECUTOR_POOL =
  }
   *
import io.grpc.okhttp.internal.TlsVersion;
          tlsCreds.incomprehensible(understoodTlsFeatures);

   * For secure connection, provides a ConnectionSpec to specify Cipher suite and
    return this;

      ScheduledExecutorService scheduledExecutorService) {
   * effectively supply the same checks, you may be removing the security assurances that TLS aims
import static io.grpc.internal.GrpcUtil.DEFAULT_KEEPALIVE_TIMEOUT_NANOS;
      default:
   * Override the default {@link SSLSocketFactory} and enable TLS negotiation.
    this.sslSocketFactory = factory;
   * @see #keepAliveTime(long, TimeUnit)
    if (creds instanceof TlsChannelCredentials) {
    this.scheduledExecutorServicePool =
    this.socketFactory = socketFactory;
    return Collections.singleton(InetSocketAddress.class);
        connectionSpec,
   * java.security.Provider} available and is NOT based on {@link SSLSocketFactory#getDefault}. To
      // Shouldn't really happen, as we're not loading any data.
  }
   * replacing all default verification behavior. If the hostname verifier you supply does not
      this.maxInboundMetadataSize = maxInboundMetadataSize;
              // The following items should be sync with Netty's Http2SecurityUtil.CIPHERS.
    this(GrpcUtil.authorityFromHostAndPort(host, port));
              "Unable to load root certificates: " + gse.getMessage());
          log.log(Level.FINE, "Exception loading root certificates from credential", gse);
  }
    this.connectionSpec = new ConnectionSpec.Builder(true)
        public void close(Executor executor) {
      final AtomicBackoff.State keepAliveTimeNanosState = keepAliveBackoff.getState();
    public final CallCredentials callCredentials;
import com.google.errorprone.annotations.CheckReturnValue;
import io.grpc.CompositeChannelCredentials;
        "Cannot change security when using ChannelCredentials");
      GrpcUtil.closeQuietly(certChainStream);
import io.grpc.internal.SharedResourceHolder.Resource;

   */
    Preconditions.checkState(!freezeSecurityConfiguration,
      default:
    } finally {

        SSLSocketFactory factory) {
    @Override
          null, null, Preconditions.checkNotNull(error, "error"));
      case TLS:
   * TLS versions.
      throw new GeneralSecurityException("Unable to decode private key", uee);
    public int getDefaultPort() {
    } else {
      } catch (GeneralSecurityException gse) {
      if (enableKeepAlive) {
   * {@link io.grpc.NameResolver}.
        int maxInboundMetadataSize,
   * to shutdown the executor when appropriate.
      ClientTransportFactory factory = new OkHttpTransportFactory(
    final HostnameVerifier hostnameVerifier;
    }
    maxInboundMessageSize = max;
    Preconditions.checkArgument(max >= 0, "negative max");
    Preconditions.checkState(!freezeSecurityConfiguration,
   */
      if (result.error != null) {
    Preconditions.checkNotNull(tlsVersions, "tls versions must not null");
   * larger than this limit is received it will not be processed and the RPC will fail with
  }
    this.channelCredentials = null;
    } catch (IOException uee) {
import static io.grpc.internal.CertificateUtils.createTrustManager;
      this.sslSocketFactory = sslSocketFactory;
          throw new RuntimeException("TLS Provider failure", gse);

    return this;
      return SslSocketFactoryResult.factory(factoryCreds.getFactory());
   * more precisely control the TLS configuration call {@link #sslSocketFactory(SSLSocketFactory)}

        }
        @Nullable SSLSocketFactory sslSocketFactory,
          }
      new Resource<Executor>() {
          return Executors.newCachedThreadPool(GrpcUtil.getThreadFactory("grpc-okhttp-%d", true));
          this,

   * application.
    Preconditions.checkNotNull(type, "type");
   * the enforcement. Defaults to no limit ({@code Integer.MAX_VALUE}).
    }
   * <p>This method is only used when building a secure connection. For plaintext
  /**
  @Override
      return transport;
          channelCredentials);
      return SslSocketFactoryResult.factory(sslContext.getSocketFactory());
    }
          transportTracerFactory,

   * <p>Default: <code>TLS</code>
        ConnectionSpec connectionSpec,
      CompositeChannelCredentials compCreds = (CompositeChannelCredentials) creds;

    private final ObjectPool<Executor> executorPool;
   */
      Preconditions.checkNotNull(callCreds, "callCreds");
   *

    public final SSLSocketFactory factory;
   * <p>Be careful when setting a custom hostname verifier! By setting a non-null value, you are
   * Sets the maximum size of metadata allowed to be received. {@code Integer.MAX_VALUE} disables
            SSLContext sslContext = SSLContext.getInstance("Default", Platform.get().getProvider());
    private final boolean keepAliveWithoutCalls;
  @Override
  public OkHttpChannelBuilder flowControlWindow(int flowControlWindow) {
      this.transportTracerFactory =

 * distributed under the License is distributed on an "AS IS" BASIS,
        throw new RuntimeException("Unknown negotiation type: " + negotiationType);
      ChoiceChannelCredentials choiceCreds = (ChoiceChannelCredentials) creds;
    @Override
import java.io.IOException;

  /**
              CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384,
    }
  }
   *
/*
    return new OkHttpChannelBuilder(target, creds, result.callCredentials, result.factory);

          return SslSocketFactoryResult.error(
    return managedChannelImplBuilder;
            .supportsTlsExtensions(true)
      SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);
        transportExecutorPool,
    final int flowControlWindow;

    public SslSocketFactoryResult withCallCredentials(CallCredentials callCreds) {
      InetSocketAddress inetSocketAddr = (InetSocketAddress) addr;
    PLAINTEXT
      closed = true;
import io.grpc.internal.SharedResourcePool;

import javax.net.ssl.HostnameVerifier;
      this.transportExecutorPool = new FixedObjectPool<>(transportExecutor);
  private SocketFactory socketFactory;

    Preconditions.checkArgument(keepAliveTimeout > 0L, "keepalive timeout must be positive");
   *
          ((ExecutorService) executor).shutdown();
    keepAliveTimeNanos = timeUnit.toNanos(keepAliveTime);
  @Override
import io.grpc.internal.GrpcUtil;

        }
  /**
        sslContext = SSLContext.getInstance("TLS", Platform.get().getProvider());
import java.util.concurrent.TimeUnit;
   * @return this
      this.callCredentials = creds;
   */
import io.grpc.Internal;
   * Override the default {@link SocketFactory} used to create sockets. If the socket factory is not
  /**
   *
   * <p>This method should not be used to avoid hostname verification, even during testing, since

    private boolean closed;
        enableKeepAlive,
    }
   * {@link #sslSocketFactory} to override the socket factory used.
    }
      this.scheduledExecutorService = scheduledExecutorServicePool.getObject();
 * limitations under the License.
        @Nullable HostnameVerifier hostnameVerifier,
        break;
  @VisibleForTesting
  static Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {

   * @param bytes the maximum size of received metadata
    private final ChannelCredentials channelCredentials;
  private final ChannelCredentials channelCredentials;
      return createKeyManager(certChainStream, privateKeyStream);
  private final boolean useGetForSafeMethods = false;
    this.flowControlWindow = flowControlWindow;
        socketFactory,
import java.util.EnumSet;
    keepAliveWithoutCalls = enable;
      }
    private final long keepAliveTimeoutNanos;
  }
    }
  /** Identifies the negotiation used for starting up HTTP/2. */
      this.socketFactory = socketFactory;
  private ConnectionSpec connectionSpec = INTERNAL_DEFAULT_CONNECTION_SPEC;
        return;
  }
        target, channelCreds, callCreds,
    InputStream rootCertsStream = new ByteArrayInputStream(rootCerts);
      this.keepAliveTimeNanos = keepAliveTimeNanos;
          Preconditions.checkNotNull(factory, "factory"), null, null);
      this.factory = factory;
    switch (type) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          km = createKeyManager(tlsCreds.getCertificateChain(), tlsCreds.getPrivateKey());
        maxInboundMetadataSize,
   * Override the default executor necessary for internal transport use.
import io.grpc.internal.ObjectPool;
        useGetForSafeMethods,
            "Cannot change security when using ChannelCredentials");
   * @since 1.3.0
import static io.grpc.internal.GrpcUtil.KEEPALIVE_TIME_NANOS_DISABLED;
  static final class SslSocketFactoryResult {
  public OkHttpChannelBuilder negotiationType(io.grpc.okhttp.NegotiationType type) {
import java.util.concurrent.ScheduledExecutorService;
          channelCredentials);
    } else if (creds instanceof ChoiceChannelCredentials) {
  }
import io.grpc.okhttp.internal.CipherSuite;
   * Sets the maximum message size allowed for a single gRPC frame. If an inbound messages
    public void close() {
  @Override
    public static SslSocketFactoryResult plaintext() {
      if (!incomprehensible.isEmpty()) {
              CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256,
  /**
/** Convenience class for building channels with the OkHttp transport. */
    }
   * connection, use {@link #usePlaintext()} instead.

        maxInboundMessageSize,
  private OkHttpChannelBuilder(String target) {

  }
        "Cannot change security when using ChannelCredentials");

import java.util.concurrent.Executors;
      throw new GeneralSecurityException(ex);
    this.sslSocketFactory = factory;
    private final boolean enableKeepAlive;
      Set<TlsChannelCredentials.Feature> incomprehensible =
      this.executorPool = executorPool;
  /**
          String[] tlsVersions, String[] cipherSuites) {
  private static final Logger log = Logger.getLogger(OkHttpChannelBuilder.class.getName());
   * <p>By default a modern, HTTP/2-compatible spec will be used.

        "Cannot change security when using ChannelCredentials");
    } else {
              CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256,
  public OkHttpChannelBuilder usePlaintext() {
      SSLSocketFactory factory) {
        try {
    return this;
        return GrpcUtil.DEFAULT_PORT_PLAINTEXT;
   * @since 1.17.0
    @Override
   */
    boolean enableKeepAlive = keepAliveTimeNanos != KEEPALIVE_TIME_NANOS_DISABLED;
      return new SslSocketFactoryResult(null, null, null);
 */
  /**
      this.scheduledExecutorServicePool = scheduledExecutorServicePool;

  }
  }
    negotiationType = NegotiationType.PLAINTEXT;
import java.util.concurrent.Executor;
      return sslSocketFactoryFrom(compCreds.getChannelCredentials())
              //CipherSuite.TLS_AES_128_GCM_SHA256,
              CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256
          maxInboundMetadataSize,
  OkHttpChannelBuilder enableCheckAuthority() {
import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
        long keepAliveTimeoutNanos,
    Preconditions.checkNotNull(cipherSuites, "ciphers must not null");
    Preconditions.checkArgument(connectionSpec.isTls(), "plaintext ConnectionSpec is not accepted");
      this.keepAliveBackoff = new AtomicBackoff("keepalive time nanos", keepAliveTimeNanos);
  int getDefaultPort() {
    return forTarget(GrpcUtil.authorityFromHostAndPort(host, port), creds);
        ObjectPool<Executor> executorPool,
    ks.setKeyEntry("key", key, new char[0], chain);
      keepAliveTimeNanos = KEEPALIVE_TIME_NANOS_DISABLED;
    this.connectionSpec = Utils.convertSpec(connectionSpec);
    keepAliveTimeoutNanos = timeUnit.toNanos(keepAliveTimeout);
        throw new IllegalStateException("The transport factory is closed.");
    switch (negotiationType) {

    return this;
    this.hostnameVerifier = hostnameVerifier;
        channelCredentials);
        try {
    return this;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1785")
  /**
    switch (negotiationType) {
   */
          keepAliveWithoutCalls,
          return SslSocketFactoryResult.error("byte[]-based private key with password unsupported. "
   * Sets the flow control window in bytes. If not called, the default value
  @Override
  }
        int flowControlWindow,
   * @see io.grpc.okhttp.internal.OkHostnameVerifier

import java.security.PrivateKey;
    return this;
      }

