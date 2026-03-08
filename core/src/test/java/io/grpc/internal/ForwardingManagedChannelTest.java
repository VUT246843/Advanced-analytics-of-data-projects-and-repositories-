  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
@RunWith(JUnit4.class)
  }
    assertSame(ret, forward.shutdownNow());
  }

  @Test
  private final ManagedChannel mock = mock(ManagedChannel.class);
        Collections.<Method>emptyList());

  }
    long timeout = 1234;
import static org.mockito.Mockito.mock;
import io.grpc.ManagedChannel;
  public void authority() {
 * you may not use this file except in compliance with the License.
  }
  @Test
    };


import static org.junit.Assert.assertSame;
    assertSame(true, forward.isTerminated());
    assertSame(true, forward.isShutdown());
/*

 *
    ManagedChannel ret = mock(ManagedChannel.class);
    ForwardingTestUtil.testMethodsForwarded(
  }
 * See the License for the specific language governing permissions and
  public void isShutdown() {
        mock,
    when(mock.shutdown()).thenReturn(ret);
 *
  @Test
    when(mock.isShutdown()).thenReturn(true);
    String authority = "authority5678";

import org.junit.runner.RunWith;
  private final ForwardingManagedChannel forward = new ForwardingManagedChannel(mock) {};
  public void notifyWhenStateChanged() {
      @Override


    assertSame(authority, forward.authority());
  public void shutdownNow() {
public final class ForwardingManagedChannelTest {
  @Test
import java.util.Collections;

    when(mock.getState(true)).thenReturn(ConnectivityState.READY);
    when(mock.isTerminated()).thenReturn(true);
    assertSame(clientCall, forward.newCall(method, callOptions));
    Runnable callback = new Runnable() {
    TimeUnit unit = TimeUnit.MILLISECONDS;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertSame(ConnectivityState.READY, forward.getState(true));
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  @Test
import org.junit.runners.JUnit4;
import org.junit.Test;
  public void awaitTermination() throws Exception {
import io.grpc.ConnectivityState;
    ManagedChannel ret = mock(ManagedChannel.class);
  public void allMethodsForwarded() throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.concurrent.TimeUnit;

    when(mock.authority()).thenReturn(authority);
  public void shutdown() {
  }
  }
  @Test
import io.grpc.testing.TestMethodDescriptors;

 * You may obtain a copy of the License at


    CallOptions callOptions = CallOptions.DEFAULT.withoutWaitForReady();
import io.grpc.MethodDescriptor;
import static org.mockito.ArgumentMatchers.eq;
import java.lang.reflect.Method;
    verify(mock).notifyWhenStateChanged(same(ConnectivityState.READY), same(callback));
  }
    verify(mock).awaitTermination(eq(timeout), eq(unit));
import io.grpc.NoopClientCall;
    forward.awaitTermination(timeout, unit);
  @Test
    when(mock.newCall(same(method), same(callOptions))).thenReturn(clientCall);
  public void newCall() {
package io.grpc.internal;
  @Test
    forward.notifyWhenStateChanged(ConnectivityState.READY, callback);
import static org.mockito.Mockito.verify;
  public void getState() {
  @Test
import io.grpc.ForwardingTestUtil;
  public void isTerminated() {
 * limitations under the License.
import static org.mockito.ArgumentMatchers.same;
}
    when(mock.shutdownNow()).thenReturn(ret);
    NoopClientCall<Void, Void> clientCall = new NoopClientCall<>();
 * Copyright 2018 The gRPC Authors
    assertSame(ret, forward.shutdown());
    MethodDescriptor<Void, Void> method = TestMethodDescriptors.voidMethod();
        ManagedChannel.class,
 * Unless required by applicable law or agreed to in writing, software
        forward,
import static org.mockito.Mockito.when;

      public void run() { }
 *
import io.grpc.CallOptions;
  }
