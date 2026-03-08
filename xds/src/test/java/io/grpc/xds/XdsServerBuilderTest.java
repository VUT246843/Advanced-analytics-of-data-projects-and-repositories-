import org.junit.Test;

  }
      throw ex;
/*
    verifyShutdown();
      assertThat(expected).hasMessageThat().contains("Server already built!");
        .isEqualTo(XdsServerTestHelper.BOOTSTRAP_INFO.node().getId());
import io.grpc.xds.XdsListenerResource.LdsUpdate;
    List<? extends SocketAddress> list = xdsServer.getListenSockets();
 *
import java.net.SocketAddress;
import static org.mockito.Mockito.times;
    assertThat(xdsClient.isShutDown()).isTrue();
    Status notFoundStatus = Status.NOT_FOUND.withDescription("not found error");
          settableFuture.set(e);

  @Rule public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
 * You may obtain a copy of the License at
    xdsClient.ldsWatcher.onAmbientError(Status.CANCELLED);
        mock(XdsServerBuilder.XdsServingStatusListener.class);
    XdsServerTestHelper.generateListenerUpdate(
    }
        } catch (Throwable e) {
    assertThat(socketAddress.getAddress().isAnyLocalAddress()).isTrue();
        Throwable throwable = argCaptor.getValue();
import java.util.concurrent.Future;
            tlsContextManager);
      fail("exception expected");
package io.grpc.xds;
  }
  private TlsContextManager tlsContextManager;
    ServerSocket serverSocket = new ServerSocket(0);
    InetSocketAddress socketAddress = (InetSocketAddress) list.get(0);
        mock(XdsServerBuilder.XdsServingStatusListener.class);
    EnvoyServerProtoData.Listener listener = buildTestListener(
  }
        .builder("mock").build();
import org.junit.Rule;
        if (t != null) {

    } catch (IllegalStateException expected) {
  private FakeXdsClient xdsClient = new FakeXdsClient();
import static org.mockito.Mockito.never;
      xdsClient.ldsResource.get(5000, TimeUnit.MILLISECONDS);
        mock(XdsServerBuilder.XdsServingStatusListener.class);
    buildServer(mockXdsServingStatusListener);
import io.grpc.Status;
  }
      } else {
      public void run() {
    XdsServerTestHelper.generateListenerUpdate(
      xdsServer.start();
import static org.mockito.Mockito.reset;
      Future<Throwable> future,
import java.util.concurrent.TimeUnit;
    assertThat(xdsClientPoolFactory.savedBootstrapInfo.node().getId())
      fail("exception expected");
    assertThat(socketAddress.getPort()).isGreaterThan(-1);
    }
        "listener1", "0.0.0.0:" + port, ImmutableList.of(),
  @Test
        verify(mockXdsServingStatusListener, times(1)).onNotServing(argCaptor.capture());
import io.grpc.xds.XdsServerTestHelper.FakeXdsClientPoolFactory;
      throws IOException, InterruptedException, TimeoutException, ExecutionException {

    // create port conflict for start to fail
    xdsServer = cleanupRule.register((XdsServerWrapper) builder.build());
      }
        xdsClient,
          settableFuture.set(null);
  }
  public void xdsServer_discoverState() throws Exception {
import java.util.Map;
    XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener =
    verify(mockXdsServingStatusListener, never()).onNotServing(any(StatusException.class));
    }

import com.google.common.collect.ImmutableList;
import java.util.List;
    xdsServer.shutdown();
    xdsClient.ldsWatcher.onAmbientError(Status.ABORTED);
        mock(XdsServerBuilder.XdsServingStatusListener.class);
    XdsServerTestHelper.generateListenerUpdate(
  private FakeXdsClientPoolFactory xdsClientPoolFactory = new FakeXdsClientPoolFactory(xdsClient);
      assertThat(expected).hasMessageThat().contains("Already started");
import java.net.ServerSocket;
    }
  }
    verifyServer(future, null, null);
      throws IOException {
          throw new ExecutionException(t);
        xdsClient,
      @Override
  public void xdsServerStartSecondUpdateAndError()
    Map<String, ?> b = XdsServerTestHelper.RAW_BOOTSTRAP;
    try {
    tlsContextManager = mock(TlsContextManager.class);
    verifyServer(future, mockXdsServingStatusListener, null);
    try {
  public void xdsServerRestartAfterListenerUpdate()
  @Test
      throws IOException {
    buildServer(null);
          InterruptedException, TimeoutException, ExecutionException {
    builder =
import static org.mockito.Mockito.verify;
      assertThat(expected).hasMessageThat().contains("Server already built!");
    ServerServiceDefinition serverServiceDefinition = io.grpc.ServerServiceDefinition
    assertThat(list).hasSize(1);

    verifyServer(null, mockXdsServingStatusListener, null);
/**
        ArgumentCaptor<Throwable> argCaptor = ArgumentCaptor.forClass(Throwable.class);
    future.get(5000, TimeUnit.MILLISECONDS);

    } catch (IllegalStateException expected) {
    verify(mockXdsServingStatusListener, never()).onNotServing(any(Throwable.class));
            tlsContextManager);
import org.mockito.ArgumentCaptor;
    buildServer(mockXdsServingStatusListener);
      builder.drainGraceTime(-1, TimeUnit.SECONDS);
      assertThat(exception).isNull();
    if (xdsServingStatusListener != null) {
import io.grpc.BindableService;
    Executors.newSingleThreadExecutor().execute(new Runnable() {

      if (settableFuture.isDone()) {
 * limitations under the License.

import io.grpc.ServerServiceDefinition;
        Throwable t = settableFuture.get();
      Throwable exception = future.get(5, TimeUnit.SECONDS);
      }
    try {

  }
    buildBuilder(xdsServingStatusListener);
    port = serverSocket.getLocalPort();
        CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),

        CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
        mock(XdsServerBuilder.XdsServingStatusListener.class);
    verify(mockXdsServingStatusListener).onNotServing(any(StatusException.class));
  @Test
        CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
      builder.xdsServingStatusListener(xdsServingStatusListener);
  private void buildServer(XdsServerBuilder.XdsServingStatusListener xdsServingStatusListener)
    }
    when(mockBindableService.bindService()).thenReturn(serverServiceDefinition);
      throws IOException, InterruptedException, TimeoutException, ExecutionException {
      throws IOException, InterruptedException, TimeoutException, ExecutionException {
    buildBuilder(mockXdsServingStatusListener);
import static org.mockito.Mockito.mock;
    try {
  }

  @Test
    verify(mockXdsServingStatusListener, never()).onNotServing(any(StatusException.class));
 *
    verifyServer(future,null, null);
    xdsServer = cleanupRule.register((XdsServerWrapper) builder.build());
    Throwable exception = future.get(5, TimeUnit.SECONDS);
        mock(XdsServerBuilder.XdsServingStatusListener.class);
      assertThat(expected).hasMessageThat().contains("drain grace time");
    Future<Throwable> future = startServerAsync();
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(listener);
  @Test
  public void drainGraceTime_negativeThrows() throws IOException {
import io.grpc.StatusException;
    reset(mockXdsServingStatusListener);
import static com.google.common.truth.Truth.assertThat;

    Future<Throwable> future = startServerAsync();
import java.util.concurrent.TimeoutException;
      throws InterruptedException, ExecutionException, TimeoutException {
        CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
import static org.mockito.Mockito.any;
 */
  private XdsServerWrapper xdsServer;
            xdsClient,
    if (future != null) {
    xdsClient.deliverLdsUpdate(listenerUpdate);
import static io.grpc.xds.XdsServerTestHelper.buildTestListener;
    xdsClient.ldsWatcher.onAmbientError(Status.ABORTED);
        assertThat(((StatusException) throwable).getStatus()).isEqualTo(notServingStatus);
  @Test
            tlsContextManager);
            tlsContextManager);
