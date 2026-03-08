  private final byte[] messageAcceptEncoding;
    sendHeadersCalled = true;
  private final MethodDescriptor<ReqT, RespT> method;

import io.grpc.DecompressorRegistry;
          new Metadata());

      throw e;
      // reflects the new state. Use a DirectExecutor so that it happens in the same thread
          listener.onComplete();
        GrpcUtil.closeQuietly(producer);

    try (TaskCloseable ignore = PerfMark.traceTask("ServerCall.close")) {
    headers.put(MESSAGE_ENCODING_KEY, compressor.getMessageEncoding());
            public void cancelled(Context context) {
    }
    stream.cancel(status);
    }
  }
      InputStream message;
    try {
      sendMessageInternal(message);
  ServerCallImpl(ServerStream stream, MethodDescriptor<ReqT, RespT> method,
      serverCallTracer.reportCallEnded(status.isOk());
  private boolean sendHeadersCalled;
import static com.google.common.base.Preconditions.checkArgument;
}

    this.context = context;
    public void closed(Status status) {
    if (closeCalled) {
      sendHeadersInternal(headers);
          },
        throw new RuntimeException(t);
    // Added here to give a better error message.
    if (attributes == null) {

  public void setCompression(String compressorName) {
            throw t;

   * All of these callbacks are assumed to called on an application thread, and the caller is
      } else {
      }
              // and we should also mark the call as cancelled.
final class ServerCallImpl<ReqT, RespT> extends ServerCall<ReqT, RespT> {
 * Copyright 2015 The gRPC Authors
  private Compressor compressor;
 * You may obtain a copy of the License at
import static io.grpc.internal.GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY;
          Status.CANCELLED.withDescription("Server sendMessage() failed with Error"),
  private boolean messageSent;
  public String getAuthority() {

  @VisibleForTesting
  private final DecompressorRegistry decompressorRegistry;
 * you may not use this file except in compliance with the License.
    @SuppressWarnings("Finally") // The code avoids suppressing the exception thrown from try
        ? ((StatusRuntimeException) internalError).getStatus()
          } catch (Throwable t) {
          // The status will not have a cause in all failure scenarios, but we want to make sure
  static final String TOO_MANY_RESPONSES = "Too many responses";
      closeCalled = true;
import io.grpc.ServerCall;
    }
  public void sendHeaders(Metadata headers) {

  }
      }
  @Override
    this.serverCallTracer.reportCallStarted();
  }
      try {
import io.grpc.Status;
      handleInternalError(Status.INTERNAL.withDescription(TOO_MANY_RESPONSES).asRuntimeException());
        }
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.onReady")) {


      stream.writeMessage(resp);
    }
    return stream.getAttributes();
      }
    byte[] advertisedEncodings =
        return;
      PerfMark.attachTag(tag);
      if (messageAcceptEncoding != null) {

    // Don't check if sendMessage has been called, since it requires that sendHeaders was already
        compressor = Codec.Identity.NONE;
 *     http://www.apache.org/licenses/LICENSE-2.0
    checkState(!sendHeadersCalled, "sendHeaders has been called");
    stream.setMessageCompression(enable);
  @Override
    try {
            GrpcUtil.closeQuietly(message);
  /**
  private final CompressorRegistry compressorRegistry;
      this.listener = checkNotNull(listener, "listener must not be null");
    return cancelled;
import java.io.InputStream;
          cancelCause = InternalStatus.asRuntimeExceptionWithoutStacktrace(
    } catch (RuntimeException e) {
  }
  public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
      compressor = Codec.Identity.NONE;

    this.messageAcceptEncoding = inboundHeaders.get(MESSAGE_ACCEPT_ENCODING_KEY);
      this.context.addListener(
          call.cancelled = true;
      InputStream resp = method.streamResponse(message);
          new Context.CancellationListener() {
    this.decompressorRegistry = decompressorRegistry;
    headers.discardAll(CONTENT_LENGTH_KEY);
        stream.flush();
  public SecurityLevel getSecurityLevel() {
      try {
      if (!getMethodDescriptor().getType().serverSendsOneMessage()) {
 * limitations under the License.
    stream.writeHeaders(headers, !getMethodDescriptor().getType().serverSendsOneMessage());
            @Override
  // state
        : Status.INTERNAL.withCause(internalError)
  }
    checkState(!closeCalled, "call already closed");
import io.grpc.Metadata;
      return super.getSecurityLevel();

  }
  }
    this.compressorRegistry = compressorRegistry;

    } finally {



          try {
    }
import io.grpc.InternalDecompressorRegistry;
      closeInternal(status, trailers);
  @Override
  }
        }

        if (call.cancelled) {
            }
      handleInternalError(e);
  }
          MoreExecutors.directExecutor());
  }
      }
            compressor.getMessageEncoding())) {

        if (status.isOk()) {
    Status status = (internalError instanceof StatusRuntimeException)
  @Override

import io.grpc.InternalStatus;
 */

  public void close(Status status, Metadata trailers) {
  @Override
              if (context.cancellationCause() != null) {
        PerfMark.attachTag(call.tag);
              Status.CANCELLED.withDescription("RPC cancelled"), null);
    try (TaskCloseable ignore = PerfMark.traceTask("ServerCall.sendHeaders")) {
          compressor = Codec.Identity.NONE;
      stream.close(status, trailers);
        // Cancel context after delivering RPC closure notification to allow the application to
  @VisibleForTesting

        listener.onHalfClose();
  }
        return;
import static io.grpc.internal.GrpcUtil.CONTENT_LENGTH_KEY;
    }

  }

      CallTracer serverCallTracer, Tag tag) {
    private final ServerCallImpl<ReqT, ?> call;
  private static final Logger log = Logger.getLogger(ServerCallImpl.class.getName());
      if (status.isOk() && method.getType().serverSendsOneMessage() && !messageSent) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private void sendHeadersInternal(Metadata headers) {
      stream.request(numMessages);
        handleInternalError(Status.INTERNAL.withDescription(MISSING_RESPONSE).asRuntimeException());
import com.google.common.base.Throwables;

    private void messagesAvailableInternal(final MessageProducer producer) {
    } else {
    } catch (Error e) {
    }
    stream.setCompressor(compressor);
    @Override
/*
import io.grpc.SecurityLevel;
 *

  private final Tag tag;
    public void halfClosed() {
        Throwables.throwIfUnchecked(t);
  /**
    return stream.isReady();

        ServerCallImpl<ReqT, ?> call, ServerCall.Listener<ReqT> listener,
      PerfMark.attachTag(tag);
  @Override
          // resort to using no compression.
    return new ServerStreamListenerImpl<>(this, listener, context);
    }

    final Attributes attributes = getAttributes();
  }
        }
      // Wire ourselves up so that if the context is cancelled, our flag call.cancelled also
    return stream.getAuthority();
        }
    }
      Metadata inboundHeaders, Context.CancellableContext context,
    headers.discardAll(MESSAGE_ACCEPT_ENCODING_KEY);
    if (method.getType().serverSendsOneMessage() && messageSent) {
        } else {
      close(
  @VisibleForTesting
  }
import static com.google.common.base.Preconditions.checkNotNull;
      if (call.cancelled) {
    try (TaskCloseable ignore = PerfMark.traceTask("ServerCall.request")) {

  public Attributes getAttributes() {
    }
  private void handleInternalError(Throwable internalError) {
        GrpcUtil.closeQuietly(producer);
import static io.grpc.internal.GrpcUtil.ACCEPT_ENCODING_SPLITTER;

            .withDescription("Internal error so cancelling stream.");
import static com.google.common.base.Preconditions.checkState;
    public ServerStreamListenerImpl(

        closedInternal(status);
          message.close();
    checkState(!closeCalled, "call is closed");
    this.serverCallTracer = serverCallTracer;
            listener.onMessage(call.method.parseRequest(message));
    }
  static final class ServerStreamListenerImpl<ReqT> implements ServerStreamListener {
  @Override

  public void sendMessage(RespT message) {
    final SecurityLevel securityLevel = attributes.get(ATTR_SECURITY_LEVEL);
    }
    stream.setOnReadyThreshold(numBytes);
 *
      }
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.halfClosed")) {
  public void request(int numMessages) {
    messageSent = true;
      PerfMark.attachTag(tag);
   * run until completion, but silently ignore interactions with the {@link ServerStream} from now
      }
    compressor = compressorRegistry.lookupCompressor(compressorName);
    this.stream = stream;
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.messagesAvailable")) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    @Override
  @Override
        PerfMark.attachTag(call.tag);

import java.util.logging.Logger;
    // called.
import static io.grpc.internal.GrpcAttributes.ATTR_SECURITY_LEVEL;
          return;

 * distributed under the License is distributed on an "AS IS" BASIS,
          }
      // as the caller of {@link Context#cancel}.
      PerfMark.attachTag(tag);
    checkState(sendHeadersCalled, "sendHeaders has not been called");
    try (TaskCloseable ignore = PerfMark.traceTask("ServerCall.sendMessage")) {

  }
      this.call = checkNotNull(call, "call");
import io.grpc.Context;
    @Override
  public void setMessageCompression(boolean enable) {
import io.perfmark.PerfMark;
  @Override
      }
   * Close the {@link ServerStream} because an internal error occurred. Allow the application to

      headers.put(MESSAGE_ACCEPT_ENCODING_KEY, advertisedEncodings);
      Throwable cancelCause = null;
      DecompressorRegistry decompressorRegistry, CompressorRegistry compressorRegistry,
import io.grpc.Attributes;

        Context.CancellableContext context) {
    headers.discardAll(MESSAGE_ENCODING_KEY);
import com.google.common.annotations.VisibleForTesting;
import io.grpc.MethodDescriptor;
  }

package io.grpc.internal;
  private final Context.CancellableContext context;
          // we always cancel the context with one to keep the context cancelled state consistent.
                ServerStreamListenerImpl.this.call.cancelled = true;
    private final Context.CancellableContext context;
            ACCEPT_ENCODING_SPLITTER.split(new String(messageAcceptEncoding, GrpcUtil.US_ASCII)),
      return;
import io.grpc.StatusRuntimeException;
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.closed")) {

    this.tag = tag;
    }
  @Override
   */
 *
        // TODO(carl-mastrangelo): remove the string allocation.
  private boolean closeCalled;
    if (advertisedEncodings.length != 0) {
        PerfMark.attachTag(call.tag);
        InternalDecompressorRegistry.getRawAdvertisedMessageEncodings(decompressorRegistry);
import io.grpc.Codec;
 * Unless required by applicable law or agreed to in writing, software
    checkState(!sendHeadersCalled, "sendHeaders has already been called");
   * responsible for handling thrown exceptions.
    this.method = method;

  private final ServerStream stream;
  private volatile boolean cancelled;
  @Override
          return;
  static final String MISSING_RESPONSE = "Completed without a response";
import com.google.common.util.concurrent.MoreExecutors;
      return false;
      } catch (Throwable t) {
   */
    if (compressor == null) {
  public void setOnReadyThreshold(int numBytes) {
import io.grpc.CompressorRegistry;
        listener.onReady();
              // If the context has a cancellation cause then something exceptional happened
  ServerStreamListener newServerStreamListener(ServerCall.Listener<ReqT> listener) {
import static io.grpc.internal.GrpcUtil.MESSAGE_ENCODING_KEY;
    log.log(Level.WARNING, "Cancelling the stream because of internal error", internalError);

import io.grpc.Compressor;

    return securityLevel == null ? super.getSecurityLevel() : securityLevel;
    }
      }
    }

    public void onReady() {
  public boolean isReady() {
  public boolean isCancelled() {

      }
    }
      this.context = checkNotNull(context, "context");
import java.util.logging.Level;
        if (call.cancelled) {
              }
    return method;
import io.perfmark.Tag;
  }
    private void closedInternal(Status status) {
        PerfMark.attachTag(call.tag);
  private void closeInternal(Status status, Metadata trailers) {
        messagesAvailableInternal(producer);
  private void sendMessageInternal(RespT message) {
    // Always put compressor, even if it's identity.
  }
    serverCallTracer.reportCallEnded(false); // error so always false
    public void messagesAvailable(MessageProducer producer) {
          listener.onCancel();
      } finally {
  }
  @Override
        while ((message = producer.next()) != null) {
    }
  @Override
        context.cancel(cancelCause);
    private final ServerCall.Listener<ReqT> listener;
    @Override
    }
  private CallTracer serverCallTracer;

        if (!GrpcUtil.iterableContains(
 * See the License for the specific language governing permissions and

      }
   * on.
  }
    checkState(!closeCalled, "call is closed");

        }
        // clean up and update any state based on whether onComplete or onCancel was called.
    checkArgument(compressor != null, "Unable to find compressor by name %s", compressorName);
import io.perfmark.TaskCloseable;
