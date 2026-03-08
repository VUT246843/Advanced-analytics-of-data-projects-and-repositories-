 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
 * limitations under the License.
 */
  public void onReady() {
  @Override
 * Copyright 2018 The gRPC Authors
 * onMessage() message type.
 * ClientCall.Listener} which may have a different parameterized type than the
 * Licensed under the Apache License, Version 2.0 (the "License");

  public String toString() {
 *
import com.google.common.base.MoreObjects;
package io.grpc;
/*
 */
    delegate().onHeaders(headers);

  }


 * you may not use this file except in compliance with the License.
  public void onClose(Status status, Metadata trailers) {
  @Override
 * See the License for the specific language governing permissions and
  public void onHeaders(Metadata headers) {
abstract class PartialForwardingClientCallListener<RespT> extends ClientCall.Listener<RespT> {
  protected abstract ClientCall.Listener<?> delegate();
  @Override
   * Returns the delegated {@code ClientCall.Listener}.

 * Unless required by applicable law or agreed to in writing, software
 * A {@link ClientCall.Listener} which forwards all of its methods to another {@link
  }
  /**
}
  }
 *
    delegate().onClose(status, trailers);

 * You may obtain a copy of the License at
    delegate().onReady();
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
   */

    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  @Override
  }
