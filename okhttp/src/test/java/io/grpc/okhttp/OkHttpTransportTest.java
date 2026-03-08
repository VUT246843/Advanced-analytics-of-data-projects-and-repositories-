  }
import io.grpc.internal.InternalServer;

  }
  @Override
import io.grpc.internal.ClientTransportFactory;
 * You may obtain a copy of the License at
import io.grpc.internal.AbstractTransportTest;
import io.grpc.internal.GrpcUtil;
          .maxInboundMetadataSize(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE)
    fakeClock.forwardNanos(unit.toNanos(offset));
 * See the License for the specific language governing permissions and
          .setAuthority(testAuthority(server))

 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
          .setEagAttributes(eagAttrs()),
package io.grpc.okhttp;
 * Copyright 2016 The gRPC Authors
    clientFactory.close();
 *
import io.grpc.ServerStreamTracer;

  @Override
    return "thebestauthority:" + server.getListenSocketAddress();
  }
    return true;
  protected InternalServer newServer(
          // Although specified here, address is ignored because we never call build.
          .forAddress("localhost", 0)
    return newServer(0, streamTracerFactories);
  protected boolean haveTransportTracer() {
        .buildTransportServers(streamTracerFactories);

        new ClientTransportFactory.ClientTransportOptions()
  @Override
  }
        .flowControlWindow(AbstractTransportTest.TEST_FLOW_CONTROL_WINDOW)
      List<ServerStreamTracer.Factory> streamTracerFactories) {

 */
        transportLogger());
import io.grpc.InsecureServerCredentials;
  @Override
/** Unit tests for OkHttp transport. */
        .forPort(port, InsecureServerCredentials.create())
 * Unless required by applicable law or agreed to in writing, software

 *
        .setTransportTracerFactory(fakeClockTransportTracer)
import java.util.concurrent.TimeUnit;
import org.junit.runners.JUnit4;
    return OkHttpServerBuilder
      int port, List<ServerStreamTracer.Factory> streamTracerFactories) {
import org.junit.runner.RunWith;
  }
          .buildTransportFactory();
  @Override
 *
}
  protected String testAuthority(InternalServer server) {
        new InetSocketAddress("localhost", port),
 * distributed under the License is distributed on an "AS IS" BASIS,

  protected ManagedClientTransport newClientTransport(InternalServer server) {
import io.grpc.internal.FakeClock;

import java.util.List;
  }
  }
 * limitations under the License.
          .usePlaintext()
  private ClientTransportFactory clientFactory =
public class OkHttpTransportTest extends AbstractTransportTest {
  public void releaseClientFactory() {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
import org.junit.After;
    return clientFactory.newClientTransport(
import java.net.InetSocketAddress;
    int port = ((InetSocketAddress) server.getListenSocketAddress()).getPort();


  @Override
    return fakeClock.getTicker().read();
  @After
/*
  @Override
          .setTransportTracerFactory(fakeClockTransportTracer)
      OkHttpChannelBuilder
  protected long fakeCurrentTimeNanos() {
import io.grpc.internal.ManagedClientTransport;
  protected void advanceClock(long offset, TimeUnit unit) {
  private final FakeClock fakeClock = new FakeClock();

  protected InternalServer newServer(
