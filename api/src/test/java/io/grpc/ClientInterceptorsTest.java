   */
  }
import static org.mockito.Mockito.verifyNoMoreInteractions;
  public void channelAndInterceptorCalled() {
    interceptedCall.start(listener, new Metadata());
      requests.add(numMessages);

      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
            }, headers);
      }
  }
    assertSame(call, intercepted.newCall(method, callOptions));
    ClientInterceptor interceptor1 = new ClientInterceptor() {

              @Override
    ClientInterceptor interceptor2 = new ClientInterceptor() {
    verify(channel, times(2)).newCall(same(method), same(callOptions));
    @Override
          MethodDescriptor<ReqT, RespT> method,
    // interceptor.
          Channel next) {
          Channel next) {
          CallOptions callOptions,
    private List<Integer> requests = new ArrayList<>();
  public void noop() {
          }
    verifyNoMoreInteractions(channel, interceptor);
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(

        CallOptions callOptions, Channel next) {
import org.junit.Test;
    // Should not throw, even on bad input
          Channel next) {
          CallOptions callOptions,
  }

import java.util.ArrayList;
    intercepted.newCall(method, initialCallOptions);

        }));
            super.start(responseListener, headers);
    verify(interceptor).interceptCall(same(method), passedOptions.capture(), isA(Channel.class));
  }
      started = true;
              throws Exception {
    when(channel.authority()).thenReturn("auth");
            ArgumentMatchers.<MethodDescriptor<String, Integer>>any(), any(CallOptions.class)))
      checkNotDone();
    assertSame(call, intercepted.newCall(method, CallOptions.DEFAULT));
    assertEquals("abcd", call.headers.get(credKey));
      @Override
    // Capture the underlying call listener that will receive headers from the transport.
    };
import static org.mockito.ArgumentMatchers.any;
    final CallOptions newCallOptions = initialCallOptions.withDeadlineAfter(300, NANOSECONDS);
      }
          CallOptions callOptions,
      @Override
          public void start(ClientCall.Listener<RespT> responseListener, Metadata headers) {

      @Override
        return new SimpleForwardingClientCall<ReqT, RespT>(call) { };
  @Test(expected = NullPointerException.class)
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
import static org.mockito.ArgumentMatchers.same;
  }

      checkNotDone();
      @Override
  }
    public void start(ClientCall.Listener<Integer> listener, Metadata headers) {
    verify(interceptor)
    // start() on the intercepted call will eventually reach the call created by the real channel

    final Metadata.Key<String> credKey = Metadata.Key.of("Cred", Metadata.ASCII_STRING_MARSHALLER);
    ClientInterceptor interceptor = new ClientInterceptor() {
  @Mock
 *
  @Test(expected = NullPointerException.class)
    verify(interceptor, times(2))
    final Exception error = new Exception("emulated error");
      }
    interceptedCall.request(1);
                examinedHeaders.add(headers);
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor1, interceptor2);
 *     http://www.apache.org/licenses/LICENSE-2.0
    final List<String> order = new ArrayList<>();
    noop.cancel("Cancel for test", null);
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
  private static class BaseClientCall extends ClientCall<String, Integer> {
      public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(
    interceptedCall.start(listener, headers);
    assertSame(error, captor.getValue().getCause());
  @Test

  @Test
import org.mockito.Mock;
          MethodDescriptor<ReqT, RespT> method,
    noop.sendMessage(null);
        ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
import org.junit.Before;
    channel = new Channel() {
    noop.request(-1);
import static org.mockito.Mockito.when;
      @Override
    verify(channel, times(2)).newCall(same(method), same(CallOptions.DEFAULT));
        return next.newCall(method, callOptions);
        order.add("i1");
      public String authority() {
      }
import io.grpc.testing.TestMethodDescriptors;
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
          Channel next) {
    verifyNoMoreInteractions(channel);
    assertSame(listener, call.listener);
import static org.junit.Assert.assertEquals;
    assertThat(examinedHeaders).contains(inboundHeaders);
    @Override
    public void halfClose() {
    ClientInterceptor interceptor = new ClientInterceptor() {
      }
        throw new IllegalStateException("no more methods should be called");

        ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
    }
    interceptedCall.halfClose();
import java.util.List;
    assertSame(call, intercepted.newCall(method, callOptions));
      checkStarted();
          @Override
            return next.newCall(method, newCallOptions);



    assertSame(call, intercepted.newCall(method, CallOptions.DEFAULT));
      }
    ClientCall<Void, Void> interceptedCall = intercepted.newCall(method, CallOptions.DEFAULT);
    // Simulate that a headers arrives on the underlying call listener.
      @Override
    assertTrue(call.halfClosed);
        throw new IllegalStateException("should have called start");
 * Unless required by applicable law or agreed to in writing, software
    @Override
    private boolean done;
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
        assertSame(call, next.newCall(method, callOptions));
import static org.mockito.AdditionalAnswers.delegatesTo;

    assertThat(call.requests).containsExactly(1);
  }
      if (!started) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      @Override
      @SuppressWarnings("unchecked")
          MethodDescriptor<ReqT, RespT> method,

import org.mockito.junit.MockitoJUnit;
        order.add("i1");
    assertEquals("auth", intercepted.authority());
  public void npeForNullChannel() {
        order.add("i2");
        };
    private Metadata headers;
    interceptedCall.halfClose();
      @Override
      @Override
import static org.mockito.Mockito.times;
    assertSame(call, intercepted.newCall(method, callOptions));
  }
