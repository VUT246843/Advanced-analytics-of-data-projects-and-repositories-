  public void start(ClientStreamListener listener) {
 * Copyright 2016 The gRPC Authors
  }
  private boolean started;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    this.rpcProgress = rpcProgress;
import com.google.common.annotations.VisibleForTesting;
  public FailingClientStream(
/*
}

    }
 * Unless required by applicable law or agreed to in writing, software
    Preconditions.checkArgument(!error.isOk(), "error must not be OK");
  public void appendTimeoutInsight(InsightBuilder insight) {
import io.grpc.Status;
  private final Status error;
package io.grpc.internal;
      Status error, RpcProgress rpcProgress, ClientStreamTracer[] tracers) {
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
 * ClientStreamListener#closed}) when started, and silently does nothing for the other operations.
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
import io.grpc.internal.ClientStreamListener.RpcProgress;
    this(error, RpcProgress.PROCESSED, tracers);
  @VisibleForTesting
/**
 * you may not use this file except in compliance with the License.
public final class FailingClientStream extends NoopClientStream {
    listener.closed(error, rpcProgress, new Metadata());
  /**
 *

  private final ClientStreamTracer[] tracers;
  /**
 *
    this.tracers = tracers;
   */
 * An implementation of {@link ClientStream} that fails (by calling {@link
    for (ClientStreamTracer tracer : tracers) {
 */
import com.google.common.base.Preconditions;
  public FailingClientStream(Status error, ClientStreamTracer[] tracers) {

 * limitations under the License.
    Preconditions.checkState(!started, "already started");
   * Creates a {@code FailingClientStream} that would fail with the given error.
  }
  @Override

 * You may obtain a copy of the License at
      tracer.streamClosed(error);
    insight.appendKeyValue("error", error).appendKeyValue("progress", rpcProgress);
    return error;
   * Creates a {@code FailingClientStream} that would fail with the given error.
  @Override
    this.error = error;

 *
import io.grpc.Metadata;
import io.grpc.ClientStreamTracer;
  private final RpcProgress rpcProgress;

  }
   */
 */

 * distributed under the License is distributed on an "AS IS" BASIS,
    started = true;
  }
  Status getError() {
