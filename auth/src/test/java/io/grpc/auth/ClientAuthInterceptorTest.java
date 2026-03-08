    Assert.assertArrayEquals(new String[]{"token3", "token4"},
  @Mock
import org.mockito.junit.MockitoJUnit;
  public final MockitoRule mocks = MockitoJUnit.rule();
    };
    interceptedCall.cancel("Cancel for test", null);
  @Test
  }

 * You may obtain a copy of the License at
  /** Set up for test. */


/**
 * Copyright 2015 The gRPC Authors

    final OAuth2Credentials oAuth2Credentials = new OAuth2Credentials() {
    doReturn("example.com:123").when(channel).authority();
        interceptor.interceptCall(descriptor, CallOptions.DEFAULT, channel);
    private ClientCall.Listener<Integer> responseListener;
    public void sendMessage(String message) {
    final AccessToken token = new AccessToken("allyourbase", new Date(Long.MAX_VALUE));
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
import static org.mockito.ArgumentMatchers.any;
 *
 */
    assertNull(call.responseListener);
 *
    descriptor = MethodDescriptor.<String, Integer>newBuilder()
    assertEquals(headers, call.headers);
    assertNull(call.headers);
    interceptedCall = interceptor.interceptCall(descriptor, CallOptions.DEFAULT, channel);
    values.put("Extra-Authorization", "token4");
        .setResponseMarshaller(intMarshaller)
import java.io.IOException;


  }
    public void halfClose() {

import com.google.auth.oauth2.AccessToken;
import static org.mockito.ArgumentMatchers.isA;
    when(credentials.getRequestMetadata(any(URI.class))).thenThrow(new IOException("Broken"));
    ClientCall<String, Integer> interceptedCall =
  @Mock
        .build();
    }

  private static final Metadata.Key<String> AUTHORIZATION = Metadata.Key.of("Authorization",
    verify(credentials).getRequestMetadata(URI.create("https://example.com:123/a.service"));
import io.grpc.MethodDescriptor;
@Deprecated
  @Test
    public void cancel(String message, Throwable cause) {
import io.grpc.Status;
        Iterables.toArray(extraAuthorization, String.class));
import org.mockito.Mockito;
    @Override
import org.junit.Rule;
  @Before
    @Override
 * you may not use this file except in compliance with the License.
    when(channel.newCall(same(descriptor), any(CallOptions.class))).thenReturn(call);
    interceptedCall.cancel("Cancel for test", null);
 * distributed under the License is distributed on an "AS IS" BASIS,
    ClientCall<String, Integer> interceptedCall;

import static org.mockito.Mockito.when;
 * limitations under the License.
 * See the License for the specific language governing permissions and
        Iterables.toArray(authorization, String.class));

    interceptor = new ClientAuthInterceptor(oAuth2Credentials, executor);

    public void request(int numMessages) {
  Credentials credentials;
    doReturn("localhost:443").when(channel).authority();
 *
import org.mockito.ArgumentCaptor;
    Assert.assertNull(headers.getAll(AUTHORIZATION));
    Assert.assertNotNull(statusCaptor.getValue().getCause());
import com.google.common.collect.LinkedListMultimap;
  }
  @Test
        .setRequestMarshaller(stringMarshaller)
    Iterable<String> extraAuthorization = headers.getAll(EXTRA_AUTHORIZATION);
import io.grpc.CallOptions;
    }
import org.junit.Test;
import com.google.auth.oauth2.OAuth2Credentials;

    Metadata headers = new Metadata();
    assertEquals(listener, call.responseListener);
import com.google.common.collect.ListMultimap;
  private final Executor executor = MoreExecutors.directExecutor();
      @Override
import io.grpc.MethodDescriptor.Marshaller;
    Iterable<String> authorization = headers.getAll(AUTHORIZATION);
      this.responseListener = responseListener;
import org.junit.Before;
import io.grpc.Channel;
  @Mock

import org.mockito.junit.MockitoRule;
  ClientAuthInterceptor interceptor;

 */
      }
    values.put("Authorization", "token2");
}

