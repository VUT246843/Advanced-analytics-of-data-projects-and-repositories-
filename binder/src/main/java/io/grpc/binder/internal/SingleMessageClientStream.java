  public void request(int numMessages) {
    // Ignore
  }
  public final void flush() {
  @Override
import io.grpc.StatusException;

  // Misc stubbed & unsupported methods.
  }
  private final Inbound.ClientInbound inbound;
import io.grpc.internal.InsightBuilder;
    return outbound.isReady();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import javax.annotation.Nullable;
 * You may obtain a copy of the License at
    // Ignore.
      Inbound.ClientInbound inbound, Outbound.ClientOutbound outbound, Attributes attributes) {
  public void setMaxOutboundMessageSize(int maxSize) {
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void setFullStreamDecompression(boolean fullStreamDecompression) {
  public void optimizeForDirectExecutor() {

package io.grpc.binder.internal;
      inbound.closeOnCancel(status);


  private final Outbound.ClientOutbound outbound;
  @Nullable private Deadline pendingDeadline;
  @Override
}
    }
 * synchronized independently.
 * <p>These two communication directions are largely independent of each other, with the {@link
          outbound.setDeadline(pendingDeadline);
        }
  @Override
 *
  private final Attributes attributes;
  public void appendTimeoutInsight(InsightBuilder insight) {
      pendingSingleMessage = message;
      synchronized (inbound) {
  public void writeMessage(InputStream message) {
  @Override
 */

    this.outbound = outbound;
  }

  public void cancel(Status status) {

    try {
    synchronized (inbound) {
  @Override
    // Ignore.

 * ClientCall instance (via calls on the ClientStream interface we implement), and sending them out

  }
  public final String toString() {
      inbound.requestMessages(numMessages);
 *
  }
 * Outbound} handling the gRPC to transport direction, and the {@link Inbound} class handling

      }
  }
        outbound.onPrefixReady();
  @Override
  }
  @Nullable private InputStream pendingSingleMessage;

  }
import io.grpc.Compressor;
import io.grpc.internal.ClientStreamListener;
  @Override
  }

  @Override
  public void setMaxInboundMessageSize(int maxSize) {

    // Ignore.
    if (pendingSingleMessage != null) {
    synchronized (inbound) {
 * Unless required by applicable law or agreed to in writing, software
    // Ignore.
      }
  public void halfClose() {
  @Override
  public Attributes getAttributes() {
 *
    }
    } catch (StatusException se) {
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.io.InputStream;
 * limitations under the License.
  @Override
  @Override
    this.inbound = inbound;

    // Ignore.
import io.grpc.internal.ClientStream;
    }
  @Override

  }
    synchronized (inbound) {
    }
  public boolean isReady() {
 *
 * distributed under the License is distributed on an "AS IS" BASIS,

/**
  }
    // Ignore.
    }
  }
import javax.annotation.Nonnull;
    } else {
  }
  public void setDeadline(@Nonnull Deadline deadline) {
        inbound.closeAbnormal(Status.INTERNAL.withDescription("too many messages"));
    // Ignore.
  }
 * given).



  public final void setCompressor(Compressor compressor) {
    this.attributes = attributes;
  @Override
      inbound.init(outbound, listener);
      listener.onReady();
      }
  }
import io.grpc.Attributes;
    return attributes;
 * See the License for the specific language governing permissions and
  public final void setMessageCompression(boolean enable) {

 * data back to the gRPC ClientCall instance (via calls on the ClientStreamListener instance we're
    // Ignore.
 * you may not use this file except in compliance with the License.
  }
  }
final class SingleMessageClientStream implements ClientStream {
  public void start(ClientStreamListener listener) {
  }
 * <p>Since the Inbound and Outbound halves are largely independent, their state is also
        if (pendingDeadline != null) {
  @Override
  @Override
import io.grpc.DecompressorRegistry;

    return "SingleMessageClientStream[" + inbound + "/" + outbound + "]";
 * Copyright 2020 The gRPC Authors
      synchronized (outbound) {
import io.grpc.Deadline;
  // =====================
 *
    // Ignore.
      synchronized (inbound) {
  public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
 */
 * transport to gRPC direction.
  @Override

  }
  public void setAuthority(String authority) {

  SingleMessageClientStream(
  @Override
  @Override
    this.pendingDeadline = deadline;
/*
    if (outbound.isReady()) {
 *
import io.grpc.Status;


 * <p>An instance of this class is effectively a go-between, receiving messages from the gRPC
        inbound.closeAbnormal(se.getStatus());
    }
 * on the transport, as well as receiving messages from the transport, and passing the resultant
 * The client side of a single RPC, which sends a single request message.
        outbound.sendSingleMessageAndHalfClose(pendingSingleMessage);
  }
