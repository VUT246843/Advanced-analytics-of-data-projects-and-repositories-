      } catch (RuntimeException e) {
    assertThat(respFuture.get()).ignoringRepeatedFieldOrder().isEqualTo(expected);
      try {

  private String serverAddress;
import com.google.s2a.proto.v2.S2AServiceGrpc;
import java.util.concurrent.TimeoutException;
import io.grpc.Server;
            .executor(executor)
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384)
      requestObserver.onCompleted();
    SessionResp expected =
        requestObserver.onNext(
      channel.awaitTermination(1, SECONDS);
                    .setClientTlsConfiguration(
 * Unless required by applicable law or agreed to in writing, software

  private static final Logger logger = Logger.getLogger(FakeS2AServerTest.class.getName());
public final class FakeS2AServerTest {
      ImmutableList.of(ByteString.copyFrom("fake-der-chain".getBytes(StandardCharsets.US_ASCII)));
  }
  @Before
                  recvResp = resp;
    ExecutorService executor = Executors.newSingleThreadExecutor();
      executor.shutdown();
                    .setValidationResult(ValidatePeerCertificateChainResp.ValidationResult.SUCCESS))
    logger.info("Client connecting to: " + serverAddress);
        // Cancel the RPC.
                public void onError(Throwable t) {
  private static final ImmutableList<ByteString> FAKE_CERT_DER_CHAIN =
      }
      executor.awaitTermination(1, SECONDS);
                  }
                SessionResp recvResp;
                  respFuture.set(recvResp);
    serverAddress = String.format("localhost:%d", fakeS2AServer.getPort());

                public void onNext(SessionResp reply) {
    } finally {
/*
import java.util.concurrent.CountDownLatch;
                @Override
    ) {
      if (!finishLatch.await(10, SECONDS)) {
        Grpc.newChannelBuilder(serverAddress, InsecureChannelCredentials.create())
        // Cancel the RPC.
import org.junit.Before;
        }
    ExecutorService executor = Executors.newSingleThreadExecutor();
      leafCertString = FakeWriter.convertInputStreamToString(leafCert);
    try {
                  expectedNumberOfReplies -= 1;
          TimeoutException {
import com.google.protobuf.ByteString;
                .setValidatePeerCertificateChainReq(
import org.junit.runner.RunWith;
import java.util.concurrent.ExecutorService;
      }
                @Override

    fakeS2AServer.start();

    SessionResp expected =
package io.grpc.s2a.internal.handshaker;
        // Cancel the RPC.
                }
                            .addCertificateChain(cert2String)
      CountDownLatch finishLatch = new CountDownLatch(1);

    String cert2String = "";
      } catch (RuntimeException e) {
        throw e;
      channel.awaitTermination(1, SECONDS);
        InputStream cert2 = classLoader.getResourceAsStream("int_cert2_ec.pem");

  public void tearDown() throws Exception {
    assertThat(respFuture.get()).ignoringRepeatedFieldOrder().isEqualTo(expected);
 *

      // Mark the end of requests.

    fakeS2AServer.shutdown();
import org.junit.After;
                  }
      executor.shutdown();
import io.grpc.ServerBuilder;
      // Mark the end of requests.
    SettableFuture<SessionResp> respFuture = SettableFuture.create();
import java.util.logging.Logger;
                        GetTlsConfigurationResp.ClientTlsConfiguration.newBuilder()
                @Override
      cert1String = FakeWriter.convertInputStreamToString(cert1);
                    throw new RuntimeException();
            .build();
      S2AServiceGrpc.S2AServiceStub asyncStub = S2AServiceGrpc.newStub(channel);
 *
      executor.shutdown();
                  System.out.println("Received a message from the S2AService service.");
    }
      respFuture.get(5, SECONDS);
                public void onError(Throwable t) {
    }
                  respFuture.set(recvResp);
    ManagedChannel channel =
import java.io.IOException;
 * You may obtain a copy of the License at
  public void callS2AServerRepeatedly_returnsValidResult() throws InterruptedException {
        throw e;
import com.google.common.collect.ImmutableList;
import com.google.s2a.proto.v2.GetTlsConfigurationReq;
        throw e;
    final int numberOfRequests = 10;
                  respFuture.setException(t);
      StreamObserver<SessionReq> requestObserver =
import com.google.s2a.proto.v2.ValidatePeerCertificateChainResp;
    try {
      StreamObserver<SessionReq> requestObserver =
                  recvResp = resp;
 *     http://www.apache.org/licenses/LICENSE-2.0
                }
  }
          requestObserver.onNext(SessionReq.getDefaultInstance());
import static java.util.concurrent.TimeUnit.SECONDS;
                

                public void onCompleted() {
  public void callS2AServerOnce_getTlsConfiguration_returnsValidResult()
                        .setConnectionSide(ConnectionSide.CONNECTION_SIDE_CLIENT))

            .build();
                            .addCertificateChain(leafCertString)
      }
import io.grpc.ManagedChannel;
        requestObserver.onError(e);
                                .addAllCertificateChain(FAKE_CERT_DER_CHAIN)))
            .setGetTlsConfigurationResp(
    try (
    logger.info("Client connecting to: " + serverAddress);
        InputStream cert1 = classLoader.getResourceAsStream("int_cert1_ec.pem");
import java.nio.charset.StandardCharsets;
    ManagedChannel channel =
                @Override
      // Wait for receiving to happen.
          asyncStub.setUpSession(
      channel.shutdown();
                public void onNext(SessionResp resp) {
              new StreamObserver<SessionResp>() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.s2a.proto.v2.ConnectionSide;
                        .setClientPeer(
        InputStream leafCert = classLoader.getResourceAsStream("leaf_cert_ec.pem");
                  respFuture.setException(t);
import org.junit.runners.JUnit4;

        requestObserver.onError(e);
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2024 The gRPC Authors
                            .addCiphersuites(
import java.util.concurrent.Executors;

              new StreamObserver<SessionResp>() {
          IOException,
              });
    String leafCertString = "";
      try {
 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.s2a.proto.v2.SessionReq;
  private Server fakeS2AServer;
        Grpc.newChannelBuilder(serverAddress, InsecureChannelCredentials.create())
          asyncStub.setUpSession(
          java.util.concurrent.ExecutionException,
                  if (expectedNumberOfReplies != 0) {
  public void callS2AServerOnce_validatePeerCertifiate_returnsValidResult()
    }
  @After
    fakeS2AServer = ServerBuilder.forPort(0).addService(new FakeS2AServer()).build();
  @Test
      StreamObserver<SessionReq> requestObserver =
        SessionResp.newBuilder()
        requestObserver.onNext(
                private int expectedNumberOfReplies = numberOfRequests;
    ClassLoader classLoader = FakeS2AServerTest.class.getClassLoader();
import com.google.s2a.proto.v2.ValidatePeerCertificateChainReq.VerificationMode;
      }
                public void onCompleted() {
      // Wait for receiving to happen.
                  finishLatch.countDown();
import io.grpc.stub.StreamObserver;
import com.google.s2a.proto.v2.ValidatePeerCertificateChainReq;
                            .addCiphersuites(
 * you may not use this file except in compliance with the License.
                }
                            .addCertificateChain(cert1String)
        SessionResp.newBuilder()
                @Override
                }

                }
      executor.awaitTermination(1, SECONDS);
      try {
                .setGetTlsConfigurationReq(
      S2AServiceGrpc.S2AServiceStub asyncStub = S2AServiceGrpc.newStub(channel);

                .build());
      throws InterruptedException,
      // Wait for receiving to happen.
    fakeS2AServer.awaitTermination(10, SECONDS);
    SettableFuture<SessionResp> respFuture = SettableFuture.create();
                public void onError(Throwable t) {
        throw new RuntimeException();
                            .addCiphersuites(

                private SessionResp recvResp;
import static com.google.common.truth.extensions.proto.ProtoTruth.assertThat;
              });
            SessionReq.newBuilder()
        requestObserver.onError(e);
                            ValidatePeerCertificateChainReq.ClientPeer.newBuilder()
          asyncStub.setUpSession(
                    ValidatePeerCertificateChainReq.newBuilder()
  }
 */
      respFuture.get(5, SECONDS);
                public void onCompleted() {

                  if (expectedNumberOfReplies != 0) {

  }
                            .setMinTlsVersion(TLSVersion.TLS_VERSION_1_3)
                }
import org.junit.Test;
              new StreamObserver<SessionResp>() {
 * limitations under the License.
  }
    String cert1String = "";
import com.google.s2a.proto.v2.SessionResp;
        Grpc.newChannelBuilder(serverAddress, InsecureChannelCredentials.create())
    }

    logger.info("Client connecting to: " + serverAddress);
            .executor(executor)
      requestObserver.onCompleted();
                @Override

                }
                GetTlsConfigurationResp.newBuilder()

            .build();
