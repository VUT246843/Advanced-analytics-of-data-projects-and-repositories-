 * See the License for the specific language governing permissions and
 * Copyright 2019 The gRPC Authors

   * @param channel the channel that this stub will use to do communications
    return stub;
      StubFactory<T> factory, Channel channel, CallOptions callOptions) {
 * Unless required by applicable law or agreed to in writing, software
@ThreadSafe
 *
   * Returns a new blocking stub with the given channel for the provided method configurations.
 * You may obtain a copy of the License at

   *
import io.grpc.Channel;
 *
/**
   * @param callOptions the runtime call options to be applied to every call on this stub

   *

        : String.format("Expected AbstractBlockingStub, but got %s.", stub.getClass());
   */
        channel, callOptions.withOption(ClientCalls.STUB_TYPE_OPTION, StubType.BLOCKING));
 * @since 1.26.0

 * <p>DO NOT MOCK: Customizing options doesn't work properly in mocks. Use InProcessChannelBuilder
public abstract class AbstractBlockingStub<S extends AbstractBlockingStub<S>>
/*
    T stub = factory.newStub(
   * @since 1.26.0
    assert stub instanceof AbstractBlockingStub
   * @since 1.26.0
 * you may not use this file except in compliance with the License.
    super(channel, callOptions);
 * limitations under the License.
      StubFactory<T> factory, Channel channel) {
import com.google.errorprone.annotations.CheckReturnValue;
 *
 */
 */
    return newStub(factory, channel, CallOptions.DEFAULT);

  public static <T extends AbstractStub<T>> T newStub(
  }
   * @param channel the channel that this stub will use to do communications
import io.grpc.stub.ClientCalls.StubType;
package io.grpc.stub;
 * to create a real channel suitable for testing. It is also possible to mock Channel instead.
import io.grpc.CallOptions;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  }
  /**
 *
   * @param factory the factory to create a blocking stub
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
}
  public static <T extends AbstractStub<T>> T newStub(
   * @param factory the factory to create a blocking stub
 * Stub implementations for blocking stubs.
import javax.annotation.concurrent.ThreadSafe;
   * Returns a new blocking stub with the given channel for the provided method configurations.
  protected AbstractBlockingStub(Channel channel, CallOptions callOptions) {
  /**
    extends AbstractStub<S> {
@CheckReturnValue
   */
