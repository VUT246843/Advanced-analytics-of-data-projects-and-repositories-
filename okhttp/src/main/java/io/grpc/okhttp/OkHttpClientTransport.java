        tempX509TrustManager = null;
  private final String defaultAuthority;
      if (unknownStream) {

        Status.PERMISSION_DENIED.withDescription("Inadequate security"));

        }
      return this.sslSession;
        Http2Ping p = null;

   * Enable keepalive with custom delay and timeout.
   * <p>Note: if the defaultAuthority has a port number in it and is also bad, this code will do
  public void shutdownNow(Status reason, DisconnectError disconnectError) {
package io.grpc.okhttp;
    @Override
            .writeUtf8(": ")
    boolean writePing;
      @Override
        Thread.currentThread().setName(threadName);
    return status != null ? status : Status.UNKNOWN.withDescription(
        // Send GOAWAY with lastGoodStreamId of 0, since we don't expect any server-initiated
    }
    } catch (NoSuchMethodException e) {


        if (stream != null) {
            if (!inFinished) {
    this(
  @GuardedBy("lock")
      frameWriter = new ExceptionHandlingFrameWriter(this, rawFrameWriter);
  public ListenableFuture<SocketStats> getStats() {
        List<Header> headerBlock,
      BufferedSink sink = Okio.buffer(Okio.sink(sock));

                  (InetSocketAddress) proxiedAddr.getProxyAddress(),
import com.google.common.util.concurrent.ListenableFuture;

  @GuardedBy("lock")
            throw e;
    this.transportTracer = transportFactory.transportTracerFactory.create();
      }
            return;
      nextStreamId = Integer.MAX_VALUE;
        Map.Entry<Integer, OkHttpClientStream> entry = it.next();
    }
    /**
            0,
  @Override
        .header("Host", tunnelUrl.host() + ":" + tunnelUrl.port())
  @Override
        p = ping = new Http2Ping(data, stopwatch);
      logger.logSettings(OkHttpFrameLogger.Direction.INBOUND, settings);
          if (failedStatus == null) {
   * an actual service.  This method overrides the behavior for practical reasons.  For example,
      if (socket == null) {
          TrustManagerFactory.getDefaultAlgorithm());

  private ExceptionHandlingFrameWriter frameWriter;
    setInUse(stream);
          listener.transportReady();
import io.grpc.Status.Code;
    @Override
        channelCredentials);
/**
import io.grpc.Metadata;

            // TODO(b/145386688): This access should be guarded by 'stream.transportState().lock';
    if (uri.getHost() != null) {
          stopIfNecessary();

    errorToStatus.put(ErrorCode.INTERNAL_ERROR,
        String message = String.format(
  @GuardedBy("lock")
  public Attributes getAttributes() {
              frameWriter.rstStream(streamId, ErrorCode.CANCEL);
        } catch (InterruptedException e) {

  @GuardedBy("lock")
    if ((stream.getType() != MethodType.UNARY && stream.getType() != MethodType.SERVER_STREAMING)
    this.maxMessageSize = transportFactory.maxMessageSize;
          asyncSink.becomeConnected(Okio.sink(sock), sock);
                     int paddedLength)

    }
              String.format(
    Method checkServerTrustedMethod1 = null;
        }
              authority));
    public void goAway(int lastGoodStreamId, ErrorCode errorCode, ByteString debugData) {

   */
  private void sendConnectionPrefaceAndSettings() {
            if (ping.payload() == ackPayload) {
        if (keepAliveManager != null) {
          }
      if (maxInboundMetadataSize != Integer.MAX_VALUE) {
              authority));
      }
  }
          .augmentDescription("Received Goaway");
import okio.Buffer;
        executor.execute(clientFrameHandler);
        throw new EOFException("\\n not found: " + buffer.readByteString().hex());
import java.util.concurrent.ScheduledExecutorService;
            Thread.currentThread().interrupt();
    errorToStatus.put(ErrorCode.NO_ERROR,
          body.writeUtf8("Unable to read body: " + ex.toString());
      sock.setSoTimeout(proxySocketTimeout);
        }
  }
  }
      };
import io.grpc.ChannelCredentials;
            new InternalChannelz.SocketOptions.Builder().build(),
            ErrorCode.PROTOCOL_ERROR,
import java.util.logging.Level;
        if (stream == null) {
          defaultAuthority,
                  status,
 *
        sock = socketFactory.createSocket(proxyAddress.getAddress(), proxyAddress.getPort());

  private void startStream(OkHttpClientStream stream) {
import java.util.LinkedList;
    this.socketFactory = transportFactory.socketFactory == null
  @VisibleForTesting
  private int connectionUnacknowledgedBytesRead;

    this.connectionSpec = Preconditions.checkNotNull(


import java.net.InetSocketAddress;
    }
    // it is better to kill the transport than for all the transports to hang unable to send.
import javax.net.ssl.SSLPeerUnverifiedException;
    this.connectingCallback = connectingCallback;
      public void run() {
  @Override
  /**
      }
      while (it.hasNext()) {
          } else {
    if (!(goAwayStatus != null && streams.isEmpty() && pendingStreams.isEmpty())) {
import io.grpc.okhttp.internal.framed.Http2;
            transportTracer.getStats(),
    }
  @GuardedBy("lock")
        startPendingStreams();
        }
          http2Error = GrpcUtil.Http2Error.NO_ERROR;
  @GuardedBy("lock")
          initialWindowSize,
        maybeClearInUse(stream);
          outboundFlow.windowUpdate(stream.transportState().getOutboundFlowState(), (int) delta);
  @GuardedBy("lock")
        // nothing, otherwise, we finish all streams since it's a real IO issue.
          tooManyPingsRunnable.run();
   * authority, uri.getHost() will (rightly) return null, since the authority is no longer
      long keepAliveTimeoutNanos, boolean keepAliveWithoutCalls) {
        ret.set(new SocketStats(
          Variant variant,
      }
      stopIfNecessary();
 * A okhttp-based {@link ConnectionClientTransport} implementation.
  }
    Preconditions.checkNotNull(method, "method");
      }
  private HostnameVerifier hostnameVerifier;
    @Override
import io.grpc.InternalLogId;

   * <li>Optionally reporting the status.
      }
        userAgent,
        address,
        PerfMark.event("OkHttpClientTransport$ClientFrameHandler.data",
import javax.net.ssl.HostnameVerifier;
      } else {

            startGoAway(0, ErrorCode.INTERNAL_ERROR, Status.UNAVAILABLE
        transportFactory,
      if (errorCode == ErrorCode.ENHANCE_YOUR_CALM) {
        stopwatch.start();
import java.lang.reflect.InvocationTargetException;
          @Nullable HttpConnectProxiedSocketAddress proxiedAddr,
    synchronized (lock) {
    errorToStatus.put(ErrorCode.FLOW_CONTROL_ERROR,
  // sslSocketFactory is set to null when use plaintext.


        if (OkHttpSettingsUtil.isSet(settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE)) {
            return;
              status, RpcProgress.REFUSED, false, new Metadata());
    // to make sure there's still a free thread available. If the number of threads is exhausted,
    }
      if (x509TrustManager == null) {
    }

    Status status = ERROR_CODE_TO_STATUS.get(code);
    if (!authorityVerificationResult.isOk() && !enablePerRpcAuthorityCheck) {

    int maxQueuedControlFrames = 10000;
    errorToStatus.put(ErrorCode.FRAME_TOO_LARGE,
  private final ScheduledExecutorService scheduler;

    @Override
    return clientFrameHandler;
      latch.countDown();
    Preconditions.checkNotNull(failureCause, "failureCause");
 * Licensed under the Apache License, Version 2.0 (the "License");
      // correctly.
  public OutboundFlowController.StreamState[] getActiveStreams() {
      listener.transportShutdown(goAwayStatus, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    errorToStatus.put(ErrorCode.REFUSED_STREAM,
import io.grpc.Grpc;
  }
import javax.net.ssl.X509TrustManager;
                  proxiedAddr.getUsername(),
import io.grpc.okhttp.internal.framed.FrameReader;
          X509Certificate[] x509PeerCertificates =
    } catch (ClassNotFoundException e) {
        Status.INTERNAL.withDescription("Flow control error"));
import com.google.common.annotations.VisibleForTesting;
    }
import okio.Okio;
  }
  }
    this.logId = InternalLogId.allocate(getClass(), address.toString());
      authorityVerificationResult = Status.UNAVAILABLE.withDescription(String.format(
          } else {

import io.grpc.internal.Http2Ping;
    if (channelCredentials instanceof TlsChannelCredentials
 */
  @VisibleForTesting
  private final Map<String, Status> authorityVerificationResults = new LruCache<>();

          frameWriter.windowUpdate(0, connectionUnacknowledgedBytesRead);
      synchronized (lock) {
        }
              stopDelivery, null, null);
          }
    shutdownNow(reason, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    }
          socket = Preconditions.checkNotNull(sock, "socket");
              settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE);
  private static final Method checkServerTrustedMethod;
        .set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, eagAttrs).build();
    }
        hasStream = false;
      Request proxyRequest = createHttpProxyRequest(address, proxyUsername, proxyPassword);
      OutboundFlowController.StreamState[] flowStreams =
          firstSettings = false;
