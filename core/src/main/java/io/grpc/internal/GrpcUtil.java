     */
    if (subchannel != null) {

      uri = new URI(null, authority, null, null, null);

      transport = null;
      // Timeout checking is inherently racy. RPCs with timeouts in the past ideally don't even get
     * @param code the HTTP/2 error code.

          Metadata.Key.of(GrpcUtil.MESSAGE_ENCODING, Metadata.ASCII_STRING_MARSHALLER);
          return Executors.unconfigurableScheduledExecutorService(service);
    // See also GrpcUtil.getTransportFromPickResult()
  }
   */
      if (hexCount == 0) {
  }
    @SuppressWarnings("ImmutableEnumChecker")
    private static Http2Error[] buildHttp2CodeMap() {
   * 



      }
   *   <li>The space character " " is converted into %20.
    if (status.getDescription() == null) {
      closeQuietly(message);
  public static String authorityFromHostAndPort(String host, int port) {
      } else if (timeoutNanos < cutoff * 1000L * 1000L * 1000L) {
      return status.getCode() + ": " + status.getDescription();
  /**
            Arrays.asList('!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '=')));
   */
import static com.google.common.base.Preconditions.checkArgument;
              1,
   * {@link io.grpc.Metadata.Key} for the message encoding header.
}
import java.util.concurrent.ScheduledExecutorService;
        return Status.Code.PERMISSION_DENIED;
     *
      checkArgument(serialized.length() > 0, "empty timeout");
  public static final Metadata.Key<String> TE_HEADER =
   * {@link io.grpc.Metadata.Key} for the Content-Type request/response header.
  }
          Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER);
        // This "forgets" the message of INTERNAL_ERROR while keeping the same status code.
   */
      }
   */
  /**
   * Returns the build version of gRPC.

        return unit.toHours(timeoutNanos) + "H";
        return unit.toMinutes(timeoutNanos) + "M";
     *
    }
      if (UNRESERVED_CHARACTERS.contains(c)
import io.grpc.ClientStreamTracer.StreamInfo;
  public static final ProxyDetector DEFAULT_PROXY_DETECTOR = new ProxyDetectorImpl();
    // Reserved to be set later by the lb as per the API contract of ClientTransport.newStream().
   */
   * Gets the User-Agent string for the gRPC transport.
    }
    public byte[] toAsciiString(byte[] value) {
   * Shared single-threaded executor for managing channel timers.
    try {
    @Override
import io.grpc.LoadBalancer.PickResult;
      };
        .setDaemon(daemon)
    }
  }
          encoded_authority.append('%');
    for (T i : iterable) {
  }

  }

        return false;
    } else {
          // the method does not exist, we give up.  Note that the method is not present in 1.6, but
      try {
      case HttpURLConnection.HTTP_FORBIDDEN:  // 403
        case 'H':
   * {@link io.grpc.Metadata.Key} for the Content-Type request/response header.
      }
import io.grpc.ProxiedSocketAddress;
    // Verify that the user Info is not provided.
          return TimeUnit.HOURS.toNanos(value);
   * consisting of an ASCII decimal representation of a number with at most 8 digits, followed by a
      builder.append(applicationUserAgent);
    }


  public static final Metadata.Key<String> MESSAGE_ENCODING_KEY =
   * Some status codes from the control plane are not appropritate to use in the data plane. If one
      }
    }

   */
   *
      long value = Long.parseLong(serialized.substring(0, serialized.length() - 1));

