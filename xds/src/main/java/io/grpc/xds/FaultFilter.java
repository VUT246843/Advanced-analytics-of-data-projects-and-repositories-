        break;
                context.detach(previous);
          int abortPercentage =
import io.grpc.MethodDescriptor;

  private final AtomicLong activeFaultCounter;

    }
        case GRPC_STATUS:
  private static Status getAbortStatusWithDescription(Status abortStatus) {
          return FaultConfig.FractionalPercent.perMillion(proto.getNumerator());
import io.grpc.internal.GrpcUtil;
    public ConfigOrError<FaultConfig> parseFilterConfig(Message rawProtoMessage) {
    FaultConfig.FractionalPercent fractionalPercent = faultDelay.percent();
              delayNanos = null;
  FaultFilter(ThreadSafeRandom random, AtomicLong activeFaultCounter) {
              abortStatus = getAbortStatusWithDescription(
    protected void callCancelled() {
              return;
  private final ThreadSafeRandom random;

import java.util.concurrent.ScheduledExecutorService;
      synchronized (lock) {
        case ERRORTYPE_NOT_SET:
  @VisibleForTesting
              Status.fromCodeValue(faultAbort.getGrpcStatus()), percent));
            Status abortStatus = null;
  }
  /** An implementation of {@link ClientCall} that fails when started. */
                          "Deadline exceeded after up to %d ns of fault-injected delay",
    static ConfigOrError<FaultAbort> parseFaultAbort(
            }
  static final Metadata.Key<String> HEADER_ABORT_GRPC_STATUS_KEY =
              "Unknown error type case: " + faultAbort.getErrorTypeCase());
                          Locale.US,

  public ClientInterceptor buildClientInterceptor(
 *
                toRun.run();
    ScheduledFuture<?> delayTask;
    public void start(final ClientCall.Listener<RespT> listener, Metadata headers) {
      Metadata.Key.of("x-envoy-fault-abort-request", Metadata.ASCII_STRING_MARSHALLER);
import java.util.concurrent.ScheduledFuture;
          }
    @Override
/*
            fractionalPercent = FaultConfig.FractionalPercent.create(
    DelayInjectedCall(
    FaultConfig.FractionalPercent fractionalPercent = faultAbort.percent();
        if (maxActiveFaults < 0) {

    if (faultDelay.headerDelay()) {
      }
    public void cancel(String message, Throwable cause) {}
  private static final FaultFilter INSTANCE =
    public void sendMessage(ReqT message) {}
    }
    }
        boolean checkFault = false;
              } finally {
        case UNRECOGNIZED:
      final ScheduledExecutorService scheduler) {
import io.grpc.Deadline;
    }
    @Override

import java.util.concurrent.TimeUnit;
    @Override
    }

    }
    }
                      // TODO(zdapeng:) check effective deadline locally, and
  static final Metadata.Key<String> HEADER_ABORT_HTTP_STATUS_KEY =
              // ManagedChannelImpl.ConfigSelectingClientCall always provides CallOptions with
 * Copyright 2021 The gRPC Authors
        if (abortPercentageStr != null) {
      Metadata.Key.of("x-envoy-fault-abort-grpc-request", Metadata.ASCII_STRING_MARSHALLER);
      case HUNDRED:
          @Override
          return FaultConfig.FractionalPercent.perTenThousand(proto.getNumerator());
        if (faultAbortOrError.errorDetail != null) {
        if (faultConfig.maxActiveFaults() == null
      }
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.HTTPFault;
    final Executor callExecutor;
          return ConfigOrError.fromError(

import com.google.common.annotations.VisibleForTesting;
    public ConfigOrError<FaultConfig> parseFilterConfigOverride(Message rawProtoMessage) {
  @VisibleForTesting

        numerator *= 10_000;
            Long delayNanos;
            if (faultConfig.faultDelay() != null) {
            delegate().start(finalListener, headers);
    boolean cancelled;
        String grpcCodeStr = headers.get(HEADER_ABORT_GRPC_STATUS_KEY);

  }
      FaultConfig.FractionalPercent percent = parsePercent(faultDelay.getPercentage());
import io.grpc.xds.ThreadSafeRandom.ThreadSafeRandomImpl;
import io.grpc.Metadata;
    return abortStatus;
            || activeFaultCounter.get() < faultConfig.maxActiveFaults()) {
    }
        numerator *= 100;
    public String[] typeUrls() {
 */
import com.google.protobuf.Message;
      if (savedDelayTask != null) {
              Integer.parseInt(headers.get(HEADER_ABORT_PERCENTAGE_KEY));
                      //   (If the server sends DEADLINE_EXCEEDED for its own deadline, then the
              callExecutor = MoreExecutors.directExecutor();
            public void run() {
      return parseHttpFault(httpFaultProto);
 * Licensed under the Apache License, Version 2.0 (the "License");
      Any anyMessage = (Any) rawProtoMessage;
            }
      }
    }
    @Override
        if (httpCodeStr != null) {
    private static FaultConfig.FractionalPercent parsePercent(FractionalPercent proto) {
        case TEN_THOUSAND:
    public void request(int numMessages) {}
      return FaultDelay.forFixedDelay(Durations.toNanos(faultDelay.getFixedDelay()), percent);
      synchronized (lock) {
                }
            if (callExecutor == null) { // This should never happen in practice because
  static final Metadata.Key<String> HEADER_DELAY_PERCENTAGE_KEY =
        maxActiveFaults = httpFault.getMaxActiveFaults().getValue();

                if (!cancelled) {
  @Nullable

        case HEADER_ABORT:

      abortStatus = faultAbort.status();
  static final Metadata.Key<String> HEADER_ABORT_PERCENTAGE_KEY =
                  determineFaultAbortStatus(faultConfig.faultAbort(), headers));
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
              }
                      //   remote, but it is rather rare.)
        io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort faultAbort) {
          delayNanos,
    final Object lock = new Object();

          int grpcCode = Integer.parseInt(grpcCodeStr);
      return INSTANCE;
                      if (status.getDescription() != null) {
    final Context context;
      case TEN_THOUSAND:
              Context previous = context.attach();
      callExecutor.execute(
    public boolean isClientFilter() {
      FaultConfig.FractionalPercent percent = parsePercent(faultAbort.getPercentage());
              }
              // a callExecutor.
          });
            public void run() {
          if (delayPercentage >= 0 && delayPercentage < fractionalPercent.numerator()) {
        abortDesc = abortDesc + ": " + abortStatus.getDescription();
                    }
  @Override
          @Override
          private ClientCall<ReqT, RespT> delegate;
            }
        }
    switch (type) {
        }
  }
        case MILLION:
              delegate().start(listener, headers);
      HTTPFault httpFaultProto;
  @Nullable
    int numerator = percent.numerator();
      this.context = Context.current();
    return delayNanos;
    @Override
      Integer maxActiveFaults = null;

      activeFaultCounter.incrementAndGet();
          maxActiveFaults = Integer.MAX_VALUE;
import io.grpc.ClientInterceptor;
import com.google.protobuf.util.Durations;
          delayTask = task;
          return;
              // TODO(https://github.com/grpc/grpc-java/issues/7868)
      default:
      numerator = 1_000_000;
      return ConfigOrError.fromConfig(FaultConfig.create(faultDelay, faultAbort, maxActiveFaults));
 * You may obtain a copy of the License at
        case HUNDRED:
  }

      task.cancel(false);
      }
  /** A {@link DelayedClientCall} with a fixed delay. */

            }
            @Override

