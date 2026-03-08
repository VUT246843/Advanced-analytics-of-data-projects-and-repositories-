import org.junit.Rule;

import org.junit.runner.RunWith;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
  private CronetClientTransport transport;
  }
    // Shut down the transport. transportShutdown should be called immediately.
            streamFactory,
    BidirectionalStream cronetStream1 = mock(BidirectionalStream.class);
    stream1.start(mock(ClientStreamListener.class));

    CronetClientStream stream =
    assertNotNull(callback);
 * Copyright 2016 The gRPC Authors
    transport.shutdown();
    @Override
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    @Override
    BaseClientStreamListener listener = new BaseClientStreamListener();
import org.robolectric.annotation.Config;
import io.grpc.ClientStreamTracer;
        any(DisconnectError.class));
            EAG_ATTRS,
import io.grpc.Metadata;


 * Licensed under the Apache License, Version 2.0 (the "License");
            any(String.class), callbackCaptor.capture(), any(Executor.class)))

      this.status = status;
    transport.shutdown();
  private static final Attributes.Key<String> EAG_ATTR_KEY =
        ArgumentCaptor.forClass(BidirectionalStream.Callback.class);
    // Create a transport and start two streams on it.
            TransportTracer.getDefaultFactory().create(),
    Runnable callback = transport.start(clientTransportListener);
import io.grpc.MethodDescriptor;
import io.grpc.Status;

import java.util.concurrent.Executor;

  @Mock private StreamBuilderFactory streamFactory;

import org.junit.Test;
            false,
public final class CronetClientTransportTest {
    stream2.start(mock(ClientStreamListener.class));
      Attributes.Key.create("eag-attr");
import io.grpc.internal.ClientStreamListener;
    private Status status;
import static org.mockito.Mockito.mock;
            false);
import android.os.Build;
package io.grpc.cronet;
    Attributes attrs = transport.getAttributes();
  private final Executor executor = Runnable::run;

    verify(clientTransportListener, times(1)).transportTerminated();
import io.grpc.internal.DisconnectError;
    when(streamFactory.newBidirectionalStreamBuilder(
    verify(clientTransportListener, times(0)).transportTerminated();
    // Still has one live stream
    when(clientTransportListener.filterTransport(any()))
import org.chromium.net.BidirectionalStream;
  public void transportAttributes() {
 * You may obtain a copy of the License at
import io.grpc.testing.TestMethodDescriptors;
    @Override
import org.mockito.Mock;
 * you may not use this file except in compliance with the License.
    CronetClientStream stream2 =
  @Test
    verify(clientTransportListener, times(0)).transportTerminated();
  public void shutdownTransport() throws Exception {
    when(builder.build()).thenReturn(cronetStream1);
import static org.mockito.ArgumentMatchers.any;
            null,
  public void startStreamAfterShutdown() throws Exception {
import io.grpc.cronet.CronetChannelBuilder.StreamBuilderFactory;
        .thenReturn(builder);
      new ClientStreamTracer[]{ new ClientStreamTracer() {} };
 */
 *
@RunWith(RobolectricTestRunner.class)
    @Override
import java.net.InetSocketAddress;
        transport.newStream(descriptor, new Metadata(), CallOptions.DEFAULT, tracers);

    callback1.onCanceled(cronetStream1, null);
        transport.newStream(descriptor, new Metadata(), CallOptions.DEFAULT, tracers);
    callback.run();
  private static final Attributes EAG_ATTRS =

import org.mockito.ArgumentCaptor;

  private static final String AUTHORITY = "test.example.com";
  }
  private final ClientStreamTracer[] tracers =
}
  }

        SecurityLevel.PRIVACY_AND_INTEGRITY, attrs.get(GrpcAttributes.ATTR_SECURITY_LEVEL));
    verify(clientTransportListener).transportReady();
  private MethodDescriptor<Void, Void> descriptor = TestMethodDescriptors.voidMethod();
import io.grpc.internal.TransportTracer;
import static org.mockito.Mockito.verify;
    callback2.onCanceled(cronetStream1, null);
  }
import static org.mockito.Mockito.times;
            AUTHORITY,
import io.grpc.Attributes;
 *     http://www.apache.org/licenses/LICENSE-2.0

            new InetSocketAddress("localhost", 443),
    // All streams are gone now.
  @Before
        .thenAnswer(i -> i.getArgument(0, Attributes.class));
      Attributes.newBuilder().set(EAG_ATTR_KEY, "value").build();
import static org.mockito.Mockito.when;
    assertEquals(
 * See the License for the specific language governing permissions and
    CronetClientStream stream1 =
    BidirectionalStream cronetStream2 = mock(BidirectionalStream.class);
    stream.start(listener);
    // Have two live streams. Transport has not been terminated.
/*
  public void setUp() {
import org.robolectric.RobolectricTestRunner;
    BidirectionalStream.Callback callback1 = callbackCaptor.getValue();


import io.grpc.internal.GrpcAttributes;
import io.grpc.SecurityLevel;
    assertEquals(Status.UNAVAILABLE.getCode(), listener.status.getCode());

  @Mock private BidirectionalStream.Builder builder;
  }
 * Unless required by applicable law or agreed to in writing, software
@Config(sdk = Build.VERSION_CODES.P)
import org.mockito.junit.MockitoRule;
  @Test
    verify(clientTransportListener).transportShutdown(any(Status.class),
import io.grpc.CallOptions;
    BidirectionalStream.Callback callback2 = callbackCaptor.getValue();
            false,
import org.junit.Before;
    }


    assertEquals(EAG_ATTRS, attrs.get(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS));

            5000,
import org.mockito.junit.MockitoJUnit;
        new CronetClientTransport(
import static org.junit.Assert.assertNotNull;
    public void onReady() {}
    public void headersRead(Metadata headers) {}
  @Mock private ManagedClientTransport.Listener clientTransportListener;
    when(builder.build()).thenReturn(cronetStream2);
  private static class BaseClientStreamListener implements ClientStreamListener {
import io.grpc.internal.ManagedClientTransport;
    public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {
    transport =
    public void messagesAvailable(MessageProducer producer) {}
 *
 *
 * limitations under the License.
  @Test
    ArgumentCaptor<BidirectionalStream.Callback> callbackCaptor =
import static org.junit.Assert.assertEquals;
        transport.newStream(descriptor, new Metadata(), CallOptions.DEFAULT, tracers);
            executor,
