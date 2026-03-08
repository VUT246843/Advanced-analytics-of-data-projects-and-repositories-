  @Override
  @Override


  }
  @Override
  public void halfClose() {

 * Copyright 2018 The gRPC Authors
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    delegate().request(numMessages);
  public boolean isReady() {
 *
/**
  @Override
  }
  }
 * A {@link ClientCall} which forwards all of its methods to another {@link ClientCall} which
import javax.annotation.Nullable;

 * may have a different sendMessage() message type.

import com.google.common.base.MoreObjects;
}
    delegate().setMessageCompression(enabled);
  }
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * You may obtain a copy of the License at
  public void setMessageCompression(boolean enabled) {
 * Licensed under the Apache License, Version 2.0 (the "License");

  @Override
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  protected abstract ClientCall<?, ?> delegate();
 */
  public void request(int numMessages) {
  @Override
  /**
  public String toString() {
  }
 *
    delegate().cancel(message, cause);
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
    return delegate().isReady();
 * limitations under the License.
 * you may not use this file except in compliance with the License.
abstract class PartialForwardingClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
package io.grpc;

   */
    return delegate().getAttributes();
   * Returns the delegated {@code ClientCall}.
    delegate().halfClose();
/*
 */

  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0

  public Attributes getAttributes() {

  public void cancel(@Nullable String message, @Nullable Throwable cause) {
