    stub.serverStreamingRpc(SimpleRequest.getDefaultInstance());
    grpcServerRule2.getServiceRegistry().addService(testService);
 *     http://www.apache.org/licenses/LICENSE-2.0
    public void evaluate() throws Throwable {
    assertThat(grpcServerRule1.getChannel().isShutdown()).isFalse();

    public void unaryRpc(

    assertThat(grpcServerRule1.getServiceRegistry()).isNotNull();
/*
    // the rule cleans up.
import io.grpc.testing.protobuf.SimpleRequest;


      unaryCallRequests.add(request);
import static com.google.common.truth.Truth.assertThat;


    assertThat(grpcServerRule1.getChannel().isTerminated()).isFalse();

    SimpleServiceGrpc.SimpleServiceBlockingStub stub =
    SimpleRequest request1 = SimpleRequest.getDefaultInstance();

  @Test

    assertThat(statement.channel.isShutdown()).isTrue();
 * Copyright 2016 The gRPC Authors
    assertThat(grpcServerRule1.getServer().isShutdown()).isFalse();
import java.util.concurrent.ConcurrentLinkedQueue;

    SimpleRequest request1 = SimpleRequest.getDefaultInstance();

    SimpleServiceGrpc.SimpleServiceBlockingStub stub =
  private static class TestServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    TestServiceImpl testService = new TestServiceImpl();

  public void serverAndChannelAreShutdownAfterRule() throws Throwable {
        SimpleServiceGrpc.newBlockingStub(grpcServerRule2.getChannel());
        new ConcurrentLinkedQueue<>();

@RunWith(JUnit4.class)
    assertThat(grpcServerRule.getServer()).isNull();
 */
        SimpleServiceGrpc.newBlockingStub(grpcServerRule2.getChannel());
    }
  }
    assertThat(grpcServerRule.getChannel()).isNull();

  @Test(expected = IllegalStateException.class)
 *


  }
  }

  @Test


  @Test
    grpcServerRule1.directExecutor();

    assertThat(grpcServerRule.getServerName()).isNull();
    private ManagedChannel channel;
    assertThat(grpcServerRule.getServer()).isNull();
}
import io.grpc.ManagedChannel;

        SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {
    GrpcServerRule grpcServerRule = new GrpcServerRule();
    @Override

    SimpleRequest request2 = SimpleRequest.newBuilder().build();
    public void serverStreamingRpc(


    assertThat(grpcServerRule2.getChannel().isTerminated()).isFalse();
  }


    TestServiceImpl testService = new TestServiceImpl();
        SimpleServiceGrpc.newBlockingStub(grpcServerRule1.getChannel());
 * Unless required by applicable law or agreed to in writing, software


import io.grpc.Server;
    assertThat(grpcServerRule2.getServer().isShutdown()).isFalse();

    assertThat(grpcServerRule1.getServer().isTerminated()).isFalse();
import org.junit.runners.JUnit4;
import org.junit.runners.model.Statement;

    assertThat(grpcServerRule.getServiceRegistry()).isNull();
  }
    stub.unaryRpc(request2);
  }
    assertThat(testService.unaryCallRequests).containsExactly(request1, request2);

 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.Rule;


  @Test
  public void serverAndChannelAreStarted_withDirectExecutor() {

    @Override

    // The TestStatement stores the channel and server instances so that we can inspect them after


    private final GrpcServerRule grpcServerRule;
  }
import java.util.Collection;
 * You may obtain a copy of the License at

      this.grpcServerRule = grpcServerRule;

    assertThat(grpcServerRule2.getServer().isTerminated()).isFalse();
  private static class TestStatement extends Statement {
  @Test
      responseObserver.onNext(SimpleResponse.getDefaultInstance());
        SimpleServiceGrpc.newBlockingStub(grpcServerRule1.getChannel());
    // Ensure that the stored channel and server instances were shut down.
    TestServiceImpl testService = new TestServiceImpl();
  public void serverAllowsServicesToBeAddedViaServiceRegistry_withoutDirectExecutor() {
 *
    // All references to the resources that we created should be set to null.

    assertThat(grpcServerRule2.getChannel().isShutdown()).isFalse();
  public void serverAndChannelAreStarted_withoutDirectExecutor() {
    grpcServerRule.apply(statement, null).evaluate();
      channel = grpcServerRule.getChannel();
import io.grpc.testing.protobuf.SimpleServiceGrpc;
    private volatile Thread lastServerStreamingRpcThread;
    assertThat(testService.lastServerStreamingRpcThread).isNotEqualTo(Thread.currentThread());
public class GrpcServerRuleTest {

    TestStatement statement = new TestStatement(grpcServerRule);

    stub.unaryRpc(request1);
 *

import io.grpc.stub.StreamObserver;
  public void serviceIsNotRunOnSameThreadAsTest_withoutDirectExecutor() {
  @Test

  }
  @Test
import org.junit.runner.RunWith;
package io.grpc.testing;
    SimpleServiceGrpc.SimpleServiceBlockingStub stub =

    SimpleRequest request2 = SimpleRequest.newBuilder().build();

    private TestStatement(GrpcServerRule grpcServerRule) {
    stub.unaryRpc(request1);

      responseObserver.onCompleted();
  public void callDirectExecutorNotAtRuleInstantiation_withoutDirectExecutor() {
      responseObserver.onCompleted();

 * See the License for the specific language governing permissions and


    stub.unaryRpc(request2);
    SimpleServiceGrpc.SimpleServiceBlockingStub stub =
import org.junit.Test;
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
  public void serviceIsRunOnSameThreadAsTest_withDirectExecutor() {
    grpcServerRule1.getServiceRegistry().addService(testService);

    assertThat(statement.server.isShutdown()).isTrue();
    assertThat(testService.lastServerStreamingRpcThread).isEqualTo(Thread.currentThread());
 * you may not use this file except in compliance with the License.
    }

    @Override

 * limitations under the License.
  }

    assertThat(grpcServerRule.getChannel()).isNull();
/** Unit tests for {@link GrpcServerRule}. */
    // Before the rule has been executed, all of its resources should be null.
    stub.serverStreamingRpc(SimpleRequest.getDefaultInstance());
  @Rule public final GrpcServerRule grpcServerRule2 = new GrpcServerRule().directExecutor();
    assertThat(grpcServerRule1.getServerName()).isNotNull();
      server = grpcServerRule.getServer();
    assertThat(grpcServerRule2.getServerName()).isNotNull();
    assertThat(grpcServerRule.getServerName()).isNull();
  @Rule public final GrpcServerRule grpcServerRule1 = new GrpcServerRule();
        SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {
    }
    grpcServerRule1.getServiceRegistry().addService(testService);
      responseObserver.onNext(SimpleResponse.getDefaultInstance());

    private Server server;
    assertThat(testService.unaryCallRequests).containsExactly(request1, request2);
    private final Collection<SimpleRequest> unaryCallRequests =

    grpcServerRule2.getServiceRegistry().addService(testService);

  }
    assertThat(grpcServerRule2.getServiceRegistry()).isNotNull();

    assertThat(grpcServerRule.getServiceRegistry()).isNull();
      lastServerStreamingRpcThread = Thread.currentThread();
import io.grpc.testing.protobuf.SimpleResponse;
  public void serverAllowsServicesToBeAddedViaServiceRegistry_withDirectExecutor() {
    TestServiceImpl testService = new TestServiceImpl();
