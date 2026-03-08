  public void channelMustNotBeNull2() {
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    T stub = create(channel);
    Executor executor = mock(Executor.class);
    CallOptions callOptions = stub.getCallOptions();

    stub = stub.withExecutor(executor);
      create(channel, null);

    try {

}
import static org.junit.Assert.assertEquals;

  }
  }

    try {
/*

    assertNull(callOptions.getExecutor());
  @Test
    } catch (NullPointerException npe) {
    }
import static com.google.common.truth.Truth.assertThat;
      fail("NullPointerException expected");
 *
import io.grpc.Channel;
import static org.junit.Assert.assertNull;


  }
    T stub = create(channel);

  @Test
import org.mockito.Mock;
      fail("NullPointerException expected");
    stub = stub.withWaitForReady();
 */
 * Copyright 2016 The gRPC Authors
 *
    callOptions = stub.getCallOptions();
    return create(channel, CallOptions.DEFAULT);


 * limitations under the License.
  @Test
    } catch (NullPointerException npe) {
    CallOptions callOptions = stub.getCallOptions();

import org.junit.Rule;
 * you may not use this file except in compliance with the License.
  @Mock
  }

    callOptions = stub.getCallOptions();
import org.junit.Test;
 * See the License for the specific language governing permissions and

    assertTrue(callOptions.isWaitForReady());
  public void withOnReadyThreshold() {
package io.grpc.stub;
 * You may obtain a copy of the License at
  T create(Channel channel) {
  }
/** Standard unit tests for AbstractStub and its subclasses. */
      create(null, CallOptions.DEFAULT);
 *
  public void callOptionsMustNotBeNull() {
    callOptions = stub.getCallOptions();
 *     http://www.apache.org/licenses/LICENSE-2.0
    stub = stub.withOnReadyThreshold(onReadyThreshold);
    }
    assertEquals(callOptions.getExecutor(), executor);
import io.grpc.CallOptions;
import static org.junit.Assert.assertTrue;
  Channel channel;
  public void withWaitForReady() {
  abstract T create(@Nullable Channel channel, @Nullable CallOptions callOptions);
      // expected
import static org.mockito.Mockito.mock;
    assertFalse(callOptions.isWaitForReady());
    int onReadyThreshold = 1024;
abstract class BaseAbstractStubTest<T extends AbstractStub<T>> {
 * Unless required by applicable law or agreed to in writing, software
import static org.junit.Assert.assertFalse;
  public void withExecutor() {
import org.mockito.junit.MockitoJUnit;
import org.mockito.junit.MockitoRule;
import static org.junit.Assert.fail;
    assertNull(callOptions.getOnReadyThreshold());
  }

    assertThat(callOptions.getOnReadyThreshold()).isEqualTo(onReadyThreshold);
 * distributed under the License is distributed on an "AS IS" BASIS,
    T stub = create(channel);
import javax.annotation.Nullable;
import java.util.concurrent.Executor;
  @Test
  @Test

 * Licensed under the Apache License, Version 2.0 (the "License");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    CallOptions callOptions = stub.getCallOptions();
      // expected
