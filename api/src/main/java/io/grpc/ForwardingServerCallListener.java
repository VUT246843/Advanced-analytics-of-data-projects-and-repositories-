public abstract class ForwardingServerCallListener<ReqT>

  public void onMessage(ReqT message) {
 * See the License for the specific language governing permissions and
      this.delegate = delegate;
/**
 * A {@link ServerCall.Listener} which forwards all of its methods to another {@link
  @Override
  /**
}
 *
 * you may not use this file except in compliance with the License.
  }
 * You may obtain a copy of the License at
   * Returns the delegated {@code ServerCall.Listener}.
  public abstract static class SimpleForwardingServerCallListener<ReqT>
/*
    protected ServerCall.Listener<ReqT> delegate() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 *


    }
   */
    protected SimpleForwardingServerCallListener(ServerCall.Listener<ReqT> delegate) {
    private final ServerCall.Listener<ReqT> delegate;
  }
 *


 * ServerCall.Listener} of matching parameterized types.
  /**
 */
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2015 The gRPC Authors

      extends ForwardingServerCallListener<ReqT> {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

    delegate().onMessage(message);
      return delegate;
 */
   */
    extends PartialForwardingServerCallListener<ReqT> {
    }
package io.grpc;
    @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
   * A simplified version of {@link ForwardingServerCallListener} where subclasses can pass in a
  protected abstract ServerCall.Listener<ReqT> delegate();
   * {@link ServerCall.Listener} as the delegate.
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
