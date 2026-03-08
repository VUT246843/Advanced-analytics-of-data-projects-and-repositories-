    callOptions = callOptions.withCallCredentials(new FakeCallCredentials(creds2Key, creds2Value));
    assertSame(method, info.getMethodDescriptor());
        return null;
    when(mockTransport.getAttributes()).thenReturn(Attributes.EMPTY);
        method, origHeaders, callOptions, tracers);
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    ClientStream stream = transport.newStream(
    assertSame(mockStream, stream);

  @Test
 * limitations under the License.
        any(CallCredentials.MetadataApplier.class));
    ArgumentCaptor<RequestInfo> infoCaptor = ArgumentCaptor.forClass(RequestInfo.class);
import org.junit.runners.JUnit4;
      }).when(mockCreds).applyRequestMetadata(any(RequestInfo.class),
        }
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    transport.newStream(
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
  public void applyMetadata_inline() {
    when(mockTransport.getAttributes()).thenReturn(transportAttrs);
        instanceof FailingClientStream);
    ClientTransportFactory transportFactory = new CallCredentialsApplyingTransportFactory(
  public void parameterPropagation_overrideByCallOptions() {
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    when(mockTransport.getAttributes()).thenReturn(Attributes.EMPTY);
/**
    verify(mockCreds).applyRequestMetadata(any(RequestInfo.class),

import org.mockito.junit.MockitoJUnit;

  public void delayedShutdown_shutdownThenApplyThenShutdownNow() {
import io.grpc.CallOptions;

  @Test
    Attributes transportAttrs = Attributes.newBuilder()
import static org.mockito.Mockito.doThrow;
  public void parameterPropagation_base() {
            .set(ATTR_KEY, ATTR_VALUE)
        instanceof FailingClientStream);
  @Test
  private static final String ATTR_VALUE = "somevalue";
import io.grpc.MethodDescriptor;

        tracers);
    verify(mockTransport).shutdown(Status.UNAVAILABLE);
        mockTransportFactory, new FakeCallCredentials(CREDS_KEY, CREDS_VALUE), mockExecutor);
    assertEquals(ORIG_HEADER_VALUE, origHeaders.get(ORIG_HEADER_KEY));
        ArgumentMatchers.<ClientStreamTracer[]>any());

public class CallCredentialsApplyingTest {
  @Mock
    applierCaptor.getValue().apply(headers);

    verify(mockTransport).shutdown(Status.UNAVAILABLE);
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    verify(mockCreds).applyRequestMetadata(
 */
    transport.shutdown(Status.UNAVAILABLE);
    headers.put(CREDS_KEY, CREDS_VALUE);
  }
    verify(mockTransportFactory).newClientTransport(address, clientTransportOptions, channelLogger);
    transport.newStream(method, origHeaders, callOptions, tracers);
    verify(mockCreds).applyRequestMetadata(any(RequestInfo.class),
    assertSame(transportAttrs, info.getTransportAttrs());
    origHeaders.put(ORIG_HEADER_KEY, ORIG_HEADER_VALUE);
    verify(mockTransport, never()).newStream(
            callOptions.withAuthority("calloptions-authority").withExecutor(anotherExecutor),
            method, origHeaders,

        mockTransportFactory, new FakeCallCredentials(CREDS_KEY, CREDS_VALUE), mockExecutor);
    applierCaptor.getAllValues().get(1).apply(headers);
  @Test
  private CallCredentials mockCreds;
  @Test
  private Executor mockExecutor;
  public void fail_delayed() {
  @Rule
    verify(mockTransport).shutdownNow(Status.UNAVAILABLE);

        method, origHeaders, callOptions, tracers);
    RequestInfo info = infoCaptor.getValue();
  }
  public void delayedShutdown_shutdownMulti() {
import java.util.concurrent.Executor;
        transportFactory.newClientTransport(address, clientTransportOptions, channelLogger);
    assertEquals("calloptions-authority", info.getAuthority());
import org.mockito.stubbing.Answer;
    FailingClientStream stream = (FailingClientStream) transport.newStream(
    transport.shutdownNow(Status.UNAVAILABLE);

    FailingClientStream stream = (FailingClientStream) transport.newStream(
    }).when(mockCreds).applyRequestMetadata(any(RequestInfo.class),
    verify(mockTransport, never()).shutdown(Status.UNAVAILABLE);
          return null;
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    transport.shutdown(Status.UNAVAILABLE);
    RequestInfo info = infoCaptor.getValue();
      public Void answer(InvocationOnMock invocation) throws Throwable {
  }
  private static final Attributes.Key<String> ATTR_KEY = Attributes.Key.create("somekey");
  private final ClientTransportFactory.ClientTransportOptions clientTransportOptions =
        ArgumentCaptor.forClass(CallCredentials.MetadataApplier.class);
  @Mock
  private static final String AUTHORITY = "testauthority";
    assertEquals(ORIG_HEADER_VALUE, origHeaders.get(ORIG_HEADER_KEY));
        public Void answer(InvocationOnMock invocation) throws Throwable {
        same(mockExecutor), applierCaptor.capture());
  @Mock
    assertSame(AUTHORITY, info.getAuthority());
        instanceof FailingClientStream);
  }
import static org.junit.Assert.assertTrue;
  }
    verify(mockTransport, never()).newStream(
    Metadata headers = new Metadata();
            any(io.grpc.CallCredentials.MetadataApplier.class));
    Status error = Status.UNAVAILABLE.withDescription("channel not secure for creds");
        instanceof FailingClientStream);

    ClientStream stream = transport.newStream(

    transport = (ForwardingConnectionClientTransport)
    doAnswer(new Answer<Void>() {
    verify(mockCreds).applyRequestMetadata(

import io.grpc.ChannelLogger;
  }
    assertEquals(ORIG_HEADER_VALUE, origHeaders.get(ORIG_HEADER_KEY));

    transport.shutdownNow(Status.ABORTED);
import static com.google.common.truth.Truth.assertThat;
        mockTransportFactory, null, mockExecutor);
    assertSame(mockStream, stream);
  private ConnectionClientTransport mockTransport;
        Metadata.Key.of("test-creds2", Metadata.ASCII_STRING_MARSHALLER);
    verify(mockTransport, never()).shutdown(any(Status.class));
    assertSame(ex, stream.getError().getCause());
              (CallCredentials.MetadataApplier) invocation.getArguments()[2];
import org.mockito.junit.MockitoRule;
    assertSame(method, info.getMethodDescriptor());
        instanceof FailingClientStream);
    transport.newStream(method, origHeaders, callOptions, tracers);
    transport.newStream(method, origHeaders, callOptions, tracers);

        method, origHeaders, callOptions, tracers);
    when(mockTransport.getAttributes()).thenReturn(transportAttrs);
    verify(mockTransport, never()).shutdownNow(any(Status.class));
          .setAuthority(AUTHORITY)