import io.grpc.internal.SerializingExecutor;
    synchronized (lock) {
      }
  }
      return sslSocket.getSSLParameters();
        listener.transportShutdown(status, new GoAwayDisconnectError(http2Error));
import javax.net.ssl.SSLParameters;

import java.util.logging.Logger;
        try {
import com.google.errorprone.annotations.concurrent.GuardedBy;
          public long read(Buffer sink, long byteCount) {
  }
        }
  void finishStream(
  }
      boolean stopDelivery,
    nextStreamId = 3;
   * Send GOAWAY to the server, then finish all active streams and close the transport.
    }
                        authority));
      Variant variant,
          } catch (TimeoutException | BrokenBarrierException e) {
          }
      }
            /*local=*/ null,
  static final class SslSocketWrapper extends NoopSslSocket {
  private int nextStreamId;
  }
            clientStream.transportState().transportReportStatus(
    this.proxiedAddr = proxiedAddr;
  @GuardedBy("lock")
    serializingExecutor.execute(new Runnable() {

  private final int maxMessageSize;
        eagAttrs,
import io.grpc.okhttp.internal.framed.FrameWriter;
  }
import com.google.common.base.MoreObjects;
import java.util.concurrent.TimeoutException;
      });
    checkState(
          latchForExtraThread.await();
        // Use closed source on failure so that the reader immediately shuts down.
        if (stream != null) {
                  ping.payload(), ackPayload));
 */
     * Handle an HTTP2 DATA frame.
        startGoAway(0, ErrorCode.INTERNAL_ERROR, status);
          outboundFlow,
  @GuardedBy("lock")
  @GuardedBy("lock")
    synchronized (lock) {
        .host(address.getHostName())
    synchronized (lock) {
    } catch (IOException e) {
          streamId, promisedStreamId, requestHeaders);
  }
