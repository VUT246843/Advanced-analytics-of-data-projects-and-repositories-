import io.grpc.testing.protobuf.SimpleRequest;
          public void unaryRpc(SimpleRequest request, StreamObserver<SimpleResponse> so) {
      doRpc(channel);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        .isEqualTo("169.254.169.254:8080");
 *
    server.start();
        .isEqualTo("metadata.google.internal.:8080");
    try {
    Channel channel = resource.create();
          .build());
  @Test
    }
    } finally {
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    }
  }
 *
      resource.close(channel);
  private void doRpc(Channel channel) {

}
import io.grpc.stub.StreamObserver;
public final class HandshakerServiceChannelTest {
    assertThat(HandshakerServiceChannel.getHandshakerTarget(null))
  private final Server server = grpcCleanup.register(
        .addService(new SimpleServiceGrpc.SimpleServiceImplBase() {

  

      resource.close(channel);

 * limitations under the License.
    assertThat(HandshakerServiceChannel.getHandshakerTarget("169.254.169.254:80"))
  }
import io.grpc.internal.SharedResourceHolder.Resource;
import io.grpc.testing.GrpcCleanupRule;
  }
  public void resource_lifecycleTwice() {
  public void resource_works() {
      resource.close(channel);

  @Test
import org.junit.runner.RunWith;
import org.junit.Rule;
  @Rule
 * distributed under the License is distributed on an "AS IS" BASIS,
    SimpleServiceGrpc.newBlockingStub(channel).unaryRpc(SimpleRequest.getDefaultInstance());
      doRpc(channel);
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.alts;
 * You may obtain a copy of the License at
  }

          @Override
 * Copyright 2018 The gRPC Authors
    assertThat(HandshakerServiceChannel.getHandshakerTarget("169.254.169.254"))

import io.grpc.testing.protobuf.SimpleServiceGrpc;
            so.onCompleted();
import org.junit.runners.JUnit4;
        .isEqualTo("169.254.169.254:8080");
          }
  public void getHandshakerTarget_envVarWithPort() {
    resource =
    } finally {
@RunWith(JUnit4.class)
      // Do an RPC to verify that the channel actually works

  @Before
    resource = HandshakerServiceChannel.SHARED_HANDSHAKER_CHANNEL;
    try {
import static com.google.common.truth.Truth.assertThat;
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
import io.grpc.Server;
 * you may not use this file except in compliance with the License.
import io.grpc.Channel;
  }
 */
import org.junit.Before;
    Channel channel = resource.create();
  @Test

    try {
      resource.close(channel);
    } finally {
  @Test
  }
  @Test
  public void getHandshakerTarget_nullEnvVar() {
    try {
import io.grpc.testing.protobuf.SimpleResponse;
      doRpc(channel);
  public void getHandshakerTarget_envVarWithHostOnly() {
/*
    } finally {
 *
 * Unless required by applicable law or agreed to in writing, software
  public void setUp() throws Exception {
    Channel channel = resource.create();
      ServerBuilder.forPort(0)
  public void sharedChannel_authority() {
        })
        HandshakerServiceChannel.getHandshakerChannelForTesting("localhost:" + server.getPort());

    }

  private Resource<Channel> resource;
import io.grpc.ServerBuilder;
  @Test
 * See the License for the specific language governing permissions and
            so.onNext(SimpleResponse.getDefaultInstance());
import org.junit.Test;
      assertThat(channel.authority()).isEqualTo("metadata.google.internal.:8080");
    }
    channel = resource.create();
