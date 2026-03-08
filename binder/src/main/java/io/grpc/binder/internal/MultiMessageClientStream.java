
  private final Attributes attributes;

 * <p>Since the Inbound and Outbound halves are largely independent, their state is also
 * limitations under the License.
  public void setAuthority(String authority) {
    this.attributes = attributes;
import io.grpc.StatusException;
  }
  public void setMaxOutboundMessageSize(int maxSize) {
      inbound.requestMessages(numMessages);
import io.grpc.Deadline;
    return outbound.isReady();
  @Override
    this.inbound = inbound;
 * <p>An instance of this class is effectively a go-between, receiving messages from the gRPC
  public Attributes getAttributes() {
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.io.InputStream;
    // Ignore.
  public final void setMessageCompression(boolean enable) {
import io.grpc.Compressor;
  }
 * synchronized independently.

    this.outbound = outbound;
import io.grpc.Attributes;
      }
        outbound.addMessage(message);
    return "MultiMessageClientStream[" + inbound + "/" + outbound + "]";
  public void cancel(Status status) {

    }
    synchronized (outbound) {
      synchronized (inbound) {
  @Override
  @Override
 * You may obtain a copy of the License at
 *
        outbound.send();
import io.grpc.internal.ClientStreamListener;
    // Ignore.
    // Ignore.
  @Override
/*
  public final void flush() {
  public void setDeadline(@Nonnull Deadline deadline) {
      }
    // Ignore.
  private final Outbound.ClientOutbound outbound;
 * See the License for the specific language governing permissions and
      inbound.init(outbound, listener);
  public void request(int numMessages) {
        outbound.sendHalfClose();
    }
  @Override
    }

  public boolean isReady() {

  }
    if (outbound.isReady()) {
 * transport to gRPC direction.
 * given).
  // =====================
    // Ignore.
import io.grpc.internal.ClientStream;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
  public void appendTimeoutInsight(InsightBuilder insight) {
}
 * Licensed under the Apache License, Version 2.0 (the "License");

        outbound.onPrefixReady();
  }
    }
  }
    // Ignore.
        outbound.send();
  @Override
  }
    }
  public final String toString() {
  @Override

  public void optimizeForDirectExecutor() {
      outbound.setDeadline(deadline);
import io.grpc.Status;

  @Override
      synchronized (outbound) {
  public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
 * you may not use this file except in compliance with the License.
  }
 * Outbound} handling the gRPC to transport direction, and the {@link Inbound} class handling
  // Misc stubbed & unsupported methods.

/**
  @Override
import io.grpc.DecompressorRegistry;
 */
    try {
final class MultiMessageClientStream implements ClientStream {
    }
    // Ignore.
    } catch (StatusException se) {
package io.grpc.binder.internal;

  public void writeMessage(InputStream message) {
  }

    return attributes;
 * <p>These two communication directions are largely independent of each other, with the {@link
  @Override
        inbound.closeAbnormal(se.getStatus());
  @Override
  }
    try {
  @Override
  }
  @Override
 *
    }

  @Override
 *
      synchronized (inbound) {
    // Ignore.
      }
      listener.onReady();
    synchronized (inbound) {
  MultiMessageClientStream(

  public void setFullStreamDecompression(boolean fullStreamDecompression) {
      }
  }
    synchronized (inbound) {
      }
import io.grpc.internal.InsightBuilder;


      synchronized (inbound) {
  public void setMaxInboundMessageSize(int maxSize) {
  }
 * Unless required by applicable law or agreed to in writing, software
  }
  }
import javax.annotation.Nonnull;
    } catch (StatusException se) {
    synchronized (inbound) {
        inbound.closeAbnormal(se.getStatus());
    // Ignore
    // Ignore.
  @Override
  public void start(ClientStreamListener listener) {

        inbound.closeAbnormal(se.getStatus());
    try {
      synchronized (outbound) {
  public void halfClose() {
 *
  }
      }
    } catch (StatusException se) {
      Inbound.ClientInbound inbound, Outbound.ClientOutbound outbound, Attributes attributes) {

  @Override
 *

      inbound.closeOnCancel(status);
  }
  }
 * ClientCall instance (via calls on the ClientStream interface we implement), and sending them out
  @Override
      synchronized (outbound) {
 * Copyright 2020 The gRPC Authors

 * on the transport, as well as receiving messages from the transport, and passing the resultant
  public final void setCompressor(Compressor compressor) {

  private final Inbound.ClientInbound inbound;
  }
  @Override
  }


        // The ClientStream contract promises no more header changes after start().
 */
    }
 * The client side of a single RPC, which sends a stream of request messages.
  }


 * data back to the gRPC ClientCall instance (via calls on the ClientStreamListener instance we're
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
