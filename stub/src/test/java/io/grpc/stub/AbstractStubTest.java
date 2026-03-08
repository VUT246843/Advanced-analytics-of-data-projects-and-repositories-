    }
import org.junit.runner.RunWith;
  }
      }
import io.grpc.stub.AbstractStub.StubFactory;
    NoopStub(Channel channel, CallOptions options) {
    Deadline expected = Deadline.after(1, MINUTES);
  }
    }, channel, CallOptions.DEFAULT);
 * you may not use this file except in compliance with the License.
    NoopStub stub = NoopStub.newStub(new StubFactory<NoopStub>() {
  @Override
package io.grpc.stub;
    assertAbout(deadline()).that(actual).isWithin(10, MILLISECONDS).of(expected);
import static com.google.common.truth.Truth.assertThat;
    assertThat(stub.getCallOptions().getOption(ClientCalls.STUB_TYPE_OPTION))
      @Override
    }, channel, CallOptions.DEFAULT);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
      public NoopStub newStub(Channel channel, CallOptions callOptions) {
 */


  class NoopStub extends AbstractStub<NoopStub> {
import io.grpc.CallOptions;

import io.grpc.stub.AbstractStubTest.NoopStub;
    NoopStub stubInstance = stub.withDeadlineAfter(Duration.ofMinutes(1L));
    NoopStub stub = NoopStub.newStub(new StubFactory<NoopStub>() {
      @Override

 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
    return new NoopStub(channel, callOptions);
@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and
import io.grpc.Deadline;

    protected NoopStub build(Channel channel, CallOptions callOptions) {
  public void testDuration() {
import java.time.Duration;
  }
  @IgnoreJRERequirement
  }
      }
import io.grpc.Channel;
  public void defaultCallOptions() {

 * Unless required by applicable law or agreed to in writing, software
/*
 * Copyright 2019 The gRPC Authors

 *
        return create(channel, callOptions);
      return new NoopStub(channel, callOptions);

import org.junit.Test;
        .isNull();
import static java.util.concurrent.TimeUnit.MILLISECONDS;
 * You may obtain a copy of the License at
  NoopStub create(Channel channel, CallOptions callOptions) {
    Deadline actual = stubInstance.getCallOptions().getDeadline();
  @Test
      public NoopStub newStub(Channel channel, CallOptions callOptions) {
  @Test
 *
 *
}
    }


    @Override
      super(channel, options);
 *     http://www.apache.org/licenses/LICENSE-2.0

public class AbstractStubTest extends BaseAbstractStubTest<NoopStub> {
import static com.google.common.truth.Truth.assertAbout;

import org.junit.runners.JUnit4;
        return create(channel, callOptions);
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import static java.util.concurrent.TimeUnit.MINUTES;
import static io.grpc.testing.DeadlineSubject.deadline;
