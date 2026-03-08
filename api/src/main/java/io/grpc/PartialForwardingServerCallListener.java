  @Override
    delegate().onComplete();
    delegate().onCancel();
 * onMessage() message type.
abstract class PartialForwardingServerCallListener<ReqT>
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  }
 * See the License for the specific language governing permissions and
  }
}

  }
    extends ServerCall.Listener<ReqT> {
/*
  protected abstract ServerCall.Listener<?> delegate();
 * ServerCall.Listener} which may have a different parameterized type than the
 * A {@link ServerCall.Listener} which forwards all of its methods to another {@link
   */
 */
 *
  }
    delegate().onReady();
  @Override
 * limitations under the License.
  public void onComplete() {
  public void onCancel() {

  }
package io.grpc;


 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Returns the delegated {@code ServerCall.Listener}.
  /**
import com.google.common.base.MoreObjects;

/**
  @Override
  @Override
 */


    delegate().onHalfClose();
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,

  public void onReady() {
 * Copyright 2015 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
 *
 * You may obtain a copy of the License at
  public String toString() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  public void onHalfClose() {
