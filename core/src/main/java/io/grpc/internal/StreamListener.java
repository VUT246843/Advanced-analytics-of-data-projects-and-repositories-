 */
    @Nullable
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
 *
  interface MessageProducer {
 * time.
   * Called upon receiving a message from the remote end-point.

import javax.annotation.Nullable;
 * An observer of {@link Stream} events. It is guaranteed to only have one concurrent callback at a
     * <p>The provided {@code message} {@link InputStream} must be closed by the listener.
 *
   * completely by invoking {@link MessageProducer#next()} to obtain deframed messages until the
     * messages until the producer returns null, at which point the producer may be discarded.
   *
   */
/*
   * without requiring excessive buffering internally. This event is
   * result in excessive buffering within the transport.
import java.io.InputStream;
   * This indicates that the transport is now capable of sending additional messages
 * See the License for the specific language governing permissions and
 *
   * A producer for deframed gRPC messages.
  /**
   */
}
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
  /**
public interface StreamListener {
   * just a suggestion and the application is free to ignore it, however doing so may
   * <p>This method should return quickly, as the same thread may be used to process other streams.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2014 The gRPC Authors
     * Returns the next gRPC message, if the data has been received by the deframer and the
   * producer returns null.
 * limitations under the License.
   * <p>Implementations must eventually drain the provided {@code producer} {@link MessageProducer}
package io.grpc.internal;

     * <p>This is intended to be used similar to an iterator, invoking {@code next()} to obtain
     *

/**
 */
 * You may obtain a copy of the License at
     */
     *
    /**

     * application has requested another message.
  }

 * you may not use this file except in compliance with the License.
  void onReady();
   * @param producer supplier of deframed messages.
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  void messagesAvailable(MessageProducer producer);
 * Unless required by applicable law or agreed to in writing, software
    InputStream next();