import org.mockito.ArgumentMatchers;
          MethodDescriptor<ReqT, RespT> method,
  @Rule

    ClientCall<?, ?> noop = ((CheckedForwardingClientCall<?, ?>)interceptedCall).delegate();
    assertNotSame(call, interceptedCall);
    @Override
package io.grpc;
    };
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    call.listener.onHeaders(inboundHeaders);
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method,
    private List<String> messages = new ArrayList<>();
  }

      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(

    ClientInterceptors.intercept(channel, (ClientInterceptor) null);
    @Override
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
          CallOptions callOptions,
          MethodDescriptor<ReqT, RespT> method,
    ClientCall<Void, Void> interceptedCall = intercepted.newCall(method, CallOptions.DEFAULT);
          Channel next) {
    CallOptions.Key<String> customOption = CallOptions.Key.create("custom");
    noop.start(null, null);
    }
    Metadata inboundHeaders = new Metadata();
          MethodDescriptor<ReqT, RespT> method,
  private Channel channel;
      }

    interceptedCall.start(listener, new Metadata());
        .thenReturn(call);
    CallOptions callOptions = CallOptions.DEFAULT;
          Channel next) {
  public final MockitoRule mocks = MockitoJUnit.rule();
  public void npeForNullInterceptor() {
    verify(listener).onClose(captor.capture(), any(Metadata.class));

        };
import io.grpc.ClientInterceptors.CheckedForwardingClientCall;
              public void onHeaders(Metadata headers) {
  @Test
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);

  @Test
                super.onHeaders(headers);
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
import org.junit.runner.RunWith;
    }
  public void callOptions() {
    }
    ClientInterceptors.intercept(null, Arrays.<ClientInterceptor>asList());
        .interceptCall(same(method), same(callOptions), ArgumentMatchers.<Channel>any());
    ClientCall.Listener<Void> listener = mock(ClientCall.Listener.class);
      @Override
  }
