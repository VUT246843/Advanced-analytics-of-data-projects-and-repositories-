  private final MethodDescriptor<String, String> method =

import static com.google.common.truth.Truth.assertThat;
import org.junit.Rule;
            ServerServiceDefinition.builder("test").addMethod(method, callHandler).build(),
  @Test
    public String parse(InputStream stream) {

import org.junit.runner.RunWith;
      interceptors = ImmutableList.of(PeerUidTestHelper.newTestPeerIdentifyingServerInterceptor());
  private void makeServiceCall(boolean includeInterceptor, boolean includeUidInHeader, int uid)
    grpcCleanup.register((ManagedChannel) channel);
import io.grpc.ServerInterceptors;
import io.grpc.ServerInterceptor;
import org.junit.Test;
import io.grpc.ServerCallHandler;
    makeServiceCall(
import org.junit.runners.JUnit4;
        InProcessServerBuilder.forName("test").directExecutor().addService(serviceDef);
      } catch (IOException ex) {
  }
        throw new RuntimeException(ex);
import static java.nio.charset.StandardCharsets.UTF_8;
import java.util.concurrent.atomic.AtomicReference;
package io.grpc.binder;
            interceptors);
import com.google.common.collect.ImmutableList;
              clientUidCapture.set(PeerUids.REMOTE_PEER.get());
        ServerCalls.asyncUnaryCall(
import java.io.InputStream;

  private final AtomicReference<PeerUid> clientUidCapture = new AtomicReference<>();
      MethodDescriptor.newBuilder(StringMarshaller.INSTANCE, StringMarshaller.INSTANCE)
          .build();
import io.grpc.testing.GrpcCleanupRule;
  }
          .setFullMethodName("test/method")
  public void keyPopulatedWithInterceptorAndHeader() throws Exception {
import io.grpc.stub.ServerCalls;
            (req, respObserver) -> {
import java.io.ByteArrayInputStream;
    ServerServiceDefinition serviceDef =
    }


    Channel channel = InProcessChannelBuilder.forName("test").directExecutor().build();
public final class PeerUidTestHelperTest {
    InProcessServerBuilder server =
import io.grpc.stub.ClientCalls;
    grpcCleanup.register(server.build().start());
    if (includeUidInHeader) {


          .setType(MethodDescriptor.MethodType.UNARY)
              respObserver.onCompleted();

    makeServiceCall(/* includeInterceptor= */ true, /* includeUidInHeader= */ false, /* uid= */ -1);
import io.grpc.stub.MetadataUtils;
import io.grpc.CallOptions;
import io.grpc.ServerServiceDefinition;
    public InputStream stream(String value) {
    @Override
    assertThat(clientUidCapture.get()).isNull();
import io.grpc.Channel;
          ClientInterceptors.intercept(channel, MetadataUtils.newAttachHeadersInterceptor(header));
    makeServiceCall(/* includeInterceptor= */ true, /* includeUidInHeader= */ true, FAKE_UID);

      header.put(PeerUidTestHelper.UID_KEY, uid);
import io.grpc.MethodDescriptor;
        return new String(stream.readAllBytes(), UTF_8);


    ServerCallHandler<String, String> callHandler =
    ClientCalls.blockingUnaryCall(channel, method, CallOptions.DEFAULT, "hello");
    assertThat(clientUidCapture.get()).isEqualTo(new PeerUid(FAKE_UID));

      interceptors = ImmutableList.of();
  @Test
    ImmutableList<ServerInterceptor> interceptors;
import io.grpc.inprocess.InProcessChannelBuilder;
import io.grpc.ManagedChannel;
      try {
      }
  }

    }
    if (includeInterceptor) {

import io.grpc.inprocess.InProcessServerBuilder;
      Metadata header = new Metadata();

      throws Exception {
    assertThat(clientUidCapture.get()).isNull();
  @Rule public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    @Override
  private static class StringMarshaller implements MethodDescriptor.Marshaller<String> {
import io.grpc.Metadata;
        ServerInterceptors.intercept(
  @Test
import java.io.IOException;
  }
}
  public void keyNotPopulatedWithInterceptorAndNoHeader() throws Exception {
            });
  private static final int FAKE_UID = 12345;
  public void keyNotPopulatedWithoutInterceptorAndWithHeader() throws Exception {

    }
    }
      return new ByteArrayInputStream(value.getBytes(UTF_8));
    public static final StringMarshaller INSTANCE = new StringMarshaller();
import io.grpc.ClientInterceptors;
              respObserver.onNext(req);

@RunWith(JUnit4.class)
      channel =

  }
        /* includeInterceptor= */ false, /* includeUidInHeader= */ true, /* uid= */ FAKE_UID);


    } else {
