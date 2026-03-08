
 * See the License for the specific language governing permissions and
        blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS).check(request);
import static org.mockito.ArgumentMatchers.eq;
import io.grpc.testing.GrpcServerRule;
    RespObserver obs = new RespObserver();
    RespObserver respObs2 = new RespObserver();
import java.util.concurrent.TimeUnit;

    }
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
  public void watchRemovedWhenClientCloses() throws Exception {
    HealthCheckResponse resp = (HealthCheckResponse) obs.responses.poll();
    manager.enterTerminalState();
import io.grpc.health.v1.HealthCheckRequest;
      stub.watch(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), respObs1);
    obs = new RespObserver();
    grpcServerRule.getServiceRegistry().addService(service);
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
    response = blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS).check(request);
    service.check(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);
 * Unless required by applicable law or agreed to in writing, software
import static com.google.common.truth.Truth.assertThat;
    assertThat(response).isEqualTo(
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void checkValidStatus() throws Exception {
    assertThat(respObs1.responses).isEmpty();
 * you may not use this file except in compliance with the License.
    assertThat(response).isEqualTo(

    resp = (HealthCheckResponse) obs.responses.poll();

    assertThat(service.numWatchersForTest(SERVICE2)).isEqualTo(0);
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.NOT_SERVING);
    RespObserver respObs1b = new RespObserver();

    obs = new RespObserver();
    } catch (StatusRuntimeException e) {
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVING).build());
  @Test
  private static final String SERVICE2 = "service2";
    assertThat(respObs1b.responses).isEmpty();
import org.junit.Test;
    assertThat(respObs2.responses).isEmpty();
    obs.responses.clear();
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(2);
    final ArrayDeque<Object> responses = new ArrayDeque<>();
        = HealthCheckRequest.newBuilder().setService(SERVICE2).build();
  }
    ServerCallStreamObserver<HealthCheckResponse> observer = mock(ServerCallStreamObserver.class);
    assertThat(obs.responses).hasSize(2);

        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVICE_UNKNOWN).build());
import org.junit.runner.RunWith;
    resp = (HealthCheckResponse) obs.responses.poll();
    manager.setStatus(SERVICE1, ServingStatus.UNKNOWN);

    verify(observer, times(1))
package io.grpc.protobuf.services;
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(1);
    assertThat(service.numWatchersForTest(SERVICE2)).isEqualTo(1);
    assertThat(service.numWatchersForTest(SERVICE2)).isEqualTo(0);
    HealthCheckResponse response =
import static org.junit.Assert.fail;

            .build();
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(2);
  @Test

  }
  @Rule public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(1);
    RespObserver obs = new RespObserver();
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.UNKNOWN).build());        
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.SERVING);
    manager.enterTerminalState();


    manager.setStatus(SERVICE1, ServingStatus.SERVING);