@RunWith(JUnit4.class)
    ClientTransportFactory transportFactory = new CallCredentialsApplyingTransportFactory(

    verify(mockCreds).applyRequestMetadata(infoCaptor.capture(), same(mockExecutor),
        CallCredentials.MetadataApplier applier =
  public void applyMetadata_delayed() {
    transport.shutdown(Status.UNAVAILABLE);
    ClientStream stream = transport.newStream(
    Executor anotherExecutor = mock(Executor.class);
  public void justChannelCreds() {


  @Test
  };
    verify(mockTransport).shutdownNow(Status.ABORTED);
 * CallCredentialsApplyingTransportFactory} and {@link MetadataApplierImpl}.
    verify(mockTransport).shutdown(Status.UNAVAILABLE);
 * you may not use this file except in compliance with the License.
  }

    assertSame(SecurityLevel.INTEGRITY, info.getSecurityLevel());
  }
    verify(mockTransport).newStream(method, origHeaders, callOptions, tracers);
    doAnswer(new Answer<Void>() {
    headers.put(CREDS_KEY, CREDS_VALUE);


  }
    verify(mockTransport).newStream(method, origHeaders, callOptions, tracers);

        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    FailingClientStream stream = (FailingClientStream) transport.newStream(
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
        .build();
    verify(mockTransport).shutdown(Status.UNAVAILABLE);

    Metadata.Key<String> creds2Key =
  private ForwardingConnectionClientTransport transport;
 * See the License for the specific language governing permissions and
    assertEquals(Status.Code.UNAUTHENTICATED, stream.getError().getCode());
  @Test
  @Mock
  private static final String CREDS_VALUE = "some credentials";
  private final Metadata origHeaders = new Metadata();
    verify(mockCreds).applyRequestMetadata(any(RequestInfo.class),

    when(mockTransportFactory.newClientTransport(address, clientTransportOptions, channelLogger))
  @Mock
    Metadata headers = new Metadata();
import static org.junit.Assert.assertEquals;
  }
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    Attributes transportAttrs = Attributes.newBuilder()
    callOptions = callOptions.withCallCredentials(null);
 *
    assertSame(SecurityLevel.INTEGRITY, info.getSecurityLevel());
            infoCaptor.capture(), same(mockExecutor),

  @Before
    assertSame(AUTHORITY, info.getAuthority());
    when(mockTransport.getAttributes()).thenReturn(Attributes.EMPTY);
          CallCredentials.MetadataApplier applier =
  public void setUp() {
        same(mockExecutor), applierCaptor.capture());
  private static final MethodDescriptor<String, Integer> method =
    ArgumentCaptor<RequestInfo> infoCaptor = ArgumentCaptor.forClass(RequestInfo.class);
 * Unit test for {@link CallCredentials} applying functionality implemented by {@link
    transport.newStream(method, origHeaders, callOptions, tracers);
  public void fail_inline() {
import static org.mockito.Mockito.times;
        ArgumentCaptor.forClass(CallCredentials.MetadataApplier.class);
    assertEquals(CREDS_VALUE, origHeaders.get(CREDS_KEY));
    ArgumentCaptor<RequestInfo> infoCaptor = ArgumentCaptor.forClass(RequestInfo.class);
 * Unless required by applicable law or agreed to in writing, software

    applierCaptor.getValue().apply(headers);

        instanceof FailingClientStream);
            .build();
import io.grpc.ClientStreamTracer;
    DelayedStream stream = (DelayedStream) transport.newStream(
    applierCaptor.getValue().fail(error);
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    when(mockTransport.getAttributes()).thenReturn(Attributes.EMPTY);

    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
import io.grpc.CallCredentials.RequestInfo;
  }
/*
      MethodDescriptor.<String, Integer>newBuilder()
        transportFactory.newClientTransport(address, clientTransportOptions, channelLogger);
import io.grpc.Status.Code;
        new ClientTransportFactory.ClientTransportOptions()
        .thenReturn(mockStream);

    verify(mockCreds).applyRequestMetadata(infoCaptor.capture(),
    assertEquals(creds2Value, origHeaders.get(creds2Key));
import io.grpc.StringMarshaller;
    assertSame(mockStream, stream.getRealStream());
import org.junit.Test;

    final Status error = Status.NOT_FOUND.withDescription("channel not secure for creds");
    verify(mockTransport, never()).shutdown(any(Status.class));
  private ClientStream mockStream;
    verify(mockCreds, times(3)).applyRequestMetadata(any(RequestInfo.class),
  public void noCreds() {

    final RuntimeException ex = new RuntimeException();
    ArgumentCaptor<CallCredentials.MetadataApplier> applierCaptor =
    String creds2Value = "some more credentials";
 */
        ArgumentMatchers.<ClientStreamTracer[]>any());
  @Test
    ClientStream stream = transport.newStream(
  private static final ClientStreamTracer[] tracers = new ClientStreamTracer[] {

          same(mockExecutor), any(CallCredentials.MetadataApplier.class));

      Metadata.Key.of("test-creds", Metadata.ASCII_STRING_MARSHALLER);
    Executor anotherExecutor = mock(Executor.class);
    Attributes transportAttrs = Attributes.newBuilder().set(ATTR_KEY, ATTR_VALUE).build();
    assertThat(stream.getError().getDescription()).contains("Inappropriate");
  public void callOptionAndChanelCreds() {

    assertSame(error, stream.getError());
        .set(ATTR_KEY, ATTR_VALUE)
    transport.shutdownNow(Status.UNAVAILABLE);
  }
    ArgumentCaptor<CallCredentials.MetadataApplier> applierCaptor =
  private CallOptions callOptions;
  // If the creds return an error that is inappropriate to directly propagate from the control plane
    transport.shutdown(Status.UNAVAILABLE);
        .thenReturn(mockTransport);
    verify(mockTransport).shutdownNow(Status.ABORTED);
    RequestInfo info = infoCaptor.getValue();
        method, origHeaders, callOptions, tracers);

        method, origHeaders, callOptions, tracers);
  private static final String ORIG_HEADER_VALUE = "some original header value";
import static org.mockito.ArgumentMatchers.same;
import org.mockito.Mock;
    verify(mockTransport, never()).shutdown(Status.UNAVAILABLE);
    FailingClientStream failingStream = (FailingClientStream) stream.getRealStream();
    headers.put(CREDS_KEY, CREDS_VALUE);
        instanceof FailingClientStream);
            .set(ATTR_KEY, ATTR_VALUE)
    assertSame(mockStream, stream);
    transport.shutdownNow(Status.ABORTED);
  public void fail_inline_inappropriate_error() {
import io.grpc.Status;
    transport = (ForwardingConnectionClientTransport)
 *

    transport = (ForwardingConnectionClientTransport)
  @Test

  @Mock
        method, origHeaders, callOptions, tracers);
  @Test
    verify(mockTransport, never()).newStream(
            .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.INTEGRITY)
        method, origHeaders, callOptions, tracers);
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
 * distributed under the License is distributed on an "AS IS" BASIS,
          .setUserAgent(USER_AGENT);
    ArgumentCaptor<CallCredentials.MetadataApplier> applierCaptor =
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.INTEGRITY)
    assertEquals(ORIG_HEADER_VALUE, origHeaders.get(ORIG_HEADER_KEY));
  }
    assertNull(origHeaders.get(CREDS_KEY));
    callOptions = CallOptions.DEFAULT.withCallCredentials(mockCreds);
    transport.shutdown(Status.UNAVAILABLE);
        callOptions.withAuthority("calloptions-authority").withExecutor(anotherExecutor),
    verify(mockTransport, never()).newStream(
import static org.junit.Assert.assertNull;
    assertEquals(ORIG_HEADER_VALUE, origHeaders.get(ORIG_HEADER_KEY));
        ArgumentMatchers.<ClientStreamTracer[]>any());
        ArgumentMatchers.<ClientStreamTracer[]>any());
    verify(mockTransport).shutdown(Status.UNAVAILABLE);
            same(method), any(Metadata.class), any(CallOptions.class),
