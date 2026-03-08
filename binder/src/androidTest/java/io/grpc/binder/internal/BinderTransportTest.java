 * <p>This class really just sets up the test environment. All of the actual tests are defined in
  @Override
    super.tearDown();
    // BinderServer is not responsible for the creation of its host Service. The opposite is
import androidx.test.core.app.ApplicationProvider;
import org.junit.runner.RunWith;
    options.setEagAttributes(eagAttrs());
    return newServer(streamTracerFactories);
  public void flowControlPushBack() throws Exception {}
import io.grpc.binder.AndroidComponentAddress;
import org.junit.Ignore;
    // response to a connection) building the gRPC server.
  @Test
 *
  protected String testAuthority(InternalServer server) {
    AndroidComponentAddress addr = HostServices.allocateService(appContext);
    // Android Services, which is arguably not our concern.
  protected InternalServer newServer(
  public void tearDown() throws InterruptedException {
 * You may obtain a copy of the License at
public final class BinderTransportTest extends AbstractTransportTest {

 * Copyright 2020 The gRPC Authors
import io.grpc.internal.ObjectPool;
  private final Context appContext = ApplicationProvider.getApplicationContext();

 *
import io.grpc.binder.HostServices;
import io.grpc.internal.SharedResourcePool;
import java.util.List;
  @Override

 * Unless required by applicable law or agreed to in writing, software
        addr,
  public void serverAlreadyListening() throws Exception {
            .setExecutorPool(serverExecutorPool)
import io.grpc.internal.AbstractTransportTest;
            .setExecutorServicePool(executorServicePool)
      SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);
import android.content.Context;
 * limitations under the License.
  @Override
  protected InternalServer newServer(List<ServerStreamTracer.Factory> streamTracerFactories) {
import java.util.concurrent.Executor;
  public void socketStats() throws Exception {}
import io.grpc.internal.InternalServer;
        new BinderServer.Builder()
import java.util.concurrent.ScheduledExecutorService;
    // Passing this test would require us to manually check that two Server instances aren't,
            .setRawBinderSupplier(() -> binderServer.getHostBinder())
 *     http://www.apache.org/licenses/LICENSE-2.0
    BinderClientTransportFactory.Builder builder =

 * Licensed under the Apache License, Version 2.0 (the "License");
    // network server, that address refers to a network port, and for a BinderServer it
            .setOffloadExecutorPool(offloadExecutorPool);
  @Override

  @Ignore("BinderTransport doesn't report socket stats yet.")
  }

 *
    HostServices.configureService(
    // above, we would actually be testing (and making assumptions about) the precise lifecycle of


  @Override
            .build();
    //
    //
 * AbstractTransportTest.
        HostServices.serviceParamsBuilder()
  @Test

            .setSourceContext(appContext)
}
 *
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
 * See the License for the specific language governing permissions and
  }
    // However, unlike a regular network server, which is responsible for listening on its port, a
    return new BinderClientTransport(builder.buildClientTransportFactory(), addr, options);
  @Ignore("BinderTransport doesn't do message-level flow control yet.")
 * you may not use this file except in compliance with the License.
/**
 * A test for the Android binder based transport.
import org.junit.Test;
        new BinderClientTransportFactory.Builder()
  @Override
  @Test
@RunWith(AndroidJUnit4.class)
    options.setChannelLogger(transportLogger());
 */

  }
  }
  private final ObjectPool<Executor> serverExecutorPool =

import io.grpc.ServerStreamTracer;

      int port, List<ServerStreamTracer.Factory> streamTracerFactories) {
    ClientTransportOptions options = new ClientTransportOptions();
import androidx.test.ext.junit.runners.AndroidJUnit4;
      SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);
import org.junit.After;
    // the case, with the host Android Service (itself created by the Android platform in
            .setListenAddress(addr)
package io.grpc.binder.internal;
    // created with the same Android Service class, but due to the "inversion of control" described
    AndroidComponentAddress addr = (AndroidComponentAddress) server.getListenSocketAddress();
import io.grpc.internal.GrpcUtil;
            .setScheduledExecutorPool(executorServicePool)
  }
    return binderServer;
            .setStreamTracerFactories(streamTracerFactories)

    BinderServer binderServer =
    return ((AndroidComponentAddress) server.getListenSocketAddress()).getAuthority();
/*
  }
 */


      SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);

            .build());
  @Ignore("This test isn't appropriate for BinderTransport.")
  @Override
    // refers to an Android Service class declared in an applications manifest.
  private final ObjectPool<ScheduledExecutorService> executorServicePool =
  @Override
import io.grpc.internal.ManagedClientTransport;
  private final ObjectPool<Executor> offloadExecutorPool =
    HostServices.awaitServiceShutdown();
    // This test asserts that two Servers can't listen on the same SocketAddress. For a regular
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @After
 * distributed under the License is distributed on an "AS IS" BASIS,

  protected ManagedClientTransport newClientTransport(InternalServer server) {