import io.grpc.TlsChannelCredentials;
    }
    }
      for (OkHttpClientStream stream : pendingStreams) {

   */
  @Override
        if (streamId == 0) {
  private boolean keepAliveWithoutCalls;

              .set(Grpc.TRANSPORT_ATTR_SSL_SESSION, sslSession)
    startGoAway(0, errorCode, toGrpcStatus(errorCode).augmentDescription(moreDetail));
          PerfMark.event("OkHttpClientTransport$ClientFrameHandler.rstStream",

        }
        // we only allow one outstanding ping at a time, so just add the callback to
      Status status = toGrpcStatus(errorCode).augmentDescription("Rst Stream");
              p = ping;
import io.perfmark.PerfMark;
      // status won't need to be cached for case when x509TrustManager is null.
    if (nextStreamId >= Integer.MAX_VALUE - 2) {
      // cache to keep track that a warning log had been logged for the authority when
      if (stream == null) {
  void removePendingStream(OkHttpClientStream pendingStream) {
                  proxiedAddr.getTargetAddress(),
        transportFactory,
    }
import com.google.common.base.Stopwatch;
        } else {
    @Override
                  rpcProgress,
  private void setInUse(OkHttpClientStream stream) {
      if (debugData.size() > 0) {
      }

            stream.transportState().tag());
        flowStreams[i++] = stream.transportState().getOutboundFlowState();
  private Socket socket;
      }
  final HttpConnectProxiedSocketAddress proxiedAddr;
      return uri.getHost();
        } catch (IOException ex) {
import java.net.URI;
      // Flush buffer (flushes socket and sends request)
  private static String readUtf8LineStrictUnbuffered(Source source) throws IOException {
          // This will be handled in the handshake thread.
      }
  @GuardedBy("lock")
import io.grpc.Attributes;
    }
      if (source.read(buffer, 1) == -1) {
            Locale.US,
    }
import io.grpc.internal.KeepAliveManager;
        if (streamId == Utils.CONNECTION_STREAM_ID) {
          frameWriter.rstStream(streamId, ErrorCode.CANCEL);
      synchronized (lock) {
      return;
          onError(ErrorCode.PROTOCOL_ERROR, "Received data for unknown stream: " + streamId);
import java.io.EOFException;

      x509ExtendedTrustManagerClass1 = Class.forName("javax.net.ssl.X509ExtendedTrustManager");
      ClientStreamTracer[] tracers) {
      logger.logHeaders(OkHttpFrameLogger.Direction.INBOUND, streamId, headerBlock, inFinished);
    TrustManager tempX509TrustManager;
    while (!pendingStreams.isEmpty() && streams.size() < maxConcurrentStreams) {
import java.util.concurrent.CyclicBarrier;
      startGoAway(lastGoodStreamId, null, status);
        throw Status.UNAVAILABLE.withDescription(message).asException();
    }
  // Returns new unstarted stopwatches
import io.grpc.internal.CertificateUtils;
        if (metadataSize > maxInboundMetadataSize) {
                  maxInboundMetadataSize,
          finishStream(
      outboundFlow = new OutboundFlowController(this, frameWriter);
    }
    if (!goAwaySent) {


      }
      this.sslSession = new FakeSslSession(peerHost);
                    authorityVerificationResult, RpcProgress.PROCESSED, true, new Metadata());
            frameWriter.rstStream(streamId, ErrorCode.STREAM_CLOSED);
      if (errorCode != null && !goAwaySent) {
  public void shutdownNow(Status reason) {
    } else {
      sendConnectionPrefaceAndSettings();
      return pendingStreams.size();
        proxiedAddr,
   */
    }
  private final boolean useGetForSafeMethods;
      return streams.get(streamId);
  /**
    this.defaultAuthority = authority;
          authorityVerificationResults.put(authority, authorityVerificationResult);
    this.initialWindowSize = transportFactory.flowControlWindow;
            reason, RpcProgress.MISCARRIED, true, new Metadata());

    // FIXME: it is likely wrong to pass the transportTracer here as it'll exit the lock's scope
      } else {
      throws GeneralSecurityException {
            }
import io.grpc.internal.TransportTracer;
  private void startGoAway(int lastKnownStreamId, ErrorCode errorCode, Status status) {
        }
    }
      sock.setSoTimeout(0);
      }
        new Http2(),
import io.grpc.internal.NoopSslSession;
      frameWriter.connectionPreface();
          maybeClearInUse(entry.getValue());
import javax.net.ssl.SSLSession;
      }
        }
import io.grpc.internal.DisconnectError;

    }
  // Wrap on executor, to guarantee some operations be executed serially.
    } finally {
        }

  }
  private long keepAliveTimeNanos;
    // TODO(b/145386688): This access should be guarded by 'stream.transportState().lock'; instead
    return sslSocketFactory == null;
   */

            /*security=*/ null));

        pendingStreams.add(clientStream);

  /**

   * @param streamId the Id of the stream.
    errorToStatus.put(ErrorCode.COMPRESSION_ERROR,
          Status.UNAVAILABLE.withDescription("Stream ids exhausted"));
          // https://github.com/square/okhttp/blob/3cc0f4917cbda03cb31617f8ead1e0aeb19de2fb/okhttp/src/main/kotlin/okhttp3/internal/-UtilJvm.kt#L270
        }
      public void run() {
    Status status = Status.UNAVAILABLE.withCause(failureCause);
    public void ackSettings() {
    @SuppressWarnings("Finally")
        Header header = headerBlock.get(i);
    @Override
        startStream(clientStream);
import java.util.Map;
        it.remove();

            securityInfo = new InternalChannelz.Security(new InternalChannelz.Tls(sslSession));
          authorityVerificationResult = Status.OK;
  public OkHttpClientStream newStream(
      OkHttpClientStream stream = streams.remove(streamId);


  }
      inUseState.updateObjectInUse(stream, false);
        tooManyPingsRunnable,
        }
  public OkHttpClientTransport(
      OutboundFlowController.Transport, ClientKeepAlivePinger.TransportWithDisconnectReason {
        .port(address.getPort())

        // If a debug message was provided, use it.
import io.grpc.internal.GrpcUtil;
    if (!hasStream) {
  private final TransportTracer transportTracer;
        int metadataSize = headerBlockSize(headerBlock);
      log.log(Level.WARNING, String.format("HostNameVerifier verification failed for "
                  + ". This will be an error in the future.");
          }
import javax.net.ssl.TrustManagerFactory;
    streams.put(nextStreamId, stream);
  // Caution: Not synchronized, new value can only be safely read after the connection is complete.
  }
    @Override
import com.google.common.util.concurrent.SettableFuture;
  }
  @Override
  private final SerializingExecutor serializingExecutor;
          streamId, in.getBuffer(), length, inFinished);
        // chance to retry and be routed to another connection.
 *

    // Schedule to send connection preface & settings before any other write.
        }
      Status status = GrpcUtil.Http2Error.statusForCode(errorCode.httpCode)
   * <li>Stopping the transport if this is the last live stream under a go-away status.
    }
    StatsTraceContext statsTraceContext =
        } else {
          failedStatus = Status.RESOURCE_EXHAUSTED.withDescription(
    boolean hasStreamStarted = false;
  }
        authorityVerificationResult = Status.UNAVAILABLE.withDescription(
          // This same check is done in okhttp proper:
   * Fake SSLSession instance that provides the peer host name to verify for per-rpc check.
                      + "authority '%s'. This will be an error in the future.",
          listener.transportInUse(false);
      return ret;

    this.listener = Preconditions.checkNotNull(listener, "listener");
  private final Map<Integer, OkHttpClientStream> streams = new HashMap<>();
    }

    public void pushPromise(int streamId, int promisedStreamId, List<Header> requestHeaders)
  @GuardedBy("lock")
      }
  static boolean enablePerRpcAuthorityCheck =
    @Override
  @VisibleForTesting
import java.util.Locale;
      long ackPayload = (((long) payload1) << 32) | (payload2 & 0xffffffffL);

          if (keepAliveManager != null) {
      }
  private ClientFrameHandler clientFrameHandler;
  private final Executor executor;
    }
    synchronized (lock) { // to make @GuardedBy linter happy
          // We don't have any active streams. No need to do keepalives any more.
      } else {
        }
          (status.getCode() == Code.CANCELLED || status.getCode() == Code.DEADLINE_EXCEEDED);
  private TrustManager getTrustManager(TlsChannelCredentials tlsCreds)
    public void settings(boolean clearPrevious, Settings settings) {
        Stopwatch stopwatch = stopwatchFactory.get();
    serializingExecutor = new SerializingExecutor(transportFactory.executor);
        HeadersMode headersMode) {
      boolean stopDelivery =
  int getOverridenPort() {
import io.grpc.okhttp.internal.framed.Variant;
          entry.getValue().transportState().transportReportStatus(
        setInUse(clientStream);
        // may send goAway immediately.
        return goAwayStatus;
        entry.getValue().transportState().transportReportStatus(reason, false, new Metadata());
      StatusLine statusLine = StatusLine.parse(readUtf8LineStrictUnbuffered(source));
      @Nullable Metadata trailers) {
import io.grpc.MethodDescriptor;
      this.peerHost = peerHost;
   * Create a transport connected to a fake peer for test.
  @GuardedBy("lock")
   *
      size = Math.min(size, Integer.MAX_VALUE);
          sock.shutdownOutput();
        @Override
          frameReader.close();
                  stopDelivery,
        buf.write(in.getBuffer(), length);
    TrustManager[] tm;
  private boolean startPendingStreams() {
        // We have a new stream. We might need to do keepalives now.
      // We don't accept server initiated stream.
          // https://issuetracker.google.com/issues/177450597
        Status.INTERNAL.withDescription("Internal error"));
  }
   * @param status the final status of this stream, null means no need to report.

    x509ExtendedTrustManagerClass = x509ExtendedTrustManagerClass1;
          outboundFlow.writeStreams();
                .withDescription("Timed out waiting for second handshake thread. "
          Certificate[] peerCertificates = sslSession.getPeerCertificates();
  private final InetSocketAddress address;
      keepAliveManager.onTransportTermination();
        keepAliveManager.onTransportActive();
      // streams. The GOAWAY is part of graceful shutdown.
              streamId, status,
import java.security.cert.X509Certificate;
import io.grpc.internal.GrpcAttributes;
   * connection to the port, independent of this function.
    // but only needs one during handshaking. Start another thread during handshaking
        OkHttpClientStream stream = streams.get(streamId);
        frameWriter.ping(false, (int) (data >>> 32), (int) data);
import java.util.Random;
    @Override
          }
      keepAliveManager.onTransportStarted();

  @GuardedBy("lock")
    return address.getPort();
          p.complete();
        p = ping;
        // We don't expect any server-initiated streams.
          OkHttpTransportFactory transportFactory,
        if (!authorityVerificationResult.isOk()) {
          callOptions,
            transportTracer.getStats(),
import io.grpc.okhttp.OkHttpChannelBuilder.OkHttpTransportFactory;
                    + "The transport executor pool may have run out of threads"));
    }
      // The status is trivially assigned in this case, but we are still making use of the

    public SSLSession getHandshakeSession() {
   * <ul>
  String getOverridenHost() {
    @Override
    SettableFuture<SocketStats> ret = SettableFuture.create();
        transportFactory.scheduledExecutorService, "scheduledExecutorService");
      }
          connectingCallback.run();
      } else {
  /**
          Attributes eagAttrs,
      transportTracer.setFlowControlWindowReader(new TransportTracer.FlowControlReader() {

        }
          Attributes eagAttrs,
  /**
   */
          stream.transportState().transportDataReceived(buf, inFinished, paddedLength - length);
        // send any pending bytes / streams
      Iterator<Map.Entry<Integer, OkHttpClientStream>> it = streams.entrySet().iterator();
            /*remote=*/ null,
            }
  }
            return new TransportTracer.FlowControlWindows(local, remote);
        writePing = false;
                  Locale.US, "Received unexpected ping ack. Expecting %d, got %d",
    }
