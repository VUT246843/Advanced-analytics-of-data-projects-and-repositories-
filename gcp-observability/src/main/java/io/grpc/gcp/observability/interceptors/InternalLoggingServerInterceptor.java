        }
                  callId,
                  authority,
            }

    private final LogHelper helper;
import io.grpc.ServerCallHandler;
  }
import io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener;
 *
                  responseMessageType,

          methodName,
                  null,
              serviceName,

public final class InternalLoggingServerInterceptor implements ServerInterceptor {

          serverSpanContext);
    /**
                  null,
      Metadata headers, ServerCallHandler<ReqT, RespT> next) {
                  authority,
          public void sendHeaders(Metadata headers) {
                  serviceName,
        } catch (Exception e) {
                  seq.getAndIncrement(),
                  serviceName,
                  seq.getAndIncrement(),
    FilterParams filterParams =
        };
 *
              EventLogger.SERVER,
import io.grpc.Status;
      // 1. IllegalArgumentException
import java.util.concurrent.atomic.AtomicLong;
  }
              EventLogger.SERVER,
          callId,
        // Event: EventType.CANCEL
              helper.logRpcMessage(

/*
      }
          peerAddress,
      // exceptions to callers which will lead to RPC getting aborted.
            super.close(status, trailers);
                  serverSpanContext);
import io.grpc.Internal;
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;
import java.util.logging.Level;
                  authority,
          }
            } catch (Exception e) {
                  EventLogger.SERVER,
  private InternalLoggingServerInterceptor(LogHelper helper, ConfigFilterHelper filterHelper) {
                  status,
            }
      }
              callId,

              methodName,
        // Event: EventType.CLIENT_MESSAGE
              serviceName,
            } catch (Exception e) {
      // Expected exceptions to be caught:
 * limitations under the License.

    };
import java.util.UUID;
              message,
 * See the License for the specific language governing permissions and
    final int maxMessageBytes = filterParams.messageBytes();
    ServerCall<ReqT, RespT> wrapperCall =
          headers,
              callId,

            // Event: EventType.SERVER_HEADER
                  serverSpanContext);
import java.net.SocketAddress;
    private final ConfigFilterHelper filterHelper;
    }
              helper.logTrailer(
        } catch (Exception e) {
    ServerCall.Listener<ReqT> listener = next.startCall(wrapperCall, headers);
import io.grpc.ServerCall;
                  serverSpanContext);
    final String methodName = call.getMethodDescriptor().getBareMethodName();
      logger.log(Level.SEVERE, "Unable to log request header", e);

          helper.logHalfClose(
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;

      return new InternalLoggingServerInterceptor(helper, filterHelper);
        try {
                  seq.getAndIncrement(),
          }
        filterHelper.logRpcMethod(call.getMethodDescriptor().getFullMethodName(), false);
              logger.log(Level.SEVERE, "Unable to log response message", e);
              serviceName,
  private final LogHelper helper;
                  methodName,
      // 2. NullPointerException
    @Override
              methodName,
 * Unless required by applicable law or agreed to in writing, software
    this.filterHelper = filterHelper;
      @Override

              requestMessageType,
 *     http://www.apache.org/licenses/LICENSE-2.0
          serviceName,
}
package io.grpc.gcp.observability.interceptors;
                  callId,
    } catch (Exception e) {
              EventLogger.SERVER,
  public static class FactoryImpl implements Factory {
              methodName,
              authority,
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
import io.grpc.Context;
                  maxMessageBytes,
    // Event: EventType.CLIENT_HEADER
          public void close(Status status, Metadata trailers) {
          maxHeaderBytes,
        try {
          logger.log(Level.SEVERE, "Unable to log half close", e);
      public void onHalfClose() {
            super.sendHeaders(headers);
  private final ConfigFilterHelper filterHelper;
    this.helper = helper;
              serverSpanContext);
                  methodName,
              serverSpanContext);
 * Copyright 2022 The gRPC Authors
      .getLogger(InternalLoggingServerInterceptor.class.getName());
              logger.log(Level.SEVERE, "Unable to log response header", e);
        new SimpleForwardingServerCall<ReqT, RespT>(call) {
            EventType responseMessageType = EventType.SERVER_MESSAGE;
      }
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
            try {
      this.filterHelper = filterHelper;
          EventLogger.SERVER,
    Span span = ContextHandleUtils.getValue(ContextHandleUtils.currentContext());
 * you may not use this file except in compliance with the License.
        : Durations.fromNanos(deadline.timeRemaining(TimeUnit.NANOSECONDS));
                  methodName,
            } catch (Exception e) {
                  serviceName,
          helper.logCancel(
import io.opencensus.trace.Span;
    public ServerInterceptor create() {
    try {
import io.opencensus.trace.SpanContext;
    final AtomicLong seq = new AtomicLong(1);
          timeout,
                  EventLogger.SERVER,
    final SpanContext serverSpanContext = span == null ? SpanContext.INVALID : span.getContext();

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
          public void sendMessage(RespT message) {
  public interface Factory {
              logger.log(Level.SEVERE, "Unable to log trailer", e);

              serverSpanContext);
        }


              authority,
          @Override
          authority,
 * A logging server interceptor for Observability.
    ServerInterceptor create();

            super.sendMessage(message);
import com.google.protobuf.Duration;
                  EventLogger.SERVER,
      helper.logClientHeader(
    public FactoryImpl(LogHelper helper, ConfigFilterHelper filterHelper) {
@Internal
      return next.startCall(call, headers);
    final SocketAddress peerAddress = LogHelper.getPeerAddress(call.getAttributes());
    final Duration timeout = deadline == null ? null
              authority,
    Deadline deadline = Context.current().getDeadline();
        super.onMessage(message);

  private static final Logger logger = Logger
import com.google.protobuf.util.Durations;
import io.grpc.Deadline;
        super.onHalfClose();
 *
          @Override
                  maxHeaderBytes,
import io.grpc.ServerInterceptor;
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
import io.opencensus.trace.unsafe.ContextHandleUtils;
        EventType requestMessageType = EventType.CLIENT_MESSAGE;
    }
 * Licensed under the Apache License, Version 2.0 (the "License");

          logger.log(Level.SEVERE, "Unable to log request message", e);
      public void onCancel() {
              seq.getAndIncrement(),
              maxMessageBytes,
                  headers,
    }
          helper.logRpcMessage(
          seq.getAndIncrement(),
      public void onMessage(ReqT message) {
              helper.logServerHeader(
    final String callId = UUID.randomUUID().toString();
            try {
      @Override
    final String serviceName = call.getMethodDescriptor().getServiceName();
                  callId,
import io.grpc.Metadata;
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper.FilterParams;
        } catch (Exception e) {
     * Create the {@link Factory} we need to create our {@link ServerInterceptor}s.
      // Catching generic exceptions instead of specific ones for all the events.
  @Override
    final int maxHeaderBytes = filterParams.headerBytes();
    return new SimpleForwardingServerCallListener<ReqT>(listener) {
            // Event: EventType.SERVER_TRAILER
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
  // TODO(dnvindhya): Remove factory and use interceptors directly
    final String authority = call.getAuthority();


    }
     */
            try {
        }
                  message,
 */
          @Override
        try {
                  maxHeaderBytes,
              seq.getAndIncrement(),
    if (!filterParams.log()) {
          }
      @Override
      this.helper = helper;

 */
        // Event: EventType.CLIENT_HALF_CLOSE
          logger.log(Level.SEVERE, "Unable to log cancel", e);
            // Event: EventType.SERVER_MESSAGE
        super.onCancel();
              callId,
            }
                  trailers,
              seq.getAndIncrement(),
      // This way we can catch both expected and unexpected exceptions instead of re-throwing

