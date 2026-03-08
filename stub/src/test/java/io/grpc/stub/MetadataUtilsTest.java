            ImmutableList.of(newAttachMetadataServerInterceptor(extras)));
    Metadata extras = new Metadata();
import static io.grpc.stub.MetadataUtils.newAttachMetadataServerInterceptor;
        grpcCleanup.register(
  private static InProcessChannelBuilder newInProcessChannelBuilder() {
    return InProcessChannelBuilder.forName(SERVER_NAME).directExecutor();
import io.grpc.testing.GrpcCleanupRule;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
import io.grpc.ServerServiceDefinition;
import org.junit.runners.JUnit4;
  }
 *
                .build());
    assertThat(headersCapture.get() == null || !headersCapture.get().containsKey(FOO_KEY)).isTrue();
                .build());
import io.grpc.StatusRuntimeException;
  private final ServerCallHandler<String, String> echoCallHandler =

    assertThat(response.hasNext()).isFalse();
import io.grpc.ServerInterceptors;
  public void shouldAttachHeadersToResponse() throws IOException {
                    ServerCalls.asyncUnaryCall(
import static io.grpc.stub.MetadataUtils.newCaptureMetadataInterceptor;
                .intercept(newCaptureMetadataInterceptor(headersCapture, trailersCapture))




            newInProcessChannelBuilder()
 * Unless required by applicable law or agreed to in writing, software
    extras.put(FOO_KEY, "foo-value");
  private final MethodDescriptor<String, String> echoMethod =
import io.grpc.ManagedChannel;
 *     http://www.apache.org/licenses/LICENSE-2.0
          });
import io.grpc.MethodDescriptor;
    Metadata extras = new Metadata();
    assertThat(headersCapture.get() == null || !headersCapture.get().containsKey(FOO_KEY)).isTrue();
        .isTrue();

    ManagedChannel channel =

  @Rule public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
public class MetadataUtilsTest {
  MethodDescriptor<String, String> echoServerStreamingMethod =
    assertThat(trailersCapture.get().get(FOO_KEY)).isEqualTo("foo-value");
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.inprocess.InProcessServerBuilder;
                .addMethod(

import java.io.IOException;

  public void shouldAttachTrailersWhenNoResponse() throws IOException {
    assertThat(trailersCapture.get() == null || !trailersCapture.get().containsKey(FOO_KEY))
import io.grpc.ServerMethodDefinition;
      assertThat(e.getStatus()).isNotNull();
import io.grpc.Status.Code;
}
            ImmutableList.of(newAttachMetadataServerInterceptor(extras)));
package io.grpc.stub;
/*

          .build();
 *
  private static final Metadata.Key<String> FOO_KEY =
@RunWith(JUnit4.class)

    assertThat(trailersCapture.get().get(FOO_KEY)).isEqualTo("foo-value");
      ServerCalls.asyncUnaryCall(
    ServerServiceDefinition serviceDef =

    return InProcessServerBuilder.forName(SERVER_NAME).directExecutor();
 * distributed under the License is distributed on an "AS IS" BASIS,
    String response =
    assertThat(headersCapture.get().get(FOO_KEY)).isEqualTo("foo-value");
    ManagedChannel channel =
        ServerInterceptors.intercept(
 *
          .build();
          .setFullMethodName("test/echoStream")
          .setType(MethodDescriptor.MethodType.UNARY)
            respObserver.onNext(req);
      fail();
      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)
  @Test
import java.util.Iterator;
  }
        grpcCleanup.register(
  }
            channel, echoServerStreamingMethod, CallOptions.DEFAULT, "hello");
            ServerServiceDefinition.builder("test")
                    ServerMethodDefinition.create(
    grpcCleanup.register(newInProcessServerBuilder().addService(serviceDef).build().start());
      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)
                .intercept(newCaptureMetadataInterceptor(headersCapture, trailersCapture))
  private final AtomicReference<Metadata> trailersCapture = new AtomicReference<>();
    extras.put(FOO_KEY, "foo-value");
    Iterator<String> response =
                        ServerCalls.asyncUnaryCall(
import java.util.concurrent.atomic.AtomicReference;
          (req, respObserver) -> {

          .setFullMethodName("test/echo")
            ServerServiceDefinition.builder("test")
                        echoServerStreamingMethod,
    grpcCleanup.register(newInProcessServerBuilder().addService(serviceDef).build().start());
    ServerServiceDefinition serviceDef =
      Metadata.Key.of("foo-key", Metadata.ASCII_STRING_MARSHALLER);
 * limitations under the License.
  private static InProcessServerBuilder newInProcessServerBuilder() {
    extras.put(FOO_KEY, "foo-value");
                            respObserver.onError(Status.INVALID_ARGUMENT.asRuntimeException())))

  }
    assertThat(response).isEqualTo("hello");
    }

                .intercept(newCaptureMetadataInterceptor(headersCapture, trailersCapture))
        ClientCalls.blockingServerStreamingCall(
import io.grpc.CallOptions;
      ClientCalls.blockingUnaryCall(channel, echoMethod, CallOptions.DEFAULT, "hello");
import static org.junit.Assert.fail;
      assertThat(e.getStatus().getCode()).isEqualTo(Code.INVALID_ARGUMENT);
  @Test

                        (req, respObserver) ->
    try {
                .addMethod(
 * See the License for the specific language governing permissions and
        ServerInterceptors.intercept(

                .build(),
import org.junit.Rule;
  public void shouldAttachTrailersToErrorResponse() throws IOException {
        ClientCalls.blockingUnaryCall(channel, echoMethod, CallOptions.DEFAULT, "hello");
 * you may not use this file except in compliance with the License.
  @Test
  private static final String SERVER_NAME = "test";

                .build(),
import io.grpc.Status;
    ManagedChannel channel =
                    echoMethod,
import org.junit.Test;
import io.grpc.inprocess.InProcessChannelBuilder;
            ServerServiceDefinition.builder("test").addMethod(echoMethod, echoCallHandler).build(),
  private final AtomicReference<Metadata> headersCapture = new AtomicReference<>();
    ServerServiceDefinition serviceDef =
        ServerInterceptors.intercept(
 * Copyright 2024 The gRPC Authors
            newInProcessChannelBuilder()


                .build());
    grpcCleanup.register(newInProcessServerBuilder().addService(serviceDef).build().start());
                            (req, respObserver) -> respObserver.onCompleted())))
import io.grpc.ServerCallHandler;
            ImmutableList.of(newAttachMetadataServerInterceptor(extras)));

 * You may obtain a copy of the License at
  }
import io.grpc.StringMarshaller;
import io.grpc.Metadata;
            newInProcessChannelBuilder()

          .setType(MethodDescriptor.MethodType.SERVER_STREAMING)
import com.google.common.collect.ImmutableList;
 */
            respObserver.onCompleted();
    Metadata extras = new Metadata();
        grpcCleanup.register(
    } catch (StatusRuntimeException e) {
import static com.google.common.truth.Truth.assertThat;