import java.util.Set;
   * @param nameFormat to apply to threads created by the factory.
      // do nothing except log
          Status.Code.OK,
      } catch (NullPointerException e) {

      throw new IllegalArgumentException("Invalid host or port: " + host + " " + port, ex);
   *       the same.

      }
 * distributed under the License is distributed on an "AS IS" BASIS,
    } else {
          Status.Code.NOT_FOUND,
   */
        } else {
  /**

import io.grpc.InternalChannelz.SocketStats;

   */
  public static final class GrpcBuildVersion {
        public InternalLogId getLogId() {
  /**
      } else {
  /**
    CONNECT_ERROR(0xA, Status.INTERNAL),
  public static final Metadata.Key<byte[]> MESSAGE_ACCEPT_ENCODING_KEY =
        return false;
        }
   */
   *       uppercase, hexadecimal representation of the byte value.
        "Inappropriate status code from control plane: " + status.getCode() + " "
      this.code = code;

      }

  public static class AuthorityEscaper {
    private static boolean shouldEscape(char c) {
      case HttpURLConnection.HTTP_UNAUTHORIZED:  // 401
      boolean isHedging) {
  }
    return httpStatusToGrpcCode(httpStatusCode).toStatus()
   * M = minutes
            Method method = service.getClass().getMethod("setRemoveOnCancelPolicy", boolean.class);
      TimeUnit unit = TimeUnit.NANOSECONDS;
   * The factory of default Stopwatches.
    }
   *   <li>The general delimiters for authority, "[", "]", "@" and ":" remain the same.
    // Populate a mapping of code to enum value for quick look-up.
          return TimeUnit.MINUTES.toNanos(value);
  static ClientTransport getTransportFromPickResult(PickResult result, boolean isWaitForReady) {
        + "protocol is not secure enough to call")),
 * Common utilities for GRPC.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * The HTTP method used for GRPC requests.
   * request header definition</a></p>
        .unmodifiableSet(new HashSet<>(
   */
        }
            MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
   */
   * Percent encode the {@code authority} based on
import java.util.Collection;
import io.grpc.InternalFeatureFlags;
        return transport;
      case HttpURLConnection.HTTP_BAD_GATEWAY:  // 502
   * {@code true}.
        }
   *
import java.net.URISyntaxException;
        .setIsTransparentRetry(isTransparentRetry)
    if (message == null) {
  }
    if (!contentType.startsWith(CONTENT_TYPE_GRPC)) {
      Metadata.Key.of(GrpcUtil.CONTENT_ENCODING, Metadata.ASCII_STRING_MARSHALLER);
    while ((message = producer.next()) != null) {
import java.util.concurrent.TimeUnit;
      // The strings match exactly.

        return Status.Code.UNAUTHENTICATED;
    try {
  public static final long KEEPALIVE_TIME_NANOS_DISABLED = Long.MAX_VALUE;
        @Override
    // gRPC wire spec.
   */
   * The default timeout in nanos for a keepalive ping request.
      }
    }
   */
        }
        private static final String NAME = "grpc-default-executor";

  }
     * request should be retried (i.e. {@link Status#UNAVAILABLE}).
    /**
   *       byte is then represented by the 3-character string "%XY", where "XY" is the two-digit,
   * n = nanoseconds
 * You may obtain a copy of the License at
          throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", unit));
import java.io.InputStream;
  public static ThreadFactory getThreadFactory(String nameFormat, boolean daemon) {
            method.invoke(service, true);
    }
      };
      tracers[i] = factories.get(i).newClientStreamTracer(streamInfo, headers);
    return builder.toString();

        char c = authority.charAt(index);

    REFUSED_STREAM(0x7, Status.UNAVAILABLE),
   */
      if (timeoutNanos < cutoff) {
    @Override
   */

  /**
    StreamInfo streamInfo = StreamInfo.newBuilder()
  public static final String HTTP_METHOD = "POST";
          Status.Code.OUT_OF_RANGE,
      log.log(Level.WARNING, "exception caught in closeQuietly", ioException);
  public static GrpcBuildVersion getGrpcBuildVersion() {
      }
  public static void exhaust(InputStream in) throws IOException {
  public static Status statusWithDetails(Status.Code code, String description, Status causeStatus) {
   */
    }

   * The default port for SSL connections.
          instance.shutdown();
  /**
      return error.status();
 * you may not use this file except in compliance with the License.
        .build();
      new Resource<Executor>() {
import java.io.Closeable;
          return NAME;
   */

    InputStream message;
    COMPRESSION_ERROR(0x9, Status.INTERNAL),
        public ListenableFuture<SocketStats> getStats() {
  static class TimeoutMarshaller implements Metadata.AsciiMarshaller<Long> {
    builder.append('/');
          return TimeUnit.SECONDS.toNanos(value);
        return new FailingClientTransport(
   * "UNAVAILABLE: The description". Should be similar to Status.formatThrowableMessage().
   * unit. Available units:
import javax.annotation.Nullable;
    return false;
      Metadata.Key.of("content-length", Metadata.ASCII_STRING_MARSHALLER);
  /**

  static <T> boolean iterableContains(Iterable<T> iterable, T item) {

          || AUTHORITY_DELIMS.contains(c)) {
  /**
  public static final int DEFAULT_MAX_MESSAGE_SIZE = 4 * 1024 * 1024;
  /**

   *   <li>The subdelimiters "!", "$", "&amp;", "'", "(", ")", "*", "+", ",", ";", and "=" remain

  }
   * Content-Type used for GRPC-over-HTTP/2.
          ((ExecutorService) instance).shutdown();

    }
            replaceInappropriateControlPlaneStatus(result.getStatus()), RpcProgress.PROCESSED);
    return uri;

      Preconditions.checkNotNull(authority, "authority");
   * Shared executor for channels.
            ClientStreamTracer[] tracers) {
      if (code >= codeMap.length || code < 0) {
  public static ClientStreamTracer[] getClientStreamTracers(
    }
    private final String implementationVersion;
    private final Status status;
   * "FAILED_PRECONDITION: Foo missing" were passed as arguments, then this method would produce the
    INADEQUATE_SECURITY(0xC, Status.PERMISSION_DENIED.withDescription("Permission denied as "
  /**
   * {@code Iterables.contains()} because Guava Collect is not Android-friendly thus core can't
  /**
    // Status is not guaranteed to be deeply immutable. Don't care though, since that's only true

      } else if (timeoutNanos < cutoff * 1000L) {

    @Override
     */

  /**
 * See the License for the specific language governing permissions and
   */
        .withCause(causeStatus.getCause());
   * The accepted content-encodings that can be used to compress the full gRPC stream.
    }
      Metadata.Key.of("te", Metadata.ASCII_STRING_MARSHALLER);

/*
    // The contentType matches, but is longer than the expected string.
import io.grpc.CallOptions;
  public static final long DEFAULT_SERVER_KEEPALIVE_TIME_NANOS = TimeUnit.HOURS.toNanos(2L);
import io.grpc.InternalMetadata.TrustedAsciiMarshaller;
import io.grpc.ProxyDetector;

   * https://datatracker.ietf.org/doc/html/rfc3986#section-3.2.
  }
          checkState(tracers[tracers.length - 1] == NOOP_TRACER, "lb tracer already assigned");
          ClientStreamTracer streamTracer =
      }
   * @param daemon {@code true} if the threads the factory creates are daemon threads, {@code false}
  static final Metadata.Key<String> CONTENT_LENGTH_KEY =
    }
     * @return a {@link Status} representing the given error.
   * </ul>
   * Returns true if an RPC with the given properties should be counted when calculating the
        .setNameFormat(nameFormat)
        @Override
   * A proxy detector that always claims no proxy is needed.
          || SUB_DELIMS.contains(c)
        return Status.Code.UNKNOWN;

   * <p>See <a href="https://github.com/grpc/grpc/blob/master/doc/PROTOCOL-HTTP2.md#requests">the
      checkArgument(serialized.length() <= 9, "bad timeout format");
        public ClientStream newStream(
      }
      if (c > 127) {
   *     otherwise.
        case 'M':
    return tracers;
    }
      }

      if (result.isDrop()) {
      long cutoff = 100000000;

  /**
          }
     * {@code NO_ERROR}. In this case it is important to indicate to the application that the

      StringBuilder encoded_authority = new StringBuilder((2 * hexCount) + authorityLength);
  }
  /**
   * The default timeout in nanos for a server keepalive ping request.


        return authority;
    /**
  public static final Resource<Executor> SHARED_CHANNEL_EXECUTOR =
  /**
          } catch (Exception e) {
    public ProxiedSocketAddress proxyFor(SocketAddress targetServerAddress) {
  public static final Metadata.Key<byte[]> CONTENT_ACCEPT_ENCODING_KEY =
      final ClientStreamTracer.Factory streamTracerFactory = result.getStreamTracerFactory();
   */
      int authorityLength = authority.length();

    }
   * @return a {@link ThreadFactory}.
      return false;
  }
   */
    HTTP_1_1_REQUIRED(0xD, Status.UNKNOWN);
      public Stopwatch get() {
    if (CONTENT_TYPE_GRPC.length() > contentType.length()) {
import java.util.EnumSet;

import io.grpc.LoadBalancer.Subchannel;
        // TODO(carl-mastrangelo): this should be added to the http-grpc-status-mapping.md doc.
   */
        }
    private static final Set<Character> SUB_DELIMS = Collections
            replaceInappropriateControlPlaneStatus(result.getStatus()), RpcProgress.DROPPED);
      for (int index = 0; index < authorityLength; index++) {
import io.grpc.MethodDescriptor;
    }
            throw e;
        return Status.fromCodeValue(statusCode.value())
import java.net.SocketAddress;
          Status.Code.DATA_LOSS));
      throw new IllegalArgumentException("Invalid authority: " + authority, ex);
        public ScheduledExecutorService create() {


    /**
  private static final class AcceptEncodingMarshaller implements TrustedAsciiMarshaller<byte[]> {
  /**
          return transport.getStats();
    }
    }
   * represented as `2000000u`.</p>
   * {@link io.grpc.Metadata.Key} for the accepted message encodings header.
    }
      InternalMetadata.keyOf(GrpcUtil.MESSAGE_ACCEPT_ENCODING, new AcceptEncodingMarshaller());
    }
   * depend on it.
      return status;
import java.lang.reflect.Method;
      }
          transport.ping(callback, executor);
  }
  }
import io.grpc.internal.ClientStreamListener.RpcProgress;

        int index = (int) error.code();
  private static final ClientStreamTracer NOOP_TRACER = new ClientStreamTracer() {};
    List<ClientStreamTracer.Factory> factories = callOptions.getStreamTracerFactories();
      return status.getCode().toString();
import java.nio.charset.Charset;
   * <p>The representation is greedy with respect to precision. That is, 2 seconds will be
import io.grpc.Metadata;
   * Get a {@link ThreadFactory} suitable for use in the current environment.
    }
import java.util.concurrent.ThreadFactory;
      return implementationVersion;

   * The message encoding (i.e. compression) that can be used in the stream.
  private static final Set<Status.Code> INAPPROPRIATE_CONTROL_PLANE_STATUS
import com.google.common.base.Preconditions;

  public static final CallOptions.Key<Boolean> CALL_OPTIONS_RPC_OWNED_BY_BALANCER =
    ENHANCE_YOUR_CALM(0xB, Status.RESOURCE_EXHAUSTED.withDescription("Bandwidth exhausted")),
        public void close(Executor instance) {
      return userAgent;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
   * Maps HTTP error response status codes to transport codes, as defined in <a
  /**
      CallOptions callOptions, Metadata headers, int previousAttempts, boolean isTransparentRetry,
      // Allocate enough space as encoded characters need 2 extra chars.
    }
    byte[] buf = new byte[256];
      return;
  public static final String MESSAGE_ACCEPT_ENCODING = "grpc-accept-encoding";
    URI uri;
package io.grpc.internal;
   */
import io.grpc.internal.StreamListener.MessageProducer;
        .withDescription("HTTP status code " + httpStatusCode);
  }
 *
      } else if (timeoutNanos < cutoff * 1000L * 1000L * 1000L * 60L) {
    private static final char[] UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();
   * {@link io.grpc.Metadata.Key} for the Transfer encoding.
        .withDescription(description + ": " + statusToPrettyString(causeStatus))

   * implementation.
      }
    public String toAsciiString(Long timeoutNanosObject) {
  /**
import com.google.common.base.Splitter;
  /**
      if (!isWaitForReady) {
      char unit = serialized.charAt(serialized.length() - 1);
   * All error codes identified by the HTTP/2 spec. Used in GOAWAY and RST_STREAM frames.
    /**
  /**
      if ((c >= '0' && c <= '9'))  {
import java.util.HashSet;
import java.net.URI;
  public static final Resource<ScheduledExecutorService> TIMER_SERVICE =
import java.util.Collections;
          Status.Code.INVALID_ARGUMENT,
          return value;
import com.google.common.annotations.VisibleForTesting;

  public static String checkAuthority(String authority) {
   * Combine a host and port into an authority string.
      return new URI(null, null, host, port, null, null, null).getAuthority();

    NO_ERROR(0x0, Status.UNAVAILABLE),
/**
      // here, but if the timeout is expired assume that happened recently and adjust it to the
            + status.getDescription()).withCause(status.getCause()) : status;
          return TimeUnit.MICROSECONDS.toNanos(value);
    public static Http2Error forCode(long code) {
    Http2Error(int code, Status status) {
        @Override
  /**
  /**
import io.grpc.InternalMetadata;
          // ScheduledThreadPoolExecutor.
        return null;
    INTERNAL_ERROR(0x2, Status.INTERNAL),
    PROTOCOL_ERROR(0x1, Status.INTERNAL),
import com.google.common.util.concurrent.ListenableFuture;
import java.util.logging.Level;


   * Create a status with contextual information, propagating details from a non-null status that

    }
   * u = microseconds
    public String getUserAgent() {
          Preconditions.checkNotNull(implementationVersion, "implementationVersion");
    }
  /**
  }

   *
      String description = "HTTP/2 error code: " + this.name();
      } catch (ClassCastException e) {
import javax.annotation.concurrent.Immutable;

     * Looks up the HTTP/2 error code enum value for the specified code.
        if (shouldEscape(c)) {
   */
      return Status.Code.INTERNAL;
      // Not a gRPC content-type.

  }
   * The default delay in nanos for server keepalive.