/** Unit tests for {@link ClientInterceptors}. */
      checkNotDone();
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    @SuppressWarnings("unchecked")
        return new CheckedForwardingClientCall<ReqT, RespT>(call) {
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
    when(channel.newCall(
        order.add("i2");
    private void checkStarted() {
        return next.newCall(method, callOptions);
    public void request(int numMessages) {
 * You may obtain a copy of the License at
/*
              CallOptions callOptions,
    verify(channel).newCall(same(method), same(newCallOptions));
    };
  @Before public void setUp() {
    channel = new Channel() {
    public void cancel(String message, Throwable cause) {
    // The headers passed to the real channel call will contain the information inserted by the
    ClientCall<Void, Void> interceptedCall = intercepted.newCall(method, CallOptions.DEFAULT);
          Channel next) {
 * See the License for the specific language governing permissions and
      @Override
          }
    };
  @Test

        order.add("channel");
        return new SimpleForwardingClientCall<ReqT, RespT>(call) {
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
    ClientCall.Listener<Void> listener = mock(ClientCall.Listener.class);
      this.headers = headers;
      @SuppressWarnings("unchecked")
  public void orderedForward() {
    };
    interceptedCall.start(listener, new Metadata());
    ClientInterceptor interceptor2 = new ClientInterceptor() {
      }
  public void exceptionInStart() {


  public void ordered() {

    call.done = true;
    ClientInterceptor interceptor =
 * distributed under the License is distributed on an "AS IS" BASIS,
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
    assertSame(listener, call.listener);
        order.add("channel");
      }
    @Override
          MethodDescriptor<ReqT, RespT> method,
        return null;
          }
   * Sets up mocks.
 *

import static org.mockito.ArgumentMatchers.isA;
      @Override
          MethodDescriptor<ReqT, RespT> method,
    ClientInterceptor interceptor1 = new ClientInterceptor() {
    assertEquals(Arrays.asList("i1", "i2", "channel"), order);
@RunWith(JUnit4.class)

    ClientInterceptor interceptor = new ClientInterceptor() {
    interceptedCall.sendMessage(null /*request*/);
    ClientCall.Listener<Void> listener = mock(ClientCall.Listener.class);
    };
  @Test
    assertEquals(Arrays.asList("i2", "i1", "channel"), order);
        return next.newCall(method, callOptions);
      }

      }
    };
    verifyNoMoreInteractions(channel, interceptor);
    ClientInterceptor interceptor =
    interceptedCall.request(1);
    final List<Metadata> examinedHeaders = new ArrayList<>();
          @Override
    Metadata headers = new Metadata();
