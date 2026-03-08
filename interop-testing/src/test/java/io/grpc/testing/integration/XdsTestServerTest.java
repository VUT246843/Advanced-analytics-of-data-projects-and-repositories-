        : new String[]{"--port=" + port};
  public void check_ipv6() throws Exception {
    XdsTestServer server = new XdsTestServer();
 * limitations under the License.
  public void checkNoAddressType() throws Exception {
package io.grpc.testing.integration;
      throws Exception {


 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  // Simple test to ensure that communication with the server works which includes starting and


 * you may not use this file except in compliance with the License.
    }
  }
import static org.junit.Assert.assertEquals;
    ChannelCredentials creds = InsecureChannelCredentials.create();
@RunWith(JUnit4.class)

  private static ManagedChannel createChannel(int port, String target) {

public class XdsTestServerTest {

  @Test
      server.stop();
/** Unit tests to make sure that the {@link XdsTestServer} is working as expected.

    builder.overrideAuthority("foo.test.google.fr");
    // This ensures that all of the other xds tests aren't broken by the address_type argument.

 * Unless required by applicable law or agreed to in writing, software
import org.junit.Rule;
      ManagedChannel realChannel = createChannel(port, targetServer);

  @Test
  public void check_ipv4_ipv6() throws Exception {
import io.grpc.ManagedChannel;

 */
  @Test
}
import org.junit.runners.JUnit4;
    if (port == 0) {
import io.grpc.testing.GrpcCleanupRule;
    checkConnectionWorks("localhost", "--address_type=IPV4_IPV6");

    checkConnectionWorks("::1", "--address_type=IPV6");
  // stopping the server, creating a channel and doing a unary rpc.
    server.parseArgs(args);
import io.grpc.ChannelCredentials;
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
 */
    ManagedChannelBuilder<?> builder;

        ? new String[]{"--port=" + port, addressTypeArg}
      assertEquals(EMPTY, stub.emptyCall(EMPTY));
/*
    }
    return server;
    try {
  }
  public void check_ipv4() throws Exception {
 * You may obtain a copy of the License at
 * Copyright 2024 The gRPC Authors
  protected static final EmptyProtos.Empty EMPTY = EmptyProtos.Empty.getDefaultInstance();


import io.grpc.ManagedChannelBuilder;
import io.grpc.InsecureChannelCredentials;

      TestServiceGrpc.TestServiceBlockingStub stub = TestServiceGrpc.newBlockingStub(channel);
      throws Exception {
    checkConnectionWorks("localhost", null);
    } catch (Exception e) {
 *
  }
  @Rule
  private static XdsTestServer getAndStartTestServiceServer(int port, String addressTypeArg)

    String[] args = addressTypeArg != null
import org.junit.Test;


import io.grpc.Grpc;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Specifically, that for dualstack communication is handled correctly across address families
    server.start();
    } finally {
 * Licensed under the Apache License, Version 2.0 (the "License");
    XdsTestServer server = getAndStartTestServiceServer(port, addressTypeArg);
      Channel channel = cleanupRule.register(realChannel);
      builder = Grpc.newChannelBuilder(target, creds);
  }
      throw new AssertionError(e);
import org.junit.runner.RunWith;
 * See the License for the specific language governing permissions and
  private void checkConnectionWorks(String targetServer, String addressTypeArg)
  @Test
 *
 *
    int port = Util.pickUnusedPort();
    } else {
  }
 * and that the test server is correctly handling the address_type flag.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      builder = Grpc.newChannelBuilderForAddress(target, port, creds);
  }
import io.grpc.Channel;
    return builder.build();
    checkConnectionWorks("127.0.0.1", "--address_type=IPV4");

