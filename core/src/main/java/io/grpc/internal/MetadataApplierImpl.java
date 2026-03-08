      // TODO(ejona): run this on a separate thread
    finalizeWith(realStream);
    checkArgument(!status.isOk(), "Cannot fail with OK status");
    checkState(!finalized, "already finalized");
import io.grpc.ClientStreamTracer;
    synchronized (lock) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    Context origCtx = ctx.attach();
 * You may obtain a copy of the License at
import io.grpc.CallOptions;
import io.grpc.Context;

      CallOptions callOptions, MetadataApplierListener listener, ClientStreamTracer[] tracers) {
  private final Object lock = new Object();
  private final MetadataApplierListener listener;
        return returnedStream = delayedStream;
    } finally {
        directStream = true;
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (slow != null) {
        return returnedStream;
import io.grpc.MethodDescriptor;
  }
    origHeaders.merge(headers);
  boolean finalized;
/*
      slow.run();
  public void fail(Status status) {
    }
}
        // apply() has not been called, needs to buffer the requests.
  @Nullable

  public void apply(Metadata headers) {


      return;
  public interface MetadataApplierListener {
 * Copyright 2016 The gRPC Authors
    void onComplete();
    checkState(delayedStream != null, "delayedStream is null");
  @Override
  }
    // created.

    finalized = true;
      } else {
  // Needs this lock because apply() and returnStream() may race
        delayedStream = new DelayedStream("call_credentials");
      }
    }
    this.tracers = tracers;
    checkNotNull(headers, "headers");
        // real stream directly.
    synchronized (lock) {
        new FailingClientStream(GrpcUtil.replaceInappropriateControlPlaneStatus(status), tracers));
    this.transport = transport;
  private final ClientTransport transport;
import static com.google.common.base.Preconditions.checkState;
 * See the License for the specific language governing permissions and
  }
    this.listener = listener;
  // null if neither apply() or returnStream() are called.
   */
      if (returnedStream == null) {
  private final CallOptions callOptions;
  }
  @GuardedBy("lock")
    checkState(!finalized, "apply() or fail() already called");
  DelayedStream delayedStream;
  private final Context ctx;
     * */
 * Unless required by applicable law or agreed to in writing, software
    finalizeWith(
    }
package io.grpc.internal;
      realStream = transport.newStream(method, origHeaders, callOptions, tracers);
import io.grpc.Metadata;
  @Override
  // not null if returnStream() was called before apply()

 *
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
    try {
import javax.annotation.Nullable;

  }
    }
    }
  ClientStream returnStream() {
      }
  private final ClientStreamTracer[] tracers;
    /**
import static com.google.common.base.Preconditions.checkArgument;

  private final MethodDescriptor<?, ?> method;
     * Notify that the metadata has been successfully applied, or failed.
import com.google.errorprone.annotations.concurrent.GuardedBy;
        // Fast path: returnStream() hasn't been called, the call will use the
    boolean directStream = false;

    listener.onComplete();
    if (directStream) {
final class MetadataApplierImpl extends MetadataApplier {
      if (returnedStream == null) {
    Runnable slow = delayedStream.setStream(stream);
    this.callOptions = callOptions;


   * Return a stream on which the RPC will run on.

    // returnStream() has been called before me, thus delayedStream must have been
  private void finalizeWith(ClientStream stream) {
import io.grpc.CallCredentials.MetadataApplier;
 *
      ClientTransport transport, MethodDescriptor<?, ?> method, Metadata origHeaders,
    ClientStream realStream;
    this.origHeaders = origHeaders;
 *
import static com.google.common.base.Preconditions.checkNotNull;

  MetadataApplierImpl(
      ctx.detach(origCtx);
    this.method = method;
        returnedStream = stream;
import io.grpc.Status;
    this.ctx = Context.current();
      listener.onComplete();
  /**
  private final Metadata origHeaders;
  private ClientStream returnedStream;
    checkState(!finalized, "apply() or fail() already called");
 * you may not use this file except in compliance with the License.
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