import com.google.s2a.proto.v2.TLSVersion;
            .executor(executor)
                ValidatePeerCertificateChainResp.newBuilder()
import com.google.s2a.proto.v2.GetTlsConfigurationResp;
    } finally {
            SessionReq.newBuilder()
              });
    try {
            .build();
      channel.awaitTermination(1, SECONDS);
import io.grpc.InsecureChannelCredentials;
                        .setMode(VerificationMode.UNSPECIFIED)
  public void setUp() throws Exception {
    } finally {
    ExecutorService executor = Executors.newSingleThreadExecutor();
import com.google.s2a.proto.v2.Ciphersuite;
  @Test
                            .setMaxTlsVersion(TLSVersion.TLS_VERSION_1_3)
      } catch (RuntimeException e) {
      requestObserver.onCompleted();
/** Unit tests for {@link FakeS2AServer}. */
import io.grpc.Grpc;
                @Override
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256)
                }
                .build());
                }
                  finishLatch.countDown();
                @Override
@RunWith(JUnit4.class)
  @Test
      throws InterruptedException, java.util.concurrent.ExecutionException, TimeoutException {
        for (int i = 0; i < numberOfRequests; i++) {
import java.io.InputStream;
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256)))
                    GetTlsConfigurationReq.newBuilder()
 *
      S2AServiceGrpc.S2AServiceStub asyncStub = S2AServiceGrpc.newStub(channel);
            .build();
      executor.awaitTermination(1, SECONDS);
      cert2String = FakeWriter.convertInputStreamToString(cert2);
            .setValidatePeerCertificateChainResp(
      // Mark the end of requests.
                public void onNext(SessionResp resp) {
                @Override
      channel.shutdown();
    ManagedChannel channel =
      channel.shutdown();
import com.google.common.util.concurrent.SettableFuture;
                    throw new RuntimeException(t);
} * See the License for the specific language governing permissions and