import io.grpc.health.v1.HealthGrpc;
      responses.add(t);
    obs = new RespObserver();
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVICE_UNKNOWN).build());
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVING).build());
      fail("Should've failed");

  public void enterTerminalState_ignoreClear() throws Exception {
}
  }
    assertThat(respObs1b.responses.poll()).isEqualTo(
    HealthCheckResponse resp = (HealthCheckResponse) obs.responses.poll();

import io.grpc.BindableService;
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVING).build());
  }
    }
    }
  }

    RespObserver respObs1b = new RespObserver();
      responses.add(value);
    HealthCheckRequest request =

  }
    obs = new RespObserver();

  }
    manager.setStatus(SERVICE1, ServingStatus.SERVING);

    stub.watch(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), respObs1b);
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.NOT_SERVING);
    // Set status for SERVICE2, which will be notified of
 *     http://www.apache.org/licenses/LICENSE-2.0
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.NOT_SERVING).build());
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.SERVING);
  }
  public void enterTerminalState_watch() throws Exception {
    stub = HealthGrpc.newStub(grpcServerRule.getChannel());
    @Override
/** Tests for {@link HealthStatusManager}. */
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(0);
    assertThat(obs.responses).hasSize(2);
  @Test
import static org.mockito.ArgumentMatchers.any;
    service.check(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.SERVING);
        HealthCheckRequest.newBuilder().setService(HealthStatusManager.SERVICE_NAME_ALL_SERVICES)

    manager.setStatus(SERVICE1, ServingStatus.NOT_SERVING);
import static org.mockito.Mockito.mock;
    assertThat(obs.responses).hasSize(2);
    service.check(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);
    stub.watch(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), respObs1);
    // Health-check streams are usually not closed in the tests.  Force closing for clean up.

    public void onError(Throwable t) {
 * You may obtain a copy of the License at
    // Start a watch on SERVICE2, which is not known yet
import io.grpc.Context.CancellableContext;
    manager.setStatus(SERVICE2, ServingStatus.SERVING);
    assertThat(respObs2.responses).isEmpty();

  }
  public void defaultIsServing() throws Exception {
    manager.setStatus(SERVICE2, ServingStatus.NOT_SERVING);


    assertThat(obs.responses).hasSize(2);
    HealthCheckRequest request
    // Start a watch on SERVICE1
  private static final String SERVICE1 = "service1";


    assertThat(respObs1.responses.poll()).isEqualTo(
    }
      assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(0);
    // Will get the current status
    assertThat(respObs2.responses).isEmpty();
    public void onNext(HealthCheckResponse value) {
import java.util.ArrayDeque;
 *
import org.junit.After;

    CancellableContext withCancellation = Context.current().withCancellation();
    assertThat(obs.responses).hasSize(2);
    resp = (HealthCheckResponse) obs.responses.poll();
import org.junit.Before;
    assertThat(obs.responses).hasSize(1);
    assertThat(respObs1.responses.poll()).isEqualTo(
  @Test
            .onNext(eq(HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVING).build()));
    resp = (HealthCheckResponse) obs.responses.poll();
    } catch (StatusRuntimeException e) {
  @SuppressWarnings("unchecked")

  }


      blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS).check(request);
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVICE_UNKNOWN).build());

  @Test
import static org.mockito.Mockito.verify;
    assertThat(service.numWatchersForTest(SERVICE2)).isEqualTo(0);
    manager.clearStatus(SERVICE1);
    manager.enterTerminalState();

    BindableService health = manager.getHealthService();

    RespObserver respObs1 = new RespObserver();
  private final HealthServiceImpl service = (HealthServiceImpl) manager.getHealthService();
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.NOT_SERVING).build());
    assertThat(respObs1.responses.poll()).isInstanceOf(Throwable.class);
