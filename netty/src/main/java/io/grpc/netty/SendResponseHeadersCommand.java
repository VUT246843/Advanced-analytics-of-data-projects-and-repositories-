
  }
  }
  public int hashCode() {
  static SendResponseHeadersCommand createHeaders(StreamIdHolder stream, Http2Headers headers) {
  private final Http2Headers headers;
        + ", status=" + status + ")";
 */
    this.stream = Preconditions.checkNotNull(stream, "stream");
import com.google.common.base.Objects;
    return Objects.hashCode(stream, status);
  StreamIdHolder stream() {
    SendResponseHeadersCommand thatCmd = (SendResponseHeadersCommand) that;
    if (that == null || !that.getClass().equals(SendResponseHeadersCommand.class)) {
    this.headers = Preconditions.checkNotNull(headers, "headers");
  @Override

    return getClass().getSimpleName() + "(stream=" + stream.id() + ", headers=" + headers
 * distributed under the License is distributed on an "AS IS" BASIS,
  Status status() {
        stream, headers, Preconditions.checkNotNull(status, "status"));
  private SendResponseHeadersCommand(StreamIdHolder stream, Http2Headers headers, Status status) {

  }
 *
  boolean endOfStream() {

    return headers;
  }
  private final Status status;
  public boolean equals(Object that) {
final class SendResponseHeadersCommand extends WriteQueue.AbstractQueuedCommand {
    return thatCmd.stream.equals(stream)
 * Copyright 2014 The gRPC Authors
  }
/*
package io.grpc.netty;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
 * Command sent from the transport to the Netty channel to send response headers to the client.
 */
  private final StreamIdHolder stream;
  static SendResponseHeadersCommand createTrailers(



  public String toString() {
    this.status = status;
        && thatCmd.headers.equals(headers)
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
      return false;

 * limitations under the License.
  }
    return status;

  }
  @Override

}
import io.netty.handler.codec.http2.Http2Headers;
  }
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    return new SendResponseHeadersCommand(
  }
    return new SendResponseHeadersCommand(stream, headers, null);
 *

      StreamIdHolder stream, Http2Headers headers, Status status) {
import io.grpc.Status;
        && thatCmd.status.equals(status);
  Http2Headers headers() {

import com.google.common.base.Preconditions;

    }
 *
  @Override
    return stream;
    return status != null;
