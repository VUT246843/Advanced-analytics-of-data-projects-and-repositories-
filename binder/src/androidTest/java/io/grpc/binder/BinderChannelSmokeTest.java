import org.junit.Before;
              clientUidCapture.set(PeerUids.REMOTE_PEER.get());
        BinderChannelBuilder.forTarget(
import static java.nio.charset.StandardCharsets.UTF_8;
 */
  @Test
    StringBuilder sb = new StringBuilder();
  }
    assertThat(clientUidCapture.get()).isEqualTo(PeerUid.forCurrentProcess());
          .setFullMethodName("test/method")
import androidx.test.core.app.ApplicationProvider;
    channel = newBinderChannelBuilder().build();
    HostServices.awaitServiceShutdown();
            channel, MetadataUtils.newAttachHeadersInterceptor(extraHeadersToSend));
  }
          .setFullMethodName("test/bidiMethod")
    public void onNext(V value) {
                .addMethod(bidiMethod, bidiCallHandler)
  }
    CallOptions callOptions = CallOptions.DEFAULT.withDeadlineAfter(5, SECONDS);
    }
  AndroidComponentAddress serverAddress;
  }

  final MethodDescriptor<String, String> singleLargeResultMethod =
 *     http://www.apache.org/licenses/LICENSE-2.0
