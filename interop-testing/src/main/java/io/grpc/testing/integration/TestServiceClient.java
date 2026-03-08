        break;
import static org.junit.Assert.assertNotEquals;
      case PICK_FIRST_UNARY: {
          nettyBuilder = NettyChannelBuilder.forAddress(serverHost, serverPort, channelCredentials);
      }
      } else if ("service_account_key_file".equals(key)) {
          .build();
              .setBody(ByteString.copyFrom(new byte[314159])))
      OAuth2Credentials credentials = OAuth2Credentials.create(accessToken);
      }
      } else if ("grpc_version".equals(key)) {
        if (serverHostOverride != null) {
          + "\n                              Default " + c.useAlts
          + "\n  --test_case=TESTCASE        Test case to run. Default " + c.testCase
  private synchronized void tearDown() {

      }
  public static void main(String[] args) throws Exception {
      if (serviceConfig != null) {
    if (additionalMd.length() == 0) {
      assertTrue("Received username: " + response.getUsername(),
          + "\n  --use_upgrade=true|false    Whether to use the h2c Upgrade mechanism."
      } else if ("soak_overall_timeout_seconds".equals(key)) {
            (currentChannel) -> tester.createNewChannel(currentChannel));
          .setPayload(Payload.newBuilder()
          + "\n                              tests: rpc_soak and channel_soak. Default "
        tester.largeUnary();
  static final CallOptions.Key<AtomicReference<TestOrcaReport>>
        if (!"2".equals(value)) {
        serverHost = value;
          .setBody(ByteString.copyFrom(new byte[314159])))
      }
            soakMaxFailures,
import io.grpc.okhttp.OkHttpChannelBuilder;
          .setCpuUtilization(0.29309)
        break;
        } else {
    }
      SimpleResponse firstResponse = blockingStub.unaryCall(request);
        usage = true;
      metadata.put(key, parts[1]);
      for (int i = 0; i < numTimes; i++) {
      String strTestcase = testCase.toString();
        defaultServiceAccount = value;
      case TIMEOUT_ON_SLEEPING_SERVER: {
    client.parseArgs(args);
        break;
        if (addMdInterceptor != null) {
  private void runTest(TestCases testCase) throws Exception {
    }
          + "\n                              string as the default service config."
        }
    public void perRpcCreds(String jsonKey, InputStream credentialsStream, String oauthScope)
      case STATUS_CODE_AND_MESSAGE: {

     *  reports.
        soakPerIterationMaxAcceptableLatencyMs = Integer.parseInt(value);
        }
      assertResponse(goldenResponse, response);
    protected boolean metricsExpected() {
      assertThat(queue.take()).isInstanceOf(StreamingOutputCallResponse.class);
      case JWT_TOKEN_CREDS: {
      metadata.put(userIpKey, "1.2.3.4");
        if (serverPort == 0) {
      assertFalse(response.getOauthScope().isEmpty());
        if (serviceConfig != null) {
      assertEquals(314159, response.getPayload().getBody().size());
      }
      assertTrue("Received oauth scope: " + response.getOauthScope(),
        if (localHandshakerPort > -1) {
      final SimpleRequest request = SimpleRequest.newBuilder()
          + "\n                              soak tests (rpc_soak or channel_soak). Default "
        useGeneric = true; // Retain old behavior; avoids erroring if incompatible
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


    public void oauth2AuthToken(String jsonKey, InputStream credentialsStream, String authScope)
          + "\n --soak_request_size "
          .addResponseParameters(ResponseParameters.newBuilder().setSize(1).build()).build());
          .setFillUsername(true)
            @Override
          + "\n --soak_per_iteration_max_acceptable_latency_ms "
    }
      }
        break;
        SoakClient.performSoakTest(
  private int soakOverallTimeoutSeconds =
          .setFillUsername(true)
            soakResponseSize,
        }
          }
          .setFillUsername(true)
        throws Exception {
          + "\n  --server_host=HOST          Server to connect to. Default " + c.serverHost
          .setResponseSize(314159)
        break;
      case ORCA_OOB: {
        tester.clientCompressedUnary(false);
        runTest(TestCases.fromString(testCase));
    boolean usage = false;
          .setOauthScope(response.getOauthScope())

          + "\n                              useful for limiting QPS. Default: "

          builder =
  private static String validTestCasesHelpText() {
        if (serverPort == 0) {
    /**
import static org.junit.Assert.assertTrue;
            public void onError(Throwable t) {
import io.grpc.Grpc;
          .setFillUsername(true)
      }
          channelCredentials = AltsChannelCredentials.newBuilder()
          channelBuilder = Grpc.newChannelBuilder(serverHost, channelCredentials);
      } else if ("oauth_scope".equals(key)) {
        tester.customMetadata();

import javax.annotation.Nullable;
      case SERVER_COMPRESSED_UNARY:
      default:
        currentChannel.awaitTermination(10, TimeUnit.SECONDS);
import io.grpc.netty.InsecureFromHttp1ChannelCredentials;
          + "\n                              take. Default "
            soakResponseSize,
      final SimpleRequest request = SimpleRequest.newBuilder()
      SimpleResponse response2 =
          + "\n                              iterations have not yet completed. Default "
          + "\n --soak_num_threads           The number of threads for concurrent execution of the "
        usage = true;
import io.grpc.internal.JsonParser;
          .setPayload(Payload.newBuilder()
          + "\n  --server_host_override=HOST Claimed identification expected of server."
          + "\n  --custom_credentials_type   Custom credentials type to use. Default "
      final Object lastItem = new Object();
   * Allow any character but semicolons in values.
    /**
 */
     */
        tester.clientCompressedStreaming(true);
          GoogleCredentials.fromStream(credentialsStream);
        TestServiceGrpc.TestServiceBlockingStub googleDefaultStub) throws Exception {

            soakRequestSize,
            soakPerIterationMaxAcceptableLatencyMs,
          .setResponseSize(314159)
    }
import java.util.concurrent.TimeUnit;

        }
  }
      case SPECIAL_STATUS_MESSAGE:
      case CLIENT_COMPRESSED_STREAMING:
      credentials = credentials.createScoped(Arrays.asList(authScope));

      AccessToken accessToken = utilCredentials.refreshAccessToken();
        tester.timeoutOnSleepingServer();
                  Payload.newBuilder()
      }
      case EMPTY_STREAM:
        } else {
      } else if ("custom_credentials_type".equals(key)) {
          builder.disableServiceConfigLookUp();
          break;
        tester.serviceAccountCreds(jsonKey, credentialsStream, oauthScope);
    } catch (RuntimeException ex) {
import io.grpc.alts.GoogleDefaultChannelCredentials;
      streamObserver.onNext(StreamingOutputCallRequest.newBuilder()
          TestServiceGrpc.TestServiceBlockingStub googleDefaultStub =
import io.grpc.ChannelCredentials;
          .setMemoryUtilization(0.5847)
      if (!useOkHttp) {
import io.grpc.testing.integration.Messages.StreamingOutputCallRequest;
import io.grpc.ClientInterceptors;
  }
    @Override
      SimpleRequest request = SimpleRequest.newBuilder()
          + "\n --service_config_json=SERVICE_CONFIG_JSON"
              channelWithUserIpKey, safeCacheableUnaryCallMethod, CallOptions.DEFAULT,
     */
    customBackendMetricsLoadBalancerProvider = new CustomBackendMetricsLoadBalancerProvider();
        FileInputStream credentialsStream = new FileInputStream(new File(serviceAccountKeyFile));
      TestServiceGrpc.TestServiceBlockingStub stub = blockingStub
  private int soakIterations = 10;
          + "\n                              port for testing. Only effective when --use_alts=true."
 *
      SimpleResponse response3 =

    StringBuilder builder = new StringBuilder();
      } else if (useAlts) {
        SoakClient.performSoakTest(
        }
    /** Sends a large unary rpc with compute engine credentials. */
        } else {
      case VERY_LARGE_REQUEST: {
            numThreads,
        tester.pickFirstUnary();
      final TestOrcaReport answer = TestOrcaReport.newBuilder()
      if (parts.length != 2) {
    }
          .setOrcaOobReport(answer)

          .setResponseSize(1)
import io.grpc.netty.NettyChannelBuilder;
      // for that purpose.
      } catch (InterruptedException e) {
            soakMaxFailures,
        tester.cancelAfterFirstResponse();
      currentChannel.shutdownNow();
        break;
      if (serverPort == 0) {
        return nettyBuilder.intercept(createCensusStatsClientInterceptor());
        break;
  private boolean useH2cUpgrade = false;
  }
import io.grpc.testing.integration.Messages.Payload;

        break;
  }
      case COMPUTE_ENGINE_CREDS:
import io.grpc.MethodDescriptor;
        break;
   */
          + "\n  --default_service_account   Email of GCE default service account. Default "
      ComputeEngineCredentials credentials = ComputeEngineCredentials.create();
    switch (testCase) {
import io.grpc.InsecureServerCredentials;
    /**
          .setOrcaOobReport(answer2)
          TestServiceGrpc.TestServiceBlockingStub computeEngineStub =
import java.util.concurrent.LinkedBlockingQueue;
          channelCredentials = GoogleDefaultChannelCredentials.create();
  private Map<String, ?> serviceConfig = null;
      final SimpleResponse goldenResponse = SimpleResponse.newBuilder()

import com.google.auth.oauth2.OAuth2Credentials;
     */
          nettyBuilder.disableServiceConfigLookUp();
        usage = true;
      // round_robin instead.
      } else if ("soak_iterations".equals(key)) {
      throw new RuntimeException(ex);
          .build();
          .setFillOauthScope(true)
          }
    }
          + "\n  --use_okhttp=true|false     Whether to use OkHttp instead of Netty. Default "

            @Override
                .trustManager(TlsTesting.loadCert("ca.pem"))
      }
      final SimpleResponse response = stub.unaryCall(request);
    }
        useH2cUpgrade = Boolean.parseBoolean(value);
        String jsonKey = Files.asCharSource(new File(serviceAccountKeyFile), UTF_8).read();
        useGeneric = true; // Retain old behavior; avoids erroring if incompatible
      }
          + "\n                              The overall number of seconds after which a soak test "
 * You may obtain a copy of the License at
      tester.tearDown();
          SimpleRequest.newBuilder()
            @Override
    if (useAlts || useH2cUpgrade) {
      }
          + "\n                              should stop and fail, if the desired number of "
      assertTrue("Received oauth scope: " + response.getOauthScope(),
 * you may not use this file except in compliance with the License.
      if (serverHostOverride != null) {
    }
    }
            GrpcUtil.authorityFromHostAndPort(serverHostOverride, serverPort));

      assertThat(i).isLessThan(retryLimit);
  private int soakRequestSize = 271828;
          .setCpuUtilization(0.8210)
import com.google.auth.oauth2.ServiceAccountCredentials;
        tester.unimplementedService();
      final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
        break;
    return MetadataUtils.newAttachHeadersInterceptor(metadata);
      }
              .setBody(ByteString.copyFrom(new byte[314159])))
      final int retryLimit = 5;
        blockingStub.withOption(ORCA_OOB_REPORT_KEY, reportHolder).emptyCall(EMPTY);
              TestServiceGrpc.newBlockingStub(channel);
        serverHostOverride = value;
          .setMemoryUtilization(0.5847)

import static org.junit.Assert.assertFalse;
        @SuppressWarnings("unchecked")
        okBuilder.intercept(addMdInterceptor);
      case RPC_SOAK: {

      assertThat(queue.take()).isSameInstanceAs(lastItem);

}
      case COMPUTE_ENGINE_CHANNEL_CREDENTIALS: {
      }
                  serverHost, serverPort, GoogleDefaultChannelCredentials.create());
    try {
        soakOverallTimeoutSeconds = Integer.parseInt(value);
      assertFalse(response.getUsername().isEmpty());
        numTimes = Integer.parseInt(value);
            soakPerIterationMaxAcceptableLatencyMs,
      } else if (useTls) {
        return null;
      Metadata.Key<String> key = Metadata.Key.of(parts[0], Metadata.ASCII_STRING_MARSHALLER);
        ManagedChannelBuilder<?> builder;
  private String serverHost = "localhost";
              .setBody(ByteString.copyFrom(new byte[271828])))
        tester.computeEngineCreds(defaultServiceAccount, oauthScope);
      // TODO(zhangkun83): remove this override once the said issue is fixed.
     * Sends a cacheable unary rpc using GET. Requires that the server is behind a caching proxy.
        tester.serverCompressedStreaming();
    } finally {
      final SimpleRequest request = SimpleRequest.newBuilder()
      assertThat(i).isLessThan(retryLimit);
          .addResponseParameters(ResponseParameters.newBuilder().setSize(1).build()).build());
      // cast to ServiceAccountCredentials to double-check the right type of object was created.
      case CANCEL_AFTER_BEGIN: {
        soakMinTimeMsBetweenRpcs = Integer.parseInt(value);
      } else if ("use_test_ca".equals(key)) {
import static com.google.common.truth.Truth.assertThat;
      if (parts.length != 2) {

      final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
    }
    String[] pairs = additionalMd.split(";", -1);
  @VisibleForTesting
      case UNIMPLEMENTED_METHOD: {
        oauthScope = value;
    /** Test JWT-based auth. */



import java.io.File;
import java.util.Arrays;
          .append(testCase.description());

          .setFillServerId(true)
                      .setBody(ByteString.copyFromUtf8(String.valueOf(System.nanoTime()))))
    }
      assertEquals(credentials.getClientEmail(), response.getUsername());
        soakRequestSize = Integer.parseInt(value);
  private int soakMinTimeMsBetweenRpcs = 0;
          .putUtilization("util", 0.30499)
        if (useH2cUpgrade) {
        ManagedChannelBuilder<?> channelBuilder;
        tester.pingPong();
            soakOverallTimeoutSeconds,
/*
          channelCredentials = InsecureChannelCredentials.create();
      builder.append("\n      ")
        if (reportHolder.get().equals(answer2)) {
        return Grpc.newServerBuilderForPort(localHandshakerPort,
      assertFalse(response.getUsername().isEmpty());
      // Increase the chance of all servers are connected, in case the channel should be doing
          .build();
      } else if ("use_upgrade".equals(key)) {
      OkHttpChannelBuilder okBuilder;
    public void jwtTokenCreds(InputStream serviceAccountJson) throws Exception {
          .build();
          System.err.println("Only grpc version 2 is supported");
        if (serverPort == 0) {
        break;
      assertEquals(response1, response2);
            + c.defaultServiceAccount
  private static LoadBalancerProvider customBackendMetricsLoadBalancerProvider;
          channelCredentials = AltsChannelCredentials.create();
          .setPayload(Payload.newBuilder()
      }
import io.grpc.netty.InternalNettyChannelBuilder;
          authScope.contains(response.getOauthScope()));
    } catch (Exception ex) {
      // Disable the default census stats interceptor, use testing interceptor instead.
      }
    public void computeEngineCreds(String serviceAccount, String oauthScope) throws Exception {
        okBuilder.disableServiceConfigLookUp();
      System.exit(1);
  private Tester tester = new Tester();
    }
                      .setBody(ByteString.copyFromUtf8(String.valueOf(System.nanoTime()))))
          channelBuilder.disableServiceConfigLookUp();
      }
      client.run();

      TestServiceGrpc.TestServiceBlockingStub stub = blockingStub

      streamObserver.onNext(StreamingOutputCallRequest.newBuilder()
        ManagedChannel channel = builder.build();
    /** Sends a large unary rpc with service account credentials. */
      final SimpleResponse response = stub.unaryCall(request);
    /** Sends an unary rpc with ComputeEngineChannelBuilder. */
          + "\n                              The response size in a soak RPC. Default "
          + "\n    Valid options:"
          + "\n                              exceeding the per-iteration max acceptable latency). "
          + "\n  --server_port=PORT          Port to connect to. Default " + c.serverPort
              Grpc.newChannelBuilderForAddress(serverHost, serverPort, channelCredentials);
import java.util.concurrent.BlockingQueue;
 * Application that starts a client for the {@link TestServiceGrpc.TestServiceImplBase} and runs

        }
        break;
  private boolean useTls = true;
          channelBuilder.overrideAuthority(serverHostOverride);
    public void googleDefaultCredentials(
        throw new IllegalArgumentException("Unknown test case: " + testCase);
  private int soakResponseSize = 314159;
          tester.computeEngineChannelCredentials(defaultServiceAccount, computeEngineStub);
public class TestServiceClient {
            + c.soakRequestSize
      case CLIENT_COMPRESSED_UNARY_NOPROBE:
          .setFillUsername(true)
      case CLIENT_COMPRESSED_UNARY:
        localHandshakerPort = Integer.parseInt(value);
        break;
            }
            .addService(new AltsHandshakerTestService());
  private class Tester extends AbstractInteropTest {
          .append(strTestcase)

        useTestCa = Boolean.parseBoolean(value);
      TestServiceClient c = new TestServiceClient();
      } else {
            + c.numThreads
        break;
              queue.add(lastItem);
        FileInputStream credentialsStream = new FileInputStream(new File(serviceAccountKeyFile));
    try {
    for (String arg : args) {
          .setFillOauthScope(true)
          builder = Grpc.newChannelBuilder(serverHost, ComputeEngineChannelCredentials.create());
import io.grpc.testing.integration.Messages.SimpleRequest;
    client.setUp();
        try {
      } else {
          builder.defaultServiceConfig(serviceConfig);
      } else if ("use_okhttp".equals(key)) {
        break;
    } catch (Exception ex) {
  void parseArgs(String[] args) throws Exception {
      }
      try {
          + "\n --soak_response_size "
   * The main application allowing this client to be launched from the command line.
          Metadata.Key.of("x-user-ip", Metadata.ASCII_STRING_MARSHALLER);
     * Test backend metrics OOB reporting: expect the test client LB policy to receive load reports.
      StreamObserver<StreamingOutputCallRequest> streamObserver =

          + "\n                              Additional metadata to send in each request, as a "
          + "\n"
      if (localHandshakerPort > -1) {
  private static final Charset UTF_8 = Charset.forName("UTF-8");

        String jsonKey = Files.asCharSource(new File(serviceAccountKeyFile), UTF_8).read();
      }
      // So, this test is identical to oauth2_auth_token test.
          + "\n                              Enabling h2c Upgrade will disable TLS."

      assertNotEquals(response1, response3);

  }
   */

          ClientCalls.blockingUnaryCall(
    }
      if (useGeneric) {
      case UNIMPLEMENTED_SERVICE: {

              queue.add(t);
import io.grpc.internal.GrpcUtil;
        break;
        break;

        String defaultServiceAccount,
            soakIterations,
 * Copyright 2014 The gRPC Authors

      }
    }
            numThreads,

 *     http://www.apache.org/licenses/LICENSE-2.0
      throw ex;
      }
          SimpleRequest.newBuilder().setOrcaPerQueryReport(answer).build());
  private void run() {
      case SERVER_COMPRESSED_STREAMING:
 *
          .setBody(ByteString.copyFrom(new byte[271828])))


          .build();
        break;
            InsecureServerCredentials.create())
        } else if (customCredentialsType.equals("compute_engine_channel_creds")) {

import java.io.InputStream;
      } else if ("soak_request_size".equals(key)) {
        throws Exception {

        // Force the hostname to match the cert the server uses.
    public void computeEngineChannelCredentials(
    for (String pair : pairs) {
 */
            public void onCompleted() {
        if (customCredentialsType.equals("google_default_credentials")) {
          try {
          + "\n                              two soak tests (rpc_soak and channel_soak) should "
        tester.jwtTokenCreds(credentialsStream);
      final SimpleRequest request = SimpleRequest.newBuilder()
        break;
import io.grpc.testing.integration.Messages.ResponseParameters;
        } else {
        String defaultServiceAccount,
        tester.oauth2AuthToken(jsonKey, credentialsStream, oauthScope);
    for (TestCases testCase : TestCases.values()) {
     *  Test backend metrics per query reporting: expect the test client LB policy to receive load
    LoadBalancerRegistry.getDefaultRegistry().register(customBackendMetricsLoadBalancerProvider);
      }
  }
import io.grpc.ManagedChannel;
        System.err.println("All arguments must start with '--': " + arg);
          + c.soakMinTimeMsBetweenRpcs
    ManagedChannel createNewChannel(ManagedChannel currentChannel) {
        serviceConfig = map;
import io.grpc.Channel;
          SimpleRequest.newBuilder()
    } catch (RuntimeException ex) {
      } else if ("soak_per_iteration_max_acceptable_latency_ms".equals(key)) {
      final SimpleRequest request = SimpleRequest.newBuilder()
        if (!useTestCa) {
        tester.testOrcaOob();

      // Exact message size doesn't match when testing with Go servers:
      }
  private int numTimes = 1;
        } else {
        break;
          channelBuilder =

          ClientCalls.blockingUnaryCall(
      if (customBackendMetricsLoadBalancerProvider != null) {
        tester.clientCompressedStreaming(false);


  private String customCredentialsType;
        InternalNettyChannelBuilder.setStatsEnabled(nettyBuilder, false);
        ManagedChannel channel = builder.build();
      ChannelCredentials channelCredentials;
        useTls = Boolean.parseBoolean(value);
          usage = true;
          .withCallCredentials(MoreCallCredentials.from(credentials));
          ServiceAccountCredentials.class.cast(GoogleCredentials.fromStream(credentialsStream));
      throw new RuntimeException(ex);
      case CLIENT_STREAMING:
    }
        if (answer.equals(reportHolder.get())) {
          .build();
          channelCredentials = ComputeEngineChannelCredentials.create();
    }
    try {
        }
          .setFillOauthScope(true)
          nettyBuilder = NettyChannelBuilder.forTarget(serverHost, channelCredentials);

          + "\n                              Disables service config lookups and sets the provided "
          .build();
        // Disable the default census stats interceptor, use testing interceptor instead.
          .setPayload(Payload.newBuilder()
      AtomicReference<TestOrcaReport> reportHolder = new AtomicReference<>();
      } else {
import io.grpc.ManagedChannelBuilder;
      } else if ("use_alts".equals(key)) {

      for (i = 0; i < retryLimit; i++) {
      ORCA_OOB_REPORT_KEY = CallOptions.Key.create("orca-oob-report");
import io.grpc.TlsChannelCredentials;
          .build();
        throw new RuntimeException("Interrupted while creating a new channel", e);
        numThreads = Integer.parseInt(value);
            }
      assertTrue("Received oauth scope: " + response.getOauthScope(),
        okBuilder.defaultServiceConfig(serviceConfig);
          .build();
          } catch (Exception ex) {
import io.grpc.testing.integration.Messages.StreamingOutputCallResponse;
import io.grpc.ClientInterceptor;
import com.google.auth.oauth2.AccessToken;
        }

import io.grpc.testing.TlsTesting;
      case OAUTH2_AUTH_TOKEN: {
        break;
        tester.testOrcaPerRpc();
      }
    Metadata metadata = new Metadata();
   * If the string is empty, return null.
import io.grpc.Metadata;
     * Assuming "pick_first" policy is used, tests that all requests are sent to the same server.
        try {
            throw new IllegalArgumentException("OkHttp does not support HTTP/1 upgrade");
import java.util.concurrent.atomic.AtomicReference;
      } else if ("test_case".equals(key)) {
            channelCredentials = InsecureFromHttp1ChannelCredentials.create();
        tester.serverCompressedUnary();

import io.grpc.stub.MetadataUtils;
        if (serverHostOverride != null) {
            .deregister(customBackendMetricsLoadBalancerProvider);


        tester.perRpcCreds(jsonKey, credentialsStream, oauthScope);
      } else {
              .setHandshakerAddressForTesting("localhost:" + localHandshakerPort).build();
            + c.soakResponseSize
      utilCredentials = utilCredentials.createScoped(Arrays.asList(authScope));
            }
        FileInputStream credentialsStream = new FileInputStream(new File(serviceAccountKeyFile));
          + "\n                              The number of milliseconds a single iteration in the "
            soakMinTimeMsBetweenRpcs,
        }
        soakMaxFailures = Integer.parseInt(value);
import io.grpc.InsecureChannelCredentials;
          .setPayload(Payload.newBuilder()
          builder.defaultServiceConfig(serviceConfig);

      BlockingQueue<Object> queue = new LinkedBlockingQueue<>();
      } else if ("local_handshaker_port".equals(key)) {
          .withCallCredentials(MoreCallCredentials.from(credentials));
import io.grpc.CallOptions;
        Thread.sleep(1000);
        additionalMetadata = value;
  @VisibleForTesting
        testCase = value;
      final SimpleResponse response = computeEngineStub.unaryCall(request);
      SimpleResponse response = stub.unaryCall(request);
          + "\n                              The request size in a soak RPC. Default "
          + "\n --soak_max_failures          The number of iterations in soak tests that are "
        break;
import io.grpc.testing.integration.Messages.TestOrcaReport;
        }
    /**
        if (serviceConfig != null) {
      } else if ("server_port".equals(key)) {
          + "\n                              Default " + c.useH2cUpgrade
      ServiceAccountCredentials credentials = (ServiceAccountCredentials)
      TestServiceGrpc.TestServiceBlockingStub stub = blockingStub
          authScope.contains(response.getOauthScope()));
        }
      }
      }

          + "\n  --use_alts=true|false       Whether to use ALTS. Enable ALTS will disable TLS."
        break;
          nettyBuilder.overrideAuthority(serverHostOverride);

        break;
      MethodDescriptor<SimpleRequest, SimpleResponse> safeCacheableUnaryCallMethod =
    }
          + "\n  --use_test_ca=true|false    Whether to trust our fake CA. Requires --use_tls=true "
      return false;
      case SERVER_STREAMING:
      String[] parts = arg.substring(2).split("=", 2);


import io.grpc.auth.MoreCallCredentials;
          .build();
      assertResponse(goldenResponse, response);
      } else if ("soak_min_time_ms_between_rpcs".equals(key)) {
      }
    protected ManagedChannelBuilder<?> createChannelBuilder() {
            + c.soakOverallTimeoutSeconds
        NettyChannelBuilder nettyBuilder;

        }
      SimpleRequest requests1And2 =
          throw new IllegalArgumentException(
          ClientCalls.blockingUnaryCall(
    protected ServerBuilder<?> getHandshakerServerBuilder() {
    return builder.toString();


          GoogleCredentials.fromStream(serviceAccountJson);
      final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
        okBuilder = OkHttpChannelBuilder.forTarget(serverHost, channelCredentials);
      case CUSTOM_METADATA: {
      SimpleRequest request3 =
    System.out.println("Running test " + testCase);
        tester.clientCompressedUnary(true);
      assertFalse(response.getOauthScope().isEmpty());
          jsonKey.contains(response.getUsername()));
          + "\n                              Use local ALTS handshaker service on the specified "
  }
        useOkHttp = Boolean.parseBoolean(value);
          + "\n                              semicolon-separated list of key:value pairs. Default "
        break;
  private String testCase = "empty_unary";
          .withCallCredentials(MoreCallCredentials.from(credentials));
      return 15000;
          + "\n                              RPCs in a soak test (rpc_soak or channel_soak), "
            serverHost,
          .putUtilization("util", 0.2039)
        } finally {

      AtomicReference<TestOrcaReport> reportHolder = new AtomicReference<>();
  private int soakMaxFailures = 0;
          jsonKey.contains(response.getUsername()));
      }
          .putUtilization("util", 0.30499)
          + "\n --soak_min_time_ms_between_rpcs "

      if ("help".equals(key)) {
          .append(": ")
            soakMinTimeMsBetweenRpcs,
import io.grpc.okhttp.InternalOkHttpChannelBuilder;
import java.nio.charset.Charset;
            public void onNext(StreamingOutputCallResponse value) {
      assertEquals(serviceAccount, response.getUsername());
        okBuilder = OkHttpChannelBuilder.forAddress(serverHost, serverPort, channelCredentials);
      }
        break;

        blockingStub.withOption(ORCA_OOB_REPORT_KEY, reportHolder).emptyCall(EMPTY);
import static org.junit.Assert.assertEquals;
          .build();
      soakIterations * soakPerIterationMaxAcceptableLatencyMs / 1000;
  private boolean useAlts = false;

          "Usage: [ARGS...]"
    public void pickFirstUnary() throws Exception {
    /** Sends a unary rpc with "per rpc" raw oauth2 access token credentials. */

      if (!arg.startsWith("--")) {
        ManagedChannelBuilder<?> builder;
    System.out.println("Test completed.");
            + c.soakPerIterationMaxAcceptableLatencyMs
        tester.specialStatusMessage();

    final TestServiceClient client = new TestServiceClient();
              .build();
      } else if ("additional_metadata".equals(key)) {

            (currentChannel) -> currentChannel);
  /**
    if (usage) {
      ORCA_RPC_REPORT_KEY = CallOptions.Key.create("orca-rpc-report");
          asyncStub.fullDuplexCall(new StreamObserver<StreamingOutputCallResponse>() {
      case GOOGLE_DEFAULT_CREDENTIALS: {
        FileInputStream credentialsStream = new FileInputStream(new File(serviceAccountKeyFile));
              TestServiceGrpc.newBlockingStub(channel);
        } finally {
          .setResponseSize(314159)

        }
    @Override
        if (serverPort == 0) {
      }
      }
package io.grpc.testing.integration;
    }
          builder.disableServiceConfigLookUp();
          + "\n                              Defaults to server host"
    }
      TestServiceGrpc.TestServiceBlockingStub stub = blockingStub
      boolean useGeneric = false;
        break;

        break;
          + "\n  --use_tls=true|false        Whether to use TLS. Default " + c.useTls
  }
              .setBody(ByteString.copyFrom(new byte[314159])))
          tester.googleDefaultCredentials(defaultServiceAccount, googleDefaultStub);
  private String oauthScope;
    public void serviceAccountCreds(String jsonKey, InputStream credentialsStream, String authScope)
      case PING_PONG:

          + "\n                              Default " + c.soakMaxFailures
        if (serviceConfig != null) {

          .setUsername(defaultServiceAccount)

          additionalMetadata);
        soakResponseSize = Integer.parseInt(value);
            soakOverallTimeoutSeconds,
          channel, MetadataUtils.newAttachHeadersInterceptor(metadata));
      String value = parts[1];
      // Set safe to true.
        System.err.println("All arguments must be of the form --arg=value");
      Metadata.Key<String> userIpKey =
      } else if ("default_service_account".equals(key)) {
                .build();
            + c.customCredentialsType
      // Set fake user IP since some proxies (GFE) won't cache requests from localhost.
import io.grpc.testing.integration.Messages.SimpleResponse;
        assertThat(response.getServerId()).isEqualTo(firstResponse.getServerId());
          + "\n --additional_metadata "
import java.io.FileInputStream;

      return null;
          + "\n                              allowed to fail (either due to non-OK status code or "
    protected int operationTimeoutMillis() {
      } else if ("server_host_override".equals(key)) {
        break;
        tester.emptyUnary();
     */
          if (useOkHttp) {
      oauth2AuthToken(jsonKey, credentialsStream, oauthScope);
      }
      } else if ("use_tls".equals(key)) {
      } else if ("service_config_json".equals(key)) {

          + validTestCasesHelpText()
        break;
      Thread.sleep(5000);
  private int numThreads = 1;

 * limitations under the License.

import com.google.auth.oauth2.GoogleCredentials;
        tester.statusCodeAndMessage();
      // THIS TEST IS BROKEN. Enabling safe just on the MethodDescriptor does nothing by itself.
        } else {
        }
              .setBody(ByteString.copyFrom(new byte[271828])))
                  serverHost, serverPort, ComputeEngineChannelCredentials.create());
        customCredentialsType = value;
          .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[1])))
      InternalOkHttpChannelBuilder.setStatsEnabled(okBuilder, false);
            + c.additionalMetadata
            soakIterations,
  private String serverHostOverride;
      );
      ClientInterceptor addMdInterceptor = maybeCreateAdditionalMetadataInterceptor(

    public void testOrcaPerRpc() throws Exception {

        Thread.sleep(1000);
      }
          .setMemoryUtilization(0.2)
import io.grpc.LoadBalancerRegistry;
        serviceAccountKeyFile = value;
              .setBody(ByteString.copyFrom(new byte[271828])))
          .setCpuUtilization(0.8210)
          + c.numTimes
  private int localHandshakerPort = -1;
          .setResponseSize(314159)
        break;
            serverHost,
      case LARGE_UNARY:
            tester.createChannelBuilder().build(),
      final SimpleResponse response = stub.unaryCall(request);
      }
        nettyBuilder.flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW);
        }

    }
   * Otherwise, return a client interceptor which inserts the provided metadata.
      case CLIENT_COMPRESSED_STREAMING_NOPROBE:
          .setFillUsername(true)
      streamObserver.onCompleted();
              .setPayload(
      }
          channelCredentials = TlsChannelCredentials.create();
      } else if ("num_times".equals(key)) {
        soakIterations = Integer.parseInt(value);
    }
    public void cacheableUnary() {
        useAlts = Boolean.parseBoolean(value);
      // THIS TEST IS BROKEN. See comment at start of method.
    }
            throw new RuntimeException(ex);
            + c.soakIterations
      String[] parts = pair.split(":", 2);
        LoadBalancerRegistry.getDefaultRegistry()
            tester.createChannelBuilder().build(),
          });
  private String defaultServiceAccount;
      }

      case CACHEABLE_UNARY: {
/**
      if ("server_host".equals(key)) {
          break;
    public void testOrcaOob() throws Exception {
        TestServiceGrpc.TestServiceBlockingStub computeEngineStub) throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,
      case PER_RPC_CREDS: {
        }
import com.google.auth.oauth2.ComputeEngineCredentials;
import java.util.Map;
        throw new IllegalArgumentException(
  private String serviceAccountKeyFile;
          TestServiceGrpc.getCacheableUnaryCallMethod().toBuilder().setSafe(true).build();
      Metadata metadata = new Metadata();
          .putRequestCost("cost", 3456.32)
          .build();
 * Licensed under the Apache License, Version 2.0 (the "License");
              .enableUntrustedAltsForTesting()
        System.err.println("Unknown argument: " + key);
              .build();
          channelBuilder.defaultServiceConfig(serviceConfig);
      for (; i < retryLimit; i++) {
      case SERVICE_ACCOUNT_CREDS: {
      }
              channelWithUserIpKey, safeCacheableUnaryCallMethod, CallOptions.DEFAULT, request3);
import com.google.common.annotations.VisibleForTesting;
    }
 * through a series of tests.


        }
      assertResponse(goldenResponse, response);
        okBuilder.overrideAuthority(
  void setUp() {
  private boolean useTestCa;
      case EMPTY_UNARY:
              Grpc.newChannelBuilderForAddress(
      assertEquals(defaultServiceAccount, response.getUsername());
  private int soakPerIterationMaxAcceptableLatencyMs = 1000;
          + "\n --soak_overall_timeout_seconds "
        break;
  private String additionalMetadata = "";
          .setPayload(Payload.newBuilder()
      case CHANNEL_SOAK: {
      case ORCA_PER_RPC: {
      client.tearDown();
        usage = true;
      String key = parts[0];
        }
      GoogleCredentials credentials =
import io.grpc.alts.ComputeEngineChannelCredentials;
      } else if ("soak_response_size".equals(key)) {
      }
              requests1And2);
          .setResponseSize(314159)
        if (serviceConfig != null) {
  }

      } else if ("soak_max_failures".equals(key)) {
      for (int i = 0; i < 100; i++) {
      if (customCredentialsType != null) {
      }
import io.grpc.LoadBalancerProvider;
              queue.add(value);

              .setBody(ByteString.copyFrom(new byte[271828])))
      assertResponse(goldenResponse, response);
 *
          .setPayload(Payload.newBuilder()
    @Override
      blockingStub.withOption(ORCA_RPC_REPORT_KEY, reportHolder).unaryCall(
        } else {
      return createChannel();
          .withCallCredentials(MoreCallCredentials.from(credentials));
      useTls = false;

          builder =
        tester.cacheableUnary();
        Map<String, ?> map = (Map<String, ?>) JsonParser.parse(value);
      int i = 0;
        throws Exception {
      Channel channelWithUserIpKey = ClientInterceptors.intercept(
          nettyBuilder.intercept(addMdInterceptor);
      // In gRpc Java, we don't have per Rpc credentials, user can use an intercepted stub only once
        break;
        break;
    /** Sends an unary rpc with "google default credentials". */
import com.google.common.io.Files;
          + "\n                              The minimum time in milliseconds between consecutive "
        if (addMdInterceptor != null) {
import io.grpc.alts.AltsChannelCredentials;
          .setUsername(defaultServiceAccount)
          oauthScope.contains(response.getOauthScope()));
      assertEquals(defaultServiceAccount, response.getUsername());
        tester.cancelAfterBegin();
      final SimpleRequest request = SimpleRequest.newBuilder()
        } else {
            + c.serviceAccountKeyFile
          channelBuilder.intercept(addMdInterceptor);
        break;
          channel.shutdownNow();
    tester.setUp();
          nettyBuilder.defaultServiceConfig(serviceConfig);
      throw ex;

import com.google.protobuf.ByteString;
      return okBuilder.intercept(createCensusStatsClientInterceptor());
 * See the License for the specific language governing permissions and
              "Unknown custom credentials: " + customCredentialsType);
      TestOrcaReport answer = TestOrcaReport.newBuilder()
          break;
      assertThat(queue.take()).isInstanceOf(StreamingOutputCallResponse.class);
          .setUsername(response.getUsername())
          .setPayload(Payload.newBuilder()
          channel.shutdownNow();

        tester.unimplementedMethod();
                  Payload.newBuilder()
  @Nullable
          .build();
 * Unless required by applicable law or agreed to in writing, software
        return channelBuilder;
      System.out.println(
          .setPayload(Payload.newBuilder()
      assertThat(reportHolder.get()).isEqualTo(answer);
      case CANCEL_AFTER_FIRST_RESPONSE: {
        break;
          + "\n  --service_account_key_file  Path to service account json key file."
      final SimpleResponse response = googleDefaultStub.unaryCall(request);
  private ClientInterceptor maybeCreateAdditionalMetadataInterceptor(
              .setPayload(
import io.grpc.stub.ClientCalls;
import io.grpc.ServerBuilder;
              requests1And2);
  private int serverPort = 8080;
        }
  private boolean useOkHttp;
      if (addMdInterceptor != null) {
        }
    }
        serverPort = Integer.parseInt(value);
          builder = Grpc.newChannelBuilder(serverHost, GoogleDefaultChannelCredentials.create());
        tester.serverStreaming();
      GoogleCredentials utilCredentials =
          + "\n  --num_times=INT             Number of times to run the test case. Default: "
    }
    }


      }  else if ("soak_num_threads".equals(key)) {
          .build();
      String additionalMd)
        SimpleResponse response = blockingStub.unaryCall(request);
          } else {
        String jsonKey = Files.asCharSource(new File(serviceAccountKeyFile), UTF_8).read();
          + "\n --soak_iterations            The number of iterations to use for the two soak "
      }
    @Override
      // This test would need to enable GET on the channel.
        tester.emptyStream();
    @Nullable
  /* Parses input string as a semi-colon-separated list of colon-separated key/value pairs.
      assertFalse(response.getOauthScope().isEmpty());
      final TestOrcaReport answer2 = TestOrcaReport.newBuilder()

      // https://github.com/grpc/grpc-go/issues/1572
          + "\n  --oauth_scope               Scope for OAuth tokens. Default " + c.oauthScope
          + "\n  --local_handshaker_port=PORT"
              Grpc.newChannelBuilderForAddress(
            channelCredentials = TlsChannelCredentials.newBuilder()
          + "\n                              to have effect. Default " + c.useTestCa
            soakRequestSize,
  static final CallOptions.Key<AtomicReference<TestOrcaReport>>
      throws IllegalArgumentException {
        tester.veryLargeRequest();
          .setOauthScope(response.getOauthScope())
import io.grpc.stub.StreamObserver;
            + c.useOkHttp
          .setUsername(response.getUsername())
          channel.awaitTermination(5, TimeUnit.SECONDS);
      SimpleResponse response1 =
        tester.clientStreaming();
      assertTrue("Received username: " + response.getUsername(),
    /** Sends a unary rpc with raw oauth2 access token credentials. */
        break;
            "error parsing --additional_metadata string, expected k:v pairs separated by ;");
        }
              channelWithUserIpKey, safeCacheableUnaryCallMethod, CallOptions.DEFAULT,
        break;