import io.grpc.ClientStreamTracer;
   * is given it will be replaced with INTERNAL, indicating a bug in the control plane
    }
  @Immutable
            // no op
   * <ul>
      builder.append(' ');
   * status "UNAVAILABLE: Couldn't load bar: FAILED_PRECONDITION: Foo missing" with a cause if the
   * passed status had a cause.
      case HttpURLConnection.HTTP_GATEWAY_TIMEOUT:  // 504
    return new GrpcBuildVersion("gRPC Java", IMPLEMENTATION_VERSION);
   *   <li>The unreserved characters ".", "-", "~", and "_" remain the same.

      return true;
          } catch (RuntimeException e) {
        return timeoutNanos + "n";
     * These MAY be treated by an implementation as being equivalent to INTERNAL_ERROR.</blockquote>
      this.userAgent = Preconditions.checkNotNull(userAgent, "userAgentName");
        return unit.toMicros(timeoutNanos) + "u";
      Http2Error[] errors = Http2Error.values();
        @Override
  public static final int DEFAULT_MAX_HEADER_LIST_SIZE = 8192;
   * <p>When escaping a String, the following rules apply:
  /**
        .setPreviousAttempts(previousAttempts)
        .unmodifiableSet(new HashSet<>(Arrays.asList('-', '_', '.', '~')));
    return !Boolean.TRUE.equals(callOptions.getOption(CALL_OPTIONS_RPC_OWNED_BY_BALANCER));
        .setIsHedging(isHedging)
   * Marshals a nanoseconds representation of the timeout to and from a string representation,
    return INAPPROPRIATE_CONTROL_PLANE_STATUS.contains(status.getCode())
      }
   * H = hours

  }
   * The Timeout header name.
    }
      return http2CodeMap;

        char c = authority.charAt(index);
   * The magic keepalive time value that disables client keepalive.
   */
     * Looks up the {@link Status} from the given HTTP/2 error code. This is preferred over {@code
          encoded_authority.append(UPPER_HEX_DIGITS[c & 0xF]);
 * Unless required by applicable law or agreed to in writing, software

  @Nullable
  /**
      return encoded_authority.toString();
   */
          Status.Code.FAILED_PRECONDITION,
  /**
      this.status = status.withDescription(description);
      switch (unit) {
   */
  public static final String TE_TRAILERS = "trailers";
      return new ClientTransport() {
      new Resource<ScheduledExecutorService>() {
   * The default maximum size (in bytes) for inbound header/trailer.
  public static final Supplier<Stopwatch> STOPWATCH_SUPPLIER = new Supplier<Stopwatch>() {
   * {@link io.grpc.Metadata.Key} for the stream's content encoding header.
          // memory leak.  Reflection is used because we cannot use methods added in Java 1.7.  If
  /** Gets stream tracers based on CallOptions. */
        return new FailingClientTransport(
  /** Quietly closes all messages in MessageProducer. */
            throw new RuntimeException(e);
   * The accepted message encodings (i.e. compression) that can be used in the stream.
    private static final Set<Character> AUTHORITY_DELIMS = Collections
  /**
  public static final String CONTENT_TYPE_GRPC = "application/grpc";
          return Executors.newCachedThreadPool(getThreadFactory(NAME + "-%d", true));
import java.util.logging.Logger;
    if (!result.getStatus().isOk()) {
   *    can't depend on it.
        @Override
   *   <li>All other characters are converted into one or more bytes using UTF-8 encoding and each
 * Copyright 2014 The gRPC Authors
   */
      if (error == null) {
          Status.Code.ALREADY_EXISTS,
  public static boolean isGrpcContentType(String contentType) {
        description += " (" + status.getDescription() + ")";
    public String getImplementationVersion() {
   */

    public byte[] parseAsciiString(byte[] serialized) {
   * The content-encoding used to compress the full gRPC stream.
    private final String userAgent;
    @Override
          hexCount++;
    if (httpStatusCode >= 100 && httpStatusCode < 200) {

    builder.append(transportName);
import java.util.concurrent.Executors;
import java.util.Locale;
      message.close();
    if (transport != null) {
          encoded_authority.append(UPPER_HEX_DIGITS[c >>> 4]);
    }
  public static final int DEFAULT_PORT_SSL = 443;
      // Letters don't need an escape.
 */
  /**
   * The default proxy detector.
   */
   */

  }
      case HttpURLConnection.HTTP_NOT_FOUND:  // 404
    if (iterable instanceof Collection) {
     * Gets the code for this error used on the wire.
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
     * forCode(code).status()}, to more easily conform to HTTP/2:
   */
  public static Status httpStatusToGrpcStatus(int httpStatusCode) {
    if (contentType == null) {
    ClientStreamTracer[] tracers = new ClientStreamTracer[factories.size() + 1];
    }
          encoded_authority.append(c);
          StreamInfo info = StreamInfo.newBuilder().setCallOptions(callOptions).build();
    public String toString() {
    @Override
  /**
  public static final Charset US_ASCII = Charset.forName("US-ASCII");
import io.grpc.InternalLogId;
      }
        .unmodifiableSet(new HashSet<>(Arrays.asList(':', '[', ']', '@')));
  private static final Logger log = Logger.getLogger(GrpcUtil.class.getName());
import java.io.IOException;
    @Nullable
      return null;
     * @return the HTTP/2 error code enum or {@code null} if not found.
      // If no char need escaping, just return the original string back.

   */
import java.util.concurrent.ExecutorService;
        return Status.Code.INTERNAL;
    SETTINGS_TIMEOUT(0x4, Status.INTERNAL),

 *
     * Servers implementing a graceful shutdown of the connection will send {@code GOAWAY} with
  /**
  public static final Metadata.Key<String> CONTENT_ENCODING_KEY =
  /**
    return null;
  public static final Splitter ACCEPT_ENCODING_SPLITTER = Splitter.on(',').trimResults();

  public static final String DEFAULT_LB_POLICY = "pick_first";
    public Status status() {
   * @return the {@code authority} provided
  }
    return code.toStatus()

    FRAME_SIZE_ERROR(0x6, Status.INTERNAL),

   * include userinfo.
  public static final long DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS = TimeUnit.SECONDS.toNanos(20L);
    CANCEL(0x8, Status.CANCELLED),
  /**
          Metadata.Key.of("user-agent", Metadata.ASCII_STRING_MARSHALLER);
   */
      }
   */
        Status.Code statusCode = INTERNAL_ERROR.status().getCode();
          // If there are long timeouts that are cancelled, they will not actually be removed from
import com.google.common.base.Objects;
    if (applicationUserAgent != null) {
   * the ones created by application.
        return false;
        if (shouldEscape(c)) {
   */
   * contributed to the failure. For example, if UNAVAILABLE, "Couldn't load bar", and status
   */
          // We don't use newSingleThreadScheduledExecutor because it doesn't return a

  public static final String CONTENT_ENCODING = "content-encoding";
        }
import io.grpc.internal.SharedResourceHolder.Resource;
    } catch (IOException ioException) {
     *
        http2CodeMap[index] = error;
        .build();
  /**
   * Closes a Closeable, ignoring IOExceptions.
    // when there are exceptions in the Status, which is not true here.
  /**
        @Override
   * {@link io.grpc.Metadata.Key} for the stream's accepted content encoding header.
    // We need to support variations on the content-type (e.g. +proto, +json) as defined by the
import java.util.concurrent.Executor;
      Collection<?> collection = (Collection<?>) iterable;
          Status.Code.ABORTED,
     * @param code an HTTP/2 error code value.
      return code;
 */

      return true;
   * Returns a "clean" representation of a status code and description (not cause) like

    private final int code;
  /** Reads {@code in} until end of stream. */
    };
      // smallest allowed timeout
    Subchannel subchannel = result.getSubchannel();
          return transport.newStream(method, headers, callOptions, tracers);


    builder.append("grpc-java-");

          try {
   */
   * The default maximum uncompressed size (in bytes) for inbound messages. Defaults to 4 MiB.
   */

   * <p>This section does not use URLEscapers from Guava Net as its not Android-friendly thus core
import io.grpc.Status;
   */

  /**
  public static final Metadata.Key<Long> TIMEOUT_KEY =
    return nextChar == '+' || nextChar == ';';
    StringBuilder builder = new StringBuilder();
      for (int index = 0; index < authorityLength; index++) {
        }
          Metadata.Key.of(GrpcUtil.TIMEOUT, new TimeoutMarshaller());
   * S = seconds

      // 1xx. These headers should have been ignored.
        return Stopwatch.createUnstarted();
   * {@link io.grpc.Metadata.Key} for the timeout header.
    return InternalFeatureFlags.getFlag(envVarName, enableByDefault);
    FLOW_CONTROL_ERROR(0x3, Status.INTERNAL),
        public void close(ScheduledExecutorService instance) {
    final ClientTransport transport;
      for (Http2Error error : errors) {
   */
  /**
    private static final Set<Character> UNRESERVED_CHARACTERS = Collections
        return true;
      }
      if (streamTracerFactory == null) {
      } else if (timeoutNanos < cutoff * 1000L * 1000L) {
        .setCallOptions(callOptions)
   *       the same.
      Http2Error[] http2CodeMap = new Http2Error[size];
    checkArgument(uri.getAuthority().indexOf('@') == -1,
        return collection.contains(item);
     * <blockquote>Unknown or unsupported error codes MUST NOT trigger any special behavior.
   */
  private GrpcUtil() {}
        }

      return false;
  }
      String transportName, @Nullable String applicationUserAgent) {
     */
    }
   *   <li>The alphanumeric characters "a" through "z", "A" through "Z" and "0" through "9" remain
      if (status.getDescription() != null) {

    return authority;
        return false;
    }

  public static final Metadata.Key<String> USER_AGENT_KEY =
      this.implementationVersion =
        }
  // Update documentation in public-facing Builders when changing this value.
  /**
  public static URI authorityToUri(String authority) {
      case 431: // Request Header Fields Too Large

      // Calculate how many characters actually need escaping.

        return Status.Code.UNIMPLEMENTED;
              getThreadFactory("grpc-timer-%d", true));
            .withDescription("Unrecognized HTTP/2 error code: " + code);

        case 'S':
  }
    builder.append(IMPLEMENTATION_VERSION);
  public static boolean getFlag(String envVarName, boolean enableByDefault) {

  public static String statusToPrettyString(Status status) {
  };
        case 'u':
  public static final ProxyDetector NOOP_PROXY_DETECTOR = new ProxyDetector() {
  /**
      CallOptions.Key.create("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");

  public static final long DEFAULT_KEEPALIVE_TIMEOUT_NANOS = TimeUnit.SECONDS.toNanos(20L);
      case HttpURLConnection.HTTP_UNAVAILABLE:  // 503

    for (int i = 0; i < factories.size(); i++) {
          return transport.getLogId();
    } catch (URISyntaxException ex) {
      if (((c >= 'a') && (c <= 'z')) || ((c >= 'A') && (c <= 'Z'))) {
   */
  public static final Metadata.Key<String> CONTENT_TYPE_KEY =
        public Executor create() {
  @VisibleForTesting
    /**
    STREAM_CLOSED(0x5, Status.INTERNAL),
  /**
      // Don't escape allowed characters.
   */
      };
      if (Objects.equal(i, item)) {
import java.util.Arrays;
      InternalMetadata.keyOf(GrpcUtil.CONTENT_ACCEPT_ENCODING, new AcceptEncodingMarshaller());
      = Collections.unmodifiableSet(EnumSet.of(
   *
   */
   * in-use state of a transport.
  public static boolean shouldBeCountedForInUse(CallOptions callOptions) {
   * This method exists because Guava's {@code Closeables.closeQuietly()} is beta.
      long timeoutNanos = Math.max(1, timeoutNanosObject);
    char nextChar = contentType.charAt(CONTENT_TYPE_GRPC.length());
        default:
  /**
      // Numbers don't need to be escaped.
   */
  public static final String IMPLEMENTATION_VERSION = "1.81.0-SNAPSHOT"; // CURRENT_GRPC_VERSION
  /**
    }
        case 'm':
   */
 *
   * Returns a transport out of a PickResult, or {@code null} if the result is "buffer".
    }
  /**
    public static Status statusForCode(long code) {

          } catch (NoSuchMethodException e) {
  public static final String CONTENT_ACCEPT_ENCODING = "accept-encoding";
import com.google.common.base.Supplier;
  }
      return userAgent + " " + implementationVersion;
    public long code() {
    return new ThreadFactoryBuilder()
    private GrpcBuildVersion(String userAgent, String implementationVersion) {
   * The magic keepalive time value that disables keepalive.
   * The default port for plain-text connections.
     * Gets the {@link Status} associated with this HTTP/2 code.
      int size = (int) errors[errors.length - 1].code() + 1;
  public static final int DEFAULT_PORT_PLAINTEXT = 80;
        return Status.Code.UNAVAILABLE;
          // the executors queue.  This forces immediate removal upon cancellation to avoid a
import com.google.common.base.Stopwatch;
   * Checks whether the given item exists in the iterable.  This is copied from Guava Collect's
    public static String encodeAuthority(String authority) {
      transport = ((TransportProvider) subchannel.getInternalSubchannel()).obtainActiveTransport();
    }
      int hexCount = 0;
  static void closeQuietly(MessageProducer producer) {

              streamTracerFactory.newClientStreamTracer(info, headers);
        ? Status.INTERNAL.withDescription(
    @Override
    URI uri = authorityToUri(authority);
 *     http://www.apache.org/licenses/LICENSE-2.0
      return false;
  public static final long SERVER_KEEPALIVE_TIME_NANOS_DISABLED = Long.MAX_VALUE;
      }

        return false;
  public static void closeQuietly(@Nullable Closeable message) {
        return false;
  // There is a copy of this method in io.grpc.Grpc
  /**
      return value;
    } catch (URISyntaxException ex) {
    if (contentType.length() == CONTENT_TYPE_GRPC.length()) {

        public String toString() {
    Preconditions.checkNotNull(authority, "authority");
    while (in.read(buf) != -1) {}
public final class GrpcUtil {

  /**
        return unit.toSeconds(timeoutNanos) + "S";
      // Only encode ASCII.
    contentType = contentType.toLowerCase(Locale.US);
 * limitations under the License.
          return TimeUnit.MILLISECONDS.toNanos(value);
    checkArgument(status != null);
      Http2Error error = forCode(code);
  /**
    }
      }
      return codeMap[(int) code];
    try {
  public static String getGrpcUserAgent(
        "Userinfo must not be present on authority: '%s'", authority);

        public void ping(PingCallback callback, Executor executor) {
   */
    }
    // Escapers should output upper case hex digits.
      return serialized;

  public static final String TIMEOUT = "grpc-timeout";

      default:
        @Override
     */
  private static Status.Code httpStatusToGrpcCode(int httpStatusCode) {
      @Override
          tracers[tracers.length - 1] = streamTracer;

   * href="https://github.com/grpc/grpc/blob/master/doc/http-grpc-status-mapping.md">
   * m = milliseconds
import java.util.List;
  }
        case 'n':
    tracers[tracers.length - 1] = NOOP_TRACER;
   */
     */
   * will have this option with value {@code true}.  They will be treated differently from
    public Long parseAsciiString(String serialized) {
   * Indicates whether or not the given value is a valid gRPC content-type.

   * http-grpc-status-mapping.md</a>. Never returns a status for which {@code status.isOk()} is
  public static final String MESSAGE_ENCODING = "grpc-encoding";
    switch (httpStatusCode) {

        @Override

          ScheduledExecutorService service = Executors.newScheduledThreadPool(
          // _is_ present in the android standard library.
  /**
        }
    }
  /**

   * The very default load-balancing policy.
        @Override
  /**

        }
   * The TE (transport encoding) header for requests over HTTP/2.
      case HttpURLConnection.HTTP_BAD_REQUEST:  // 400
import static com.google.common.base.Preconditions.checkState;
    private static final Http2Error[] codeMap = buildHttp2CodeMap();
  public enum Http2Error {
      case 429:  // Too Many Requests
   * Parse an authority into a URI for retrieving the host and port.
   *
  public static Status replaceInappropriateControlPlaneStatus(Status status) {
   */
   * RPCs created on the Channel returned by {@link io.grpc.LoadBalancer.Subchannel#asChannel}
import java.net.HttpURLConnection;
   * Verify {@code authority} is valid for use with gRPC. The syntax must be valid and it must not
        return unit.toMillis(timeoutNanos) + "m";
