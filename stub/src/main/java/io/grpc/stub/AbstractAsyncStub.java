    return stub;
 * Stub implementations for async stubs.
        : String.format("Expected AbstractAsyncStub, but got %s.", stub.getClass());
 * Licensed under the Apache License, Version 2.0 (the "License");
 * @since 1.26.0
/*
  public static <T extends AbstractStub<T>> T newStub(
  /**
 * to create a real channel suitable for testing. It is also possible to mock Channel instead.
   *
   * @param channel the channel that this stub will use to do communications
   * Returns a new async stub with the given channel for the provided method configurations.


 * You may obtain a copy of the License at
import io.grpc.CallOptions;
 */
 * Copyright 2019 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
    super(channel, callOptions);
import com.google.errorprone.annotations.CheckReturnValue;
   * @since 1.26.0
@CheckReturnValue
 * Unless required by applicable law or agreed to in writing, software
   * @param factory the factory to create an async stub
  }

 * See the License for the specific language governing permissions and
    return newStub(factory, channel, CallOptions.DEFAULT);
   * @since 1.26.0
  /**
        channel, callOptions.withOption(ClientCalls.STUB_TYPE_OPTION, StubType.ASYNC));
   */
 *
 * you may not use this file except in compliance with the License.
    T stub = factory.newStub(
package io.grpc.stub;
   *
/**
   */
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import javax.annotation.concurrent.ThreadSafe;
  protected AbstractAsyncStub(Channel channel, CallOptions callOptions) {
 * <p>DO NOT MOCK: Customizing options doesn't work properly in mocks. Use InProcessChannelBuilder
   * @param channel the channel that this stub will use to do communications
 */
 *
  }
 *
    assert stub instanceof AbstractAsyncStub
   * Returns a new async stub with the given channel for the provided method configurations.
public abstract class AbstractAsyncStub<S extends AbstractAsyncStub<S>> extends AbstractStub<S> {
import io.grpc.stub.ClientCalls.StubType;
 *
  public static <T extends AbstractStub<T>> T newStub(

      StubFactory<T> factory, Channel channel) {
   * @param factory the factory to create an async stub
 *     http://www.apache.org/licenses/LICENSE-2.0
   * @param callOptions the runtime call options to be applied to every call on this stub
}
@ThreadSafe


  }
import io.grpc.Channel;
 * limitations under the License.
      StubFactory<T> factory, Channel channel, CallOptions callOptions) {
