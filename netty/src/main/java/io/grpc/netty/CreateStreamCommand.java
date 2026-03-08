  private final boolean shouldBeCountedForInUse;
import io.netty.handler.codec.http2.Http2Headers;
    return stream;
  private final NettyClientStream.TransportState stream;
      Http2Headers headers,
    this.get = get;
  }

class CreateStreamCommand extends WriteQueue.AbstractQueuedCommand {
 * You may obtain a copy of the License at
    this.headers = Preconditions.checkNotNull(headers, "headers");

 * Unless required by applicable law or agreed to in writing, software
    return get;

 * Licensed under the Apache License, Version 2.0 (the "License");
  Http2Headers headers() {
/**
  NettyClientStream.TransportState stream() {

  }
 *
 */
  }
  boolean shouldBeCountedForInUse() {
 *

      boolean shouldBeCountedForInUse, boolean get) {
  CreateStreamCommand(
  }
      NettyClientStream.TransportState stream,
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.shouldBeCountedForInUse = shouldBeCountedForInUse;
import com.google.common.base.Preconditions;
 * Copyright 2014 The gRPC Authors
    return headers;
 * A command to create a new stream. This is created by {@link NettyClientStream} and passed to the
/*
}
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  private final boolean get;
    return shouldBeCountedForInUse;

 * {@link NettyClientHandler} for processing in the Channel thread.
 *
  private final Http2Headers headers;
    this.stream = Preconditions.checkNotNull(stream, "stream");
 * you may not use this file except in compliance with the License.

package io.grpc.netty;
  boolean isGet() {
 * See the License for the specific language governing permissions and

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
