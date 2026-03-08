    testServer = grpcCleanup.register(
    channel = grpcCleanup.register(
    // create new EventLoopGroups to avoid deadlock at server side handshake negotiation, e.g.
        .enableUntrustedAltsForTesting()
 * Copyright 2021 The gRPC Authors
        Grpc.newChannelBuilderForAddress("localhost", testServer.getPort(), channelCredentials)
import io.netty.util.concurrent.DefaultThreadFactory;
            new NioEventLoopGroup(0, new DefaultThreadFactory("test-alts-boss")))
  }
import org.junit.Test;
package io.grpc.testing.integration;
import io.grpc.ChannelCredentials;
  public void setup() throws Exception {
    // happens when handshakerServer and testServer child channels are on the same eventloop.
import io.grpc.netty.NettyServerBuilder;
    ServerCredentials serverCredentials = AltsServerCredentials.newBuilder()

import io.netty.channel.nio.NioEventLoopGroup;
                so.onCompleted();
  private Server testServer;
import io.grpc.stub.StreamObserver;

            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[10])))
    assertEquals(SimpleResponse.getDefaultInstance(), blockingStub.unaryCall(request));
        .setHandshakerAddressForTesting("localhost:" + handshakerServer.getPort())

  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
 *
    TestServiceGrpc.TestServiceBlockingStub blockingStub = TestServiceGrpc.newBlockingStub(channel);
        .enableUntrustedAltsForTesting()
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
@RunWith(JUnit4.class)
  private Server handshakerServer;
        .start();
        .channelType(NioServerSocketChannel.class)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Server;
                so.onNext(SimpleResponse.getDefaultInstance());
import io.grpc.alts.AltsChannelCredentials;
import io.grpc.testing.integration.Messages.SimpleResponse;
        .build();
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void testAlts() {
import io.grpc.testing.integration.Messages.SimpleRequest;
public class AltsHandshakerTest {
            .addService(new TestServiceGrpc.TestServiceImplBase() {
  @Before
  private void startAltsServer() throws Exception {
    ChannelCredentials channelCredentials = AltsChannelCredentials.newBuilder()
              }

 * limitations under the License.
  @Rule

import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.junit.Before;
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
  private ManagedChannel channel;
import org.junit.runner.RunWith;
  }
        .addService(new AltsHandshakerTestService())
 *

}
/*
            })
    startAltsServer();
            new NioEventLoopGroup(0, new DefaultThreadFactory("test-alts-worker")))
        .workerEventLoopGroup(
import org.junit.runners.JUnit4;

            .build();
import io.grpc.ManagedChannel;
 *
    handshakerServer = grpcCleanup.register(NettyServerBuilder.forPort(0)
  @Test
import io.grpc.ServerCredentials;
        .bossEventLoopGroup(
        .setHandshakerAddressForTesting("localhost:" + handshakerServer.getPort()).build();
        Grpc.newServerBuilderForPort(0, serverCredentials)
              @Override
import com.google.protobuf.ByteString;
    final SimpleRequest request = SimpleRequest.newBuilder()
import org.junit.Rule;
            .build());
            .build())
        .build()).start();
 */
import io.grpc.alts.AltsServerCredentials;
import static org.junit.Assert.assertEquals;
              public void unaryCall(SimpleRequest request, StreamObserver<SimpleResponse> so) {
import io.grpc.Grpc;
import io.grpc.testing.GrpcCleanupRule;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.testing.integration.Messages.Payload;
 * Unless required by applicable law or agreed to in writing, software

