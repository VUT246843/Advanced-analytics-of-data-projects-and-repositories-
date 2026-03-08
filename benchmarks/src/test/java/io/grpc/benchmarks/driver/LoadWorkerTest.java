  private ManagedChannel channel;
  public void runPingPongAsyncClosedLoop() throws Exception {
      channel.shutdownNow();

    serverLifetime.onNext(serverArgs);
        .setMaxPossible(60000000000.0);
        .setClientType(Control.ClientType.ASYNC_CLIENT)

@RunWith(JUnit4.class)
        .setClientType(Control.ClientType.SYNC_CLIENT)
        .setAsyncClientThreads(4)
    int serverPort = startServer(serverArgsBuilder.build());
          }
      }
  private LoadWorker worker;
        .setRespSize(1000);
import io.grpc.benchmarks.proto.WorkerServiceGrpc;
 * distributed under the License is distributed on an "AS IS" BASIS,
            clientReady.setException(t);
import static org.junit.Assert.fail;
import java.util.concurrent.LinkedBlockingQueue;
  private static final Control.ClientArgs MARK = Control.ClientArgs.newBuilder()
        fail("Did not receive stats");
        .setResolution(0.01)
    clientArgsBuilder.getSetupBuilder().getHistogramParamsBuilder()
          }
    for (int i = 0; i < 30; i++) {
        .setRespSize(1000);
        .getPayloadConfigBuilder().getSimpleParamsBuilder().setRespSize(1000);
    int serverPort = startServer(serverArgsBuilder.build());

    assertWorkOccurred(clientObserver);
    StreamObserver<Control.ClientArgs> clientObserver = startClient(clientArgsBuilder.build());

    int serverPort = startServer(serverArgsBuilder.build());
      if (stat.getLatencies().getCount() > 10) {
  }
        .setPort(0)

        .setMaxPossible(60000000000.0);
        workerServiceStub.runServer(new StreamObserver<Control.ServerStatus>() {
    clientArgsBuilder.getSetupBuilder().getHistogramParamsBuilder()
}
        .addServerTargets(serverAddress);
        .setAsyncClientThreads(4)
    }

            port.setException(new RuntimeException("onCompleted() before receiving response"));
          }
  @Test
  private LinkedBlockingQueue<Stats.ClientStats> marksQueue;
          @Override
        });
        .addServerTargets(serverAddress);
    Control.ServerArgs.Builder serverArgsBuilder = Control.ServerArgs.newBuilder();
    Control.ClientArgs.Builder clientArgsBuilder = Control.ClientArgs.newBuilder();
    String serverAddress = "localhost:" + serverPort;
        break;
        .setAsyncClientThreads(4)
/**
    StreamObserver<Control.ClientArgs> clientObserver = workerServiceStub.runClient(
    Stats.ClientStats stat = null;

    serverLifetime =
        .getPayloadConfigBuilder().getSimpleParamsBuilder().setRespSize(1000);
  @Test
 * limitations under the License.
        .getPayloadConfigBuilder().getBytebufParamsBuilder().setReqSize(1000).setRespSize(1000);
            clientReady.setException(
      }
  @Test
    channel = NettyChannelBuilder.forAddress("localhost", port).usePlaintext().build();
  }
          }
    Control.ClientArgs.Builder clientArgsBuilder = Control.ClientArgs.newBuilder();
import io.grpc.benchmarks.Utils;
      // Poll until we get some stats
    clientReady.get(TIMEOUT, TimeUnit.SECONDS);

      .setMark(Control.Mark.newBuilder().setReset(true).build())
      stat = marksQueue.poll(TIMEOUT, TimeUnit.SECONDS);

  private void assertWorkOccurred(StreamObserver<Control.ClientArgs> clientObserver)
    worker = new LoadWorker(port, 0);
    clientArgsBuilder.getSetupBuilder().getPayloadConfigBuilder().getSimpleParamsBuilder()
    } finally {
    clientArgsBuilder.getSetupBuilder().getHistogramParamsBuilder()
          @Override
            if (value.hasStats()) {
        .setResolution(0.01)
        .setPort(0)
    assertWorkOccurred(clientObserver);
          public void onNext(Control.ServerStatus value) {
    System.out.println("Mean " + mean + " ns");
 * Licensed under the Apache License, Version 2.0 (the "License");
    Control.ClientArgs.Builder clientArgsBuilder = Control.ClientArgs.newBuilder();
import org.junit.runners.JUnit4;
  }
    Control.ClientArgs.Builder clientArgsBuilder = Control.ClientArgs.newBuilder();
            port.set(value.getPort());
 *
    if (serverLifetime != null) {
  @Test
  }
    clientArgsBuilder.getSetupBuilder()
 * you may not use this file except in compliance with the License.
    marksQueue = new LinkedBlockingQueue<>();
    Control.ServerArgs.Builder serverArgsBuilder = Control.ServerArgs.newBuilder();
        .setRespSize(1000);

        .setReqSize(1000)
  private WorkerServiceGrpc.WorkerServiceStub workerServiceStub;

            clientReady.set(null);
    double mean = stat.getLatencies().getSum() / stat.getLatencies().getCount();
          @Override
        .addServerTargets(serverAddress);
        .setPort(0)
      .build();
import org.junit.Test;
    serverArgsBuilder.getSetupBuilder()
          }
    clientArgsBuilder.getSetupBuilder()
        .setClientType(Control.ClientType.ASYNC_CLIENT)
        .setAsyncServerThreads(4)
 * You may obtain a copy of the License at
  @Before
    serverArgsBuilder.getSetupBuilder()
 *
    assertThat(stat.hasLatencies()).isTrue();
    int serverPort = startServer(serverArgsBuilder.build());

        });
import static com.google.common.truth.Truth.assertThat;
    Control.ServerArgs.Builder serverArgsBuilder = Control.ServerArgs.newBuilder();
          public void onError(Throwable t) {
    int port = Utils.pickUnusedPort();
  }
        .setRespSize(1000);
    // trigger server startup
        .setResolution(0.01)
 */
    assertWorkOccurred(clientObserver);
