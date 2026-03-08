 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  public void resetConnectBackoff() {
  }

    return delegate.authority();
  public void notifyWhenStateChanged(ConnectivityState source, Runnable callback) {
  }
import io.grpc.ClientCall;
 * Licensed under the Apache License, Version 2.0 (the "License");

  public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(

import com.google.common.base.MoreObjects;

  @Override
  }



  public void enterIdle() {
 *
import io.grpc.ConnectivityState;
  @Override

  }
  public ManagedChannel shutdownNow() {
  public ConnectivityState getState(boolean requestConnection) {
  @Override
 */
  @Override
  @Override
  }

  @Override
  public boolean isTerminated() {
 *
  public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {

  @Override
    return MoreObjects.toStringHelper(this).add("delegate", delegate).toString();
import io.grpc.MethodDescriptor;
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
package io.grpc.internal;
    return delegate.newCall(methodDescriptor, callOptions);
    delegate.resetConnectBackoff();
    return delegate.awaitTermination(timeout, unit);
/*

  @Override
  public String toString() {
import io.grpc.ManagedChannel;
}

 * Unless required by applicable law or agreed to in writing, software


  public String authority() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
  @Override
 *

 * You may obtain a copy of the License at
  @Override
  }
  public ManagedChannel shutdown() {
  }
  }
 * you may not use this file except in compliance with the License.
    this.delegate = delegate;
    return delegate.shutdown();

    return delegate.getState(requestConnection);
import java.util.concurrent.TimeUnit;
  ForwardingManagedChannel(ManagedChannel delegate) {
  }
  @Override
 * See the License for the specific language governing permissions and
 * Copyright 2018 The gRPC Authors
  private final ManagedChannel delegate;
    return delegate.shutdownNow();
    return delegate.isShutdown();
import io.grpc.CallOptions;
abstract class ForwardingManagedChannel extends ManagedChannel {
    return delegate.isTerminated();
  public boolean isShutdown() {
  }
    delegate.notifyWhenStateChanged(source, callback);
 * limitations under the License.

  }
  }
    delegate.enterIdle();