import javax.annotation.Nullable;
 * limitations under the License.
                      String description = String.format(
      try {
    public FaultFilter newInstance(String name) {
                  }
  }
          final MethodDescriptor<ReqT, RespT> method, final CallOptions callOptions,
      return null;

  static final Metadata.Key<String> HEADER_DELAY_KEY =
    final class FaultInjectionInterceptor implements ClientInterceptor {
            Listener<RespT> finalListener =
          return ConfigOrError.fromConfig(FaultAbort.forStatus(
    }
      }
import java.util.concurrent.Executor;
                delayPercentage, fractionalPercent.denominatorType());
              callSupplier = new Supplier<ClientCall<ReqT, RespT>>() {
      this.error = error;
        httpFaultProto = anyMessage.unpack(HTTPFault.class);
import java.util.concurrent.atomic.AtomicLong;
    }
              }
      super(callExecutor, scheduler, deadline);
                  public void onClose(Status status, Metadata trailers) {
          int delayPercentage = Integer.parseInt(delayPercentageStr);
  }
        }
  private Long determineFaultDelayNanos(FaultDelay faultDelay, Metadata headers) {
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
        savedDelayTask = delayTask;
    FailingClientCall(Status error, Executor callExecutor) {
          checkFault = faultConfig.faultDelay() != null || faultConfig.faultAbort() != null;
          new Runnable() {
  }
      try {
import io.grpc.xds.FaultConfig.FaultAbort;
      delayNanos = faultDelay.delayNanos();
    if (faultAbort.headerAbort()) {
          if (abortPercentage >= 0 && abortPercentage < fractionalPercent.numerator()) {
 *     http://www.apache.org/licenses/LICENSE-2.0

        }
        }
      }
              callSupplier = Suppliers.ofInstance(
    FaultConfig.FractionalPercent.DenominatorType type = percent.denominatorType();

    @Override
          final Channel next) {
 * Unless required by applicable law or agreed to in writing, software
              "HttpFault contains invalid FaultAbort: " + faultAbortOrError.errorDetail);
import io.grpc.Channel;
                delayNanos, callExecutor, scheduler, callOptions.getDeadline(), callSupplier);
import static com.google.common.base.Preconditions.checkNotNull;
      this.callExecutor = callExecutor;
                listener.onClose(error, new Metadata());
              GrpcUtil.httpStatusToGrpcStatus(faultAbort.getHttpStatus()), percent));
