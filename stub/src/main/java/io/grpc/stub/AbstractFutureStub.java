      StubFactory<T> factory, Channel channel) {
 * You may obtain a copy of the License at
@CheckReturnValue
   * @param callOptions the runtime call options to be applied to every call on this stub
   *
 *
  }

   * @param channel the channel that this stub will use to do communications
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

}
   * @param factory the factory to create a future stub
 *
 * <p>DO NOT MOCK: Customizing options doesn't work properly in mocks. Use InProcessChannelBuilder
 * Unless required by applicable law or agreed to in writing, software
 *
package io.grpc.stub;
   * Returns a new future stub with the given channel for the provided method configurations.
import javax.annotation.concurrent.ThreadSafe;
    return newStub(factory, channel, CallOptions.DEFAULT);
public abstract class AbstractFutureStub<S extends AbstractFutureStub<S>> extends AbstractStub<S> {
   */
 */
import com.google.errorprone.annotations.CheckReturnValue;
 *     http://www.apache.org/licenses/LICENSE-2.0

    T stub = factory.newStub(
/**
@ThreadSafe

 * @since 1.26.0
 *
   * Returns a new future stub with the given channel for the provided method configurations.
 * Copyright 2019 The gRPC Authors
    assert stub instanceof AbstractFutureStub
   *
  /**
 * See the License for the specific language governing permissions and
 *
  }
   * @return a future stub

      StubFactory<T> factory, Channel channel, CallOptions callOptions) {
 * limitations under the License.
  public static <T extends AbstractStub<T>> T newStub(
   * @param factory the factory to create a future stub
    return stub;
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
   * @since 1.26.0
/*
import io.grpc.Channel;

   * @since 1.26.0
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  protected AbstractFutureStub(Channel channel, CallOptions callOptions) {
        : String.format("Expected AbstractFutureStub, but got %s.", stub.getClass());
 * Stub implementations for future stubs.
 * to create a real channel suitable for testing. It is also possible to mock Channel instead.
    super(channel, callOptions);
 */
   * @param channel the channel that this stub will use to do communications
  public static <T extends AbstractStub<T>> T newStub(
   */
import io.grpc.stub.ClientCalls.StubType;
  /**
        channel, callOptions.withOption(ClientCalls.STUB_TYPE_OPTION, StubType.FUTURE));
import io.grpc.CallOptions;
