
@RunWith(JUnit4.class)
            "localhost:" + plaintextServer.getPort(),
            "localhost:" + mtlsServer.getPort(), getTlsChannelCredentials());
            "localhost:" + plaintextServer.getPort() + 1, InsecureChannelCredentials.create());
  }
 * Copyright 2024 The gRPC Authors
  private static ChannelCredentials getTlsChannelCredentials() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
            "localhost:" + plaintextServer.getPort(),
    assertThat(resource).isNotEqualTo(resourceTwo);
            InsecureChannelCredentials.create());
    Channel channelTwo = resource.create();
  public void getChannelResource_mtlsTwoUnEqualChannels() throws Exception {
 */

        S2AHandshakerServiceChannel.getChannelResource(
public final class S2AHandshakerServiceChannelTest {
package io.grpc.s2a.internal.channel;
    assertThat(resource.toString()).isEqualTo("grpc-s2a-channel");
    }
            InsecureChannelCredentials.create());

  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
    Channel channelTwo = resource.create();
            () ->
      streamObserver.onNext(SimpleResponse.getDefaultInstance());
            "localhost:" + mtlsServer.getPort(), getTlsChannelCredentials());
import java.io.InputStream;
        NettyServerBuilder.forPort(0, creds).addService(service).build());
    Resource<Channel> resource =
            "localhost:" + mtlsServer.getPort(), getTlsChannelCredentials());
    Resource<Channel> resourceTwo =
    return grpcCleanup.register(
            .build();
        S2AHandshakerServiceChannel.getChannelResource(
    InputStream clientCert = classLoader.getResourceAsStream("client_cert.pem");
    Resource<Channel> resourceTwo =
    Resource<Channel> resourceTwo =
import io.grpc.testing.protobuf.SimpleServiceGrpc;
  @Test
  public void close_success() {
  @Test
   * Creates two {@code Resoure<Channel>}s for different target addresses and verifies that they are
    assertThat(expected).hasMessageThat().isEqualTo("UNAVAILABLE: Channel shutdown invoked");
    Resource<Channel> resourceTwo =
import io.grpc.testing.protobuf.SimpleResponse;
    Channel channel = resource.create();
 *
  @Test
  @Test

   * Creates two {@code Resoure<Channel>}s for the same target address and verifies that they are

    Channel channelOne = resource.create();
            InsecureChannelCredentials.create());

 * limitations under the License.
  /**
    mtlsServer.start();
  }
  @Test
                .unaryRpc(SimpleRequest.getDefaultInstance()))
  private static Server createMtlsServer() throws Exception {


  /**
  public void close_mtlsSuccess() throws Exception {
  }
   * Creates a {@code Resource<Channel>} and verifies that it produces a {@code ChannelResource}
            "localhost:" + mtlsServer.getPort(), getTlsChannelCredentials());
  }
  }
    return TlsChannelCredentials.newBuilder()
            "localhost:" + plaintextServer.getPort(),
        TlsServerCredentials.newBuilder()
        S2AHandshakerServiceChannel.getChannelResource(
    Resource<Channel> resource =
    public void unaryRpc(SimpleRequest request, StreamObserver<SimpleResponse> streamObserver) {
  /**
    StatusRuntimeException expected =

    resource.close(channelOne);
    Resource<Channel> resource =
   */
            "localhost:" + plaintextServer.getPort(),
import io.grpc.stub.StreamObserver;
import org.junit.Before;

            StatusRuntimeException.class,
  }
    assertThat(
  @Test
import static com.google.common.truth.Truth.assertThat;
import io.grpc.ServerBuilder;

import io.grpc.ServerCredentials;
    resource.close(channelTwo);
        S2AHandshakerServiceChannel.getChannelResource(
        S2AHandshakerServiceChannel.getChannelResource(

/** Unit tests for {@link S2AHandshakerServiceChannel}. */
            InsecureChannelCredentials.create());
        S2AHandshakerServiceChannel.getChannelResource(
   */
import io.grpc.StatusRuntimeException;
    resource.close(channelOne);
  @Test
        S2AHandshakerServiceChannel.getChannelResource(
    mtlsServer = createMtlsServer();
            StatusRuntimeException.class,
                SimpleServiceGrpc.newBlockingStub(channel)
    Resource<Channel> resource =

            SimpleServiceGrpc.newBlockingStub(channelTwo)
/*
    assertThat(resourceTwo).isNotEqualTo(resource);
        S2AHandshakerServiceChannel.getChannelResource(
    Channel channelOne = resource.create();
import org.junit.Test;
    InputStream clientKey = classLoader.getResourceAsStream("client_key.pem");
    InputStream serverKey = classLoader.getResourceAsStream("server_key.pem");
                    .unaryRpc(SimpleRequest.getDefaultInstance()));
 * Licensed under the Apache License, Version 2.0 (the "License");
    resource.close(channel);
import org.junit.runner.RunWith;
    plaintextServer.start();
            .keyManager(serverCert, serverKey)
        S2AHandshakerServiceChannel.getChannelResource(
    SimpleServiceImpl service = new SimpleServiceImpl();
  public void create_mtlsSucceedsAfterCloseIsCalledOnce() throws Exception {
   * Creates and closes a {@code ManagedChannel}, creates a new channel from the same
    assertThat(resourceTwo).isNotEqualTo(resource);
  }
    SimpleServiceImpl service = new SimpleServiceImpl();
    Resource<Channel> resource =
  private Server plaintextServer;
            .keyManager(clientCert, clientKey)
    assertThat(channelTwo).isInstanceOf(ManagedChannel.class);
    assertThat(resource.toString()).isEqualTo("grpc-s2a-channel");
 * See the License for the specific language governing permissions and
  }
import io.grpc.TlsChannelCredentials;
import org.junit.runners.JUnit4;
            "localhost:" + mtlsServer.getPort(), getTlsChannelCredentials());
            InsecureChannelCredentials.create());
  /** Same as close_success, but use mTLS. */

    StatusRuntimeException expected =
    Resource<Channel> resource =
  /**
import io.grpc.netty.NettyServerBuilder;
import io.grpc.testing.GrpcCleanupRule;
            "localhost:" + plaintextServer.getPort(),
import io.grpc.InsecureChannelCredentials;
   */
  public void getChannelResource_mtlsSuccess() throws Exception {
  @Test
            .trustManager(rootCert)
    assertThat(expected).hasMessageThat().isEqualTo("UNAVAILABLE: Channel shutdown invoked");
   * channel is closed by attempting to make a simple RPC.
 * distributed under the License is distributed on an "AS IS" BASIS,
            .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
  private Server mtlsServer;
import io.grpc.Server;
        S2AHandshakerServiceChannel.getChannelResource(
    assertThat(channelTwo).isInstanceOf(ManagedChannel.class);
                .unaryRpc(SimpleRequest.getDefaultInstance()))

            "localhost:" + mtlsServer.getPort() + 1, getTlsChannelCredentials());
  public void getChannelResource_success() {
        S2AHandshakerServiceChannel.getChannelResource(
   * distinct.
  }
    InputStream rootCert = classLoader.getResourceAsStream("root_cert.pem");
    ClassLoader classLoader = S2AHandshakerServiceChannelTest.class.getClassLoader();
  }
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        assertThrows(
import io.grpc.testing.protobuf.SimpleRequest;
    InputStream serverCert = classLoader.getResourceAsStream("server_cert.pem");
    Resource<Channel> resource =
        assertThrows(
import static com.google.common.truth.extensions.proto.ProtoTruth.assertThat;
  /**
    assertThat(resource).isNotEqualTo(resourceTwo);
import static org.junit.Assert.assertThrows;

            () ->
        .isEqualToDefaultInstance();
        S2AHandshakerServiceChannel.getChannelResource(
                    .unaryRpc(SimpleRequest.getDefaultInstance()));
            "localhost:" + mtlsServer.getPort(), getTlsChannelCredentials());
  /** Same as getChannelResource_success, but use mTLS. */
  /** Same as create_succeedsAfterCloseIsCalledOnce, but use mTLS. */
    assertThat(
    @Override

import io.grpc.Channel;
        S2AHandshakerServiceChannel.getChannelResource(
        .isEqualToDefaultInstance();


import io.grpc.TlsServerCredentials;
   * distinct.
            SimpleServiceGrpc.newBlockingStub(channelTwo)
    ServerCredentials creds =
    Channel channel = resource.create();
      streamObserver.onCompleted();
 * Unless required by applicable law or agreed to in writing, software
  public void setUp() throws Exception {
  }
    resource.close(channelTwo);
            "localhost:" + plaintextServer.getPort(),
 * you may not use this file except in compliance with the License.
                SimpleServiceGrpc.newBlockingStub(channel)
    InputStream rootCert = classLoader.getResourceAsStream("root_cert.pem");
        ServerBuilder.forPort(0).addService(service).build());
  /** Same as getChannelResource_twoUnEqualChannels, but use mTLS. */
  public void getChannelResource_twoUnEqualChannels() {
import io.grpc.internal.SharedResourceHolder.Resource;
   */
   * resource, and verifies that this second channel is useable.
import org.junit.ClassRule;
  @ClassRule public static final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
   */
 *
    Resource<Channel> resource =
}
  private static Server createPlaintextServer() {
        S2AHandshakerServiceChannel.getChannelResource(
            .trustManager(rootCert)
    plaintextServer = createPlaintextServer();
  /** Same as getChannelResource_twoDistinctChannels, but use mTLS. */
    Resource<Channel> resource =
   * Uses a {@code Resource<Channel>} to create a channel, closes the channel, and verifies that the
 *
 * You may obtain a copy of the License at
    Resource<Channel> resource =
  }

   * instance by using its {@code toString()} method.
            InsecureChannelCredentials.create());
  @Test
import io.grpc.ManagedChannel;
  @Test
            .build();
    ClassLoader classLoader = S2AHandshakerServiceChannelTest.class.getClassLoader();
    resource.close(channel);
  }
  public void getChannelResource_mtlsTwoDistinctChannels() throws Exception {
    return grpcCleanup.register(
  public void create_succeedsAfterCloseIsCalledOnce() throws Exception {
import io.grpc.ChannelCredentials;
  @Before
  public void getChannelResource_twoDistinctChannels() {