import org.junit.runner.RunWith;
    assertEquals(headers, call.headers);

 * Unless required by applicable law or agreed to in writing, software
import org.mockito.Mock;
 * Tests for {@link ClientAuthInterceptor}.
  @Rule
    public void start(ClientCall.Listener<Integer> responseListener, Metadata headers) {
    interceptor = new ClientAuthInterceptor(credentials, executor);
import io.grpc.ClientCall;

    interceptedCall = interceptor.interceptCall(descriptor, CallOptions.DEFAULT, channel);




 *     http://www.apache.org/licenses/LICENSE-2.0
  Marshaller<String> stringMarshaller;
public class ClientAuthInterceptorTest {
    }
import java.net.URI;
    ClientCall<String, Integer> interceptedCall =
  }
    interceptedCall.start(listener, headers);
    interceptedCall.start(listener, headers);
    ClientCall<String, Integer> interceptedCall =


  public void verifyServiceUri() throws IOException {


    values.put("Extra-Authorization", "token3");
    Metadata headers = new Metadata();
    interceptedCall.start(listener, headers);
    doReturn("example.com:443").when(channel).authority();
    private Metadata headers;
    @Override
import com.google.common.collect.Multimaps;
import java.util.concurrent.Executor;
      this.headers = headers;
import static org.junit.Assert.assertNull;
        .setType(MethodDescriptor.MethodType.UNKNOWN)
  @Test
    }
  Marshaller<Integer> intMarshaller;
import io.grpc.Metadata;
package io.grpc.auth;
  private static final Metadata.Key<String> EXTRA_AUTHORIZATION = Metadata.Key.of(
        return token;
  @Mock

  }
import static org.mockito.ArgumentMatchers.same;
import org.junit.runners.JUnit4;
    Assert.assertArrayEquals(new String[]{"Bearer allyourbase"},

import com.google.common.collect.Iterables;
    }
  }

    @Override
/*
@RunWith(JUnit4.class)
    Metadata headers = new Metadata();
        interceptor.interceptCall(descriptor, CallOptions.DEFAULT, channel);
import org.junit.Assert;
  Channel channel;
    Assert.assertArrayEquals(new String[]{"token1", "token2"},
  public void testCopyCredentialToHeaders() throws IOException {
  MethodDescriptor<String, Integer> descriptor;
    ListMultimap<String, String> values = LinkedListMultimap.create();
  ClientCallRecorder call = new ClientCallRecorder();
  public void startUp() {
import com.google.auth.Credentials;
        interceptor.interceptCall(descriptor, CallOptions.DEFAULT, channel);
      Metadata.ASCII_STRING_MARSHALLER);
 * Licensed under the Apache License, Version 2.0 (the "License");
      public AccessToken refreshAccessToken() throws IOException {
      "Extra-Authorization", Metadata.ASCII_STRING_MARSHALLER);
  @Mock
import static org.junit.Assert.assertEquals;
    verify(credentials).getRequestMetadata(URI.create("https://example.com/a.service"));
    Mockito.verify(listener).onClose(statusCaptor.capture(), isA(Metadata.class));
  public void testCredentialsThrows() throws IOException {
    interceptedCall.start(listener, new Metadata());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    values.put("Authorization", "token1");
    when(credentials.getRequestMetadata(any(URI.class))).thenReturn(Multimaps.asMap(values));
import static org.mockito.Mockito.doReturn;

    interceptedCall.start(listener, new Metadata());
  ClientCall.Listener<Integer> listener;
  private static final class ClientCallRecorder extends ClientCall<String, Integer> {
import static org.mockito.Mockito.verify;
        .setFullMethodName("a.service/method")
    Assert.assertEquals(Status.Code.UNAUTHENTICATED, statusCaptor.getValue().getCode());
    Iterable<String> authorization = headers.getAll(AUTHORIZATION);

  public void testWithOAuth2Credential() {
    assertEquals(listener, call.responseListener);
    @Override
import com.google.common.util.concurrent.MoreExecutors;
        Iterables.toArray(authorization, String.class));
import java.util.Date;
