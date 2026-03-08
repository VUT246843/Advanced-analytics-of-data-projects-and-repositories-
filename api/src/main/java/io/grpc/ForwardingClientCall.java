   * Returns the delegated {@code ClientCall}.
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
  @Override
  @Override
public abstract class ForwardingClientCall<ReqT, RespT>
      return delegate;
  protected abstract ClientCall<ReqT, RespT> delegate();
 *

    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
   */
 * A {@link ClientCall} which forwards all of its methods to another {@link ClientCall}.
  public void sendMessage(ReqT message) {
    extends PartialForwardingClientCall<ReqT, RespT> {

      extends ForwardingClientCall<ReqT, RespT> {
      this.delegate = delegate;
  public void start(Listener<RespT> responseListener, Metadata headers) {

 * Unless required by applicable law or agreed to in writing, software
   * ClientCall} as the delegate.
    delegate().sendMessage(message);
    protected SimpleForwardingClientCall(ClientCall<ReqT, RespT> delegate) {
/*
  /**
   * A simplified version of {@link ForwardingClientCall} where subclasses can pass in a {@link
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
    delegate().start(responseListener, headers);
    }
 * See the License for the specific language governing permissions and
    private final ClientCall<ReqT, RespT> delegate;
package io.grpc;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
  public abstract static class SimpleForwardingClientCall<ReqT, RespT>
    protected ClientCall<ReqT, RespT> delegate() {

 * you may not use this file except in compliance with the License.
  }


   */
    }
  }

 * Copyright 2015 The gRPC Authors
 *
  }
  /**
 */
 */
