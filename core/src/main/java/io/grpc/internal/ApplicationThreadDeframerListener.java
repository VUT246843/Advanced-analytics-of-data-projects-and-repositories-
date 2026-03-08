    transportExecutor.runOnTransportThread(
 * you may not use this file except in compliance with the License.
  /** Queue for messages returned by the deframer when deframing in the application thread. */
        });
      messageReadQueue.add(message);
import java.util.Queue;
  @Override
  }
package io.grpc.internal;
        new Runnable() {
  }
        });
          }
  private final MessageDeframer.Listener storedListener;
import static com.google.common.base.Preconditions.checkNotNull;
    while ((message = producer.next()) != null) {

 *     http://www.apache.org/licenses/LICENSE-2.0
    this.transportExecutor = checkNotNull(transportExecutor, "transportExecutor");
        new Runnable() {
 * Unless required by applicable law or agreed to in writing, software
  @Override
 *
          }
    transportExecutor.runOnTransportThread(
  public ApplicationThreadDeframerListener(
 *
          public void run() {
 * You may obtain a copy of the License at
            storedListener.deframerClosed(hasPartialMessage);
        new Runnable() {
          @Override
  public void messagesAvailable(StreamListener.MessageProducer producer) {
            storedListener.bytesRead(numBytes);

  public void deframeFailed(final Throwable cause) {
 * distributed under the License is distributed on an "AS IS" BASIS,

  private final Queue<InputStream> messageReadQueue = new ArrayDeque<>();
import java.io.InputStream;
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
 * See the License for the specific language governing permissions and
 * managed elsewhere.
    void runOnTransportThread(Runnable r);
  }

 */

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  }
 * {@code messageReadQueuePoll()} is called on the application thread from within a message producer

 * <p>Does not call the delegate's {@code messagesAvailable()}. It's expected that

final class ApplicationThreadDeframerListener implements MessageDeframer.Listener {
          public void run() {
          @Override
  private final TransportExecutor transportExecutor;
import java.util.ArrayDeque;
    this.storedListener = checkNotNull(listener, "listener");
            storedListener.deframeFailed(cause);

  public InputStream messageReadQueuePoll() {
 * limitations under the License.
  public void bytesRead(final int numBytes) {
  @Override
          }
    }

  }

 * Listener for when deframing on the application thread, which calls the real listener on the
          public void run() {
        });
    InputStream message;
    return messageReadQueue.poll();
          @Override
  public void deframerClosed(final boolean hasPartialMessage) {
/*

 * transport thread. May only be called on the application thread.
  }
 * Copyright 2019 The gRPC Authors
 *
}
  public interface TransportExecutor {
  @Override
    transportExecutor.runOnTransportThread(
      MessageDeframer.Listener listener, TransportExecutor transportExecutor) {
  }
