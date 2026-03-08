    }

 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  public abstract static class SimpleForwardingServerCall<ReqT, RespT>
  /**
 * See the License for the specific language governing permissions and

    protected ServerCall<ReqT, RespT> delegate() {
 * You may obtain a copy of the License at
  public void sendMessage(RespT message) {
    @Override

/**
  protected abstract ServerCall<ReqT, RespT> delegate();
    extends PartialForwardingServerCall<ReqT, RespT> {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {

  }
   */
    return delegate().getMethodDescriptor();
   */

 *

  }
 * Unless required by applicable law or agreed to in writing, software
 */
      extends ForwardingServerCall<ReqT, RespT> {
 *
    }
   * A simplified version of {@link ForwardingServerCall} where subclasses can pass in a {@link
      return delegate;


 * you may not use this file except in compliance with the License.
  /**
package io.grpc;
  @Override
  }
  @Override
   * Returns the delegated {@code ServerCall}.
/*
}
public abstract class ForwardingServerCall<ReqT, RespT>
  @Override
 * limitations under the License.
    delegate().sendMessage(message);
 *     http://www.apache.org/licenses/LICENSE-2.0
   * ServerCall} as the delegate.
 * A {@link ServerCall} which forwards all of its methods to another {@link ServerCall}.
    private final ServerCall<ReqT, RespT> delegate;
      this.delegate = delegate;
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
    protected SimpleForwardingServerCall(ServerCall<ReqT, RespT> delegate) {
 * Copyright 2015 The gRPC Authors