// TODO (zivy@): move certain tests down to XdsServerWrapperTest or to XdsSecurityClientServerTest
    XdsServerTestHelper.generateListenerUpdate(
    }
      builder.build();
  }

      builder.addService(mock(BindableService.class));
    Future<Throwable> future = startServerAsync();
  }
  private Future<Throwable> startServerAsync() throws
  }
            port, XdsServerCredentials.create(InsecureServerCredentials.create()));
      XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener,
import java.util.concurrent.Executors;
    verifyServer(null, mockXdsServingStatusListener, null);
        XdsServerBuilder.forPort(
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
  public void xdsServerStartAndShutdownWithXdsServingStatusListener()
    } catch (IllegalStateException expected) {
    } catch (IllegalArgumentException expected) {
        assertThat(throwable).isInstanceOf(StatusException.class);
    serverSocket.close();
import io.grpc.testing.GrpcCleanupRule;
    XdsServerTestHelper.generateListenerUpdate(
        }


        verify(mockXdsServingStatusListener, times(1)).onServing();
      if (notServingStatus != null) {
            tlsContextManager);
    XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener =
    XdsServerTestHelper.generateListenerUpdate(
import io.grpc.xds.XdsServerTestHelper.FakeXdsClient;
        null, tlsContextManager);
import org.junit.runners.JUnit4;
    }
  public void testOverrideBootstrap() throws Exception {
 * Unit tests for {@link XdsServerBuilder}.
  }
