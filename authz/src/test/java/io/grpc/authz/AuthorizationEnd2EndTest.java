    return SimpleServiceGrpc.newBlockingStub(channel);
        + "   {"

        + " ],"
        + "     }"
        100, TimeUnit.MILLISECONDS, fakeClock.getScheduledExecutorService());
    } catch (StatusRuntimeException sre) {
    String policy = "{"
  public void staticAuthzDeniesRpcWithPrincipalsFieldOnUnauthenticatedConnectionTest() 
        + "       ]"
        + "     \"name\": \"allow_ClientStreamingRpc\","
  public void fileWatcherAuthzDeniesRpcEmptyDenyNoMatchInAllowTest() throws Exception {
      fail("exception expected");
        + "   }"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + "     \"request\": {"
      assertThat(sre).hasMessageThat().isEqualTo(
        + "   {"
        + "   {"
        .build();

        + " ]"
    closeable.close();
        + "     \"name\": \"allow_UnaryRpc\","
    return interceptor;
  @After
import io.grpc.ChannelCredentials;
import io.grpc.TlsServerCredentials;
        + "     }"
      fail("exception expected");
          "PERMISSION_DENIED: Access Denied");
        + "}";
      assertThat(sre).hasMessageThat().isEqualTo(
        + "       ]"
        + " \"allow_rules\": ["
        + " \"name\" : \"authz\" ,"
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + " ]"
        + " \"allow_rules\": ["
  }
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
        + " \"deny_rules\": ["
    } catch (StatusRuntimeException sre) {
        + " ]"
        createFileWatcherAuthorizationInterceptor(policyFile);
  }
  }
        + "       \"paths\": ["
        + " \"allow_rules\": ["
        + "     \"name\": \"allow_ClientStreamingRpc\","
        + "   }"
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static final String SERVER_0_KEY_FILE = "server0.key";
      respOb.onNext(SimpleResponse.getDefaultInstance());
        100, TimeUnit.MILLISECONDS, fakeClock.getScheduledExecutorService());
        + "       ]"
    }
        + " \"deny_rules\": ["
        + "   }"
import io.grpc.ServerCredentials;

        + "}";
    FileWatcherAuthorizationServerInterceptor interceptor = 
    }
import io.grpc.StatusRuntimeException;
import java.nio.file.Paths;

      fail("exception expected");
        + "         \"*/UnaryRpc\""

    String policy = "{"
  @Test
        .build();
    rewriteAuthorizationPolicy(invalidPolicy);
        + "     \"name\": \"allow_all\""
        + " \"allow_rules\": ["
        + "   }"
        + "     }"
        + "   }"
        + "   }"
        createFileWatcherAuthorizationInterceptor(policyFile);
    try {
    String policy2 = "{"
        + "       ]"
        + "   }"
    String policy = "{"
        100, TimeUnit.MILLISECONDS, fakeClock.getScheduledExecutorService());
    getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "         \"foo\""

    String policy = "{"
        + "   }"
        + "     }"
    return interceptor;
        + "     }"
            .overrideAuthority("foo.test.google.com.au")
        + " ]"
        + "     }"
    getStub().unaryRpc(SimpleRequest.getDefaultInstance());
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "   }"
    }

        + "       ]"
    }
  public static final String CLIENT_0_PEM_FILE = "client.pem";
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + "}";
        + "       \"paths\": ["
        + " \"name\" : \"authz\" ,"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + " ],"
        + "}";
