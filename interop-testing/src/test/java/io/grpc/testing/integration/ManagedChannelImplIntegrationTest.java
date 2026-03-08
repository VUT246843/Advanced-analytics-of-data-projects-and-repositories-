    requestObserver.onNext(StreamingOutputCallRequest.newBuilder()
          .isEqualTo(Empty.getDefaultInstance());
import org.junit.runners.JUnit4;
            .withDeadlineAfter(10, TimeUnit.SECONDS)
        .addService(
            ServerInterceptors.intercept(
      requestObserver.onError(new RuntimeException("cleanup"));
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.testing.integration.Messages.StreamingOutputCallResponse;
        .build());
                TestServiceImpl.interceptors()))
import io.grpc.ManagedChannel;
 * Copyright 2024 The gRPC Authors
    ManagedChannel channel = grpcCleanup.register(InProcessChannelBuilder.forName(SERVER_NAME)
 */
  }


    grpcCleanup.register(InProcessServerBuilder.forName(SERVER_NAME)
      channel.enterIdle();
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
import java.util.concurrent.TimeUnit;
package io.grpc.testing.integration;
}
    TestServiceGrpc.TestServiceBlockingStub blockingStub = TestServiceGrpc.newBlockingStub(channel);
  public void idleWhileRpcInTransport_exitsIdleForNewRpc() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
        .build());

 * See the License for the specific language governing permissions and
 *
import org.junit.runner.RunWith;
import static com.google.common.truth.Truth.assertThat;
import io.grpc.ServerInterceptors;
@RunWith(JUnit4.class)
        asyncStub.fullDuplexCall(responseObserver);
    try {
import io.grpc.inprocess.InProcessChannelBuilder;
    StreamObserver<StreamingOutputCallRequest> requestObserver =
 * Licensed under the Apache License, Version 2.0 (the "License");
/** Tests for ManagedChannelImpl that use a real transport. */
import io.grpc.inprocess.InProcessServerBuilder;
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Rule;
import io.grpc.testing.integration.Messages.ResponseParameters;
import io.grpc.testing.integration.EmptyProtos.Empty;
 * limitations under the License.
        .directExecutor()
import io.grpc.internal.testing.StreamRecorder;
 *
import io.grpc.internal.FakeClock;

import io.grpc.testing.integration.Messages.StreamingOutputCallRequest;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
      assertThat(blockingStub
        .start());
    FakeClock fakeClock = new FakeClock();
  @Rule
        .directExecutor()
    TestServiceGrpc.TestServiceStub asyncStub = TestServiceGrpc.newStub(channel);
import io.grpc.testing.GrpcCleanupRule;
public final class ManagedChannelImplIntegrationTest {

    }
        .build()
        .addResponseParameters(ResponseParameters.newBuilder()
                new TestServiceImpl(fakeClock.getScheduledExecutorService()),
  private static final String SERVER_NAME = ManagedChannelImplIntegrationTest.class.getName();
            .setIntervalUs(Integer.MAX_VALUE))
import io.grpc.stub.StreamObserver;
    StreamRecorder<StreamingOutputCallResponse> responseObserver = StreamRecorder.create();
import org.junit.Test;
            .emptyCall(Empty.getDefaultInstance()))
    } finally {

  @Test
 *