import io.grpc.SecurityLevel;
  private static final Metadata.Key<String> ORIG_HEADER_KEY =
          .build();
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    assertEquals(CREDS_VALUE, origHeaders.get(CREDS_KEY));
        same(mockExecutor), any(CallCredentials.MetadataApplier.class));
      Metadata.Key.of("header1", Metadata.ASCII_STRING_MARSHALLER);
    assertSame(mockStream, stream);
  @Test

  @Mock


    DelayedStream stream = (DelayedStream) transport.newStream(
    assertEquals("calloptions-authority", info.getAuthority());
    transport.shutdown(Status.UNAVAILABLE);
        @Override
            (CallCredentials.MetadataApplier) invocation.getArguments()[2];
  private SocketAddress address;
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
import org.junit.Before;
import java.net.SocketAddress;
        same(mockExecutor), applierCaptor.capture());
  public final MockitoRule mocks = MockitoJUnit.rule();
import org.junit.Rule;
    transport.newStream(
    ArgumentCaptor<CallCredentials.MetadataApplier> applierCaptor =

        same(mockExecutor), any(CallCredentials.MetadataApplier.class));
  private static final Metadata.Key<String> CREDS_KEY =
    assertThat(stream.getError().getCause()).isNull();
    assertSame(transportAttrs, info.getTransportAttrs());

  }
        method, origHeaders, callOptions, tracers);

    assertSame(error, failingStream.getError());

        instanceof FailingClientStream);
  }
        instanceof FailingClientStream);
        method, origHeaders,
    when(mockTransport.getAttributes()).thenReturn(Attributes.EMPTY);
    transport.newStream(method, origHeaders, callOptions, tracers);
