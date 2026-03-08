        callExecutor, fakeClock.getScheduledExecutorService(), Deadline.after(10, SECONDS));
          @Override

    fakeClock.forwardTime(10, SECONDS);
    callMeMaybe(delayedClientCall.setCall(mockRealCall));
import static org.mockito.ArgumentMatchers.any;
 * Unless required by applicable law or agreed to in writing, software
import static org.mockito.Mockito.mock;
  @Test

  private final Executor callExecutor = MoreExecutors.directExecutor();
        mockRealCall) {
    // counts keeping the channel alive after shutdown() don't momentarily decrease to zero.
  public void setCallThenCancel() {
 * distributed under the License is distributed on an "AS IS" BASIS,
    realCallListener.onClose(Status.DATA_LOSS, trailer);
    verify(listener).onClose(statusCaptor.capture(), any(Metadata.class));
  public void delayedCallsRunUnderContext() throws Exception {
    delayedClientCall.request(1);
 *
  @Test
        callExecutor, fakeClock.getScheduledExecutorService(), null);
    trailer.put(Metadata.Key.of("key2", Metadata.ASCII_STRING_MARSHALLER), "value2");
  @SuppressWarnings("unchecked")
          }
    verify(mockRealCall).request(1);
  @Mock
@RunWith(JUnit4.class)
    delayedClientCall.start(listener, new Metadata());

import java.util.Arrays;
import org.mockito.ArgumentCaptor;
    DelayedClientCall<String, Integer> delayedClientCall = new DelayedClientCall<>(
public class DelayedClientCallTest {
  // Coverage for deadline exceeded before call started is enforced by
    verify(mockRealCall, never()).start(any(Listener.class), any(Metadata.class));

  public void deadlineExceededWhileCallIsStartedButStillPending() {
  @Test
 *

  public void startThenSetCall() {
    verify(listener).onReady();
    AtomicReference<Context> readyContext = new AtomicReference<>();
    Metadata metadata = new Metadata();
    realCallListener.onMessage(3);
    delayedClientCall.start(listener, new Metadata());
  private final FakeClock fakeClock = new FakeClock();
import static org.mockito.ArgumentMatchers.eq;
    ArgumentCaptor<Listener<Integer>> listenerCaptor = ArgumentCaptor.forClass(Listener.class);
    Metadata trailer = new Metadata();
        callExecutor, fakeClock.getScheduledExecutorService(), null);
 * Copyright 2020 The gRPC Authors
    DelayedClientCall<String, Integer> delayedClientCall = new DelayedClientCall<>(
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.DEADLINE_EXCEEDED);
    assertThat(r).isNotNull();
import io.grpc.ClientCall.Listener;
  @Test
        super.start(listener, metadata);
        Arrays.asList(ClientCall.class.getMethod("toString"),
    delayedClientCall.start(listener, new Metadata());
        callExecutor, fakeClock.getScheduledExecutorService(), Deadline.after(10, SECONDS));
    AtomicReference<Context> startContext = new AtomicReference<>();
  // AbstractInteropTest.deadlineInPast().
import java.util.concurrent.Executor;
    realCallListener.onHeaders(metadata);
            ClientCall.class.getMethod("start", Listener.class, Metadata.class)),
    delayedClientCall.request(1);
import java.util.concurrent.atomic.AtomicReference;
    delayedClientCall.start(listener, new Metadata());
import org.junit.runners.JUnit4;
    ArgumentCaptor<Listener<Integer>> listenerCaptor = ArgumentCaptor.forClass(Listener.class);
    ArgumentCaptor<Listener<Integer>> listenerCaptor = ArgumentCaptor.forClass(Listener.class);
    Runnable r = delayedClientCall.setCall(new SimpleForwardingClientCall<String, Integer>(
    verify(mockRealCall, never()).request(1);
      @Override public void start(Listener<Integer> listener, Metadata metadata) {
        ClientCall.class,

import static org.mockito.Mockito.never;
      }
    Runnable r = delayedClientCall.setCall(mockRealCall);
import io.grpc.ForwardingTestUtil;
}
    });
import static org.mockito.Mockito.verify;
    verify(mockRealCall).cancel(any(), any());
    realCallListener.onMessage(1);
import com.google.common.util.concurrent.MoreExecutors;
  private ClientCall.Listener<Integer> listener;
        callExecutor, fakeClock.getScheduledExecutorService(), null);
    metadata.put(Metadata.Key.of("key", Metadata.ASCII_STRING_MARSHALLER), "value");
  }
  }
    }, new Metadata());
            if (clazz.equals(String.class)) {
  @Test
    verify(listener).onClose(Status.CANCELLED, null);
 * You may obtain a copy of the License at
  }
    delayedClientCall.cancel("cancel", new StatusException(Status.CANCELLED));
    verify(mockRealCall).start(listenerCaptor.capture(), any(Metadata.class));
    @SuppressWarnings("unchecked")
