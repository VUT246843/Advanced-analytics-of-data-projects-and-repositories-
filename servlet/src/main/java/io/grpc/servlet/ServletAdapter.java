    attributes = transportListener.transportReady(Attributes.EMPTY);
        int length = input.read(buffer);
   * <p>This method is currently not implemented.
    @Override
        attributes.toBuilder()
import io.grpc.internal.GrpcUtil;
      this.stream = stream;
import com.google.common.io.BaseEncoding;
      // If the resp is not committed, cancel() to avoid being redirected to an error page.
        ? TimeUnit.NANOSECONDS.toMillis(timeoutNanos) + ASYNC_TIMEOUT_SAFETY_MARGIN
public final class ServletAdapter {

    ServletServerStream stream = new ServletServerStream(
          req -> req.getRequestURI().substring(1); // remove the leading "/"
                FINEST,
    asyncCtx.getRequest().getInputStream()
import io.grpc.Grpc;
    }
      while (values.hasMoreElements()) {
import java.util.function.Function;
      }
import java.util.Arrays;
      // Else, the container will send RST_STREAM in the end.
      this.asyncCtx = asyncCtx;
      return new URI(req.getRequestURL().toString()).getAuthority();
    transportListener.streamCreated(stream, method, headers);
      if (!event.getAsyncContext().getResponse().isCommitted()) {
 *
      }
    this.transportListener = transportListener;
 * <p>The API is experimental. The authors would like to know more about the real usecases. Users
          if (logger.isLoggable(FINEST)) {
    }
        stream.transportState().runOnTransportThread(

      if (logger.isLoggable(FINE)) {
    final ServletServerStream stream;

      logger.log(FINEST, "[{0}] method: {1}", new Object[] {logId, method});
    this.streamTracerFactories = streamTracerFactories;
      if (!event.getAsyncContext().getResponse().isCommitted()) {

  static final Logger logger = Logger.getLogger(ServletAdapter.class.getName());
        ServletServerStream stream,

    AsyncContext asyncCtx = req.startAsync(req, resp);
  }
        String value = values.nextElement();
    public void onTimeout(AsyncEvent event) {
    StatsTraceContext statsTraceCtx =
 * backed by the gRPC server associated with the adapter. The servlet must support Asynchronous
/**
import javax.servlet.AsyncEvent;

 * Processing and must be deployed to a container that supports servlet 4.0 and enables HTTP/2.
        asyncCtx,
  static final Function<HttpServletRequest, String> DEFAULT_METHOD_NAME_RESOLVER =
  // can only return StringBuffer instances
      stream.transportState().runOnTransportThread(() ->
  @SuppressWarnings("JdkObsolete")
import javax.servlet.ReadListener;
    logger.log(FINE, "[{0}] RPC started", logId);
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (logger.isLoggable(FINE)) {
    final InternalLogId logId;
            () -> stream.transportState().transportReportStatus(Status.DEADLINE_EXCEEDED));
 */
  private final List<? extends ServerStreamTracer.Factory> streamTracerFactories;
import java.io.IOException;
import static com.google.common.base.Preconditions.checkNotNull;
            .set(

            .set(
          byteArrays.add(headerName.getBytes(StandardCharsets.US_ASCII));
 * See the License for the specific language governing permissions and
  /**
  }
   * Call this method inside {@link javax.servlet.http.HttpServlet#doPost(HttpServletRequest,

/*
    asyncCtx.setTimeout(timeoutNanos != null
                Grpc.TRANSPORT_ATTR_LOCAL_ADDR,
    }
  }
  }

   * <p>Note that in rare case gRPC client sends GET requests.
  static final long ASYNC_TIMEOUT_SAFETY_MARGIN = 5_000;
  }
    while (headerNames.hasMoreElements()) {
import java.nio.charset.StandardCharsets;
   *

   * <p>Do not modify {@code req} and {@code resp} before or after calling this method. However,

                new Object[] {logId, length, ServletServerStream.toHexString(buffer, length)});
      } else {
 * you may not use this file except in compliance with the License.
        : 0);
      return req.getServerName() + ":" + req.getServerPort();
    try {
 * javax.servlet.http.HttpServlet#doPost(HttpServletRequest, HttpServletResponse)} makes the servlet
  // This method must use Enumeration and its members, since that is the only way to read headers
 * instantiated by {@link ServletServerBuilder#buildServletAdapter()}.
   *
      }
import java.net.URI;
import static java.util.logging.Level.FINEST;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/5066")

import javax.servlet.AsyncContext;
    stream.transportState().runOnTransportThread(stream.transportState()::onStreamAllocated);
import java.util.concurrent.TimeUnit;
    }
}

import java.net.URISyntaxException;
        getAuthority(req),
    this.methodNameResolver = methodNameResolver;
                "[{0}] inbound data: length = {1}, bytes = {2}",
      }
              () -> stream.transportState().inboundDataReceived(ReadableBuffers.wrap(copy), false));
package io.grpc.servlet;

import javax.servlet.AsyncListener;
      logger.log(FINEST, "[{0}] onDataAvailable: ENTRY", logId);
 * <a href=https://github.com/grpc/grpc-java/issues/5066>the tracking issue</a>.
          stream.transportState().runOnTransportThread(
      int maxInboundMessageSize) {
    final ServletInputStream input;
    return InternalMetadata.newMetadata(byteArrays.toArray(new byte[][]{}));
          logger.log(FINEST, "[{0}] inbound data: read end of stream", logId);
   * HttpServletResponse)} to serve gRPC GET request.
 * limitations under the License.
 */
    return request.getContentType() != null
        statsTraceCtx,
 *
  /**
        stream.transportState().runOnTransportThread(
    List<byte[]> byteArrays = new ArrayList<>();
  private static final class GrpcAsyncListener implements AsyncListener {
          byteArrays.add(headerName.getBytes(StandardCharsets.US_ASCII));
          byteArrays.add(BaseEncoding.base64().decode(value));
      logger.log(FINEST, "[{0}] onDataAvailable: EXIT", logId);

    public void onComplete(AsyncEvent event) {
    } catch (URISyntaxException e) {
    public void onAllDataRead() {
    public void onError(Throwable t) {
    @Override
   */
 * <p>In a servlet, calling {@link #doPost(HttpServletRequest, HttpServletResponse)} inside {@link

    @Override
 * Copyright 2018 The gRPC Authors
  public static boolean isGrpc(HttpServletRequest request) {

    GrpcReadListener(
import java.net.InetSocketAddress;
 *
import io.grpc.internal.ReadableBuffers;
      this.logId = logId;
            logger.log(
    }
        } else {
      // Else, the container will send RST_STREAM at the end.
import javax.servlet.http.HttpServletRequest;
    checkNotNull(
          stream.transportState().inboundDataReceived(ReadableBuffers.empty(), true));
   * @return true if the request comes from a gRPC client
   *
          byteArrays.add(value.getBytes(StandardCharsets.US_ASCII));

import java.util.List;
        stream.transportState().runOnTransportThread(
        StatsTraceContext.newServerContext(streamTracerFactories, method, headers);
    Metadata headers = getHeaders(req);
import io.grpc.internal.StatsTraceContext;
   */
   * Deadlines are managed via Context, servlet async timeout is not supposed to happen.
      this.logId = logId;
import io.grpc.ServerStreamTracer;
    public void onDataAvailable() throws IOException {
 * process it, and transforms the gRPC response into {@link HttpServletResponse}. An adapter can be
 * An adapter that transforms {@link HttpServletRequest} into gRPC request and lets a gRPC server
    public void onStartAsync(AsyncEvent event) {}

  @SuppressWarnings("JdkObsolete")
        logger.log(FINE, String.format("[{%s}] Error: ", logId), event.getThrowable());

  private final ServerTransportListener transportListener;
    public void onError(AsyncEvent event) {
        continue;
import io.grpc.internal.ServerTransportListener;
      }

      if (values == null) {
   * calling {@code resp.setBufferSize()} before invocation is allowed.
        InternalLogId logId) throws IOException {
      stream.asyncCompleted = true;
import io.grpc.Status;

        headerNames, "Servlet container does not allow HttpServletRequest.getHeaderNames()");
   * HttpServletResponse)} to serve gRPC POST request.
import static io.grpc.internal.GrpcUtil.TIMEOUT_KEY;
    }
import java.util.logging.Logger;
   * Call this method when the adapter is no longer needed. The gRPC server will be terminated.
          byte[] copy = Arrays.copyOf(buffer, length);

 * Unless required by applicable law or agreed to in writing, software

      Enumeration<String> values = req.getHeaders(headerName);
      logger.log(FINE, "Error getting authority from the request URL {0}", req.getRequestURL());
import java.util.Enumeration;

    }
  private static final class GrpcReadListener implements ReadListener {
   * <p>Do not modify {@code req} and {@code resp} before or after calling this method. However,
      logger.log(FINEST, "[{0}] headers: {1}", new Object[] {logId, headers});
      logger.log(FINE, "[{0}] onAllDataRead", logId);

      Function<HttpServletRequest, String> methodNameResolver,
   */
import static com.google.common.base.Preconditions.checkArgument;
      // If the resp is not committed, cancel() to avoid being redirected to an error page.
  // This method must use HttpRequest#getRequestURL or HttpUtils#getRequestURL, both of which
   */
      input = asyncCtx.getRequest().getInputStream();
import java.util.ArrayList;
      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
    }
        logger.log(FINE, String.format("[{%s}] Error: ", logId), t);
  private static Metadata getHeaders(HttpServletRequest req) {
          }
 * are welcome to provide feedback by commenting on
    if (logger.isLoggable(FINEST)) {
      // Else, the container will send RST_STREAM at the end.
      }
  private final Attributes attributes;
    Long timeoutNanos = headers.get(TIMEOUT_KEY);
  ServletAdapter(
      this.stream = stream;
  /**

        AsyncContext asyncCtx,
  public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
      } else {
  // from the servlet api.

      } else {

      }
 *
          return;
        .setReadListener(new GrpcReadListener(stream, asyncCtx, logId));
                new InetSocketAddress(req.getLocalAddr(), req.getLocalPort()))
      String headerName = headerNames.nextElement();
 *
    @Override

        }
import static java.util.logging.Level.FINE;

  private static String getAuthority(HttpServletRequest req) {
    @Override
        } else {
            () -> stream.transportState()
                .transportReportStatus(Status.fromThrowable(t)));
  /**

                Grpc.TRANSPORT_ATTR_REMOTE_ADDR,
   * Checks whether an incoming {@code HttpServletRequest} may come from a gRPC client.
    this.maxInboundMessageSize = maxInboundMessageSize;
      }
    transportListener.transportTerminated();
        stream.cancel(Status.fromThrowable(event.getThrowable()));
    asyncCtx.addListener(new GrpcAsyncListener(stream, logId));
    final AsyncContext asyncCtx;
    resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method not supported");
        logger.log(FINE, String.format("[{%s}] Timeout: ", logId), event.getThrowable());
 * Licensed under the Apache License, Version 2.0 (the "License");
    final byte[] buffer = new byte[4 * 1024];
        maxInboundMessageSize,
    @Override
    InternalLogId logId = InternalLogId.allocate(ServletAdapter.class, null);
    final InternalLogId logId;
    checkArgument(req.isAsyncSupported(), "servlet does not support asynchronous operation");
  public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        }
import javax.servlet.http.HttpServletResponse;
            .build(),
 * You may obtain a copy of the License at
  @VisibleForTesting
        && request.getContentType().contains(GrpcUtil.CONTENT_TYPE_GRPC);
        if (length == -1) {
import io.grpc.Metadata;
import com.google.common.annotations.VisibleForTesting;
    }
        logId);
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Override
    }
    GrpcAsyncListener(ServletServerStream stream, InternalLogId logId) {
        stream.cancel(Status.DEADLINE_EXCEEDED);
  }
   * calling {@code resp.setBufferSize()} before invocation is allowed.
  private final Function<HttpServletRequest, String> methodNameResolver;

import javax.servlet.ServletInputStream;
    checkArgument(ServletAdapter.isGrpc(req), "the request is not a gRPC request");
    String method = methodNameResolver.apply(req);
    Enumeration<String> headerNames = req.getHeaderNames();
import io.grpc.InternalLogId;
      if (!asyncCtx.getResponse().isCommitted()) {
                new InetSocketAddress(req.getRemoteHost(), req.getRemotePort()))
  }
   *
      if (logger.isLoggable(FINE)) {

  private final int maxInboundMessageSize;
  public void destroy() {
import io.grpc.Attributes;
   *
   * Call this method inside {@link javax.servlet.http.HttpServlet#doGet(HttpServletRequest,
    final ServletServerStream stream;
            () -> stream.transportState().transportReportStatus(
  }


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.InternalMetadata;
      }
  }
      // If the resp is not committed, cancel() to avoid being redirected to an error page.

    }
import io.grpc.ExperimentalApi;
      ServerTransportListener transportListener,

                Status.fromThrowable(event.getThrowable())));
   */
        if (headerName.endsWith(Metadata.BINARY_HEADER_SUFFIX)) {
  /**
        stream.cancel(Status.fromThrowable(t));
      while (input.isReady()) {