import static org.junit.Assert.assertSame;
      public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(
    verify(channel).newCall(same(method), same(callOptions));
        return (ClientCall<ReqT, RespT>) call;
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
 */
            super.start(new SimpleForwardingClientCallListener<RespT>(responseListener) {
          CallOptions callOptions,

  }
      messages.add(message);
    assertSame(channel, ClientInterceptors.intercept(channel, Arrays.<ClientInterceptor>asList()));
  }
    ArgumentCaptor<CallOptions> passedOptions = ArgumentCaptor.forClass(CallOptions.class);
          public void start(ClientCall.Listener<RespT> responseListener, Metadata headers) {
          Channel next) {
        ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
  }
      checkStarted();
        // Calling next twice is permitted, although should only rarely be useful.
    assertSame(headers, call.headers);
          Channel next) {
 * Copyright 2014 The gRPC Authors
          @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  @Test
        return new SimpleForwardingClientCall<ReqT, RespT>(call) {
            throw error;
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      }
      public String authority() {
      checkStarted();
  private final MethodDescriptor<Void, Void> method = TestMethodDescriptors.voidMethod();
            headers.put(credKey, "abcd");
    assertSame("value", passedOptions.getValue().getOption(customOption));
    private void checkNotDone() {
import org.mockito.junit.MockitoRule;
    noop.halfClose();
  public void authorityIsDelegated() {
  }
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      this.listener = listener;
    CallOptions callOptions = CallOptions.DEFAULT.withOption(customOption, "value");
          CallOptions callOptions,
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
          CallOptions callOptions,
  private BaseClientCall call = new BaseClientCall();
  /**
        .interceptCall(same(method), same(initialCallOptions), ArgumentMatchers.<Channel>any());
    // Make sure nothing bad happens after the exception.
    assertNotSame(call, interceptedCall);
  public void npeForNullInterceptorList() {

      @Override
    @SuppressWarnings("unchecked")
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
          protected void checkedStart(ClientCall.Listener<RespT> responseListener, Metadata headers)
    ClientCall.Listener<Void> listener = mock(ClientCall.Listener.class);
import java.util.Arrays;
    };
import static org.mockito.Mockito.verify;

    // Second call

          }
import static org.junit.Assert.assertTrue;
          CallOptions callOptions,
 * you may not use this file except in compliance with the License.
        ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
    assertSame(call, intercepted.newCall(method, CallOptions.DEFAULT));
        mock(ClientInterceptor.class, delegatesTo(new ClientInterceptor() {
          MethodDescriptor<ReqT, RespT> method,
}
    };
  }
          CallOptions callOptions,
      checkNotDone();
import static java.util.concurrent.TimeUnit.NANOSECONDS;
        return next.newCall(method, callOptions);
          @Override
    }
      this.halfClosed = true;
    assertThat(call.messages).containsExactly((String) null);
      @Override
          Channel next) {
    };

    };
    @SuppressWarnings("unchecked")

      return next.newCall(method, callOptions);
          CallOptions callOptions,
    verify(channel).newCall(same(method), same(callOptions));

  @Test
    }
import org.junit.Rule;
    ClientInterceptor interceptor = new ClientInterceptor() {
    interceptedCall.sendMessage(null /*request*/);
  @Test
  }
    ClientInterceptor interceptor = new ClientInterceptor() {

import static org.junit.Assert.assertFalse;
              MethodDescriptor<ReqT, RespT> method,
  private static class NoopInterceptor implements ClientInterceptor {

  public void customOptionAccessible() {

    private ClientCall.Listener<Integer> listener;
        return next.newCall(method, callOptions);
  public void callNextTwice() {
    }
 *
    ClientCall<Void, Void> interceptedCall = intercepted.newCall(method, CallOptions.DEFAULT);
    Channel intercepted = ClientInterceptors.interceptForward(channel, interceptor1, interceptor2);
      }
  public void examineInboundHeaders() {
import org.mockito.ArgumentCaptor;
    ClientInterceptor interceptor =
            // delegate().start will not be called
        return (ClientCall<ReqT, RespT>) call;
    private boolean started;
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      }
    assertNotSame(initialCallOptions, newCallOptions);
        mock(ClientInterceptor.class, delegatesTo(new NoopInterceptor()));
    @SuppressWarnings("unchecked")

    final List<String> order = new ArrayList<>();
  @Test
    verify(interceptor)
  }
        mock(ClientInterceptor.class, delegatesTo(new NoopInterceptor()));
    // First call
        .interceptCall(same(method), same(callOptions), ArgumentMatchers.<Channel>any());
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
  }
public class ClientInterceptorsTest {
    Channel intercepted = ClientInterceptors.intercept(channel, interceptor);
      }
    public void sendMessage(String message) {
  @Test
      checkNotDone();
      if (done) {
    assertFalse(noop.isReady());
    ClientInterceptor interceptor = new ClientInterceptor() {
  @Test
        };
import static org.mockito.Mockito.mock;
import org.junit.runners.JUnit4;
  @Test(expected = NullPointerException.class)
        return next.newCall(method, callOptions);
              }
import static com.google.common.truth.Truth.assertThat;
          public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
  public void addOutboundHeaders() {
      }

    ClientInterceptors.intercept(channel, (List<ClientInterceptor>) null);

    final CallOptions initialCallOptions = CallOptions.DEFAULT.withDeadlineAfter(100, NANOSECONDS);
              Channel next) {
  public void normalCall() {
    };
 * limitations under the License.
          MethodDescriptor<ReqT, RespT> method,
import static org.junit.Assert.assertNotSame;
    private boolean halfClosed;
        return null;
