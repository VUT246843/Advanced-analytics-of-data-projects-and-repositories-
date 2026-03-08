  }
 * you may not use this file except in compliance with the License.
    return delegate;
    closed = true;
/*
}
 * See the License for the specific language governing permissions and
 *
 * Copyright 2020 The gRPC Authors
    super.deframerClosed(hasPartialMessage);

 * deframing is complete. Since the producer may not be run, it must not hold resources or

import java.io.Closeable;
  @Override
  protected MessageDeframer.Listener delegate() {
    this.delegate = delegate;

 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 * Unless required by applicable law or agreed to in writing, software

      }
 * has closed or failed. This can be used by deframers that "abuse" the MessageProducer to run work

 * limitations under the License.
        GrpcUtil.closeQuietly((Closeable) producer);
      return;
 * You may obtain a copy of the License at
    closed = true;

  }
  @Override

    super.deframeFailed(cause);

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
 */
 * A delegating Listener that throws away notifications of messagesAvailable() after the deframer
 * on the app thread, to avoid breaking the normal invariant that there are no messages after
  public void messagesAvailable(StreamListener.MessageProducer producer) {
  public SquelchLateMessagesAvailableDeframerListener(MessageDeframer.Listener delegate) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 *
  public void deframerClosed(boolean hasPartialMessage) {
    super.messagesAvailable(producer);
    if (closed) {
/**
package io.grpc.internal;
  }
final class SquelchLateMessagesAvailableDeframerListener extends ForwardingDeframerListener {
  }
  public void deframeFailed(Throwable cause) {
 * it should implement {@link Closeable}.
  private final MessageDeframer.Listener delegate;
  private boolean closed;
  }
    }
 *
      if (producer instanceof Closeable) {
  @Override
