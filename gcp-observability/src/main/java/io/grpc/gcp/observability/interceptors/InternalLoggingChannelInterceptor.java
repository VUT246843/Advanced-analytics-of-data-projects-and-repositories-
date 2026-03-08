                      trailers,
  private final LogHelper helper;
              clientSpanContext);
          logger.log(Level.SEVERE, "Unable to log request header", e);

          logger.log(Level.SEVERE, "Unable to log half close", e);
  private static final Logger logger = Logger
    final String serviceName = method.getServiceName();
              EventType.CLIENT_MESSAGE,
              authority,
      }
              authority,

      }
                super.onClose(status, trailers);
 *
        // remaining time here.
        } catch (Exception e) {
              seq.getAndIncrement(),
                  logger.log(Level.SEVERE, "Unable to log response message", e);
      }
        try {
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper.FilterParams;
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
import java.util.concurrent.atomic.AtomicLong;
        // Event: EventType.CANCEL
                }
import io.grpc.ClientInterceptor;
        } catch (Exception e) {
              callId,
import io.grpc.ClientCall;
              serviceName,
 * A logging client interceptor for Observability.
                      clientSpanContext);
                }
              public void onMessage(RespT message) {
                      serviceName,
              @Override
                      serviceName,
          // Expected exceptions to be caught:
                // Event: EventType.SERVER_TRAILER
}
                try {
    public ClientInterceptor create() {
          helper.logClientHeader(
        super.cancel(message, cause);
              methodName,
    if (!filterParams.log()) {
              }
              timeout,
    ClientInterceptor create();
import io.grpc.Context;

              EventLogger.CLIENT,

                  helper.logServerHeader(

        // Event: EventType.CLIENT_HALF_CLOSE
              public void onHeaders(Metadata headers) {
      @Override
      public void cancel(String message, Throwable cause) {
              headers,
              serviceName,
                      callId,
import io.grpc.Status;
  @Override
      @Override
    @Override
        }
              callId,
/**
                      message,
  }
      return next.newCall(method, callOptions);
                      LogHelper.getPeerAddress(getAttributes()),
      }
        super.start(observabilityListener, headers);
        final Duration timeout = deadline == null ? null
import io.grpc.Internal;
              EventLogger.CLIENT,
 * Copyright 2022 The gRPC Authors
      public void sendMessage(ReqT message) {
              @Override
              seq.getAndIncrement(),
                super.onMessage(message);
              EventLogger.CLIENT,
                      LogHelper.getPeerAddress(getAttributes()),
        // Event: EventType.CLIENT_MESSAGE
  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method,
import com.google.protobuf.Duration;
          // exceptions to callers which will lead to RPC getting aborted.
    private final ConfigFilterHelper filterHelper;
                // Event: EventType.SERVER_HEADER
              public void onClose(Status status, Metadata trailers) {
        try {
 * You may obtain a copy of the License at
                      EventLogger.CLIENT,
          // 1. IllegalArgumentException
import io.grpc.Metadata;

    // Get the stricter deadline to calculate the timeout once the call starts
                  logger.log(Level.SEVERE, "Unable to log trailer", e);
      CallOptions callOptions, Channel next) {
    }
  private InternalLoggingChannelInterceptor(LogHelper helper, ConfigFilterHelper filterHelper) {
    FilterParams filterParams = filterHelper.logRpcMethod(method.getFullMethodName(), true);
              clientSpanContext);
        super.halfClose();
import com.google.protobuf.util.Durations;
    }
              serviceName,
import java.util.UUID;
              callId,
  public static class FactoryImpl implements Factory {
          // Catching generic exceptions instead of specific ones for all the events.
    final String methodName = method.getBareMethodName();
        }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                try {
    this.helper = helper;
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 * limitations under the License.
                      EventLogger.CLIENT,
import io.grpc.CallOptions;
              seq.getAndIncrement(),
 *
                      EventLogger.CLIENT,

    final String callId = UUID.randomUUID().toString();
 *     http://www.apache.org/licenses/LICENSE-2.0
                } catch (Exception e) {
                      authority,

      public void halfClose() {


              callId,
import java.util.concurrent.TimeUnit;
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
              maxHeaderBytes,
                      clientSpanContext);
                      maxHeaderBytes,
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;

                      headers,

                      status,
 * Unless required by applicable law or agreed to in writing, software
      @Override
        try {
    final Deadline deadline = LogHelper.min(callOptions.getDeadline(),
        } catch (Exception e) {
              }
              clientSpanContext);
          // This way we can catch both expected and unexpected exceptions instead of re-throwing
                // Event: EventType.SERVER_MESSAGE
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
              authority,
                      seq.getAndIncrement(),
    final SpanContext clientSpanContext = callOptions.getOption(CLIENT_TRACE_SPAN_CONTEXT_KEY);
                      maxMessageBytes,
            new SimpleForwardingClientCallListener<RespT>(responseListener) {
                }
                      methodName,
  private final ConfigFilterHelper filterHelper;
        // The timeout should reflect the time remaining when the call is started, so compute
import io.grpc.Channel;
                      authority,
import io.grpc.MethodDescriptor;
    final int maxHeaderBytes = filterParams.headerBytes();
          helper.logHalfClose(
              seq.getAndIncrement(),
                super.onHeaders(headers);
      this.filterHelper = filterHelper;
                      methodName,
      return new InternalLoggingChannelInterceptor(helper, filterHelper);
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  public interface Factory {
      .getLogger(InternalLoggingChannelInterceptor.class.getName());
            : Durations.fromNanos(deadline.timeRemaining(TimeUnit.NANOSECONDS));
        } catch (Exception e) {

                      EventType.SERVER_MESSAGE,
          logger.log(Level.SEVERE, "Unable to log cancel", e);
            };
                      seq.getAndIncrement(),
    final int maxMessageBytes = filterParams.messageBytes();
                      callId,
              clientSpanContext);
 * See the License for the specific language governing permissions and
                  logger.log(Level.SEVERE, "Unable to log response header", e);
          // 2. NullPointerException
 * you may not use this file except in compliance with the License.
                try {
        }
        }
import java.util.logging.Logger;
              methodName,

          helper.logCancel(

                } catch (Exception e) {
  }
                } catch (Exception e) {
  // TODO(dnvindhya): Remove factory and use interceptors directly
import io.grpc.Deadline;
              message,

              serviceName,
import static io.grpc.census.internal.ObservabilityCensusConstants.CLIENT_TRACE_SPAN_CONTEXT_KEY;
          logger.log(Level.SEVERE, "Unable to log request message", e);
    /**
                      authority,
        // Event: EventType.CLIENT_HEADER
package io.grpc.gcp.observability.interceptors;
/*
                  helper.logTrailer(


import java.util.logging.Level;
    private final LogHelper helper;
 *
          helper.logRpcMessage(

import io.opencensus.trace.SpanContext;
        try {
  }

                      serviceName,
 */
    }


              null,
                      methodName,
    this.filterHelper = filterHelper;
     */
     * Create the {@link Factory} we need to create our {@link ClientInterceptor}s.
    final AtomicLong seq = new AtomicLong(1);
      this.helper = helper;
    final String authority = next.authority();
                      maxHeaderBytes,
                      clientSpanContext);

                  helper.logRpcMessage(
                      callId,
              methodName,
              authority,
        Context.current().getDeadline());
              maxMessageBytes,
    return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
        super.sendMessage(message);
public final class InternalLoggingChannelInterceptor implements ClientInterceptor {
              @Override
@Internal
              methodName,
              EventLogger.CLIENT,

                      seq.getAndIncrement(),
      @Override
      public void start(Listener<RespT> responseListener, Metadata headers) {
              }
        Listener<RespT> observabilityListener =

    };
    public FactoryImpl(LogHelper helper, ConfigFilterHelper filterHelper) {