import com.google.common.base.Preconditions;
  private final String userAgent;
  }
    }
        }
    if (proxyUsername != null && proxyPassword != null) {
    executor.execute(new Runnable() {
    }
    this.attributes = Attributes.newBuilder()
  int getPendingStreamSize() {
        Status authorityVerificationResult;
          authorityVerificationResult = Status.UNAVAILABLE.withCause(e).withDescription(
                  "Unsupported SocketAddress implementation "
  public String toString() {

  private final Supplier<Stopwatch> stopwatchFactory;
        Status.INTERNAL.withDescription("No error: A GRPC status of OK should have been sent"));

        // Note that we have to do this inside the lock to avoid calling
  private static class LruCache<T> extends LinkedHashMap<String, T> {
      // The proxy address may not be resolved
            keepAliveManager.onDataReceived();
  @Override
      for (OkHttpClientStream stream : pendingStreams) {
      logger.logPing(OkHttpFrameLogger.Direction.INBOUND, ackPayload);
    @Override
    if (stopped) {
    Http2Ping p;
import javax.annotation.Nullable;
        GrpcUtil.Http2Error http2Error;
        return;
        Status.RESOURCE_EXHAUSTED.withDescription("Enhance your calm"));
    long data = 0;

        }
              .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, sock.getRemoteSocketAddress())
import java.io.IOException;

          // The return value of OkHttpTlsUpgrader.upgrade is an SSLSocket that has this info
import io.grpc.MethodDescriptor.MethodType;

  }
    public void headers(boolean outFinished,
import io.grpc.InternalChannelz;
        .add("logId", logId.getId())
      if (stopped) {
        // ClientFrameHandler need to be started after connectionPreface / settings, otherwise it
   */
          checkServerTrustedMethod.invoke(x509TrustManager, x509PeerCertificates,
            x509PeerCertificates[i] = (X509Certificate) peerCertificates[i];
              sock = createHttpProxySocket(
        Status.INTERNAL.withDescription("Compression error"));
    });
      ping.failed(getPingFailure());
    }

  private boolean hasStream;
  ClientFrameHandler getHandler() {
    final CountDownLatch latchForExtraThread = new CountDownLatch(1);
import java.util.List;
        } catch (SSLPeerUnverifiedException | InvocationTargetException
 *
      if (goAwayStatus != null) {
  @VisibleForTesting
        synchronized (lock) {
    this.variant = Preconditions.checkNotNull(variant, "variant");
    public void alternateService(int streamId, String origin, ByteString protocol, String host,
            statusLine.code, statusLine.message, body.readUtf8());
    }
import static io.grpc.okhttp.Utils.DEFAULT_WINDOW_SIZE;
    }
    // The transport needs up to two threads to function once started,
    }
        // it may be triggered by the socket closing, in such case, the startGoAway() will do
      } finally {
    return request.build();
        Status.UNAVAILABLE.withDescription("Refused stream"));
          http2Error = GrpcUtil.Http2Error.forCode(errorCode.httpCode);
      String requestLine =
        if (errorCode != null) {
      // along with checkServerTrusted.
  private OutboundFlowController outboundFlow;
  @Override
              .build();
import java.util.concurrent.BrokenBarrierException;
        .build();
import java.lang.reflect.Method;
    }
            Status.INTERNAL.withDescription("error in frame handler").withCause(t));
  }
  OkHttpClientTransport(
  private final int initialWindowSize;
/*
    return authorityVerificationResult;
  private final InternalLogId logId;
  private static final Logger log = Logger.getLogger(OkHttpClientTransport.class.getName());
            unknownStream = true;
   */
          // ignored
      } else {
      OkHttpClientStream stream = pendingStreams.poll();
      boolean unknownStream = false;
    return attributes;
    }
                 | IllegalAccessException e) {
          connectedFuture.set(null);
      Supplier<Stopwatch> stopwatchFactory,
            // connectionUnacknowledgedBytesRead is only readable by ClientFrameHandler, so we
      logger.logData(OkHttpFrameLogger.Direction.INBOUND,
      request.header("Proxy-Authorization", Credentials.basic(proxyUsername, proxyPassword));
                                         String proxyPassword) {
      @Nullable ErrorCode errorCode,
      hasStream = true;
    FrameReader frameReader;
        String data = debugData.utf8();
  private void onError(ErrorCode errorCode, String moreDetail) {
        null);
      }

    if (authorityVerificationResult.isOk()) {
      checkState(frameWriter != null);
    try {
      String threadName = Thread.currentThread().getName();
      boolean outboundWindowSizeIncreased = false;
      // Make sure nextStreamId greater than all used id, so that mayHaveCreatedStream() performs
  @VisibleForTesting
    synchronized (lock) {
        if (outboundWindowSizeIncreased) {
        if (OkHttpSettingsUtil.isSet(settings, OkHttpSettingsUtil.MAX_CONCURRENT_STREAMS)) {
  private SSLSocketFactory sslSocketFactory;
    while (true) {
      } catch (GeneralSecurityException e) {
          // TODO(b/145386688): This access should be guarded by 'stream.transportState().lock';
      // Do nothing currently.
              .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, sock.getLocalSocketAddress())
    });
        while (frameReader.nextFrame(this)) {
          outboundFlow.windowUpdate(null, (int) delta);
              .set(GrpcAttributes.ATTR_SECURITY_LEVEL,
   */
    errorToStatus.put(ErrorCode.CONNECT_ERROR,
   * When the transport is in goAway state, we should stop it once all active streams finish.
    URI uri = GrpcUtil.authorityToUri(defaultAuthority);
  }
            + "Per-rpc authority overrides will be disallowed.", e);
  @GuardedBy("lock")
import io.grpc.okhttp.internal.framed.ErrorCode;
          startGoAway(0, ErrorCode.INTERNAL_ERROR, e.getStatus());
    @SuppressWarnings("GuardedBy")
  }
   * Gets the overridden authority hostname.  If the authority is overridden to be an invalid
    @Override
  private final Deque<OkHttpClientStream> pendingStreams = new LinkedList<>();
        Status.INTERNAL.withDescription("Connect error"));
        OkHttpClientStream stream = streams.get(streamId);
    synchronized (lock) { // to make @GuardedBy linter happy
        StatsTraceContext.newClientContext(tracers, getAttributes(), headers);
        // The changed settings are not finalized until SETTINGS acknowledgment frame is sent. Any
              "HostNameVerifier verification failed for authority '%s'",

  @GuardedBy("lock")
      }
    // Connecting in the serializingExecutor, so that some stream operations like synStream
                  inFinished ? "trailer" : "header",
      nextStreamId += 2;
   */
        new OkHttpFrameLogger(Level.FINE, OkHttpClientTransport.class);
        return;
      startGoAway(Integer.MAX_VALUE, ErrorCode.NO_ERROR,
          }
        sink.writeUtf8(proxyRequest.headers().name(i))
          @Override
          log.log(Level.WARNING, authorityVerificationResult.getDescription()
        } else {
          }
 * Unless required by applicable law or agreed to in writing, software
      // TODO(madongfly): log
  public InternalLogId getLogId() {

        }
          } else {
  private static final String GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK =
      }
        }
    // For unary and server streaming, there will be a data frame soon, no need to flush the header.
          in.skip(length);
    Class<?> x509ExtendedTrustManagerClass1 = null;
import com.google.common.base.Supplier;
    }
  public void ping(final PingCallback callback, Executor executor) {
        stream.transportState().transportReportStatus(
  @SuppressWarnings("JdkObsolete") // Usage is bursty; want low memory usage when empty
        } catch (BrokenBarrierException | TimeoutException e) {
          // without blocking the start. By doing this essentially prevents potential deadlock when
    FrameWriter rawFrameWriter = asyncSink.limitControlFramesWriter(
        Buffer body = new Buffer();
        onError(ErrorCode.PROTOCOL_ERROR, "Received header for unknown stream: " + streamId);
   *
  private Listener listener;
      new InUseStateAggregator<OkHttpClientStream>() {
      Status failedStatus = null;
        if (connectedFuture != null) {
      logger.logGoAway(OkHttpFrameLogger.Direction.INBOUND, lastGoodStreamId, errorCode, debugData);
import java.util.Iterator;
      // Should never happen since X509ExtendedTrustManager was introduced in Android API level 24
    this.hostnameVerifier = transportFactory.hostnameVerifier != null
      // propagate syscall errors through the FrameWriter. But we handle the AsyncSink failures with
}
          authorityVerificationResult = verifyAuthority(authority);
      if (!ack) {
      OkHttpSettingsUtil.set(settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE, initialWindowSize);
  @GuardedBy("lock")
  private Request createHttpProxyRequest(InetSocketAddress address, String proxyUsername,
              X509Certificate[].class, String.class, Socket.class);
    }
import javax.net.ssl.TrustManager;
              streamId, Status.INTERNAL.withDescription(errorMsg), RpcProgress.PROCESSED, false,
      this.frameReader = frameReader;
    // Client initiated streams are odd, server initiated ones are even. Server should not need to
    }
            .writeUtf8("\r\n");
   * Runnable which reads frames and dispatches them to in flight calls.
  private final ConnectionSpec connectionSpec;
    }
      SettableFuture<Void> connectedFuture,
    } else {
        throws IOException {
      // coming from rawFrameWriter are generally broken invariants/bugs, as AsyncSink does not

        log.log(Level.WARNING, "Obtaining X509ExtendedTrustManager for the transport failed."
          int initialWindowSize = OkHttpSettingsUtil.get(
    // thread, which will close the frameReader and notify the listener.
                connectionSpec);
      @Override
          outboundWindowSizeIncreased = outboundFlow.initialOutboundWindowSize(initialWindowSize);
      RpcProgress rpcProgress,
import io.grpc.okhttp.internal.StatusLine;
        frameWriter.windowUpdate(
   */
      if (stream != null) {

      // connection window update
  private Socket sock;
      // Read status line, check if 2xx was returned
                  Locale.US,
    // found: 'this.lock'
      }
        if (status != null) {
        "notarealauthority:80",

        }
      // TODO(madongfly): Deal with alternateService propagation
          ChannelCredentials channelCredentials) {
        GrpcUtil.STOPWATCH_SUPPLIER,
      }
      String userAgent,
        transportTracer.reportKeepAliveSent();
    x509TrustManager = tempX509TrustManager;
    if (hostnameVerifier.verify(authority, ((SSLSocket) socket).getSession())) {
      }
  /**
          Supplier<Stopwatch> stopwatchFactory,
  int proxySocketTimeout = 30000;
      keepAliveManager = new KeepAliveManager(
        if (connectingCallback != null) {
            return -1;
        listener.transportTerminated();
      try {


    boolean firstSettings = true;
        in.require(length);
    }
      ping = null;
      frameWriter.flush();
    });
          if (!"bio == null".equals(e.getMessage())) {
        Status.INTERNAL.withDescription("Frame too large"));
    }

   * the wrong thing.  An example wrong behavior would be "invalid_host:443".   Registry based

      OkHttpTransportFactory transportFactory,

  }

  private final Runnable tooManyPingsRunnable;
                  + proxiedAddr.getProxyAddress().getClass()).asException();
        if (entry.getKey() > lastKnownStreamId) {
      OkHttpClientStream stream = getStream(streamId);
  @GuardedBy("lock")
        // set outstanding operation and then write the ping after releasing lock
          if (proxiedAddr == null) {
import static io.grpc.okhttp.Utils.DEFAULT_WINDOW_UPDATE_RATIO;
    @Override
    public void data(boolean inFinished, int streamId, BufferedSource in, int length,
      }
import io.grpc.okhttp.internal.proxy.Request;
      }
        }
            return Timeout.NONE;
        Http2Ping.notifyFailed(callback, executor, getPingFailure());
  public void shutdown(Status reason) {
        variant.newWriter(Okio.buffer(asyncSink), true));
                (TlsChannelCredentials) channelCredentials);
    // Using the same way of creating TrustManager from OkHttpChannelBuilder.sslSocketFactoryFrom()
        // writes due to update in settings must be sent after SETTINGS acknowledgment frame,
        // otherwise it will cause a stream error (RST_STREAM).
        maybeClearInUse(stream);
    this.connectedFuture = Preconditions.checkNotNull(connectedFuture, "connectedFuture");
    this.scheduler = Preconditions.checkNotNull(
  }
      return flowStreams;
  /**
    }
      // Write request to socket
          public void close() {
      return streamId < nextStreamId && (streamId & 1) == 1;
      if (buffer.getByte(buffer.size() - 1) == '\n') {
  @VisibleForTesting
      Source source = Okio.source(sock);
  private final SocketFactory socketFactory;
        variant,
        authority,
        // frameReader.nextFrame() returns false when the underlying read encounters an IOException,
        connectionUnacknowledgedBytesRead = 0;
          sock.close();
        }
    public boolean isConnected() {
   * Finish all active streams due to an IOException, then close the transport.
            sock = sslSocket;
  private boolean enableKeepAlive;
  }
              log.log(Level.WARNING, String.format(
          try {
        int associatedStreamId,
    final CountDownLatch latch = new CountDownLatch(1);
        boolean inFinished,

          public Timeout timeout() {
  }
    if (uri.getPort() != -1) {
          }
      frameWriter.settings(settings);
  private Status verifyAuthority(String authority) {
      sink.flush();
        if (authorityVerificationResult.getCause() != null) {
  private static final Map<ErrorCode, Status> ERROR_CODE_TO_STATUS = buildErrorCodeToStatusMap();
                  proxiedAddr.getPassword()
        }

import io.grpc.okhttp.internal.Credentials;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.okhttp.ExceptionHandlingFrameWriter.TransportExceptionHandler;
      }
  /**

        }
import javax.net.SocketFactory;
      synchronized (lock) {
        frameWriter.ackSettings(settings);
   */
import io.grpc.internal.SimpleDisconnectError;
import javax.net.ssl.SSLSocket;
        // order.
          if (enablePerRpcAuthorityCheck) {
                  "Response %s metadata larger than %d: %d",
        // Wait until the frame is complete.
    // will be executed after connected.
      tm = tmf.getTrustManagers();
    URI uri = GrpcUtil.authorityToUri(defaultAuthority);
import io.grpc.okhttp.internal.framed.HeadersMode;
    return null;
          synchronized (lock) {
          InetSocketAddress address,
      }
      goAwaySent = true;
  private void stopIfNecessary() {
import java.util.Collections;
        ? SocketFactory.getDefault() : transportFactory.socketFactory;
          }
        if (errorCode == null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    } else {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            socket.getLocalSocketAddress(),
          new ClientKeepAlivePinger(this), scheduler, keepAliveTimeNanos, keepAliveTimeoutNanos,
    }
          new OutboundFlowController.StreamState[streams.size()];
  }
        } catch (IOException ex) {
      hasStreamStarted = true;
      if (goAwayStatus != null) {
            barrier.await(1000, TimeUnit.MILLISECONDS);
        return trustManager;
        synchronized (lock) {
    synchronized (lock) {
        status = status.augmentDescription(debugData.utf8());
    /**
        String errorMsg = "Received 0 flow control window increment.";
    }
    synchronized (lock) {

    FakeSslSession(String peerHost) {
      if (keepAliveManager != null) {
          it.remove();
          userAgent,
  /**
          String authority,
          @Nullable String userAgent,
                sslSocketFactory, hostnameVerifier, sock, getOverridenHost(), getOverridenPort(),

        } catch (Exception e) {
      if (statusLine.code < 200 || statusLine.code >= 300) {
  boolean isUsingPlaintext() {
          if (sslSocketFactory != null) {
    this.keepAliveTimeNanos = keepAliveTimeNanos;
  }
      }
    for (TrustManager trustManager: tm) {
  @SuppressWarnings("AddressSelection") // An IP address always returns one address
import java.util.concurrent.TimeUnit;

        public TransportTracer.FlowControlWindows read() {
  @VisibleForTesting
      public void run() {
      TrustManagerFactory tmf = TrustManagerFactory.getInstance(
              errorCode == ErrorCode.REFUSED_STREAM ? RpcProgress.REFUSED : RpcProgress.PROCESSED,
                  "RSA", new SslSocketWrapper((SSLSocket) socket, authority));
    this.tooManyPingsRunnable =
          InetSocketAddress address,
          return;
    public void windowUpdate(int streamId, long delta) {
  public void onException(Throwable failureCause) {
      connectionUnacknowledgedBytesRead += paddedLength;
   * @param trailers the trailers received if not null
    this.userAgent = GrpcUtil.getGrpcUserAgent("okhttp", userAgent);
  }
    } else {
        stopwatchFactory,
          finishStream(
    ClientFrameHandler(FrameReader frameReader) {
    frameWriter.close();
      int streamId,
import static com.google.common.base.Preconditions.checkState;
      tm = CertificateUtils.createTrustManager(tlsCreds.getRootCertificates());
          @Nullable String userAgent,
            sock = socketFactory.createSocket(address.getAddress(), address.getPort());
            PerfMark.event("OkHttpClientTransport$ClientFrameHandler.headers",
      }
  @GuardedBy("lock")


  }
        null,
          if (sslSession != null) {
  Runnable connectingCallback;
      frameWriter.goAway(0, ErrorCode.NO_ERROR, new byte[0]);

                  + " RPCs should not be started before transport is ready.");
      Settings settings = new Settings();
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
   * <li>Removing the stream from the map.

import io.grpc.InternalChannelz.SocketStats;
  }
          if (ping != null) {
    @SuppressWarnings("GuardedBy")
            stream.transportState().transportHeadersReceived(headerBlock, inFinished);
        return buffer.readUtf8LineStrict();
      }
  }
  OkHttpClientStream getStream(int streamId) {
      this.sslSocket = sslSocket;
    // If transport concurrently failed/stopped since we released the lock above, this could
import io.grpc.okhttp.internal.proxy.HttpUrl;
      for (int i = 0; i < headerBlock.size(); i++) {
import okio.ByteString;
 * you may not use this file except in compliance with the License.
import java.util.EnumMap;
    @Override
        } catch (RuntimeException e) {
              + "Response body:\n%s",
    return socketFactory;
    this.address = Preconditions.checkNotNull(address, "address");
    }
    this.useGetForSafeMethods = transportFactory.useGetForSafeMethods;
 * You may obtain a copy of the License at
  @Override
        synchronized (lock) {
    Socket sock = null;
    shutdown(reason);
          ChannelCredentials channelCredentials) {
          // Conscrypt in Android 10 and 11 may throw closing an SSLSocket. This is safe to ignore.
  @Override
        frameWriter.rstStream(streamId, ErrorCode.PROTOCOL_ERROR);
              throw Status.INTERNAL.withDescription(
          // This is a hack to make sure the connection preface and initial settings to be sent out
      }
  SocketFactory getSocketFactory() {
        }

        // don't complete it while holding lock since callbacks could run immediately
      if (unknownStream) {

          authorityVerificationResult = authorityVerificationResults.get(authority);
          Runnable tooManyPingsRunnable,
          lock,
        }
        try {
          }
class OkHttpClientTransport implements ConnectionClientTransport, TransportExceptionHandler,
          int receivedMaxConcurrentStreams = OkHttpSettingsUtil.get(
        } catch (IOException ignored) {

  private OkHttpClientTransport(
    pendingStreams.remove(pendingStream);
        maybeClearInUse(entry.getValue());
    if (stream.shouldBeCountedForInUse()) {
          transportTracer,
        }
      inUseState.updateObjectInUse(stream, true);
    startGoAway(0, ErrorCode.INTERNAL_ERROR, status);
          onException(e);

    private int headerBlockSize(List<Header> headerBlock) {
        Buffer buf = new Buffer();
          }
        }
          GrpcUtil.getFlag(GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK, false);
    initTransportTracer();
    // use it. We start clients at 3 to avoid conflicting with HTTP negotiation.

        OkHttpClientStream stream = streams.get(streamId);


   * streams may continue.
          Thread.currentThread().interrupt();
  private final TrustManager x509TrustManager;
    errorToStatus.put(ErrorCode.INADEQUATE_SECURITY,
  private boolean goAwaySent;

        @Override
      // As the socket will be used for RPCs from here on, we want the socket timeout back to zero.
import io.grpc.CallOptions;
 * distributed under the License is distributed on an "AS IS" BASIS,
      if (streams.size() >= maxConcurrentStreams) {

          "GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK";
    public SSLParameters getSSLParameters() {
    return hasStreamStarted;
          Runnable tooManyPingsRunnable,
    checkServerTrustedMethod = checkServerTrustedMethod1;
        synchronized (lock) {
   * we return the input.  This is because the return value, in conjunction with getOverridenPort,
    protected boolean removeEldestEntry(Map.Entry<String, T> eldest) {
    p.addCallback(callback, executor);

      goAwayStatus = reason;
            "Response returned from proxy was not successful (expected 2xx, got %d %s). "
import io.grpc.ClientStreamTracer;
      }
  @SuppressWarnings("GuardedBy")
      }
      if (trustManager instanceof X509TrustManager) {

  @VisibleForTesting
   */
              settings, OkHttpSettingsUtil.MAX_CONCURRENT_STREAMS);
      try {

  /**
      startStream(stream);
        ret.set(new SocketStats(
     */

 * Copyright 2014 The gRPC Authors
          @Override
    this.keepAliveTimeoutNanos = keepAliveTimeoutNanos;
              .transportReportStatus(
      Thread.currentThread().setName("OkHttpClientTransport");
        } else {
          @Override

      // Prepare headers and request method line
   * @param errorCode reset the stream with this ErrorCode if not null.
  @Nullable
    // immediately invoke callback (which we shouldn't do while holding a lock)
      logger.logRstStream(OkHttpFrameLogger.Direction.INBOUND, streamId, errorCode);
        }
  @GuardedBy("lock")
            // instead found: 'OkHttpClientTransport.this.lock'
  @Override
   * <li>Starting pending streams if we can.
        goAwaySent = true;
      authorityVerificationResult = Status.OK;
    return Collections.unmodifiableMap(errorToStatus);
    }
        // any outstanding operation
          return;

          method,

    }
    } else if (tlsCreds.getRootCertificates() != null) {
      if (proxyAddress.getAddress() != null) {
  private final Variant variant;
            sslSession = sslSocket.getSession();
      }
          attributes = attributes.toBuilder()
      return sslSocket.isConnected();
        stream.transportState().transportReportStatus(
                  sslSession == null ? SecurityLevel.NONE : SecurityLevel.PRIVACY_AND_INTEGRITY)
      while (!readUtf8LineStrictUnbuffered(source).equals("")) {}
      return new OkHttpClientStream(
    @Override
    }
        writePing = true;
   * Gets all active streams as an array.
          }
    if (hasStream) {
  private boolean stopped;
   * </ul>
  static Status toGrpcStatus(ErrorCode code) {
      tmf.init((KeyStore) null);
          String authority,

        if (authorityVerificationResults.containsKey(authority)) {
    }

            latch.await();
      for (OkHttpClientStream stream : streams.values()) {
    if (enableKeepAlive) {
  private int maxConcurrentStreams = 0;
  }
        Status.INTERNAL.withDescription("Protocol error"));
          unknownStream = true;
        size += 32 + header.name.size() + header.value.size();
    synchronized (lock) {
        BufferedSource source = Okio.buffer(new Source() {
        }
   * Removes given pending stream, used when a pending stream is cancelled.
    }
        protected void handleNotInUse() {
   * are used by the SSL library to reconstruct the actual authority.  It /already/ has a
        transportFactory.connectionSpec, "connectionSpec");
    try {
      // Drain rest of headers
      stopIfNecessary();
                stream.transportState().tag());
import io.grpc.okhttp.internal.ConnectionSpec;
import io.grpc.okhttp.internal.OkHostnameVerifier;

    }
import io.grpc.internal.KeepAliveManager.ClientKeepAlivePinger;
      boolean unknownStream = false;
    Map<ErrorCode, Status> errorToStatus = new EnumMap<>(ErrorCode.class);
import okio.BufferedSource;
  class ClientFrameHandler implements FrameReader.Handler, Runnable {
      // can cause reading from the socket to hang.
            .writeUtf8(proxyRequest.headers().value(i))
            "%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, data));
        .toString();
    public void ping(boolean ack, int payload1, int payload2) {
      sink.writeUtf8("\r\n");
  static {
    if (stream.shouldBeCountedForInUse()) {
      }
    Preconditions.checkNotNull(headers, "headers");
  /**
      }
        // Read until the underlying socket closes.
    HttpUrl tunnelUrl = new HttpUrl.Builder()
        @Override
    final AsyncSink asyncSink = AsyncSink.sink(serializingExecutor, this, maxQueuedControlFrames);
   */
      if (writePing) {
  }
import okio.Timeout;
    if (ping != null) {
    this.executor = Preconditions.checkNotNull(transportFactory.executor, "executor");
        if (!startPendingStreams()) {

          }
      }
        protected void handleInUse() {
          goAwayStatus, RpcProgress.MISCARRIED, true, new Metadata());
        int port, long maxAge) {
      // Handle FrameWriter exceptions centrally, since there are many callers. Note that errors
  }
  @SuppressWarnings("serial")
import java.security.GeneralSecurityException;
                Utils.CONNECTION_STREAM_ID, initialWindowSize - DEFAULT_WINDOW_SIZE);
import okio.Source;
      } else if (x509ExtendedTrustManagerClass.isInstance(x509TrustManager)) {
    Request.Builder request = new Request.Builder()
    synchronized (lock) {
      if (delta == 0) {
        tooManyPingsRunnable,
          onError(ErrorCode.PROTOCOL_ERROR, errorMsg);
              ErrorCode.PROTOCOL_ERROR, null);
    errorToStatus.put(ErrorCode.PROTOCOL_ERROR,
          frameWriter,
          if (mayHaveCreatedStream(streamId)) {
    this(
import java.util.Deque;
        if (firstSettings) {
        new InetSocketAddress("127.0.0.1", 80),
    stopped = true;
  // The following fields should only be used for test.
      if (socket instanceof SSLSocket && !authority.equals(defaultAuthority)) {
import io.grpc.internal.StatsTraceContext;
    private final SSLSocket sslSocket;
    public void priority(int streamId, int streamDependency, int weight, boolean exclusive) {
   * Should only be called once when the transport is first established.
      tm = tlsCreds.getTrustManagers().toArray(new TrustManager[0]);
        Attributes.EMPTY,
   * Indicates the transport is in go-away state: no new streams will be processed, but existing
  private SSLSession sslSession;
          OkHttpClientTransport.this,
        maybeClearInUse(stream);
      if (ping != null) {
            socketFactory.createSocket(proxyAddress.getHostName(), proxyAddress.getPort());
            "Received window_update for unknown stream: " + streamId);
        // in cases such as the connection fails to ACK keep-alive, pending streams should have a
      }
        });
import io.grpc.internal.InUseStateAggregator;
          // Again, we have to call this inside the lock to avoid the race between onTransportIdle
    errorToStatus.put(ErrorCode.ENHANCE_YOUR_CALM,
        }
      String proxyUsername, String proxyPassword) throws StatusException {
        .header("User-Agent", userAgent);
import java.util.HashMap;
   */
      for (int i = 0, size = proxyRequest.headers().size(); i < size; i++) {
        synchronized (lock) {
            SSLSocket sslSocket = OkHttpTlsUpgrader.upgrade(
      if (sock != null) {
    synchronized (lock) {
    }
    synchronized (lock) {
          log.log(Level.WARNING, authorityVerificationResult.getDescription()
                  metadataSize));
  }
            if (proxiedAddr.getProxyAddress() instanceof InetSocketAddress) {
              );
      // Calculate as defined for SETTINGS_MAX_HEADER_LIST_SIZE in RFC 7540 §6.5.2.
        // streams. The GOAWAY is part of graceful shutdown.
          statsTraceContext,
        }

  SettableFuture<Void> connectedFuture;
          synchronized (lock) {
          frameWriter.ping(true, payload1, payload2);
  static class FakeSslSession extends NoopSslSession {
          // and onTransportActive.
        if (status == null) {
            securityInfo));
    synchronized (lock) {
      tempX509TrustManager = null;
          }
    private final SSLSession sslSession;
 * See the License for the specific language governing permissions and

        }
    }
    public void run() {

      HttpUrl url = proxyRequest.httpUrl();
  @VisibleForTesting
          status = goAwayStatus;
          listener.transportInUse(true);
        try {
    if (tlsCreds.getTrustManagers() != null) {
    } else { // else use system default
      logger.logPushPromise(OkHttpFrameLogger.Direction.INBOUND,
  }
            } else {
          String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", url.host(), url.port());
      // Send GOAWAY with lastGoodStreamId of 0, since we don't expect any server-initiated
          sock.setTcpNoDelay(true);
      }
  void setNextStreamId(int nextStreamId) {

          for (int i = 0; i < peerCertificates.length; i++) {
        .add("address", address)
 * limitations under the License.
      sock.setTcpNoDelay(true);
          source = Okio.buffer(Okio.source(sock));
        }
        onError(ErrorCode.PROTOCOL_ERROR,
        goAwayStatus = status;
            Utils.getSocketOptions(socket),
        try {
          keepAliveWithoutCalls);
        .scheme("https")
  @GuardedBy("lock")
    try {
          @Nullable HttpConnectProxiedSocketAddress proxiedAddr,
          return;
    this.maxInboundMetadataSize = transportFactory.maxInboundMetadataSize;
          }
        } else {
            }
      synchronized (lock) {
      if (initialWindowSize > DEFAULT_WINDOW_SIZE) {
        } else if (!mayHaveCreatedStream(streamId)) {
    return null;
  }
    }

  private Status getPingFailure() {
        synchronized (lock) {
      clientStream.transportState().transportReportStatus(
      return size() > 100;

    }
            long local = outboundFlow == null ? -1 : outboundFlow.windowUpdate(null, 0);
   * Starts pending streams, returns true if at least one pending stream is started.
  }
        } finally {
    @Override
import okio.BufferedSink;
        || stream.useGet()) {
   * Returns a Grpc status corresponding to the given ErrorCode.
    // If we have proxy credentials, set them right away
      int i = 0;
  private final InUseStateAggregator<OkHttpClientStream> inUseState =
    SslSocketWrapper(SSLSocket sslSocket, String peerHost) {
                  new X509Certificate[peerCertificates.length];
        }
  void streamReadyToStart(OkHttpClientStream clientStream, String authority) {
                                + "X509TrustManager available",
      }
        // TODO(madongfly): Send the exception message to the server.
      @Nullable Runnable connectingCallback,
    }
    }
          .asException();
import java.util.LinkedHashMap;
  private Socket createHttpProxySocket(InetSocketAddress address, InetSocketAddress proxyAddress,
  private final int maxInboundMetadataSize;
  private InternalChannelz.Security securityInfo;

                  authorityVerificationResult.getCause());
    }
  }

        Status.CANCELLED.withDescription("Cancelled"));
        sock =
        Status status;
          } catch (InterruptedException e) {
  }
        synchronized (lock) {
    private final String peerHost;
  private Attributes attributes;
        ? transportFactory.hostnameVerifier : OkHostnameVerifier.INSTANCE;
          } else {
  void enableKeepAlive(boolean enable, long keepAliveTimeNanos,

      // Per-rpc authority override via call options will be disallowed.
  private static final Class<?> x509ExtendedTrustManagerClass;
  }
      } else {
            long remote = (long) (initialWindowSize * DEFAULT_WINDOW_UPDATE_RATIO);
        }
        if ("too_many_pings".equals(data)) {
        if (p != null) {
    errorToStatus.put(ErrorCode.STREAM_CLOSED,
    }
  private Status goAwayStatus;
    stream.transportState().start(nextStreamId);
      }
    }
        } else {
        Preconditions.checkNotNull(tooManyPingsRunnable, "tooManyPingsRunnable");
    maybeClearInUse(pendingStream);
        // KeepAliveManager.onTransportActive and KeepAliveManager.onTransportIdle in the wrong
    }
    this.sslSocketFactory = transportFactory.sslSocketFactory;
      }
  }
        }
          }
      checkServerTrustedMethod1 = x509ExtendedTrustManagerClass1.getMethod("checkServerTrusted",
          status = Status.UNAVAILABLE.withDescription("End of stream or IOException");
          maxConcurrentStreams = receivedMaxConcurrentStreams;
      }
    CyclicBarrier barrier = new CyclicBarrier(2);
        return Status.UNAVAILABLE.withDescription("Connection closed");
  }
        data = random.nextLong();
  }
              "Pending streams detected during transport start."
      while (it.hasNext()) {
    if (keepAliveManager != null) {
          source.read(body, 1024);

    @Override
      stopIfNecessary();
      logger.logWindowsUpdate(OkHttpFrameLogger.Direction.INBOUND, streamId, delta);
            socket.getRemoteSocketAddress(),
  /**
   */
          // network is not available during startup while another thread holding lock to send the
  /**
import io.grpc.Status;
          keepAliveManager.onTransportIdle();
        tempX509TrustManager = getTrustManager(
    // We will close the underlying socket in the writing thread to break out the reader

          maxConcurrentStreams = Integer.MAX_VALUE;
            // provide a lower bound.
      @Nullable Status status,
      // the same TransportExceptionHandler instance so it is all mixed back together.
import java.security.KeyStore;
        }
    public void rstStream(int streamId, ErrorCode errorCode) {
      sink.writeUtf8(requestLine).writeUtf8("\r\n");
    synchronized (lock) {
    errorToStatus.put(ErrorCode.CANCEL,
              ping = null;
      Runnable tooManyPingsRunnable) {
    if (goAwayStatus != null) {
    enableKeepAlive = enable;
        userAgent,
        .url(tunnelUrl)
        throws IOException {
            status, RpcProgress.MISCARRIED, true, new Metadata());
          return;
  }
        log.log(Level.WARNING, String.format(
    return logId;
            stream.transportState().transportReportStatus(failedStatus, false, new Metadata());
          headers,
                  "Peer verification failed");
import io.grpc.okhttp.internal.framed.Header;
        frameWriter.goAway(0, errorCode, new byte[0]);
  public Runnable start(Listener listener) {

import java.util.concurrent.Executor;
      return uri.getPort();
  /**
          latchForExtraThread.countDown();
      throw Status.UNAVAILABLE.withDescription("Failed trying to connect with proxy").withCause(e)
      // A socket timeout is needed because lost network connectivity while reading from the proxy,
import javax.net.ssl.SSLSocketFactory;
          // instead found: 'OkHttpClientTransport.this.lock'
      if (goAwayStatus == null) {
  private void initTransportTracer() {
      return sock;
        }
      return;
      long size = 0;
  @Override
      // Ignore priority change.
        try {
        }
      if (pendingStreams.isEmpty() && streams.isEmpty()) {

      // enablePerRpcAuthorityCheck is false. When we permanently enable the feature, the
        "Unknown http2 error code: " + code.httpCode);
    return defaultAuthority;
      @Override
    Status authorityVerificationResult;
    synchronized (lock) {
            frameWriter.rstStream(streamId, ErrorCode.STREAM_CLOSED);
        }
              stream.transportState().tag());
          stream
  private Http2Ping ping;
  /**
          maxMessageSize,
    private final OkHttpFrameLogger logger =
          OkHttpTransportFactory transportFactory,
                  trailers != null ? trailers : new Metadata());
  private long keepAliveTimeoutNanos;
          checkState(pendingStreams.isEmpty(),
      pendingStreams.clear();
        stream.transportState().id() == OkHttpClientStream.ABSENT_ID, "StreamId already assigned");
   */
          log.log(Level.INFO, "Exception closing frame reader", ex);
      } catch (Throwable t) {
      }
   * SSLSocket wrapper that provides a fake SSLSession for handshake session.
import io.grpc.SecurityLevel;
        && x509ExtendedTrustManagerClass != null) {
      } else {
          useGetForSafeMethods);
   * authorities do not have ports, so this is even more wrong than before.  Sorry.
          clientFrameHandler = new ClientFrameHandler(variant.newReader(source, true));
        if (mayHaveCreatedStream(streamId)) {
     */
        startGoAway(
  private final Object lock = new Object();

                          + ". This will be an error in the future.",
    this.stopwatchFactory = Preconditions.checkNotNull(stopwatchFactory, "stopwatchFactory");
        Status.INTERNAL.withDescription("Stream closed"));
        GrpcUtil.closeQuietly(sock);
      synchronized (lock) {
            log.warning("Received unexpected ping ack. No ping outstanding");
  }
  boolean mayHaveCreatedStream(int streamId) {
import io.grpc.internal.GoAwayDisconnectError;
    }

import io.grpc.StatusException;
      Iterator<Map.Entry<Integer, OkHttpClientStream>> it = streams.entrySet().iterator();
  @VisibleForTesting
      pendingStreams.clear();
    }

import io.grpc.internal.ConnectionClientTransport;

   * @param stopDelivery interrupt queued messages in the deframer
     * Handle HTTP2 HEADER and CONTINUATION frames.
    }
          attributes = listener.filterTransport(attributes);
import io.grpc.okhttp.internal.framed.Settings;
        }
import java.util.concurrent.CountDownLatch;
   * Called when a stream is closed. We do things like:
      return peerHost;
      this.nextStreamId = nextStreamId;
    return MoreObjects.toStringHelper(this)
    Buffer buffer = new Buffer();
              .transportState()
   * if an authority is in the form "invalid_authority" (note the "_"), rather than return null,
        } catch (StatusException e) {

  @Override
  private KeepAliveManager keepAliveManager;
                String.format("Could not verify authority '%s' for the rpc with no "
      }
        try {
  /**
import java.net.Socket;
    this.keepAliveWithoutCalls = keepAliveWithoutCalls;
    public String getPeerHost() {
import java.security.cert.Certificate;
        int streamId,

          // initial preface.
      }
  private final Random random = new Random();
      }
          barrier.await(1000, TimeUnit.MILLISECONDS);
  private static Map<ErrorCode, Status> buildErrorCodeToStatusMap() {
      return (int) size;
import io.grpc.internal.ClientStreamListener.RpcProgress;
            } else {
  private void maybeClearInUse(OkHttpClientStream stream) {
          // Something bad happened, maybe too few threads available!
        Map.Entry<Integer, OkHttpClientStream> entry = it.next();

        return;
    serializingExecutor.execute(new Runnable() {
      if (connectionUnacknowledgedBytesRead >= initialWindowSize * DEFAULT_WINDOW_UPDATE_RATIO) {
    }
