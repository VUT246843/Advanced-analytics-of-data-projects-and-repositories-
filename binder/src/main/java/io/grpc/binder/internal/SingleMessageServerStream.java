    // Ignore.
  public void optimizeForDirectExecutor() {
 *
  @Override
  @Override
 */
    // Ignore.
 *


      }
  }

  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
      inbound.closeOnCancel(status);
    }
 * See the License for the specific language governing permissions and
import io.grpc.StatusException;
  public void request(int numMessages) {
  @Override
import javax.annotation.Nullable;

  }
  public void cancel(Status status) {
 * The server side of a single RPC, which sends a single response message.
 *
  @Override
import io.grpc.internal.StatsTraceContext;
      synchronized (outbound) {
  public void close(Status status, Metadata trailers) {

  @Override
  }
 * Copyright 2020 The gRPC Authors
  }
    pendingHeaders = headers;
  }
    return attributes;

  public String getAuthority() {
    // No-op
 *
  }
package io.grpc.binder.internal;
final class SingleMessageServerStream implements ServerStream {
    // Ignore.

  public void writeHeaders(Metadata headers, boolean flush) {

  }
 * You may obtain a copy of the License at
      inbound.init(outbound, listener);
  private final Inbound.ServerInbound inbound;
      inbound.requestMessages(numMessages);
  // Misc stubbed & unsupported methods.
 * data back to the gRPC ServerCall instance (via calls on the ServerStreamListener instance we're
      }
      synchronized (inbound) {
  @Override
        inbound.closeAbnormal(se.getStatus());
  }
    synchronized (inbound) {
    }
/**

  }
    // Ignore.
 *
  @Override
    if (pendingSingleMessage != null) {

  public void writeMessage(InputStream message) {
 */
  }
 * ServerCall instance (via calls on the ServerStream interface we implement), and sending them out

  }
  @Override
  private final Outbound.ServerOutbound outbound;

 * transport to gRPC direction.

import io.grpc.Compressor;
 * <p>Since the Inbound and Outbound halves are largely independent, their state is also
  }
  public final void setMessageCompression(boolean enable) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    }

        inbound.closeAbnormal(Status.INTERNAL.withDescription("too many messages"));
  public void setDecompressor(Decompressor decompressor) {
    // Ignore.
    try {
  public int streamId() {
  SingleMessageServerStream(
      }
  @Override
    }
 * synchronized independently.
  public boolean isReady() {


  public void setOnReadyThreshold(int numBytes) {
import io.grpc.internal.ServerStream;

/*
  @Nullable private Metadata pendingHeaders;

 * on the transport, as well as receiving messages from the transport, and passing the resultant
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Decompressor;
  @Override
      synchronized (inbound) {
  @Nullable private InputStream pendingSingleMessage;
        inbound.onCloseSent(status);

    return -1;
}
      synchronized (inbound) {
  @Override
  public final void setCompressor(Compressor compressor) {
 * given).
  @Override
    } catch (StatusException se) {
    synchronized (inbound) {
import io.grpc.internal.ServerStreamListener;
    return outbound.getStatsTraceContext();

      pendingSingleMessage = message;
  }
  private final Attributes attributes;
  public String toString() {
import io.grpc.Status;
    this.attributes = attributes;
  }
    return attributes.get(BinderTransport.SERVER_AUTHORITY);
  }
 * Unless required by applicable law or agreed to in writing, software

  public void setListener(ServerStreamListener listener) {
  }
  public final void flush() {
    return "SingleMessageServerStream[" + inbound + "/" + outbound + "]";
 * <p>An instance of this class is effectively a go-between, receiving messages from the gRPC
  @Override
  @Override
        outbound.sendSingleMessageAndClose(pendingHeaders, pendingSingleMessage, status, trailers);
      }
  }
    return outbound.isReady();
import java.io.InputStream;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
 * you may not use this file except in compliance with the License.
 * Outbound} handling the gRPC to transport direction, and the {@link Inbound} class handling
    this.inbound = inbound;
  @Override
 *
  public Attributes getAttributes() {
    synchronized (inbound) {


      Inbound.ServerInbound inbound, Outbound.ServerOutbound outbound, Attributes attributes) {
  // =====================
    } else {
import io.grpc.Metadata;

  }
    this.outbound = outbound;

  @Nullable
 * limitations under the License.
  public StatsTraceContext statsTraceContext() {
 * <p>These two communication directions are largely independent of each other, with the {@link
import io.grpc.Attributes;
  @Override