import java.util.concurrent.TimeUnit;
    rewriteAuthorizationPolicy(validPolicy2);
  }
        + "       \"paths\": ["
        + "       \"paths\": ["
        + "         \"*/UnaryRpc\""
        + "   {"
        createFileWatcherAuthorizationInterceptor(policyFile);

        + "     \"name\": \"allow_all\""

        + "     }"
        + "         \"*/ClientStreamingRpc\""
        + "       ],"
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
      assertThat(sre).hasMessageThat().isEqualTo(
        + "       ]"
        + " ],"
    closeable.close();
        + "}";
          "PERMISSION_DENIED: Access Denied");
                .addService(new SimpleServiceImpl())
        + "}";
  }
                .build()

  private SimpleServiceGrpc.SimpleServiceBlockingStub getStub(
        + "   }"
        + "       \"paths\": ["
        + "       ]"
        + "     \"name\": \"deny_UnaryRpc\","
import static org.junit.Assert.assertNotNull;
    try {
    Closeable closeable = interceptor.scheduleRefreshes(
        + " \"allow_rules\": ["
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + "     \"name\": \"deny_UnaryRpc\","
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
    // Next reload is yet to take place. validPolicy1 remains the active policy.
        + " ],"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
  private AuthorizationServerInterceptor createStaticAuthorizationInterceptor(
        + "     \"source\": {"
        + "       \"principals\": [\"\"]"

  public void fileWatcherAuthzAllowsRpcNoMatchInDenyMatchInAllowTest() throws Exception {
    // Reload is yet to take place at 100ns. policy1 will be active here.
    String policy = "{"
        + "     \"request\": {"
    return SimpleServiceGrpc.newBlockingStub(channel);
import org.junit.Test;
import io.grpc.testing.protobuf.SimpleRequest;

        + "   {"
        + " ]"
        + "         \"*/UnaryRpc\""
    getStub(channelCredentials).unaryRpc(SimpleRequest.getDefaultInstance());
        + "         \"*/UnaryRpc\""
        + "       \"paths\": ["
        createFileWatcherAuthorizationInterceptor(policyFile);
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
    String invalidPolicy = "{}";
        + "         \"*/ClientStreamingRpc\""
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());

        + "   }"
  @Test
        + "       ]"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
import io.grpc.TlsChannelCredentials;
        + " \"allow_rules\": ["
        + "   {"
        + "   }"
        + "           \"values\": [\"/dev/path/*\"]"
      assertThat(sre).hasMessageThat().isEqualTo(
  }
  public void staticAuthzDeniesRpcEmptyDenyNoMatchInAllowTest() throws Exception {
        + "     \"name\": \"allow_authenticated\","
      String authorizationPolicy) throws Exception {
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
        + "}";
                .intercept(authzInterceptor)
        + " \"name\" : \"authz\" ,"
    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> respOb) {
        + "}";
import org.junit.runner.RunWith;
    String validPolicy1 = "{"
    if (channel == null) {
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
  public void staticAuthzDeniesRpcMatchInDenyNoMatchInAllowTest() throws Exception {
          "PERMISSION_DENIED: Access Denied");
    closeable.close();
  public void staticAuthzAllowsRpcWithPrincipalsFieldOnMtlsAuthenticatedConnectionTest() 

        + " ]"
    AuthorizationServerInterceptor interceptor =
        + " \"name\" : \"authz\" ,"
        100, TimeUnit.NANOSECONDS, fakeClock.getScheduledExecutorService());
    rewriteAuthorizationPolicy(policy2);
import io.grpc.ManagedChannel;
        + "   {"
    }
    // Reload will take place which skips the invalidPolicy. validPolicy1 remains
    FileWatcherAuthorizationServerInterceptor interceptor = 
        + "   }"
    }
public class AuthorizationEnd2EndTest {
        100, TimeUnit.NANOSECONDS, fakeClock.getScheduledExecutorService());
    } catch (StatusRuntimeException sre) {
        + "         \"*/ClientStreamingRpc\""
        + "         }"
  public static final String CLIENT_0_KEY_FILE = "client.key";
      fail("exception expected");
    FileWatcherAuthorizationServerInterceptor interceptor =
      fail("exception expected");
        + "         \"*/UnaryRpc\""
  public void staticAuthzAllowsRpcNoMatchInDenyMatchInAllowTest() throws Exception {
  @Test
        + "     }"
      assertThat(sre).hasMessageThat().isEqualTo(
    String policy = "{"
        + "   {"

      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
import io.grpc.testing.protobuf.SimpleResponse;
        + " \"deny_rules\": ["
    String policy = "{"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + "   }"
    // the active policy.
        100, TimeUnit.MILLISECONDS, fakeClock.getScheduledExecutorService());
          "PERMISSION_DENIED: Access Denied");
import java.nio.file.Files;
@RunWith(JUnit4.class)
        + "     }"
        + "     }"
    } catch (StatusRuntimeException sre) {
    channel = Grpc.newChannelBuilderForAddress(
    Closeable closeable = interceptor.scheduleRefreshes(
  public static final String SERVER_0_PEM_FILE = "server0.pem";
    FileWatcherAuthorizationServerInterceptor interceptor = 
        + "       \"headers\": ["
        + " ]"
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
    }
      respOb.onCompleted();
  public void staticAuthzAllowsRpcWithPrincipalsFieldOnTlsAuthenticatedConnectionTest() 
        + "   }"
        + "   }"
        .clientAuth(ClientAuth.REQUIRE)
        + "     \"request\": {"
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
    try {

  @Test
    String policy = "{"
        + "       ]"
    assertEquals(1, fakeClock.forwardNanos(2));
 * You may obtain a copy of the License at
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
        + "       ],"
  public void staticAuthzAllowsRpcEmptyDenyMatchInAllowTest() throws Exception {
        + " \"name\" : \"authz\" ,"
}
      fail("exception expected");
      ChannelCredentials channelCredentials) {
        + "           \"key\": \"dev-path\","
 */
  public void fileWatcherAuthzDeniesRpcMatchInDenyAndAllowTest() throws Exception {
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "         \"*/UnaryRpc\""
        createFileWatcherAuthorizationInterceptor(policyFile);
        + "   }"
        + "   {"
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
import static org.junit.Assert.fail;
        + "         \"*/ClientStreamingRpc\""
        + "     \"name\": \"allow_UnaryRpc\","
    try {
        + " \"allow_rules\": ["
        .clientAuth(ClientAuth.OPTIONAL)
      assertThat(sre).hasMessageThat().isEqualTo(
  @Test
        + "     \"name\": \"allow_ClientStreamingRpc\","
        + " \"allow_rules\": ["
        + "     \"name\": \"deny_UnaryRpc\","
  public void fileWatcherAuthzDeniesRpcMatchInDenyNoMatchInAllowTest() throws Exception {
        + "     \"name\": \"allow_ClientStreamingRpc\","
        + "       \"principals\": [\"*\"]"
        + "       ]"
    // Reload is yet to take place at 100ns. validPolicy will be active here.
        + "         \"*/ClientStreamingRpc\""
        + "     \"request\": {"
        createFileWatcherAuthorizationInterceptor(policyFile);
  }
        + "     \"source\": {"
        + "           \"key\": \"dev-path\","
        .build();
        + " ]"
        + " ]"
        + " \"name\" : \"authz\" ,"
    String policy = "{"
          "PERMISSION_DENIED: Access Denied");
        .build();
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
      fail("exception expected");
  }
        + "   {"
import org.junit.After;
        + "   }"
        throws Exception {
    String policy = "{"
      channel = Grpc.newChannelBuilderForAddress(
        + "       \"paths\": ["
      assertThat(sre).hasMessageThat().isEqualTo(
 * See the License for the specific language governing permissions and
    createTempAuthorizationPolicy(policy1);
import java.io.Closeable;
    createTempAuthorizationPolicy(policy);
import static com.google.common.truth.Truth.assertThat;
    FileWatcherAuthorizationServerInterceptor interceptor = 
    } catch (StatusRuntimeException sre) {
    Closeable closeable = interceptor.scheduleRefreshes(
      assertThat(sre).hasMessageThat().isEqualTo(
        "localhost", server.getPort(), channelCredentials)
        + "       ]"
    getStub().unaryRpc(SimpleRequest.getDefaultInstance());
    } catch (StatusRuntimeException sre) {
        + " \"deny_rules\": ["
        + "         \"*/UnaryRpc\""
        + "   {"
        + " ]"
        + " ]"
        + "   {"
        + "     \"source\": {"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());

        + "}";
          "PERMISSION_DENIED: Access Denied");
    try {
            "PERMISSION_DENIED: Access Denied");
import io.grpc.Grpc;
        + "     \"name\": \"deny_UnaryRpc\","
  private File policyFile;
        + "   {"
import io.grpc.ServerInterceptor;
        + "}";
        + "   }"
        + " \"name\" : \"authz\" ,"
        + " \"allow_rules\": ["
    // Reload occurs making validPolicy2 the active policy.
    // the active policy.
  @Test
    closeable.close();
        + "       \"paths\": ["
        + "       ]"
        + "         {"
        + "   }"
        + "     }"
        + "   {"


          "PERMISSION_DENIED: Access Denied");
        + "       \"headers\": ["
 *
    if (server != null) {

  public void staticAuthzDeniesRpcMatchInDenyAndAllowTest() throws Exception {
        + "   }"
    initServerWithAuthzInterceptor(interceptor, serverCredentials);
  @Test
  }
    }
    } catch (StatusRuntimeException sre) {
        + "     \"request\": {"
        + " ],"
  }
        100, TimeUnit.NANOSECONDS, fakeClock.getScheduledExecutorService());
  @Test
    } catch (StatusRuntimeException sre) {
        + "     \"request\": {"
    closeable.close();
        + "       \"paths\": ["
    if (channel != null) {
      assertThat(sre).hasMessageThat().isEqualTo(
  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
  }
    }
  @Test
      assertThat(sre).hasMessageThat().isEqualTo(
        + "     }"
          "PERMISSION_DENIED: Access Denied");
  public void fileWatcherAuthzDeniesRpcNoMatchInDenyAndAllowTest() throws Exception {
        + "   {"
        + "         \"*/UnaryRpc\""
import java.io.File;
        + "       ]"
      fail("exception expected");
        + "     \"request\": {"
        + "   {"
        + " \"allow_rules\": ["
        + "     \"request\": {"
        + "     \"request\": {"
    closeable.close();
        + " ]"
        + "     \"source\": {"
 * Copyright 2022 The gRPC Authors
import io.grpc.testing.protobuf.SimpleServiceGrpc;
        + "     \"name\": \"allow_UnaryRpc\","
    } catch (StatusRuntimeException sre) {
        + " \"deny_rules\": ["
  }
  }
    try {
        + " \"deny_rules\": ["

        + "     }"
        + " ],"
    getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + " ],"
        + "   }"
      fail("exception expected");
        + "       ]"
      policyFile.delete();
        + "         \"*/ClientStreamingRpc\""
import org.junit.runners.JUnit4;
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
    try {
        + " \"name\" : \"authz\" ,"
        + " ]"
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "     }"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + " \"name\" : \"authz\" ,"
        + "       ]"

    String validPolicy = "{"
        + "   }"
    }
          "PERMISSION_DENIED: Access Denied");
        + "   }"
  }
    createTempAuthorizationPolicy(policy);
        + " \"name\" : \"authz\" ,"
        + " ]"
        + " \"deny_rules\": ["
      fail("exception expected");
      assertThat(sre).hasMessageThat().isEqualTo(
        + "   {"
  private SimpleServiceGrpc.SimpleServiceBlockingStub getStub() {
        + "         \"*/UnaryRpc\""
    } catch (StatusRuntimeException sre) {
  public void fileWatcherAuthzInvalidPolicySkipRefreshTest() throws Exception {
        + "     \"name\": \"deny_UnaryRpc\","
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + "   {"
            .build();
    assertNotNull(policyFile);
        + "         \"*/ClientStreamingRpc\""
      assertThat(sre).hasMessageThat().isEqualTo(
        + "       ]"
    FileWatcherAuthorizationServerInterceptor interceptor = 
      channel.shutdown();
        .trustManager(TlsTesting.loadCert(CA_PEM_FILE))
        + " \"name\" : \"authz\" ,"
        + " \"allow_rules\": ["

    String invalidPolicy = "{}";
        + "       \"paths\": ["
    @Override
    try {
        + "     \"name\": \"allow_ClientStreamingRpc\","
    server = Grpc.newServerBuilderForPort(0, serverCredentials)
    try {
  public void fileWatcherAuthzAllowsRpcEmptyDenyMatchInAllowTest() throws Exception {
  public void fileWatcherAuthzValidPolicyRefreshTest() throws Exception {
        + " \"allow_rules\": ["
    createTempAuthorizationPolicy(policy);
    Closeable closeable = interceptor.scheduleRefreshes(
    FileWatcherAuthorizationServerInterceptor interceptor = 

        AuthorizationServerInterceptor.create(authorizationPolicy);
      fail("exception expected");
        + "     }"
        + "       ]"
        + "       \"principals\": [\"*\", \"\"]"
    assertEquals(0, fakeClock.forwardNanos(99));
        + "     \"name\": \"allow_UnaryRpc\","
  }
      ServerInterceptor authzInterceptor, ServerCredentials serverCredentials) throws Exception {
        100, TimeUnit.MILLISECONDS, fakeClock.getScheduledExecutorService());
import io.grpc.testing.TlsTesting;
    } catch (StatusRuntimeException sre) {
    try {
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
        + "}";
        + "     \"name\": \"allow_ClientStreamingRpc\","
        + " \"deny_rules\": ["
        + "     \"request\": {"
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "       \"paths\": ["
        + "     \"request\": {"
          "PERMISSION_DENIED: Access Denied");
        throws Exception {
    String policy = "{"
        + "       \"paths\": ["
    }
  private ManagedChannel channel;
  }
        + " \"deny_rules\": ["
        + "   {"
        + "         \"*/UnaryRpc\""
    assertEquals(0, fakeClock.forwardNanos(98));
        + "   {"
 *
    assertEquals(1, fakeClock.forwardNanos(2));
        "localhost", server.getPort(), InsecureChannelCredentials.create())
        + "         {"
        + "     \"request\": {"
import io.grpc.InsecureServerCredentials;
            "PERMISSION_DENIED: Access Denied");
  }
    Files.write(Paths.get(policyFile.getAbsolutePath()), newPolicy.getBytes(UTF_8));
  }
  @Test
        + "       ]"
        + " \"name\" : \"authz\" ,"

        + "       \"paths\": ["
  @Test
            "PERMISSION_DENIED: Access Denied");
        100, TimeUnit.MILLISECONDS, fakeClock.getScheduledExecutorService());
        + "         \"*/UnaryRpc\""
        + "   }"
  private FileWatcherAuthorizationServerInterceptor 

        + "       ]"
  @Test
        + " \"allow_rules\": ["
        .build();
                .start();
/*
        + "}";
    FileWatcherAuthorizationServerInterceptor interceptor = 
        + " \"name\" : \"authz\" ,"
        + "     \"name\": \"deny_UnaryRpc\","
        + "       ]"
        + "     \"request\": {"
        + "       \"paths\": ["
    // Reload is yet to take place at 100ns. validPolicy1 will be active here.
    createTempAuthorizationPolicy(policy);
        + "   {"
        + "       \"paths\": ["
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
        + " ]"
    initServerWithAuthzInterceptor(interceptor, serverCredentials);
        + "     \"name\": \"allow_tls\","
import static org.junit.Assert.assertEquals;
        + " \"allow_rules\": ["
        + " \"allow_rules\": ["
        + " \"name\" : \"authz\" ,"
        + "   }"
    createTempAuthorizationPolicy(policy);
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "     \"request\": {"
      fail("exception expected");
        .keyManager(TlsTesting.loadCert(SERVER_0_PEM_FILE), TlsTesting.loadCert(SERVER_0_KEY_FILE))
    FileWatcherAuthorizationServerInterceptor interceptor = 
        + "       \"paths\": ["
        + "     }"
        + "   {"
    try {
    assertEquals(1, fakeClock.forwardNanos(2));
  public void fileWatcherAuthzRecoversFromReloadTest() throws Exception {
    try {

  }
 * Unless required by applicable law or agreed to in writing, software
        + "     \"name\": \"deny_foo\","
        + "     \"request\": {"
        + " \"allow_rules\": ["
        + " \"name\" : \"authz\" ,"
        + "           \"values\": [\"/dev/path/*\"]"
import io.grpc.TlsServerCredentials.ClientAuth;
import static java.nio.charset.StandardCharsets.UTF_8;
    Closeable closeable = interceptor.scheduleRefreshes(
    assertNotNull(interceptor);
    } catch (StatusRuntimeException sre) {
    String policy1 = "{"
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());
 * limitations under the License.
      assertThat(sre).hasMessageThat().isEqualTo(
        + "         \"*/UnaryRpc\""
    }
        + " ],"
  }
    try {
        + "       \"paths\": ["
        + " \"name\" : \"authz\" ,"
  private void initServerWithAuthzInterceptor(
  }
      assertThat(sre).hasMessageThat().isEqualTo(
        + "     \"name\": \"allow_mtls\","
        + "     }"
        + "     \"source\": {"
          "PERMISSION_DENIED: Access Denied");
        + " ]"
        + "}";
        + "         }"
    try {
        + "   {"
    String validPolicy2 = "{"
        + "       \"paths\": ["
    // Reload will take place which skips the invalidPolicy. validPolicy remains
        + " ],"
    }
    FileWatcherAuthorizationServerInterceptor interceptor = 
  public void tearDown() {
        + "}";
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
    getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        .trustManager(TlsTesting.loadCert(CA_PEM_FILE))
    Closeable closeable = interceptor.scheduleRefreshes(

        + "     }"
        + "       ]"
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
    }
 *
  private FakeClock fakeClock = new FakeClock();
        + "         \"foo\""
    } catch (StatusRuntimeException sre) {
    try {
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
  }
    assertEquals(1, fakeClock.forwardNanos(2));
    initServerWithAuthzInterceptor(interceptor, InsecureServerCredentials.create());

        + "       ]"
        + "     \"request\": {"
    }
        + "   }"
        + "     \"name\": \"allow_ClientStreamingRpc\","
    closeable.close();
        + "     }"
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
        + "     }"
        .keyManager(TlsTesting.loadCert(CLIENT_0_PEM_FILE), TlsTesting.loadCert(CLIENT_0_KEY_FILE))
      fail("exception expected");
        + " \"name\" : \"authz\" ,"
        + " \"name\" : \"authz\" ,"
  }
        + "   {"
  public void staticAuthzDeniesRpcNoMatchInDenyAndAllowTest() throws Exception {
        + "}";
        + "}";
  @Test
  @Test
    Closeable closeable = interceptor.scheduleRefreshes(
      createFileWatcherAuthorizationInterceptor(File policyFile) throws Exception {
import io.grpc.InsecureChannelCredentials;
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
    getStub(channelCredentials).unaryRpc(SimpleRequest.getDefaultInstance());
        + " \"allow_rules\": ["
        + "         \"*/ClientStreamingRpc\""
import io.grpc.internal.FakeClock;
    } catch (StatusRuntimeException sre) {
        + " \"name\" : \"authz\" ,"
        + "     \"name\": \"allow_ClientStreamingRpc\","
    String policy = "{"
        + "       \"paths\": ["
        + " ]"
        + "   {"
        + "     \"request\": {"
    // Reload will take place making policy2 the active policy.
    assertEquals(0, fakeClock.forwardNanos(99));

    Files.write(Paths.get(policyFile.getAbsolutePath()), authorizationPolicy.getBytes(UTF_8));
        createFileWatcherAuthorizationInterceptor(policyFile);
        .trustManager(TlsTesting.loadCert(CA_PEM_FILE))
    if (policyFile != null) {
        + "   {"
    }
  }
        + "     \"request\": {"
        + "     }"
        + "     \"name\": \"allow_all\""
  @Test
      fail("exception expected");
        createFileWatcherAuthorizationInterceptor(policyFile);
import io.grpc.stub.StreamObserver;
    Closeable closeable = interceptor.scheduleRefreshes(
        .keyManager(TlsTesting.loadCert(SERVER_0_PEM_FILE), TlsTesting.loadCert(SERVER_0_KEY_FILE))
        + " \"name\" : \"authz\" ,"
import io.grpc.Server;
        + "     \"name\": \"deny_UnaryRpc\","
          "PERMISSION_DENIED: Access Denied");
    createTempAuthorizationPolicy(policy);
        + "     \"request\": {"
    } catch (StatusRuntimeException sre) {
    String policy = "{"
  }
  }
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
    getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "     }"
    Closeable closeable = interceptor.scheduleRefreshes(
      server.shutdown();
        + "       \"principals\": ["
        + "         \"*/UnaryRpc\""
        + "       \"paths\": ["
        FileWatcherAuthorizationServerInterceptor.create(policyFile);
      assertThat(sre).hasMessageThat().isEqualTo(
  private void rewriteAuthorizationPolicy(String newPolicy) throws Exception {
        + "     \"request\": {"
    closeable.close();
        + "       \"principals\": ["
    assertEquals(0, fakeClock.forwardNanos(99));
        + "   }"
    }
    assertNotNull(interceptor);
        + "   }"
      fail("exception expected");
        + "       \"paths\": ["
    closeable.close();
        + " \"allow_rules\": ["
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
    policyFile = File.createTempFile("temp", "json");

        + "   {"
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
        + "}";
        + "}";
        + " \"allow_rules\": ["
        + " ]"
    createTempAuthorizationPolicy(validPolicy1);

        + "   {"
      getStub().unaryRpc(SimpleRequest.getDefaultInstance());
    String policy = "{"
        throws Exception {
        + "     \"name\": \"deny_foo\","
        createFileWatcherAuthorizationInterceptor(policyFile);
        + " ]"
        + "     \"name\": \"allow_UnaryRpc\","
  @Test
        + " \"allow_rules\": ["
 *     http://www.apache.org/licenses/LICENSE-2.0
        + "}";
  public static final String CA_PEM_FILE = "ca.pem";
    createTempAuthorizationPolicy(validPolicy);
  @Test

    String policy = "{"
        + " ]"
  @Test
        + "     \"request\": {"
package io.grpc.authz;
    AuthorizationServerInterceptor interceptor = createStaticAuthorizationInterceptor(policy);
        + "     }"
    }
    }
        .trustManager(TlsTesting.loadCert(CA_PEM_FILE))
        + "     }"
  }
        + "     }"
        + "}";
  private Server server;
        + "     }"
        + "   {"
    rewriteAuthorizationPolicy(invalidPolicy);
  private void createTempAuthorizationPolicy(String authorizationPolicy) throws Exception {
        + "       ]"
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
        + "     \"name\": \"allow_UnaryRpc\","
