  protected ServerBuilder<?> getServerBuilder() {
    Tomcat
    http2Protocol.setOverheadWindowUpdateThreshold(0);
  @Ignore("Tomcat is not able to send trailer only")

import io.grpc.ServerBuilder;
import org.junit.Test;
  @Test
}
  }
 *
      server.stop();
        .addServlet(
      server.start();
  @Test
import java.io.File;
    FileUtils.deleteDirectory(new File("tomcat.0"));
import org.apache.tomcat.util.http.fileupload.FileUtils;
      throw new AssertionError(e);
import org.apache.coyote.http2.Http2Protocol;
 * See the License for the specific language governing permissions and
  @Ignore("Tomcat is not able to send trailer only")
 * You may obtain a copy of the License at


    } catch (LifecycleException e) {


  @Override
  @Override
            new GrpcServlet(((ServletServerBuilder) builer).buildServletAdapter()))
    super.tearDown();
  @Override
import org.junit.AfterClass;
    InternalNettyChannelBuilder.setStatsEnabled(builder, false);
      throw new RuntimeException(e);

    Context ctx = server.addContext(MYAPP, new File("build/tmp").getAbsolutePath());
 * Licensed under the Apache License, Version 2.0 (the "License");
  protected boolean metricsExpected() {

import org.junit.Ignore;
 * you may not use this file except in compliance with the License.
 */
  @Test
import io.grpc.testing.integration.AbstractInteropTest;
  // FIXME
import io.grpc.ManagedChannelBuilder;
    port = server.getConnector().getLocalPort();
  @Override
  @Test
  private static final String HOST = "localhost";

  public void gracefulShutdown() {}
import io.grpc.netty.NettyChannelBuilder;
    return false; // otherwise re-test will not work
  @Override

import org.apache.catalina.startup.Tomcat;
  protected ManagedChannelBuilder<?> createChannelBuilder() {
  private static final String MYAPP = "/grpc.testing.TestService";
  public void emptyStream() {}
    }
  @Override
  public void specialStatusMessage() {}
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.apache.catalina.LifecycleException;
    try {
  @Test
/*
    return builder;
    server.getConnector().addUpgradeProtocol(http2Protocol);
    // Explicitly disable safeguards against malicious clients, as some unit tests trigger these
 * Copyright 2018 The gRPC Authors
  public void unimplementedMethod() {}
 *
 * limitations under the License.
  @Override
            ctx, "io.grpc.servlet.TomcatInteropTest",
    http2Protocol.setOverheadCountFactor(0);
package io.grpc.servlet;
  }
public class TomcatInteropTest extends AbstractInteropTest {
    Http2Protocol http2Protocol = new Http2Protocol();
  @After
import org.junit.After;
  }
import org.apache.catalina.Context;

  @AfterClass
    server.setPort(0);
                                  .usePlaintext()
  protected void startServer(ServerBuilder<?> builer) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Ignore("Tomcat is not able to send trailer only")
  @Ignore("Tomcat is not able to send trailer only")
import io.grpc.netty.InternalNettyChannelBuilder;

  public void statusCodeAndMessage() {}
  public static void cleanUp() throws Exception {

    builder.intercept(createCensusStatsClientInterceptor());

    }
    http2Protocol.setOverheadDataThreshold(0);
  }
                                  .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
    return new ServletServerBuilder().maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
    } catch (LifecycleException e) {
  @Test
  public void timeoutOnSleepingServer() {}

 * Unless required by applicable law or agreed to in writing, software
 *
    try {
  }
    server = new Tomcat();

  }

  @Override
  @Override
/**


    http2Protocol.setOverheadContinuationThreshold(0);
  private int port;
  @Override
    ctx.addServletMappingDecoded("/*", "io.grpc.servlet.TomcatInteropTest");
        .setAsyncSupported(true);
 */
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(HOST, port)

  private Tomcat server;
  @Ignore("Tomcat is broken on client GOAWAY")
  public void tearDown() {
  @Ignore("Tomcat is not able to send trailer only")
 * Interop test for Tomcat server and Netty client.
