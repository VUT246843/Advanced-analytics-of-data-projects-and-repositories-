    if (elg != null) {
import io.grpc.testing.protobuf.SimpleResponse;
import io.netty.channel.epoll.EpollEventLoopGroup;
            .channelType(EpollServerDomainSocketChannel.class)
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Rule;
    cleanupRule.register(
 * See the License for the specific language governing permissions and

public class UdsNettyChannelProviderTest {
  }


@RunWith(JUnit4.class)

  public void provided() {
            .workerEventLoopGroup(elg)
 * you may not use this file except in compliance with the License.
  private UdsNettyChannelProvider provider = new UdsNettyChannelProvider();
      if (current == UdsNettyChannelProvider.class) {

/*
 * Copyright 2015 The gRPC Authors
              .build();
  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
  private EventLoopGroup boss;
  }
  @Test
            .build()
 *

import org.junit.runners.JUnit4;
  public void managedChannelRegistry_newChannelBuilder() {
    for (ManagedChannelProvider current
import org.junit.Test;
import static com.google.common.truth.Truth.assertThat;
  private static String unaryRpc(
    assertThat(channel).isNotNull();
    createUdsServer(socketPath);
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
import io.grpc.InsecureChannelCredentials;
import io.grpc.Grpc;
import org.junit.rules.TemporaryFolder;
  @Test
  @Rule
      if (current instanceof UdsNettyChannelProvider) {
import io.netty.channel.EventLoopGroup;
import static org.junit.Assert.fail;
    fail("Hard coded unable to load UdsNettyChannelProvider");
    return response.getResponseMessage();
import io.netty.channel.epoll.EpollServerDomainSocketChannel;
    Assume.assumeTrue(provider.isAvailable());
import org.junit.runner.RunWith;
package io.grpc.netty;
      elg.shutdownGracefully();
import io.grpc.ManagedChannelBuilder;
      boss.shutdownGracefully();
  /** Say hello to server. */
import java.io.IOException;
    Assume.assumeTrue(Utils.isEpollAvailable());
    fail("ServiceLoader unable to load UdsNettyChannelProvider");
            .addService(new SimpleServiceImpl())
    @Override
          SimpleResponse.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");

  }
 */
    ManagedChannelBuilder<?> channelBuilder =
 *
    assertThat(managedChannelBuilder).isNotNull();
    assertEquals(3, provider.priority());
            ManagedChannelProvider.class, getClass().getClassLoader())) {
    }
  }
    SimpleServiceGrpc.SimpleServiceBlockingStub stub =
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void providedHardCoded() {
        provider.newChannelBuilder("unix:sock.sock", TlsChannelCredentials.create());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      responseObserver.onCompleted();
import io.grpc.ManagedChannelRegistryAccessor;
    NewChannelBuilderResult result =
    assertThat(channel.authority()).isEqualTo("/sock.sock");
      String requestMessage, SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub) {
  @Test
    ManagedChannelBuilder<?> managedChannelBuilder

      responseObserver.onNext(response);
    boss = new EpollEventLoopGroup(1);
    for (Class<?> current : ManagedChannelRegistryAccessor.getHardCodedClasses()) {
import io.grpc.ManagedChannelProvider;
 *
import io.grpc.testing.protobuf.SimpleServiceGrpc;
  public void udsClientServerTestUsingProvider() throws IOException {

}
      }
        return;
    String socketPath = tempFolder.getRoot().getAbsolutePath() + "/test.socket";
import io.grpc.TlsChannelCredentials;
import io.netty.channel.unix.DomainSocketAddress;

    }
    Assume.assumeTrue(Utils.isEpollAvailable());
import io.grpc.ManagedChannelProvider.NewChannelBuilderResult;
    assertThat(result.getChannelBuilder()).isInstanceOf(NettyChannelBuilder.class);
import io.grpc.testing.protobuf.SimpleRequest;
import static org.junit.Assert.assertEquals;
  }

import org.junit.After;
/** Unit tests for {@link UdsNettyChannelProvider}. */
  @Test
import io.grpc.stub.StreamObserver;
import io.grpc.ManagedChannel;
        Grpc.newChannelBuilder("unix://" + socketPath, InsecureChannelCredentials.create());
    }
    elg = new EpollEventLoopGroup();
 * Unless required by applicable law or agreed to in writing, software

        : InternalServiceProviders.getCandidatesViaServiceLoader(
import io.grpc.testing.GrpcCleanupRule;
  }
    SimpleRequest request = SimpleRequest.newBuilder().setRequestMessage(requestMessage).build();
    if (boss != null) {
  public void basicMethods() {
            .bossEventLoopGroup(boss)

  }
            .start());
      }


  public void tearDown() {
  private void createUdsServer(String name) throws IOException {
  @After
  public void newChannelBuilder_success() {
    }
  @Test
    SimpleResponse response = blockingStub.unaryRpc(request);
        SimpleServiceGrpc.newBlockingStub(cleanupRule.register(channelBuilder.build()));
  @Rule public TemporaryFolder tempFolder = new TemporaryFolder();
  }

  @Test

  private EventLoopGroup elg;
            .directExecutor()

            = Grpc.newChannelBuilder("unix:///sock.sock", InsecureChannelCredentials.create());

    }
    Assume.assumeTrue(Utils.isEpollAvailable());

  }
      SimpleResponse response =
import org.junit.Assume;
  }
              .setResponseMessage("Hello " + req.getRequestMessage())
    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> responseObserver) {
import io.grpc.InternalServiceProviders;
    ManagedChannel channel = managedChannelBuilder.build();
 * You may obtain a copy of the License at
 * limitations under the License.
        return;
        NettyServerBuilder.forAddress(new DomainSocketAddress(name))
    channel.shutdownNow();
    assertThat(unaryRpc("buddy", stub)).isEqualTo("Hello buddy");
