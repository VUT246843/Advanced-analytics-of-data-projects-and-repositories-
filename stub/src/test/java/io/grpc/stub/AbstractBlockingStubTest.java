      assertThat(e).hasMessageThat().startsWith("Expected AbstractBlockingStub");

    @Override
import org.junit.Test;
 *
        public NoopAsyncStub newStub(Channel channel, CallOptions callOptions) {
  }

  @Test
import io.grpc.stub.ClientCalls.StubType;


/*
 *
      fail("should not reach here");
  }


  public void newStub_futureStub_throwsException() {
    } catch (AssertionError e) {
      assertThat(e).hasMessageThat().startsWith("Expected AbstractBlockingStub");
      }, channel, CallOptions.DEFAULT);
import io.grpc.stub.AbstractStub.StubFactory;

          return new NoopFutureStub(channel, callOptions);
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
        .isEqualTo(StubType.BLOCKING);
 * See the License for the specific language governing permissions and
  @Override
        return create(channel, callOptions);
}  @SuppressWarnings("AssertionFailureIgnored")
        }
import org.junit.runners.JUnit4;
  }
    }
      @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(stub.getCallOptions().getOption(ClientCalls.STUB_TYPE_OPTION))
      public NoopBlockingStub newStub(Channel channel, CallOptions callOptions) {
    }
  public void newStub_asyncStub_throwsException() {
 * limitations under the License.
      }
    } catch (AssertionError e) {
package io.grpc.stub;
import io.grpc.stub.AbstractBlockingStubTest.NoopBlockingStub;
      return new NoopBlockingStub(channel, callOptions);

 * You may obtain a copy of the License at
    }
 *
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
    return new NoopBlockingStub(channel, callOptions);
import static com.google.common.truth.Truth.assertThat;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  NoopBlockingStub create(Channel channel, CallOptions callOptions) {
      NoopFutureStub unused = NoopBlockingStub.newStub(new StubFactory<NoopFutureStub>() {
public class AbstractBlockingStubTest extends BaseAbstractStubTest<NoopBlockingStub> {
 */
    try {
import static org.junit.Assert.fail;
@RunWith(JUnit4.class)
  public void defaultCallOptions() {
    }, channel, CallOptions.DEFAULT);
        @Override
import io.grpc.Channel;
import io.grpc.CallOptions;
      fail("should not reach here");
import io.grpc.stub.AbstractAsyncStubTest.NoopAsyncStub;
  }
import io.grpc.stub.AbstractFutureStubTest.NoopFutureStub;
    try {

          return new NoopAsyncStub(channel, callOptions);
    NoopBlockingStub stub = NoopBlockingStub.newStub(new StubFactory<NoopBlockingStub>() {
        }

        public NoopFutureStub newStub(Channel channel, CallOptions callOptions) {
  static class NoopBlockingStub extends AbstractBlockingStub<NoopBlockingStub> {
      NoopAsyncStub unused = NoopBlockingStub.newStub(new StubFactory<NoopAsyncStub>() {
    protected NoopBlockingStub build(Channel channel, CallOptions callOptions) {
  }
  @SuppressWarnings("AssertionFailureIgnored")
  @Test
import org.junit.runner.RunWith;
    NoopBlockingStub(Channel channel, CallOptions options) {
      super(channel, options);
        @Override


    }
      }, channel, CallOptions.DEFAULT);
  @Test
 * Copyright 2019 The gRPC Authors
