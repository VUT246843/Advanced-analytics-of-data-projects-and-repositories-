  }
 *
    return new SendGrpcFrameCommand(stream, content, endStream);
  }
import io.netty.buffer.ByteBufHolder;
  StreamIdHolder stream() {
}
  public void promise(ChannelPromise promise) {

  @Override
import io.perfmark.PerfMark;
        + ")";
    this.stream = stream;
import io.netty.buffer.ByteBuf;
    this.link = PerfMark.linkOut();
  }
  public int hashCode() {
    return promise;
    return stream;
    }
  public Link getLink() {
  }
/**

 * you may not use this file except in compliance with the License.
 */
  private final boolean endStream;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
  public ByteBufHolder replace(ByteBuf content) {

    if (endStream) {
    this.endStream = endStream;
  private final Link link;
    }
/*

    int hash = content().hashCode();
  @Override

import io.netty.channel.Channel;
    return getClass().getSimpleName() + "(streamId=" + stream.id()
      hash = -hash;
  public final void run(Channel channel) {
    if (that == null || !that.getClass().equals(SendGrpcFrameCommand.class)) {
  }
package io.grpc.netty;

    super(content);
 * Licensed under the Apache License, Version 2.0 (the "License");
        && thatCmd.content().equals(content());
  public String toString() {
import io.netty.buffer.DefaultByteBufHolder;
final class SendGrpcFrameCommand extends DefaultByteBufHolder implements WriteQueue.QueuedCommand {

 *
 * See the License for the specific language governing permissions and

 */
  @Override
 * You may obtain a copy of the License at

  }

  @Override

import io.netty.channel.ChannelPromise;
  SendGrpcFrameCommand(StreamIdHolder stream, ByteBuf content, boolean endStream) {
  public ChannelPromise promise() {
  private ChannelPromise promise;

    return endStream;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.promise = promise;
    return link;
 * Unless required by applicable law or agreed to in writing, software
    return thatCmd.stream.equals(stream) && thatCmd.endStream == endStream

    hash = hash * 31 + stream.hashCode();

  }
  private final StreamIdHolder stream;
  }
  @Override
 * Copyright 2014 The gRPC Authors

    return hash;
  }
 *
  public boolean equals(Object that) {
  @Override
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  @Override
    SendGrpcFrameCommand thatCmd = (SendGrpcFrameCommand) that;
  boolean endStream() {
        + ", endStream=" + endStream + ", content=" + content()
  }
      return false;
 * Command sent from the transport to the Netty channel to send a GRPC frame to the remote endpoint.
import io.perfmark.Link;
    channel.write(this, promise);
