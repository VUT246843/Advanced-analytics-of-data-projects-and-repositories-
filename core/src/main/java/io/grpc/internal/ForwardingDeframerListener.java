 */
  @Override
 * limitations under the License.

  public void deframerClosed(boolean hasPartialMessage) {
 * you may not use this file except in compliance with the License.
 */
abstract class ForwardingDeframerListener implements MessageDeframer.Listener {
 *
  }
    delegate().messagesAvailable(producer);
  @Override
  public void deframeFailed(Throwable cause) {
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void messagesAvailable(StreamListener.MessageProducer producer) {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
  protected abstract MessageDeframer.Listener delegate();
/**
  }
  }
}
 * Unless required by applicable law or agreed to in writing, software
  @Override
 * Forwards listener callbacks to a delegate.
  public void bytesRead(int numBytes) {
    delegate().bytesRead(numBytes);
package io.grpc.internal;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
    delegate().deframerClosed(hasPartialMessage);
 * You may obtain a copy of the License at
/*
 * Copyright 2019 The gRPC Authors
 *

 *

    delegate().deframeFailed(cause);

  @Override