import static org.mockito.Mockito.doAnswer;
import org.mockito.invocation.InvocationOnMock;
    verify(mockTransport).shutdown(Status.UNAVAILABLE);
        instanceof FailingClientStream);
    assertEquals(CREDS_VALUE, origHeaders.get(CREDS_KEY));
            .build();
    assertThat(stream.getError().getCode()).isEqualTo(Code.INTERNAL);
        method, origHeaders, callOptions, tracers);
    assertSame(method, info.getMethodDescriptor());
  @Test
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
 * You may obtain a copy of the License at
  }

    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    assertSame(mockStream, stream);
    verify(mockTransport).shutdownNow(Status.UNAVAILABLE);
          .setFullMethodName("service/method")
    callOptions = callOptions.withCallCredentials(null);
  public void delayedShutdown_shutdownShutdownNowThenApply() {
    callOptions = callOptions.withCallCredentials(new FakeCallCredentials(CREDS_KEY, CREDS_VALUE));
            any(io.grpc.CallCredentials.MetadataApplier.class));
import static org.mockito.ArgumentMatchers.any;
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),

import org.junit.runner.RunWith;
    assertEquals(CREDS_VALUE, origHeaders.get(CREDS_KEY));
    // Will call applyRequestMetadata(), which is no-op.
import io.grpc.IntegerMarshaller;
 *
        ArgumentCaptor.forClass(CallCredentials.MetadataApplier.class);
    assertEquals(CREDS_VALUE, origHeaders.get(CREDS_KEY));