import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
  @Test
  @Test
    resp = (HealthCheckResponse) obs.responses.poll();
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
    // This will cancel the RPC with respObs1
    manager.setStatus(SERVICE1, ServingStatus.UNKNOWN);
    assertThat(respObs1.responses.poll()).isEqualTo(
    service.check(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);

import io.grpc.StatusRuntimeException;
    assertThat(respObs1.responses).isEmpty();
      assertThat(e.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
    assertThat(obs.responses).hasSize(2);
    // SERVICE2's status is not set
  @Test
      assertThat(e.getStatus().getCode()).isEqualTo(Status.Code.NOT_FOUND);
  @Before
    }
  @Test
    service.check(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);
 * Copyright 2016 The gRPC Authors
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
  public void getHealthService_getterReturnsTheSameHealthRefAfterUpdate() throws Exception {
    HealthCheckResponse response =

    assertThat(respObs2.responses.poll()).isEqualTo(
 *
@RunWith(JUnit4.class)
 * limitations under the License.
  public void enterTerminalState_check() throws Exception {
import org.junit.runners.JUnit4;
    assertThat(health).isSameInstanceAs(manager.getHealthService());
    withCancellation.close();
  }
    public void onCompleted() {
  private HealthGrpc.HealthBlockingStub blockingStub;
      responses.add("onCompleted");
  private final HealthStatusManager manager = new HealthStatusManager();
  @Test
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.NOT_SERVING);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    assertThat(response).isEqualTo(
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
  public void setup() {
    assertThat(respObs1b.responses.poll()).isEqualTo(
    try {

    service.watch(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), observer);
    assertThat(respObs2.responses.poll()).isEqualTo(
    manager.clearStatus(SERVICE1);
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
    try {
    service.watch(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);
    assertThat(obs.responses).isEmpty();

  }
  }
    // Will get the current status
    service.check(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), obs);
    stub.watch(HealthCheckRequest.newBuilder().setService(SERVICE1).build(), respObs1b);
        blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS).check(request);
    assertThat(respObs1.responses).isEmpty();
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVICE_UNKNOWN).build());
import static org.mockito.Mockito.times;
import io.grpc.Context;
import io.grpc.stub.ServerCallStreamObserver;
 *
    assertThat(obs.responses).hasSize(1);
    } finally {
    manager.clearStatus(SERVICE1);
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.NOT_SERVING);
      fail("Should've failed");

    // Status change is notified of to the RPC
    assertThat(respObs2.responses.poll()).isEqualTo(
    RespObserver obs = new RespObserver();
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(1);
    // Start another watch on SERVICE1
  @Test
public class HealthStatusManagerTest {

import io.grpc.Status;
    manager.setStatus(SERVICE1, ServingStatus.SERVING);
    assertThat(service.numWatchersForTest(SERVICE2)).isEqualTo(1);
    stub.watch(HealthCheckRequest.newBuilder().setService(SERVICE2).build(), respObs2);
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVICE_UNKNOWN).build());
import io.grpc.stub.StreamObserver;
  public void serverCallStreamObserver_watch() throws Exception {
        = HealthCheckRequest.newBuilder().setService(SERVICE1).build();
  public void notFoundForClearedStatus() throws Exception {
    HealthCheckRequest request = HealthCheckRequest.newBuilder().setService(SERVICE1).build();
    Context prevCtx = withCancellation.attach();
    assertThat(respObs1.responses.poll()).isEqualTo(

    }
    HealthCheckResponse resp = (HealthCheckResponse) obs.responses.poll();
import org.junit.Rule;
    @Override
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVING).build());        
    // Current status is SERVICE_UNKNOWN
import io.grpc.health.v1.HealthCheckResponse;
  public void teardown() {
      withCancellation.detach(prevCtx);
 */
    assertThat(respObs1b.responses).isEmpty();
    grpcServerRule.getServer().shutdownNow();
    assertThat(respObs1b.responses.poll()).isEqualTo(
    verify(observer, times(1)).setOnCancelHandler(any(Runnable.class));
    // Clear the status for SERVICE1, which will be notified of
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
    assertThat(service.numWatchersForTest(SERVICE1)).isEqualTo(0);
    HealthCheckRequest request
    request = HealthCheckRequest.newBuilder().setService(SERVICE2).build();
        HealthCheckResponse.newBuilder().setStatus(ServingStatus.SERVICE_UNKNOWN).build());

    RespObserver respObs2 = new RespObserver();
  @After
    blockingStub = HealthGrpc.newBlockingStub(grpcServerRule.getChannel());
    @Override
    assertThat(respObs1b.responses).isEmpty();
    obs.responses.clear();
    try {
    RespObserver respObs1 = new RespObserver();


    assertThat(service.numWatchersForTest(SERVICE2)).isEqualTo(1);
  public void watch() throws Exception {
  public void checkStatusNotFound() throws Exception {
  private static class RespObserver implements StreamObserver<HealthCheckResponse> {

  private HealthGrpc.HealthStub stub;
      blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS).check(request);
  }
    stub.watch(HealthCheckRequest.newBuilder().setService(SERVICE2).build(), respObs2);
    assertThat(resp.getStatus()).isEqualTo(ServingStatus.NOT_SERVING);
    // All responses have been accounted for