import static org.mockito.Mockito.when;
import org.junit.runner.RunWith;
 * Copyright 2019 The gRPC Authors
    buildBuilder(null);
  private int port;
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
    XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener =
 * you may not use this file except in compliance with the License.
    });
import static org.junit.Assert.fail;
    Future<Throwable> future = startServerAsync();
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
  public void xdsServer_startError()
        try {
public class XdsServerBuilderTest {
    assertThat(exception).hasMessageThat().contains("Failed to bind");
        xdsClient,
        }
import java.io.IOException;
            tlsContextManager);
        CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
  @Test
    buildServer(mockXdsServingStatusListener);
 * distributed under the License is distributed on an "AS IS" BASIS,
      fail("exception expected");
 * Unless required by applicable law or agreed to in writing, software
            CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
    XdsServerTestHelper.generateListenerUpdate(

    buildServer(mockXdsServingStatusListener);
  public void xdsServerStartAndShutdown()
            xdsClient,

  }
        verify(mockXdsServingStatusListener, never()).onNotServing(any(Throwable.class));
    xdsServer = cleanupRule.register((XdsServerWrapper) builder.build());
import io.grpc.StatusOr;
    builder.addService(mockBindableService);
    if (mockXdsServingStatusListener != null) {
    return settableFuture;
    builder.overrideBootstrapForTest(b);
@RunWith(JUnit4.class)
  private void verifyShutdown() throws InterruptedException {
  private void verifyServer(
        xdsClient,
    }
    buildServer(mockXdsServingStatusListener);
    XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener =
    } catch (TimeoutException ex) {
    buildServer(null);
  public void xdsServer_2ndSetter_expectException() throws IOException {
    Future<Throwable> future = startServerAsync();
    try {
    reset(mockXdsServingStatusListener);
      }
    verifyServer(future, mockXdsServingStatusListener, null);
import com.google.common.util.concurrent.SettableFuture;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  private XdsServerBuilder builder;
      fail("expected exception");
          xdsServer.start();
    builder.xdsClientPoolFactory(xdsClientPoolFactory);
          throws IOException, InterruptedException, TimeoutException, ExecutionException {
    BindableService mockBindableService = mock(BindableService.class);
    builder.overrideBootstrapForTest(XdsServerTestHelper.RAW_BOOTSTRAP);
    XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener =
  private void buildBuilder(XdsServerBuilder.XdsServingStatusListener xdsServingStatusListener)
  @Test
}
        CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1"),
        tlsContextManager);

  }
      // start() probably failed, so throw its exception
    Future<Throwable> unused = startServerAsync();
      throws IOException, InterruptedException, TimeoutException, ExecutionException {
import io.grpc.InsecureServerCredentials;
import java.net.InetSocketAddress;
 */
import java.util.concurrent.ExecutionException;
    buildBuilder(null);
        xdsClient,
  public void xdsServer_2ndBuild_expectException() throws IOException {
 * Licensed under the Apache License, Version 2.0 (the "License");

 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  @Test
  @Test
    Future<Throwable> future = startServerAsync();
    verify(mockXdsServingStatusListener, never()).onNotServing(any(Throwable.class));
 * See the License for the specific language governing permissions and
    XdsServerBuilder.XdsServingStatusListener mockXdsServingStatusListener =
    reset(mockXdsServingStatusListener);
    assertThat(exception).isInstanceOf(IOException.class);
    xdsServer.awaitTermination(500L, TimeUnit.MILLISECONDS);

    final SettableFuture<Throwable> settableFuture = SettableFuture.create();
      Status notServingStatus)