/** HttpFault filter implementation. */
            Executor callExecutor = callOptions.getExecutor();
  }
      ScheduledFuture<?> savedDelayTask;
              synchronized (lock) {
  @VisibleForTesting
        @Nullable Deadline deadline,
        case HTTP_STATUS:
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        return ConfigOrError.fromError("Invalid proto: " + e);
        return FaultDelay.forHeader(percent);
            if (abortStatus != null) {
          public void start(Listener<RespT> listener, Metadata headers) {
      return true;
  private final class DelayInjectedCall<ReqT, RespT> extends DelayedClientCall<ReqT, RespT> {
            fractionalPercent = FaultConfig.FractionalPercent.create(
      "type.googleapis.com/envoy.extensions.filters.http.fault.v3.HTTPFault";

    if (numerator > 1_000_000 || numerator < 0) {

      Metadata.Key.of("x-envoy-fault-abort-request-percentage", Metadata.ASCII_STRING_MARSHALLER);
          abortStatus = Status.fromCodeValue(grpcCode);
        if (!cancelled) {
    }
      return new String[]{TYPE_URL};
      new FaultFilter(ThreadSafeRandomImpl.instance, new AtomicLong());

import com.google.common.base.Suppliers;
      @Override
            delegate = new DelayInjectedCall<>(
        if (!checkFault) {
      } catch (NumberFormatException e) {
                @Override
        if (grpcCodeStr != null) {
        activeFaultCounter.decrementAndGet();
      }
        }
          protected ClientCall<ReqT, RespT> delegate() {
      } catch (NumberFormatException e) {
                          delayNanos);
    }
      String abortDesc = "RPC terminated due to fault injection";
      if (httpFault.hasMaxActiveFaults()) {
                  return next.newCall(method, callOptions);
import io.grpc.internal.DelayedClientCall;

                activeFaultCounter.decrementAndGet();
      FaultAbort faultAbort = null;
      }
        faultDelay = parseFaultDelay(httpFault.getDelay());
    if (abortStatus != null) {

        }
    final Status error;
    @Override
  @Nullable
      }
    }
            return delegate;
    checkNotNull(config, "config");
        return null; // treated as header_abort not applicable
    if (random.nextInt(1_000_000) >= getRatePerMillion(fractionalPercent)) {

          return next.newCall(method, callOptions);

  static final String TYPE_URL =
        break;
        delayNanos = TimeUnit.MILLISECONDS.toNanos(delayMillis);
final class FaultFilter implements Filter {
          return ConfigOrError.fromConfig(FaultAbort.forStatus(
        io.envoyproxy.envoy.extensions.filters.common.fault.v3.FaultDelay faultDelay) {
      }
      if (httpFault.hasAbort()) {
import com.google.protobuf.Any;

                }
      FilterConfig config, @Nullable FilterConfig overrideConfig,
    @Override
          new Runnable() {

            if (faultConfig.faultAbort() != null) {
        savedDelayTask.cancel(false);
    }
        default:
        String httpCodeStr = headers.get(HEADER_ABORT_HTTP_STATUS_KEY);
import com.google.common.base.Supplier;
      }
                      trailers = new Metadata();
      ScheduledFuture<?> task = scheduler.schedule(
                      //   only sent out after the delay. There could be a race between local and
  @VisibleForTesting

                  new FailingClientCall<ReqT, RespT>(abortStatus, callExecutor));
      try {

    }

        return null; // treated as header_delay not applicable
 *
import java.util.Locale;
            } else {
      }
      Metadata.Key.of("x-envoy-fault-delay-request-percentage", Metadata.ASCII_STRING_MARSHALLER);
    return numerator;
    Status finalAbortStatus = null;
          }
                abortPercentage, fractionalPercent.denominatorType());


      }

      switch (faultAbort.getErrorTypeCase()) {
  private Status determineFaultAbortStatus(FaultAbort faultAbort, Metadata headers) {
import io.grpc.xds.FaultConfig.FaultDelay;
  private static int getRatePerMillion(FaultConfig.FractionalPercent percent) {
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (random.nextInt(1_000_000) >= getRatePerMillion(fractionalPercent)) {
 * you may not use this file except in compliance with the License.
      Metadata.Key.of("x-envoy-fault-delay-request", Metadata.ASCII_STRING_MARSHALLER);
    } else {
            Supplier<? extends ClientCall<ReqT, RespT>> callSupplier;
              if (toRun != null) {
        }
                      }
              try {
    return new FaultInjectionInterceptor();
        final class DeadlineInsightForwardingCall extends ForwardingClientCall<ReqT, RespT> {
  private final class FailingClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
        }
    public void halfClose() {}
import io.grpc.Status.Code;
    this.random = random;
    @Override
                          .withDescription(description).withCause(status.getCause());
                    delegate().onClose(status, trailers);
      }
    Status abortStatus = null;
        if (delayPercentageStr != null) {
      return null;
        long delayNanos, Executor callExecutor, ScheduledExecutorService scheduler,
  @VisibleForTesting
import io.grpc.Status;
          }
    private static ConfigOrError<FaultConfig> parseHttpFault(HTTPFault httpFault) {
    @Override
      FaultDelay faultDelay = null;
                public ClientCall<ReqT, RespT> get() {
                      //   do the following only if the local deadline is exceeded.
 * See the License for the specific language governing permissions and
            }
        return ConfigOrError.fromError("Invalid config type: " + rawProtoMessage.getClass());
      }
          return ConfigOrError.fromError(
    return finalAbortStatus;
 *
      return parseFilterConfig(rawProtoMessage);
      switch (proto.getDenominator()) {
      if (abortStatus.getDescription() != null) {
            }
        cancelled = true;
      } catch (InvalidProtocolBufferException e) {
        ConfigOrError<FaultAbort> faultAbortOrError = parseFaultAbort(httpFault.getAbort());
                      //   injected delay does not contribute to the error, because the request is
              delayNanos = determineFaultDelayNanos(faultConfig.faultDelay(), headers);
import io.grpc.CallOptions;
package io.grpc.xds;

              };
    Long delayNanos;
    @Override
              delegate = callSupplier.get();
      case MILLION:
        }
                };
      finalAbortStatus = abortStatus.withDescription(abortDesc);
import io.grpc.Context;
          abortStatus = GrpcUtil.httpStatusToGrpcStatus(httpCode);
    }
        default:
import com.google.common.util.concurrent.MoreExecutors;
    this.activeFaultCounter = activeFaultCounter;
    }
      config = overrideConfig;
          },
    }
          throw new IllegalArgumentException("Unknown denominator type: " + proto.getDenominator());
        String delayPercentageStr = headers.get(HEADER_DELAY_PERCENTAGE_KEY);
          return FaultConfig.FractionalPercent.perHundred(proto.getNumerator());
}
import com.google.protobuf.InvalidProtocolBufferException;
        String abortPercentageStr = headers.get(HEADER_ABORT_PERCENTAGE_KEY);
          NANOSECONDS);
                      // Replace trailers to prevent mixing sources of status and trailers.
      if (faultDelay.hasHeaderDelay()) {
import io.grpc.ClientCall;
                new SimpleForwardingClientCallListener<RespT>(listener) {
              Runnable toRun = setCall(callSupplier.get());
      activeFaultCounter.incrementAndGet();
            @Override
    if (overrideConfig != null) {
                        description = description + ": " + status.getDescription();
  }
import io.envoyproxy.envoy.type.v3.FractionalPercent;
        int delayMillis = Integer.parseInt(headers.get(HEADER_DELAY_KEY));
      if (!(rawProtoMessage instanceof Any)) {
        faultAbort = faultAbortOrError.config;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
      if (httpFault.hasDelay()) {
            if (delayNanos == null) {
        return new DeadlineInsightForwardingCall();
  static final class Provider implements Filter.Provider {
  @VisibleForTesting
                    if (status.getCode().equals(Code.DEADLINE_EXCEEDED)) {
          return ConfigOrError.fromConfig(FaultAbort.forHeader(percent));
        final Supplier<? extends ClientCall<ReqT, RespT>> callSupplier) {
    private static FaultDelay parseFaultDelay(
          }
            } else {

                  activeFaultCounter.decrementAndGet();
                      status = Status.DEADLINE_EXCEEDED

          int httpCode = Integer.parseInt(httpCodeStr);
import io.grpc.ForwardingClientCall;
    }
                  @Override
    } else {
    FaultConfig faultConfig = (FaultConfig) config;
        break;
            }
    @VisibleForTesting
    }

