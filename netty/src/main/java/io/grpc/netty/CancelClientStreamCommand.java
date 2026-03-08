
/**
  Status reason() {
  }
  @Nullable private final Status reason;
package io.grpc.netty;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
import javax.annotation.Nullable;
import com.google.common.base.Preconditions;
        reason == null || !reason.isOk(), "Should not cancel with OK status");
 *

/*
    return stream;
  private final NettyClientStream.TransportState stream;
  CancelClientStreamCommand(NettyClientStream.TransportState stream, Status reason) {
  NettyClientStream.TransportState stream() {
 */

 * Copyright 2014 The gRPC Authors
import io.grpc.Status;
 * Command sent from a Netty client stream to the handler to cancel the stream.
 * See the License for the specific language governing permissions and
}
class CancelClientStreamCommand extends WriteQueue.AbstractQueuedCommand {
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
    return reason;
 *
  }
 *     http://www.apache.org/licenses/LICENSE-2.0


 * You may obtain a copy of the License at
    this.reason = reason;
    Preconditions.checkArgument(
  }
 * you may not use this file except in compliance with the License.
    this.stream = Preconditions.checkNotNull(stream, "stream");

 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
  @Nullable
