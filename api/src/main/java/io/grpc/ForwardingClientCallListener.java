  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 */
    @Override
 * you may not use this file except in compliance with the License.
      this.delegate = delegate;
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

/**
 * limitations under the License.
      extends ForwardingClientCallListener<RespT> {
 * You may obtain a copy of the License at
  }

 * A {@link ClientCall.Listener} which forwards all of its methods to another {@link
 *
  @Override

  public abstract static class SimpleForwardingClientCallListener<RespT>
 * ClientCall.Listener}.
   * Returns the delegated {@code ClientCall.Listener}.
    }
public abstract class ForwardingClientCallListener<RespT>
package io.grpc;
 * See the License for the specific language governing permissions and
   * A simplified version of {@link ForwardingClientCallListener} where subclasses can pass in a
  /**

 */
    delegate().onMessage(message);
 *     http://www.apache.org/licenses/LICENSE-2.0
   */
  protected abstract ClientCall.Listener<RespT> delegate();
   * {@link ClientCall.Listener} as the delegate.
    private final ClientCall.Listener<RespT> delegate;
 * Licensed under the Apache License, Version 2.0 (the "License");
    protected ClientCall.Listener<RespT> delegate() {
    protected SimpleForwardingClientCallListener(ClientCall.Listener<RespT> delegate) {
 *



    extends PartialForwardingClientCallListener<RespT> {
  }
   */
  @Override
    }
  public void onMessage(RespT message) {
}
/*
 * Copyright 2015 The gRPC Authors
      return delegate;
