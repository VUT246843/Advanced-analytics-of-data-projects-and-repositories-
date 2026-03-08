   * result in excessive buffering within the transport.

  void writeMessage(InputStream message);
   */
   *
import java.io.InputStream;
 * <p>An implementation doesn't need to be thread-safe. All methods are expected to execute quickly.
 * You may obtain a copy of the License at
   * Flushes any internally buffered messages to the remote end-point.
   */
   * If {@code true}, indicates that the transport is capable of sending additional messages without
   */
   * read by the Transport. Where possible callers should use streams that are
 */
   * called when it turns {@code true}.
   */
   * {@link io.grpc.KnownLength} to improve efficiency. This method will always return immediately
   * <p>This method takes ownership of the InputStream, and implementations are responsible for

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
   * before requesting messages.
   * Writes a message payload to the remote end-point. The bytes from the stream are immediately
   * application. No action is required. There is no requirement that this method actually matches
  /**
/*

 *
   */
   * calling {@link InputStream#close}.
   * requiring excessive buffering internally. Otherwise, {@link StreamListener#onReady()} will be
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**

   * but may not have any effect if compression is not enabled on the call.
   * must be called before writing any messages.
  /**
   * @param compressor the compressor to use
/**
   * Requests up to the given number of messages from the call to be delivered via
  /**
   * the executor used.
  void setCompressor(Compressor compressor);
  void flush();
 * limitations under the License.
 *
   */

   *
 *
 *
  void request(int numMessages);
  /**
 * Unless required by applicable law or agreed to in writing, software

  boolean isReady();
 * See the License for the specific language governing permissions and
   * messages will be delivered.  If the stream has a {@code start()} method, it must be called
   * avoid excessive buffering in the transport.
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
public interface Stream {
package io.grpc.internal;
 * A single stream of communication between two end-points within a transport.
   * <p>This is just a suggestion and the application is free to ignore it, however doing so may
  void optimizeForDirectExecutor();
 * Copyright 2014 The gRPC Authors
   * @param numMessages the requested number of messages to be delivered to the listener.


  /**
  void setMessageCompression(boolean enable);
   * Enables per-message compression, if an encoding type has been negotiated.  If no message
   *
   * Sets the compressor on the framer.
   *
   *
   *
   * Provides a hint that directExecutor is being used by the listener for callbacks to the
   * <p>It is recommended that the caller consult {@link #isReady()} before calling this method to
   * and will not wait for the write to complete.  If the stream has a {@code start()} method, it
   */
   * encoding has been negotiated, this is a no-op. By default per-message compression is enabled,
 *     http://www.apache.org/licenses/LICENSE-2.0

   * @param message stream containing the serialized message to be sent
}
   * {@link StreamListener#messagesAvailable(StreamListener.MessageProducer)}. No additional
 * you may not use this file except in compliance with the License.
import io.grpc.Compressor;
