 * You may obtain a copy of the License at

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2018 The gRPC Authors


  public String toString() {

 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Metadata;
    delegate().messagesAvailable(producer);
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void messagesAvailable(MessageProducer producer) {
 *
  }
 *
 */

  }
  public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {
  @Override
package io.grpc.internal;

  @Override
}

abstract class ForwardingClientStreamListener implements ClientStreamListener {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void onReady() {
 * limitations under the License.

/*

import com.google.common.base.MoreObjects;
  }
 * you may not use this file except in compliance with the License.
  public void headersRead(Metadata headers) {
    delegate().closed(status, rpcProgress, trailers);
    delegate().onReady();
  @Override
 *
  }
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
import io.grpc.Status;
  }
  protected abstract ClientStreamListener delegate();
 * Licensed under the Apache License, Version 2.0 (the "License");
    delegate().headersRead(headers);
  @Override
