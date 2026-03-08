
  }
   */
 *

   */
 * you may not use this file except in compliance with the License.
 *
 */
   * @param optionalWireSize the wire size of the message. -1 if unknown

   * @param seqNo the sequential number of the message within the stream, starting from 0.  It can
  public void inboundUncompressedSize(long bytes) {
 */
   * The wire size of some outbound data is revealed. This can only used to record the accumulative
   * or not.
   * The wire size of some inbound data is revealed. This can only be used to record the
  /**
 *
   * this method.
  public void inboundMessage(int seqNo) {
  /**
   */
  /**
   * method.
public abstract class StreamTracer {
  /**
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0

   * this method.

package io.grpc;

   * @param seqNo the sequential number of the message within the stream, starting from 0.  It can
  }
/*
   */
   * @param seqNo the sequential number of the message within the stream, starting from 0.  It can
  public void inboundMessageRead(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
 * Unless required by applicable law or agreed to in writing, software
/**
@ThreadSafe
   * accumulative received uncompressed size. There is no guarantee wrt timing or granularity of

  /**
   */

  public void outboundMessageSent(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
   * @param optionalUncompressedSize the uncompressed serialized size of the message. -1 if unknown
   * about the message, but doesn't have further guarantee such as whether the message is serialized
   * An inbound message has been fully read from the transport.
   * @param optionalWireSize the wire size of the message. -1 if unknown
  }
   * An outbound message has been passed to the stream.  This is called as soon as the stream knows
   *              be used to correlate with {@link #inboundMessageRead} for the same message.

   * The uncompressed size of some inbound data is revealed. This can only used to record the
   * @param seqNo the sequential number of the message within the stream, starting from 0.  It can
  public void streamClosed(Status status) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * deserialized or not.
  /**
  /**
   *              be used to correlate with {@link #inboundMessage(int)} for the same message.
   *
  }
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
   * An inbound message has been received by the stream.  This is called as soon as the stream knows
  }
   * outbound wire size. There is no guarantee wrt timing or granularity of this method.
   */
  public void outboundWireSize(long bytes) {
 *
 * Copyright 2017 The gRPC Authors
  public void outboundUncompressedSize(long bytes) {
  }
  /**
   *
   */
   * The uncompressed size of some outbound data is revealed. This can only used to record the
   * accumulative received wire size. There is no guarantee wrt timing or granularity of this
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")
 * Listens to events on a stream to collect metrics.
  }
   * An outbound message has been serialized and sent to the transport.
   * Stream is closed.  This will be called exactly once.

}
  }
 * <p>DO NOT MOCK: Use TestStreamTracer. Mocks are not thread-safe
   *              be used to correlate with {@link #outboundMessage(int)} for the same message.
   */
   * about the message, but doesn't have further guarantee such as whether the message is
   */
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,

  public void inboundWireSize(long bytes) {
   * accumulative outbound uncompressed size. There is no guarantee wrt timing or granularity of
  }
import javax.annotation.concurrent.ThreadSafe;
   * @param optionalUncompressedSize the uncompressed serialized size of the message. -1 if unknown
   *
   *
   *              be used to correlate with {@link #outboundMessageSent} for the same message.
  public void outboundMessage(int seqNo) {
