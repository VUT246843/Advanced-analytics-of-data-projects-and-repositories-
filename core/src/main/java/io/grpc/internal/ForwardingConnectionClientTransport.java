 * limitations under the License.

      ClientStreamTracer[] tracers) {
 */
import com.google.common.base.MoreObjects;
  @Override
  }
  @Override
  public void shutdown(Status status) {
  }
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
import io.grpc.MethodDescriptor;
import io.grpc.InternalLogId;
  public InternalLogId getLogId() {
  @Override
    return delegate().getStats();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.Executor;
  @Override
  }
  @Override
 * Copyright 2016 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
    return delegate().getAttributes();
  public Attributes getAttributes() {
    return delegate().getLogId();

  protected abstract ConnectionClientTransport delegate();
 * Licensed under the Apache License, Version 2.0 (the "License");
  public Runnable start(Listener listener) {

    return delegate().newStream(method, headers, callOptions, tracers);
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,

    delegate().shutdown(status);
  }
    delegate().shutdownNow(status);
  }
abstract class ForwardingConnectionClientTransport implements ConnectionClientTransport {
    return delegate().start(listener);
 *
import com.google.common.util.concurrent.ListenableFuture;

  public void ping(PingCallback callback, Executor executor) {
  }


  }
    delegate().ping(callback, executor);
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0

}
 *
import io.grpc.Metadata;

  @Override
import io.grpc.InternalChannelz.SocketStats;
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
 * You may obtain a copy of the License at
  @Override
import io.grpc.ClientStreamTracer;
  public ClientStream newStream(
import io.grpc.Status;
package io.grpc.internal;
/*
 * See the License for the specific language governing permissions and
 *
import io.grpc.Attributes;
  public ListenableFuture<SocketStats> getStats() {
  public void shutdownNow(Status status) {
  public String toString() {
  }
  }

 * you may not use this file except in compliance with the License.

import io.grpc.CallOptions;