import io.grpc.Status;

            return null;
    DelayedClientCall<String, Integer> delayedClientCall = new DelayedClientCall<>(
/** Tests for {@link DelayedClientCall}. */
    delayedClientCall.start(listener, new Metadata());
    verify(mockRealCall).request(1);
 * See the License for the specific language governing permissions and
    r.run();

        startContext.set(Context.current());
    verify(listener).onHeaders(metadata);
    realCallListener.onClose(Status.CANCELLED, null);
        delayedClientCall,

        callExecutor, fakeClock.getScheduledExecutorService(), null);
  @Test
    delayedClientCall.cancel("cancel", new StatusException(Status.CANCELLED));

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.DATA_LOSS);
    DelayedClientCall<String, Integer> delayedClientCall = new DelayedClientCall<>(
    verify(listener).onClose(statusCaptor.capture(), eq(trailer));
  }
  @Rule
  }
    Listener<Integer> realCallListener = listenerCaptor.getValue();
              return mock(clazz);
    assertThat(contextKey.get(readyContext.get())).isEqualTo(goldenValue);
              return "message";
    @SuppressWarnings("unchecked")
  }
    verify(mockRealCall, never()).cancel(any(), any());
  ArgumentCaptor<Status> statusCaptor;
    ArgumentCaptor<Listener<Integer>> listenerCaptor = ArgumentCaptor.forClass(Listener.class);
import io.grpc.Deadline;
          public Object get(Method method, int argPos, Class<?> clazz) {
  private void callMeMaybe(Runnable r) {
    Listener<Integer> realCallListener = listenerCaptor.getValue();
  @Captor
import org.junit.Rule;
        mockRealCall,
    verify(mockRealCall).start(listenerCaptor.capture(), any(Metadata.class));
import io.grpc.StatusException;
 * you may not use this file except in compliance with the License.
    Listener<Integer> realCallListener = listenerCaptor.getValue();
  public void allMethodsForwarded() throws Exception {
    realCallListener.onReady();
import java.lang.reflect.Modifier;
    @SuppressWarnings("unchecked")
    delayedClientCall.start(new ClientCall.Listener<Integer>() {
  @Test

            new DelayedClientCall<>(callExecutor, fakeClock.getScheduledExecutorService(), null));
        listener.onReady(); // Delayed until call finishes draining
import java.lang.reflect.Method;
            }
      @Override public void onReady() {
    verify(mockRealCall).request(1);
    ForwardingTestUtil.testMethodsForwarded(
    assertThat(r).isNotNull();
    Runnable r = delayedClientCall.setCall(mockRealCall);
    delayedClientCall.request(1);
  public void listenerEventsPropagated() {

    assertThat(r).isNull();
        new DelayedClientCall<>(callExecutor, fakeClock.getScheduledExecutorService(), null);
    r.run();
        new ForwardingTestUtil.ArgumentProvider() {
        Context.current().withValue(contextKey, goldenValue).call(() ->
    if (r != null) {
    DelayedClientCall<String, Integer> delayedClientCall =
            }
    Runnable r = delayedClientCall.setCall(mockRealCall);
    assertThat(r).isNotNull();
  private ClientCall<String, Integer> mockRealCall;
import io.grpc.Context;
  @Test
import org.junit.Test;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Metadata;
  }
        assertThat(readyContext.get()).isNull();
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoRule;
 * limitations under the License.
    DelayedClientCall<String, Integer> delayedClientCall = new DelayedClientCall<>(
      r.run();
        });
    verify(mockRealCall).start(listenerCaptor.capture(), any(Metadata.class));
import io.grpc.ClientCall;
    Listener<Integer> realCallListener = listenerCaptor.getValue();
import org.mockito.Captor;
            if (!Modifier.isFinal(clazz.getModifiers())) {
  public void setCallThenStart() {
    verify(listener).onMessage(3);
  @Mock
    verify(listener).onMessage(1);
  }
    Context.Key<Object> contextKey = Context.key("foo");
    verify(mockRealCall).start(listenerCaptor.capture(), any(Metadata.class));
    realCallListener.onMessage(1);
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
 */
  public void cancelThenSetCall() {
  @SuppressWarnings("unchecked")
    // start() must be called before setCall() returns (not in runnable), to ensure the in-use
    @SuppressWarnings("unchecked")
    assertThat(contextKey.get(startContext.get())).isEqualTo(goldenValue);
    delayedClientCall.request(1);
    Object goldenValue = new Object();
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.internal;
 *
    r.run();
    DelayedClientCall<String, Integer> delayedClientCall = new DelayedClientCall<>(
        readyContext.set(Context.current());
      }
    verify(listener).onMessage(1);

import static java.util.concurrent.TimeUnit.SECONDS;
    callMeMaybe(delayedClientCall.setCall(mockRealCall));
    callMeMaybe(delayedClientCall.setCall(mockRealCall));
  }
import org.mockito.junit.MockitoJUnit;
  public final MockitoRule mockitoRule = MockitoJUnit.rule();
    DelayedClientCall<String, Integer> delayedClientCall =
    delayedClientCall.start(listener, new Metadata());

    }
import static com.google.common.truth.Truth.assertThat;

/*
    verify(listener).onClose(any(), any());
