
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Compressor;
  @Override
  @Override
  }
 *
 * Copyright 2020 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
  }
    }
    } catch (StatusException se) {
  }
  }
    return outbound.getStatsTraceContext();
 * ServerCall instance (via calls on the ServerStream interface we implement), and sending them out
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.binder.internal;
      }
        outbound.sendHeaders(headers);
  @Override
 *
}
      }
  public boolean isReady() {

  // Misc stubbed & unsupported methods.
 * <p>These two communication directions are largely independent of each other, with the {@link
  @Override
 * data back to the gRPC ServerCall instance (via calls on the ServerStreamListener instance we're
  public final void flush() {

  public Attributes getAttributes() {

  public final void setCompressor(Compressor compressor) {
  }
  private final Attributes attributes;
  }
  public StatsTraceContext statsTraceContext() {
      synchronized (inbound) {
      inbound.requestMessages(numMessages);
        outbound.send();
 * given).

  }
    // Ignore.
  public void cancel(Status status) {
        inbound.onCloseSent(status);
  public void writeHeaders(Metadata headers, boolean flush) {
    }

  // =====================
import io.grpc.Status;
    try {
    }
  }
        inbound.closeAbnormal(se.getStatus());
  public String toString() {
      inbound.closeOnCancel(status);
 * See the License for the specific language governing permissions and
  public void close(Status status, Metadata trailers) {
      synchronized (inbound) {
 * on the transport, as well as receiving messages from the transport, and passing the resultant
      synchronized (inbound) {
    } catch (StatusException se) {
 *     http://www.apache.org/licenses/LICENSE-2.0
        inbound.closeAbnormal(se.getStatus());
  }
    // Ignore.
  }
    synchronized (inbound) {
  }
      }
  @Override
 *
 *
    try {
      synchronized (inbound) {
  private final Outbound.ServerOutbound outbound;

  @Override
      inbound.init(outbound, listener);
  public int streamId() {
        outbound.sendClose(status, trailers);
 * synchronized independently.
  @Override
    this.outbound = outbound;
    }
  @Override
  public final void setMessageCompression(boolean enable) {
 */

  @Override
  }
 *
    // Ignore.

  public void setListener(ServerStreamListener listener) {
    synchronized (inbound) {

  }
  @Override
    return -1;
      }
  }
    this.attributes = attributes;
  @Nullable
  }
  @Override


/**
    this.inbound = inbound;
  @Override
final class MultiMessageServerStream implements ServerStream {
    }

    // Ignore.
import io.grpc.internal.ServerStream;
  }
 * transport to gRPC direction.
  public void request(int numMessages) {
import io.grpc.Metadata;
  @Override
  }
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void setDecompressor(Decompressor decompressor) {
    return attributes;
 * The server side of a single RPC, which sends a stream of response messages.


      synchronized (outbound) {

  @Override
      }

  private final Inbound.ServerInbound inbound;
      }
 * limitations under the License.
import javax.annotation.Nullable;
  public String getAuthority() {
    return outbound.isReady();
  @Override

    return attributes.get(BinderTransport.SERVER_AUTHORITY);
      }
import io.grpc.internal.ServerStreamListener;
    // No-op

import io.grpc.internal.StatsTraceContext;
  @Override
  @Override

/*
    return "MultiMessageServerStream[" + inbound + "/" + outbound + "]";
        outbound.addMessage(message);
 * <p>Since the Inbound and Outbound halves are largely independent, their state is also

import java.io.InputStream;
      Inbound.ServerInbound inbound, Outbound.ServerOutbound outbound, Attributes attributes) {
      synchronized (outbound) {
    try {
    }
  public void setOnReadyThreshold(int numBytes) {
import io.grpc.StatusException;
 * Outbound} handling the gRPC to transport direction, and the {@link Inbound} class handling
import io.grpc.Decompressor;
    // Ignore.
 * You may obtain a copy of the License at
        inbound.closeAbnormal(se.getStatus());



  public void optimizeForDirectExecutor() {
  }
 * you may not use this file except in compliance with the License.
import io.grpc.Attributes;
 *
    synchronized (inbound) {
  }
 * <p>An instance of this class is effectively a go-between, receiving messages from the gRPC
      synchronized (outbound) {
  MultiMessageServerStream(
    } catch (StatusException se) {
  @Override
  public void writeMessage(InputStream message) {