import org.mockito.ArgumentCaptor;

    final Status error = Status.UNAVAILABLE.withDescription("channel not secure for creds");
  // Noop logger;
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
import io.grpc.Metadata;
    assertSame(ATTR_VALUE, info.getTransportAttrs().get(ATTR_KEY));
      }
    transport.shutdown(Status.UNAVAILABLE);

        ArgumentMatchers.<ClientStreamTracer[]>any());
import io.grpc.Attributes;
  private static final String USER_AGENT = "testuseragent";
import org.mockito.ArgumentMatchers;
    when(mockTransport.getAttributes()).thenReturn(transportAttrs);
    verify(mockTransport).shutdown(Status.UNAVAILABLE);
    Metadata headers = new Metadata();
  private ClientTransportFactory mockTransportFactory;
        instanceof FailingClientStream);
    callOptions = callOptions.withCallCredentials(new FakeCallCredentials(CREDS_KEY, CREDS_VALUE));
  @Test
  // to the call, it should be converted to an INTERNAL error.
 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.mockito.Mockito.mock;
    assertSame(mockTransport, transport.delegate());
    ArgumentCaptor<RequestInfo> infoCaptor = ArgumentCaptor.forClass(RequestInfo.class);
    verify(mockTransport).shutdown(Status.UNAVAILABLE);


