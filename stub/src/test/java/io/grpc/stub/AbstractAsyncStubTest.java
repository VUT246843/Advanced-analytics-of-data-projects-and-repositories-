import org.junit.runners.JUnit4;
          return new NoopBlockingStub(channel, callOptions);
          return new NoopFutureStub(channel, callOptions);

    }, channel, CallOptions.DEFAULT);
        @Override
  public void newStub_futureStub_throwsException() {
import static org.junit.Assert.fail;
 * You may obtain a copy of the License at
/*
import org.junit.runner.RunWith;
  @Test
      public NoopAsyncStub newStub(Channel channel, CallOptions callOptions) {
  @Test
package io.grpc.stub;
    @Override
    } catch (AssertionError e) {
      }, channel, CallOptions.DEFAULT);

 * limitations under the License.
    assertThat(stub.getCallOptions().getOption(ClientCalls.STUB_TYPE_OPTION))
 * Copyright 2019 The gRPC Authors
  }

      NoopFutureStub unused = NoopAsyncStub.newStub(new StubFactory<NoopFutureStub>() {
      assertThat(e).hasMessageThat().startsWith("Expected AbstractAsyncStub");

  }
 * See the License for the specific language governing permissions and
      fail("should not reach here");
import io.grpc.CallOptions;
    }
    }
  }
 *
  public void defaultCallOptions() {
import io.grpc.stub.AbstractAsyncStubTest.NoopAsyncStub;
        public NoopBlockingStub newStub(Channel channel, CallOptions callOptions) {
        .isEqualTo(StubType.ASYNC);
 */
  @SuppressWarnings("AssertionFailureIgnored")
    NoopAsyncStub(Channel channel, CallOptions options) {
import io.grpc.stub.AbstractFutureStubTest.NoopFutureStub;
    }
  static class NoopAsyncStub extends AbstractAsyncStub<NoopAsyncStub> {
    return new NoopAsyncStub(channel, callOptions);

import io.grpc.stub.ClientCalls.StubType;
      super(channel, options);
      }, channel, CallOptions.DEFAULT);

  }
import io.grpc.stub.AbstractStub.StubFactory;
import io.grpc.stub.AbstractBlockingStubTest.NoopBlockingStub;


      assertThat(e).hasMessageThat().startsWith("Expected AbstractAsyncStub");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    NoopAsyncStub stub = NoopAsyncStub.newStub(new StubFactory<NoopAsyncStub>() {
    } catch (AssertionError e) {
 * Unless required by applicable law or agreed to in writing, software
  @Test

        return create(channel, callOptions);
    try {
    protected NoopAsyncStub build(Channel channel, CallOptions callOptions) {
      fail("should not reach here");
import io.grpc.Channel;
      @Override
 *
public class AbstractAsyncStubTest extends BaseAbstractStubTest<NoopAsyncStub> {
}
      }
 *
        public NoopFutureStub newStub(Channel channel, CallOptions callOptions) {
  public void newStub_blockingStub_throwsException() {
 * Licensed under the Apache License, Version 2.0 (the "License");
      NoopBlockingStub unused = NoopAsyncStub.newStub(new StubFactory<NoopBlockingStub>() {
  @Override
import static com.google.common.truth.Truth.assertThat;
 * distributed under the License is distributed on an "AS IS" BASIS,

      return new NoopAsyncStub(channel, callOptions);
        }

  }
  NoopAsyncStub create(Channel channel, CallOptions callOptions) {
    }

@RunWith(JUnit4.class)
        @Override
  @SuppressWarnings("AssertionFailureIgnored")
 *     http://www.apache.org/licenses/LICENSE-2.0
        }
 * you may not use this file except in compliance with the License.
    try {
import org.junit.Test;
