      return new ClientCall<RequestT, ResponseT>() {
  }
 *
  }
import io.grpc.MethodDescriptor;
          context.detach(origContext);
      public ClientStream newStream(MethodDescriptor<?, ?> method,
  private final AtomicReference<InternalConfigSelector> configSelector;
    this.executor = checkNotNull(executor, "executor");
        }
  @Override
import io.grpc.InternalConfigSelector;
        Context origContext = context.attach();
  public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
    this.subchannel = checkNotNull(subchannel, "subchannel");
    }
    if (callOptions.isWaitForReady()) {
  private final Executor executor;
      InternalSubchannel subchannel, Executor executor,
import java.util.concurrent.atomic.AtomicReference;
import io.grpc.Context;
}
import com.google.common.annotations.VisibleForTesting;
  @VisibleForTesting
  private static final FailingClientTransport notReadyTransport =
    this.deadlineCancellationExecutor =
  SubchannelChannel(
import io.grpc.CallOptions;
        @Override
        ClientStreamTracer[] tracers = GrpcUtil.getClientStreamTracers(
            });
      Status.UNAVAILABLE.withDescription(
      ScheduledExecutorService deadlineCancellationExecutor, CallTracer callsTracer,
        @Override
 */
                listener.onClose(WAIT_FOR_READY_ERROR, new Metadata());
    return new ClientCallImpl<>(methodDescriptor,
      Status.UNAVAILABLE.withDescription("Subchannel is NOT READY");
          CallOptions callOptions, Metadata headers, Context context) {
        public void request(int numMessages) {}
              public void run() {
    };
final class SubchannelChannel extends Channel {

        }
    this.callsTracer = checkNotNull(callsTracer, "callsTracer");
        public void cancel(String message, Throwable cause) {}
  static final Status NOT_READY_ERROR =
          "wait-for-ready RPC is not supported on Subchannel.asChannel()");
  private final ScheduledExecutorService deadlineCancellationExecutor;
import io.grpc.Metadata;
import io.grpc.internal.ClientCallImpl.ClientStreamProvider;

 * You may obtain a copy of the License at
import io.grpc.ClientCall;
package io.grpc.internal;
      new FailingClientTransport(NOT_READY_ERROR, RpcProgress.MISCARRIED);
      };

  public String authority() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ClientStreamTracer;
  static final Status WAIT_FOR_READY_ERROR =
 * distributed under the License is distributed on an "AS IS" BASIS,
/*

 * you may not use this file except in compliance with the License.
        try {
  }
    this.configSelector = checkNotNull(configSelector, "configSelector");
    final Executor effectiveExecutor =
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final ClientStreamProvider transportProvider = new ClientStreamProvider() {
        if (transport == null) {
      @Override
  @Override
        }


  @VisibleForTesting
 *
 * Copyright 2016 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
        @Override
    return subchannel.getAuthority();
          return transport.newStream(method, headers, callOptions, tracers);

              }
      }
            /* isHedging= */ false);
 * See the License for the specific language governing permissions and
import java.util.concurrent.Executor;
        checkNotNull(deadlineCancellationExecutor, "deadlineCancellationExecutor");

 *
      MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
  private final InternalSubchannel subchannel;
        effectiveExecutor,
import io.grpc.Status;
        callOptions.getExecutor() == null ? executor : callOptions.getExecutor();
        } finally {
 * limitations under the License.
import static com.google.common.base.Preconditions.checkNotNull;
        @Override
            callOptions, headers, 0, /* isTransparentRetry= */ false,
        callOptions.withOption(GrpcUtil.CALL_OPTIONS_RPC_OWNED_BY_BALANCER, Boolean.TRUE),
        public void halfClose() {}
  private final CallTracer callsTracer;
      AtomicReference<InternalConfigSelector> configSelector) {
              @Override
import io.grpc.Channel;

        @Override
        public void start(final ClientCall.Listener<ResponseT> listener, Metadata headers) {

          effectiveExecutor.execute(new Runnable() {
import java.util.concurrent.ScheduledExecutorService;
        public void sendMessage(RequestT message) {}
          transport = notReadyTransport;

import io.grpc.internal.ClientStreamListener.RpcProgress;
        ClientTransport transport = subchannel.getTransport();
        transportProvider, deadlineCancellationExecutor, callsTracer, configSelector.get());

