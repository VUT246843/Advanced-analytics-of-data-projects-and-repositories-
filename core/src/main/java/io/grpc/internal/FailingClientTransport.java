        }
import com.google.common.annotations.VisibleForTesting;
  public InternalLogId getLogId() {
import io.grpc.Status;
 * Licensed under the Apache License, Version 2.0 (the "License");

import io.grpc.MethodDescriptor;
  }

    this.error = error;
          callback.onFailure(error);
 * you may not use this file except in compliance with the License.
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @VisibleForTesting

    return ret;
import io.grpc.CallOptions;
}
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.ClientStreamTracer;
 */


import java.util.concurrent.Executor;
 *
  }
    ret.set(null);
  private final RpcProgress rpcProgress;
  public ClientStream newStream(
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
 * limitations under the License.
  @Override
class FailingClientTransport implements ClientTransport {
  }
 * A client transport that creates streams that will immediately fail when started.
    this.rpcProgress = rpcProgress;
    return new FailingClientStream(error, rpcProgress, tracers);
  }
        @Override public void run() {
  FailingClientTransport(Status error, RpcProgress rpcProgress) {
  public void ping(final PingCallback callback, Executor executor) {
import io.grpc.Metadata;
/**
 * Copyright 2016 The gRPC Authors
import io.grpc.internal.ClientStreamListener.RpcProgress;
  }
import io.grpc.InternalChannelz.SocketStats;
  @Override
 */
  public ListenableFuture<SocketStats> getStats() {
import io.grpc.InternalLogId;
      });
      ClientStreamTracer[] tracers) {
 * Unless required by applicable law or agreed to in writing, software
  final Status error;
    throw new UnsupportedOperationException("Not a real transport");
 * See the License for the specific language governing permissions and
  @Override
  @Override

 *
import com.google.common.util.concurrent.ListenableFuture;

package io.grpc.internal;
import com.google.common.util.concurrent.SettableFuture;
    Preconditions.checkArgument(!error.isOk(), "error must not be OK");
    executor.execute(new Runnable() {

import com.google.common.base.Preconditions;
    SettableFuture<SocketStats> ret = SettableFuture.create();
 * You may obtain a copy of the License at