import io.grpc.netty.NettyChannelBuilder;
 * Basic tests for {@link io.grpc.benchmarks.driver.LoadWorker}.

      Thread.sleep(300);

  public void setup() throws Exception {
        new StreamObserver<Control.ClientStatus>() {

        .setClientChannels(2)
        .setOutstandingRpcsPerChannel(2)
        .setResolution(0.01)
    clientArgsBuilder.getSetupBuilder()

    StreamObserver<Control.ClientArgs> clientObserver = startClient(clientArgsBuilder.build());
        .setReqSize(1000)
    clientArgsBuilder.getSetupBuilder().getPayloadConfigBuilder().getSimpleParamsBuilder()
  public void tearDown() {
        .setRpcType(Control.RpcType.STREAMING)
      serverLifetime.onCompleted();
      WorkerServiceGrpc.newBlockingStub(channel).quitWorker(Control.Void.getDefaultInstance());
 *
        .setClientChannels(2)
  }
public class LoadWorkerTest {
    assertThat(stat.getLatencies().getMinSeen()).isLessThan(mean);
          public void onNext(Control.ClientStatus value) {
    }
        .setPort(0)
        .getPayloadConfigBuilder().getSimpleParamsBuilder().setRespSize(1000);
    clientObserver.onCompleted();
    serverArgsBuilder.getSetupBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
    clientObserver.onNext(clientArgs);

import org.junit.After;
    clientArgsBuilder.getSetupBuilder().getPayloadConfigBuilder().getBytebufParamsBuilder()
 */
        .setServerType(Control.ServerType.ASYNC_SERVER)
 * See the License for the specific language governing permissions and
    // Start the client
    clientArgsBuilder.getSetupBuilder().getHistogramParamsBuilder()
  private int startServer(Control.ServerArgs serverArgs) throws Exception {
  @After
        .setClientChannels(2)
        .setReqSize(1000)

    String serverAddress = "localhost:" + serverPort;
    assertWorkOccurred(clientObserver);
package io.grpc.benchmarks.driver;
      if (stat == null) {
          @Override
  private StreamObserver<Control.ServerArgs> serverLifetime;
            }
      clientObserver.onNext(MARK);
  }
import java.util.concurrent.TimeUnit;



 * Copyright 2016 The gRPC Authors
    clientArgsBuilder.getSetupBuilder().getPayloadConfigBuilder().getSimpleParamsBuilder()

        .setRpcType(Control.RpcType.STREAMING)
      throws InterruptedException {

        .setRpcType(Control.RpcType.UNARY)
        .setAsyncServerThreads(4)

    final SettableFuture<Integer> port = SettableFuture.create();
    String serverAddress = "localhost:" + serverPort;
        .setMaxPossible(60000000000.0);
          public void onCompleted() {

  public void runUnaryAsyncClosedLoop() throws Exception {
        .addServerTargets(serverAddress);
import org.junit.runner.RunWith;
    final SettableFuture<Void> clientReady = SettableFuture.create();
import org.junit.Before;
          public void onError(Throwable t) {
            port.setException(t);
    String serverAddress = "localhost:" + serverPort;
    serverArgsBuilder.getSetupBuilder()
        .setAsyncServerThreads(4)
    return clientObserver;
    StreamObserver<Control.ClientArgs> clientObserver = startClient(clientArgsBuilder.build());
              marksQueue.add(value.getStats());
        .setOutstandingRpcsPerChannel(1)
                new RuntimeException("onCompleted() before receiving response"));
          public void onCompleted() {
/*
        .setAsyncServerThreads(4)
    clientArgsBuilder.getSetupBuilder()
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void runGenericPingPongAsyncClosedLoop() throws Exception {
    assertThat(stat.getLatencies().getCount()).isLessThan(stat.getLatencies().getSum());
    assertThat(stat.getLatencies().getMaxSeen()).isGreaterThan(mean);
import io.grpc.ManagedChannel;
        .setClientType(Control.ClientType.ASYNC_CLIENT)
        .setServerType(Control.ServerType.ASYNC_SERVER)
  public void runUnaryBlockingClosedLoop() throws Exception {
        .setMaxPossible(60000000000.0);
  private StreamObserver<Control.ClientArgs> startClient(Control.ClientArgs clientArgs)
          }
        .setRpcType(Control.RpcType.UNARY)
    workerServiceStub = WorkerServiceGrpc.newStub(channel);
    }
  }
 * Unless required by applicable law or agreed to in writing, software
    return port.get(TIMEOUT, TimeUnit.SECONDS);
          @Override
          @Override
        .setOutstandingRpcsPerChannel(1)
        .setServerType(Control.ServerType.ASYNC_GENERIC_SERVER)
    Control.ServerArgs.Builder serverArgsBuilder = Control.ServerArgs.newBuilder();
    try {
        .setClientChannels(2)
import io.grpc.benchmarks.proto.Stats;
        .setReqSize(1000)
        .setOutstandingRpcsPerChannel(1)
    worker.start();
  }
import io.grpc.stub.StreamObserver;

      throws Exception {
import com.google.common.util.concurrent.SettableFuture;
  private static final int TIMEOUT = 20;
import io.grpc.benchmarks.proto.Control;
    StreamObserver<Control.ClientArgs> clientObserver = startClient(clientArgsBuilder.build());
        .setServerType(Control.ServerType.ASYNC_SERVER)
