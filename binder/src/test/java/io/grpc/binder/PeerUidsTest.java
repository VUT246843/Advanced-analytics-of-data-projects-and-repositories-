import io.grpc.Attributes;
import io.grpc.inprocess.InProcessChannelBuilder;
      server.addTransportFilter(
      } catch (IOException ex) {
 *
 *

    ImmutableList<ServerInterceptor> interceptors;
  public void keyNotPopulatedWithoutInterceptor() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  @Test
  @Test
        throw new RuntimeException(ex);
  }
    }
import io.grpc.StatusRuntimeException;
    @Override

import io.grpc.stub.ServerCalls;
      }
    public InputStream stream(String value) {
  private final AtomicReference<PeerUid> clientUidCapture = new AtomicReference<>();
    makeServiceCall(/* populateUid= */ true, /* includeInterceptor= */ true);
  }

import io.grpc.CallOptions;
 * You may obtain a copy of the License at
import io.grpc.ServerCallHandler;
  @Test
    @Override
import io.grpc.binder.internal.BinderTransport;
import io.grpc.inprocess.InProcessServerBuilder;
  private static final int FAKE_UID = 12345;
        ServerInterceptors.intercept(
        () -> makeServiceCall(/* populateUid= */ false, /* includeInterceptor= */ true));

import io.grpc.ServerTransportFilter;
  private final MethodDescriptor<String, String> method =
          });
import static java.nio.charset.StandardCharsets.UTF_8;
      return new ByteArrayInputStream(value.getBytes(UTF_8));
    InProcessServerBuilder server =
import java.io.IOException;
      interceptors = ImmutableList.of();
    }
  }

 */
        return new String(ByteStreams.toByteArray(stream), UTF_8);
            @Override
import org.junit.Test;
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.MethodDescriptor;
  private void makeServiceCall(boolean populateUid, boolean includeInterceptor) throws Exception {
    public static final StringMarshaller INSTANCE = new StringMarshaller();
    makeServiceCall(/* populateUid= */ true, /* includeInterceptor= */ false);
    assertThat(clientUidCapture.get()).isNull();
import io.grpc.ServerServiceDefinition;
}
import io.grpc.stub.ClientCalls;
              clientUidCapture.set(PeerUids.REMOTE_PEER.get());
import java.util.concurrent.atomic.AtomicReference;
          .setFullMethodName("test/method")
  public void exceptionThrownWithoutUid() throws Exception {
 *
            public Attributes transportReady(Attributes attributes) {



      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)

import org.junit.Rule;
 * Unless required by applicable law or agreed to in writing, software
    } else {

  public void keyPopulatedWithInterceptor() throws Exception {
    ServerCallHandler<String, String> callHandler =


          .setType(MethodDescriptor.MethodType.UNARY)
  @Rule public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    }
/*
import io.grpc.ManagedChannel;
    if (populateUid) {
import io.grpc.testing.GrpcCleanupRule;
import com.google.common.collect.ImmutableList;
      interceptors = ImmutableList.of(PeerUids.newPeerIdentifyingServerInterceptor());
    if (includeInterceptor) {
    ManagedChannel channel = InProcessChannelBuilder.forName("test").directExecutor().build();
              respObserver.onNext(req);
            interceptors);

        ServerCalls.asyncUnaryCall(
    }
    ClientCalls.blockingUnaryCall(channel, method, CallOptions.DEFAULT, "hello");
import static org.junit.Assert.assertThrows;
 * limitations under the License.
    ServerServiceDefinition serviceDef =
 *     http://www.apache.org/licenses/LICENSE-2.0
              return attributes.toBuilder().set(BinderTransport.REMOTE_UID, FAKE_UID).build();
import static com.google.common.truth.Truth.assertThat;
public class PeerUidsTest {

      try {
          .build();
import io.grpc.ServerInterceptor;
@RunWith(JUnit4.class)
    assertThat(clientUidCapture.get()).isEqualTo(new PeerUid(FAKE_UID));
 * Licensed under the Apache License, Version 2.0 (the "License");
        StatusRuntimeException.class,
  }
            });
        InProcessServerBuilder.forName("test").directExecutor().addService(serviceDef);
    public String parse(InputStream stream) {
 * See the License for the specific language governing permissions and
import com.google.common.io.ByteStreams;
  private static class StringMarshaller implements MethodDescriptor.Marshaller<String> {
  }
              respObserver.onCompleted();
 * Copyright 2023 The gRPC Authors
package io.grpc.binder;
import org.junit.runners.JUnit4;
            ServerServiceDefinition.builder("test").addMethod(method, callHandler).build(),
            (req, respObserver) -> {
    assertThrows(
import io.grpc.ServerInterceptors;

            }
import java.io.ByteArrayInputStream;
    grpcCleanup.register(server.build().start());
          new ServerTransportFilter() {
import java.io.InputStream;
import org.junit.runner.RunWith;