import static org.mockito.Mockito.when;
    assertSame(method, info.getMethodDescriptor());
  public void parameterPropagation_callOptionsSetAuthority() {

  public void justCallOptionCreds() {
        same(mockExecutor), applierCaptor.capture());
        instanceof FailingClientStream);

    Metadata headers = new Metadata();
import io.grpc.CallCredentials;
  @Test

    applierCaptor.getAllValues().get(2).apply(headers);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
}

    verify(mockTransport, never()).shutdown(Status.UNAVAILABLE);
    verify(mockTransport).shutdown(Status.UNAVAILABLE);
    doThrow(ex).when(mockCreds).applyRequestMetadata(
        applier.fail(error);

    verify(mockTransport).newStream(method, origHeaders, callOptions, tracers);
            ArgumentMatchers.<ClientStreamTracer[]>any()))
    when(mockTransport.getAttributes()).thenReturn(transportAttrs);
    assertSame(SecurityLevel.NONE, info.getSecurityLevel());
import static org.mockito.Mockito.verify;
    assertEquals(ORIG_HEADER_VALUE, origHeaders.get(ORIG_HEADER_KEY));
 * Copyright 2016 The gRPC Authors
          .setRequestMarshaller(new StringMarshaller())
  @Test
    assertSame(SecurityLevel.NONE, info.getSecurityLevel());
          applier.fail(error);
    assertTrue(transport.newStream(method, origHeaders, callOptions, tracers)
    transport.newStream(method, origHeaders, callOptions, tracers);
    assertSame(ATTR_VALUE, info.getTransportAttrs().get(ATTR_KEY));
  }
          .setResponseMarshaller(new IntegerMarshaller())
    transport.shutdown(Status.UNAVAILABLE);
        any(RequestInfo.class), same(mockExecutor),
    // Will call applyRequestMetadata(), which is no-op.
        transportFactory.newClientTransport(address, clientTransportOptions, channelLogger);
    ClientStream stream = transport.newStream(
            infoCaptor.capture(), same(mockExecutor),
  public void credentialThrows() {
      @Override

        any(CallCredentials.MetadataApplier.class));
    applierCaptor.getAllValues().get(0).apply(headers);
        ArgumentCaptor.forClass(CallCredentials.MetadataApplier.class);
import static org.mockito.Mockito.never;
        method, origHeaders, callOptions, tracers);

        same(mockExecutor), applierCaptor.capture());
          .setType(MethodDescriptor.MethodType.UNKNOWN)
    transport.shutdown(Status.UNAVAILABLE);
package io.grpc.internal;

      new ClientStreamTracer() {}
    RequestInfo info = infoCaptor.getValue();
    verify(mockTransport, times(2)).shutdownNow(Status.ABORTED);
    verify(mockTransport, never()).newStream(

    transport.newStream(method, origHeaders, callOptions, tracers);
    assertSame(callOptions, info.getCallOptions());

    ClientTransportFactory transportFactory = new CallCredentialsApplyingTransportFactory(
    headers.put(CREDS_KEY, CREDS_VALUE);
    when(mockTransport.newStream(
            tracers);
  }


        ArgumentCaptor.forClass(CallCredentials.MetadataApplier.class);

  private ChannelLogger channelLogger;
    applierCaptor.getValue().apply(headers);
    when(mockTransport.getAttributes()).thenReturn(Attributes.EMPTY);
    ArgumentCaptor<CallCredentials.MetadataApplier> applierCaptor =
  public void parameterPropagation_transportSetSecurityLevel() {

        instanceof FailingClientStream);

    Attributes transportAttrs = Attributes.newBuilder()
import static org.junit.Assert.assertSame;
    transport.shutdownNow(Status.ABORTED);
    verify(mockCreds).applyRequestMetadata(any(RequestInfo.class),



