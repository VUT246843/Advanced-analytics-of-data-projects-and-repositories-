
 */
import static org.mockito.Mockito.when;
  @SuppressWarnings("unchecked")
        .build();
        any(Channel.class));
    doReturn(returnedCall).when(channel).newCall(method, CallOptions.DEFAULT);
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.Before;
}
import io.grpc.CallOptions;
import io.grpc.MethodDescriptor.MethodType;
    ClientCall<?, ?> clientCall = conditionalClientInterceptor.interceptCall(method,
  public void predicateTrue() {
import io.grpc.ClientInterceptor;
import org.junit.runners.JUnit4;
        .setFullMethodName("service/method")
        .setRequestMarshaller(mock(MethodDescriptor.Marshaller.class))
import static com.google.common.truth.Truth.assertThat;
        delegate, predicate);
import org.junit.runner.RunWith;
 * limitations under the License.
    verify(delegate, never()).interceptCall(any(MethodDescriptor.class), any(CallOptions.class),
    doReturn(returnedCall).when(delegate).interceptCall(method, CallOptions.DEFAULT, channel);
import static org.mockito.Mockito.mock;
@RunWith(JUnit4.class)
    when(predicate.test(any(MethodDescriptor.class), any(CallOptions.class))).thenReturn(true);
  }
  private MethodDescriptor<?, ?> method;
import static org.mockito.ArgumentMatchers.any;
package io.grpc.gcp.observability.interceptors;
  @Test
  public void predicateFalse() {
    method = MethodDescriptor.newBuilder().setType(MethodType.UNARY)
  public void setUp() throws Exception {
  @Mock private ClientInterceptor delegate;
import org.junit.Rule;
import java.util.function.BiPredicate;
 *
 * Unless required by applicable law or agreed to in writing, software
    assertThat(clientCall).isSameInstanceAs(returnedCall);

  }
/*

import org.junit.Test;
import io.grpc.ClientCall;
        .setResponseMarshaller(mock(MethodDescriptor.Marshaller.class))


  @Mock private ClientCall<?, ?> returnedCall;
        CallOptions.DEFAULT, channel);
  @Mock private Channel channel;
  @SuppressWarnings("unchecked")
    conditionalClientInterceptor = new ConditionalClientInterceptor(
  @Test
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
 * you may not use this file except in compliance with the License.
  @SuppressWarnings("unchecked")
 * Tests for {@link ConditionalClientInterceptor}.
/**
  private ConditionalClientInterceptor conditionalClientInterceptor;
    assertThat(clientCall).isSameInstanceAs(returnedCall);
 * Copyright 2022 The gRPC Authors
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and


import io.grpc.MethodDescriptor;
    verify(channel, never()).newCall(any(MethodDescriptor.class), any(CallOptions.class));

import static org.mockito.Mockito.doReturn;
    when(predicate.test(any(MethodDescriptor.class), any(CallOptions.class))).thenReturn(false);
 *
  }
public class ConditionalClientInterceptorTest {
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import org.mockito.junit.MockitoJUnit;
  @Mock private BiPredicate<MethodDescriptor<?, ?>, CallOptions> predicate;
import io.grpc.Channel;
    ClientCall<?, ?> clientCall = conditionalClientInterceptor.interceptCall(method,
  @Before
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.mockito.Mock;
        CallOptions.DEFAULT, channel);
 *
import org.mockito.junit.MockitoRule;