/**
    // Use a poison parcelable to cause an unexpected Exception in the client's onTransact().
          .build();
  public void testBasicCallWithV2AuthStrategy() throws Exception {
  @Test
  public void testEmptyMessage() throws Exception {
  @After

  private ListenableFuture<String> doCall(String request) {
            TestUtils.recordRequestHeadersInterceptor(headersCapture),
            (req, respObserver) -> {
      result.set(elements);
    String res = doCall(singleLargeResultMethod, "hello").get();
    channel = newBinderChannelBuilder().useLegacyAuthStrategy().build();
    public ListenableFuture<Iterable<V>> getAllStreamElements() {
                        .setAction("action1")
    }
@RunWith(AndroidJUnit4.class)
    public <ReqT, RespT> Listener<ReqT> interceptCall(
              respObserver.onCompleted();
    HostServices.configureService(
  public void testBasicCall() throws Exception {
                                .setAcceptParcelableMetadataValues(true)
              respObserver.onNext(req);
            PeerUids.newPeerIdentifyingServerInterceptor());
    public void onCompleted() {
            .setServerFactory(
    }
    public String parse(InputStream stream) {


  private ListenableFuture<String> doCall(
  }
import android.content.Context;



            .build());
    public void writeToParcel(Parcel parcel, int flags) {}
      elements.add(value);
                    new Intent()

import io.grpc.internal.GrpcUtil;
    @Override
 *
    parcelableForResponseHeaders = new PoisonParcelable();
    assertThat(headersCapture.get().get(GrpcUtil.TIMEOUT_KEY)).isGreaterThan(0);
                headers.put(POISON_KEY, parcelableForResponseHeaders);
        ServerInterceptors.intercept(

  public void testConnectViaIntentFilter() throws Exception {
                            .build());
                        .addService(serviceDef)
    } catch (StatusRuntimeException e) {
  }
            new AddParcelableServerInterceptor(),
    serverAddress = HostServices.allocateService(appContext);
                    BinderServerBuilder.forAddress(serverAddress, receiver)

 *
    String fullMsg = createLargeString(100000);
    public void onError(Throwable t) {
        serverAddress,
            @Override
              }
  @Test
  }
  }
          }
    }
  @Test
    return Futures.withTimeout(future, 5L, SECONDS, Executors.newSingleThreadScheduledExecutor());
                (service, receiver) ->
import org.junit.After;
                        .setPackage(appContext.getPackageName())),
                AndroidComponentAddress.forBindIntent(
  AtomicReference<PeerUid> clientUidCapture = new AtomicReference<>();
        ClientCalls.asyncBidiStreamingCall(
import com.google.common.util.concurrent.ListenableFuture;
          .setType(MethodDescriptor.MethodType.SERVER_STREAMING)
              super.sendHeaders(headers);
  }
 * Unless required by applicable law or agreed to in writing, software
      // We don't care *how* our RPC failed, but make sure we didn't have to rely on the deadline.

      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)
import static com.google.common.truth.Truth.assertThat;
    }
import io.grpc.ManagedChannel;
          @Override

import io.grpc.stub.ServerCalls;
    PoisonParcelable bad = new PoisonParcelable();
  private static class QueueingStreamObserver<V> implements StreamObserver<V> {
import io.grpc.ClientInterceptors;
        };
 * Licensed under the Apache License, Version 2.0 (the "License");
    private final StreamObserver<V> delegate;
    try {
public final class BinderChannelSmokeTest {
    // Compare with the <intent-filter> mapping in AndroidManifest.xml.

  @Test
            });
    @Override
import java.util.concurrent.Executors;
import io.grpc.stub.ClientCalls;
import io.grpc.Status.Code;
  }

  }
import io.grpc.stub.StreamObserver;
    assertThat(doCall(fullMsg).get()).isEqualTo(fullMsg);
    channel =
    public void onError(Throwable t) {
  public void testPeerUidIsRecorded() throws Exception {
    private final ArrayList<V> elements = new ArrayList<>();


      result.setException(t);
  private static final Metadata.Key<PoisonParcelable> POISON_KEY =



                .build(),
  }
  }
import org.junit.Test;
import io.grpc.MethodDescriptor;
        ServerCalls.asyncBidiStreamingCall(ForwardingStreamObserver::new); // Echo it all back.
  }
  }
              respObserver.onCompleted();
      ParcelableUtils.metadataKey("poison-bin", PoisonParcelable.CREATOR);
      // We don't care how *our* RPC failed, but make sure we didn't have to rely on the deadline.
    assertThat(doCall("Hello").get()).isEqualTo("Hello");
                        .setData(Uri.parse("scheme://authority/path"))
    public static final Creator<PoisonParcelable> CREATOR =
import java.io.InputStream;
      MethodDescriptor<String, String> methodDesc, String request, CallOptions callOptions) {
  @Test
  }
  }
    channel.shutdownNow();


    CallOptions callOptions = CallOptions.DEFAULT.withDeadlineAfter(1234, MINUTES);
                            .setAcceptParcelableMetadataValues(true)
    }

    @Override

  static class PoisonParcelable implements Parcelable {
    return doCall(method, request);
  public void testStreamingCallOptionHeaders() throws Exception {
  BinderChannelBuilder newBinderChannelBuilder() {
    }
    assertThat(doCall("Hello").get()).isEqualTo("Hello");

          .build();

import org.junit.runner.RunWith;

 * limitations under the License.
 * You may obtain a copy of the License at
 * AbstractTransportTest.
    assertThat(headersCapture.get().get(GrpcUtil.TIMEOUT_KEY)).isGreaterThan(0);
  }
  @Test
      } catch (IOException ex) {
    assertThat(doCall("").get()).isEmpty();
    try {

          public PoisonParcelable createFromParcel(Parcel parcel) {
  @Before
          }
    Channel interceptedChannel =
    }
import java.util.ArrayList;
}
  ManagedChannel channel;
            .build();
    ServerCallHandler<String, String> bidiCallHandler =
    @Override
import io.grpc.ServerInterceptor;
    assertThat(res.length()).isEqualTo(SLIGHTLY_MORE_THAN_ONE_BLOCK);


import org.junit.Assert;
      return next.startCall(
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
          headers);
        HostServices.serviceParamsBuilder()
  PoisonParcelable parcelableForResponseHeaders;
  private static class StringMarshaller implements MethodDescriptor.Marshaller<String> {
  private ListenableFuture<String> doCall(
        ServerCalls.asyncUnaryCall(
  }
            }
        return new String(ByteStreams.toByteArray(stream), UTF_8);
      }
    }
    @Override
      Assert.fail();
    } catch (StatusRuntimeException e) {
import com.google.common.io.ByteStreams;

    return doCall(methodDesc, request, CallOptions.DEFAULT);
 * Copyright 2020 The gRPC Authors
  private static String createLargeString(int size) {
        ClientInterceptors.intercept(
          .setFullMethodName("test/noResultMethod")
import io.grpc.Channel;
        new Parcelable.Creator<PoisonParcelable>() {
  @Test
    private final SettableFuture<Iterable<V>> result = SettableFuture.create();
    extraHeadersToSend.put(POISON_KEY, bad);
    assertThat(doCall("Hello").get()).isEqualTo("Hello");
      assertThat(channel.getState(false)).isEqualTo(ConnectivityState.IDLE);
  @Test
          },
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
    }

    assertThat(doCall(method, "Hello", callOptions).get()).isEqualTo("Hello");
        throw new RuntimeException(ex);
  AtomicReference<Metadata> headersCapture = new AtomicReference<>();
            });
import com.google.common.util.concurrent.Futures;
    channel =
              clientUidCapture.set(PeerUids.REMOTE_PEER.get());

    public void onCompleted() {
    assertThat(withTestTimeout(responseStreamObserver.getAllStreamElements()).get()).isEmpty();
      ClientCalls.blockingUnaryCall(channel, method, callOptions, "hello");
import io.grpc.ServerCall.Listener;
    CallOptions callOptions = CallOptions.DEFAULT.withDeadlineAfter(5, SECONDS);
    }
import android.os.Parcelable;

import android.content.Intent;
            public void sendHeaders(Metadata headers) {
    @Override
  public void tearDown() throws Exception {
          @Override
import io.grpc.StatusRuntimeException;
                        .inboundParcelablePolicy(
  @Test


  public void testSingleLargeResultCall() throws Exception {
  public void testBasicCallWithLegacyAuthStrategy() throws Exception {

  public void setUp() throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(doCall("Hello").get()).isEqualTo("Hello");
import io.grpc.ServerCallHandler;
      delegate.onCompleted();
      delegate.onNext(value);
      this.delegate = delegate;
 * you may not use this file except in compliance with the License.
            .build();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          .setType(MethodDescriptor.MethodType.UNARY)
  private final Context appContext = ApplicationProvider.getApplicationContext();
  }
      try {
  @Test
                .addMethod(singleLargeResultMethod, singleLargeResultCallHandler)
      assertThat(channel.getState(false)).isEqualTo(ConnectivityState.IDLE);
  public void testSingleRequestCallOptionHeaders() throws Exception {
    ServerCallHandler<String, String> singleLargeResultCallHandler =
    ServerCallHandler<String, String> callHandler =
  public void testUncaughtServerException() throws Exception {
    while (sb.length() < size) {
  public void testUncaughtClientException() throws Exception {

      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)
    }
      ClientCalls.blockingUnaryCall(interceptedChannel, method, callOptions, "hello");
              respObserver.onNext(createLargeString(SLIGHTLY_MORE_THAN_ONE_BLOCK));
      return result;

    public int describeContents() {
      assertThat(e.getStatus().getCode()).isNotEqualTo(Code.DEADLINE_EXCEEDED);
                .addMethod(method, callHandler)
                "intent://authority/path#Intent;action=action1;scheme=scheme;end;", appContext)


            (req, respObserver) -> {

    assertThat(doCall("Hello").get()).isEqualTo("Hello");
    CallOptions callOptions = CallOptions.DEFAULT.withDeadlineAfter(1234, MINUTES);
    // Use a poison parcelable to cause an unexpected Exception in the server's onTransact().
    }

  public void testConnectViaTargetUri() throws Exception {
  private static final String MSG = "Some text which will be repeated many many times";
  final MethodDescriptor<String, String> method =
          .setType(MethodDescriptor.MethodType.BIDI_STREAMING)
  }
    sb.setLength(size);
  }

    assertThat(doCall("Hello").get()).isEqualTo("Hello");
    ForwardingStreamObserver(StreamObserver<V> delegate) {
    @Override
      Assert.fail();
import io.grpc.ConnectivityState;
  }
    ServerServiceDefinition serviceDef =
import io.grpc.testing.TestUtils;
import io.grpc.ServerCall;
    return sb.toString();
  class AddParcelableServerInterceptor implements ServerInterceptor {
import static java.util.concurrent.TimeUnit.SECONDS;
    public InputStream stream(String value) {
  final MethodDescriptor<String, String> bidiMethod =
            channel.newCall(bidiMethod, callOptions), responseStreamObserver);
                            InboundParcelablePolicy.newBuilder()
            return new PoisonParcelable[n];
            throw new RuntimeException("ouch");
        BinderChannelBuilder.forAddress(
import com.google.common.util.concurrent.SettableFuture;
 * Basic tests for Binder Channel, covering some of the edge cases not exercised by
                        .build())
    QueueingStreamObserver<String> responseStreamObserver = new QueueingStreamObserver<>();
    @Override
    Metadata extraHeadersToSend = new Metadata();
  private static <V> ListenableFuture<V> withTestTimeout(ListenableFuture<V> future) {
    public static final StringMarshaller INSTANCE = new StringMarshaller();
import io.grpc.stub.MetadataUtils;
import io.grpc.ServerInterceptors;
        ServerCalls.asyncUnaryCall(
          new SimpleForwardingServerCall<ReqT, RespT>(call) {
    @Override
  public void test100kString() throws Exception {
    }

    @Override
import io.grpc.ServerServiceDefinition;
/*
 * See the License for the specific language governing permissions and
import io.grpc.Metadata;
    // Compare with the <intent-filter> mapping in AndroidManifest.xml.
      sb.append(MSG);
  private static final int SLIGHTLY_MORE_THAN_ONE_BLOCK = 16 * 1024 + 100;
      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)
  }
            ServerServiceDefinition.builder("test")
import androidx.test.ext.junit.runners.AndroidJUnit4;
    StreamObserver<String> streamObserver =
          public PoisonParcelable[] newArray(int n) {
              if (parcelableForResponseHeaders != null) {
    channel = newBinderChannelBuilder().useV2AuthStrategy().build();
  @Test
import android.net.Uri;
          .build();
import java.io.ByteArrayInputStream;

      MethodDescriptor<String, String> methodDesc, String request) {
                                .build())
  }
  }
    return withTestTimeout(future);
    streamObserver.onCompleted();
  @Test

    ListenableFuture<String> future =
      delegate.onError(t);
import java.io.IOException;

  private static class ForwardingStreamObserver<V> implements StreamObserver<V> {
import static java.util.concurrent.TimeUnit.MINUTES;
 */
    @Override
 *

    public void onNext(V value) {

import java.util.concurrent.atomic.AtomicReference;
            .inboundParcelablePolicy(

      return new ByteArrayInputStream(value.getBytes(UTF_8));

import io.grpc.CallOptions;


package io.grpc.binder;

                    InboundParcelablePolicy.newBuilder()
      return 0;
    return BinderChannelBuilder.forAddress(serverAddress, appContext)
                appContext)
        ClientCalls.futureUnaryCall(channel.newCall(methodDesc, callOptions), request);
import android.os.Parcel;
    }
      assertThat(e.getStatus().getCode()).isNotEqualTo(Code.DEADLINE_EXCEEDED);
