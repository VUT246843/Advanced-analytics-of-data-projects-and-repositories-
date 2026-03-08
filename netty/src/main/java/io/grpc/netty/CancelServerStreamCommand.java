  }
          NettyServerStream.TransportState stream, Status reason, PeerNotify peerNotify) {
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.netty;
  }
  }
      return true;
  public String toString() {

        .add("stream", stream)
    }

 * See the License for the specific language governing permissions and
        && this.peerNotify.equals(that.peerNotify);
import io.grpc.Status;

    return stream;
    /** Notify the peer by sending a RST_STREAM with no other information. */
          NettyServerStream.TransportState stream, Status reason) {
  private final NettyServerStream.TransportState stream;
  private final PeerNotify peerNotify;
        .toString();
 * limitations under the License.
    return Objects.hashCode(stream, reason, peerNotify);

 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
import com.google.common.base.Preconditions;
    return this.stream.equals(that.stream)
        .add("reason", reason)
          NettyServerStream.TransportState stream, Status reason) {

  }
        && this.reason.equals(that.reason)
  boolean wantsHeaders() {
    if (this == o) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  static CancelServerStreamCommand withReset(


 * Command sent from a Netty server stream to the handler to cancel the stream.
 * you may not use this file except in compliance with the License.
    BEST_EFFORT_STATUS,

  }
    this.reason = Preconditions.checkNotNull(reason, "reason");

  }
/*
    }
  }
  private CancelServerStreamCommand(
  }
    return reason;
 *
    /** Notify the peer about the {@link #reason} by sending structured headers, if possible. */
 * Copyright 2015 The gRPC Authors

  NettyServerStream.TransportState stream() {
    return new CancelServerStreamCommand(stream, reason, PeerNotify.RESET);
}
    this.peerNotify = Preconditions.checkNotNull(peerNotify, "peerNotify");

    CancelServerStreamCommand that = (CancelServerStreamCommand) o;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
  public int hashCode() {

  private final Status reason;
import com.google.common.base.MoreObjects;
    this.stream = Preconditions.checkNotNull(stream, "stream");
 */
  }
 *
      return false;
  private enum PeerNotify {

  }
import com.google.common.base.Objects;
  Status reason() {

    if (o == null || getClass() != o.getClass()) {
    return MoreObjects.toStringHelper(this)
  public boolean equals(Object o) {
final class CancelServerStreamCommand extends WriteQueue.AbstractQueuedCommand {
    return peerNotify == PeerNotify.BEST_EFFORT_STATUS;
 * You may obtain a copy of the License at

        .add("peerNotify", peerNotify)
  static CancelServerStreamCommand withReason(
  @Override
    return new CancelServerStreamCommand(stream, reason, PeerNotify.BEST_EFFORT_STATUS);
 */
  @Override
    RESET,
