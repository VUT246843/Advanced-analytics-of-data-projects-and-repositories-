/*
        @Override
    try {
      NoopAsyncStub unused = NoopFutureStub.newStub(new StubFactory<NoopAsyncStub>() {
    protected NoopFutureStub build(Channel channel, CallOptions callOptions) {
  }


  }
 * Unless required by applicable law or agreed to in writing, software
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        public NoopBlockingStub newStub(Channel channel, CallOptions callOptions) {
  @SuppressWarnings("AssertionFailureIgnored")
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
      fail("should not reach here");
      }, channel, CallOptions.DEFAULT);
      }
    NoopFutureStub(Channel channel, CallOptions options) {
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
import io.grpc.stub.AbstractStub.StubFactory;
import io.grpc.stub.AbstractBlockingStubTest.NoopBlockingStub;
import org.junit.runners.JUnit4;
    @Override

        @Override

  public void newStub_blockingStub_throwsException() {
  }
        .isEqualTo(StubType.FUTURE);
  public void newStub_asyncStub_throwsException() {

  static class NoopFutureStub extends AbstractFutureStub<NoopFutureStub> {
      return new NoopFutureStub(channel, callOptions);

    }
import org.junit.Test;
 *
  }
import io.grpc.stub.AbstractAsyncStubTest.NoopAsyncStub;
import static org.junit.Assert.fail;
      NoopBlockingStub unused = NoopFutureStub.newStub(new StubFactory<NoopBlockingStub>() {
import io.grpc.stub.ClientCalls.StubType;
          return new NoopBlockingStub(channel, callOptions);
    }
        }
  @Test
 *
        }
import static com.google.common.truth.Truth.assertThat;
 */
    return new NoopFutureStub(channel, callOptions);
    assertThat(stub.getCallOptions().getOption(ClientCalls.STUB_TYPE_OPTION))
    } catch (AssertionError e) {
  }

    }
      }, channel, CallOptions.DEFAULT);
  @SuppressWarnings("AssertionFailureIgnored")
  @Test
    }
import io.grpc.stub.AbstractFutureStubTest.NoopFutureStub;
        return create(channel, callOptions);
      assertThat(e).hasMessageThat().startsWith("Expected AbstractFutureStub");
 * See the License for the specific language governing permissions and
import io.grpc.Channel;
      assertThat(e).hasMessageThat().startsWith("Expected AbstractFutureStub");
        public NoopAsyncStub newStub(Channel channel, CallOptions callOptions) {
  NoopFutureStub create(Channel channel, CallOptions callOptions) {

      super(channel, options);
import org.junit.runner.RunWith;
import io.grpc.CallOptions;

public class AbstractFutureStubTest extends BaseAbstractStubTest<NoopFutureStub> {
@RunWith(JUnit4.class)
 * Copyright 2019 The gRPC Authors
      fail("should not reach here");
} *     http://www.apache.org/licenses/LICENSE-2.0
      @Override


 *
    NoopFutureStub stub = NoopFutureStub.newStub(new StubFactory<NoopFutureStub>() {
    try {
    } catch (AssertionError e) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    }, channel, CallOptions.DEFAULT);

      public NoopFutureStub newStub(Channel channel, CallOptions callOptions) {
 * limitations under the License.
package io.grpc.stub;
  public void defaultCallOptions() {
          return new NoopAsyncStub(channel, callOptions);
