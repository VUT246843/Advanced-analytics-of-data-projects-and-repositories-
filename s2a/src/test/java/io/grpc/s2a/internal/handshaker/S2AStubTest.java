 *
    assertThat(expected).hasMessageThat().contains("Stream to the S2A is closed.");
  public void send_receiveCompleteStatus() throws Exception {
  private static class FailWriter implements StreamObserver<SessionReq> {

  private S2AStub stub;

        SessionResp.newBuilder()
  }
  @Test
    assertThat(expected).hasMessageThat().contains("Reading from the S2A is complete.");
    assertThat(expected)
    String leafCertString = "";
  }
    writer.sendGetTlsConfigResp();
  public void send_receiveDelayedResponse() throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");


      throw new UnsupportedOperationException();
        .hasMessageThat()
                            .setMinTlsVersion(TLSVersion.TLS_VERSION_1_3)


    assertThat(resp).isEqualTo(expected);
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256)))
    SessionResp expected =
    writer.setReader(stub.getReader());
  @Test
    writer.setBehavior(FakeWriter.Behavior.ERROR_RESPONSE);
  public void send_receiveErrorStatus() throws Exception {
import org.junit.Test;
  public void send_receiveManyUnexpectedResponse_expectResponsesEmpty() throws Exception {
    IOException expected =
import static com.google.common.truth.Truth.assertThat;
        SessionResp.newBuilder()
import com.google.s2a.proto.v2.GetTlsConfigurationResp;
    IOException expected =
            .setGetTlsConfigurationResp(
  }
  }
                            .addCertificateChain(leafCertString)
  @Test
                    .setConnectionSide(ConnectionSide.CONNECTION_SIDE_CLIENT))
  public void send_serverTlsConfiguration_receiveErrorStatus() throws Exception {
    IOException expected =
                    .setDetails("No TLS configuration for the server side."))
    IOException expectedException =
      throw new S2AConnectionException("Could not send request to S2A.");
    FailWriter failWriter = new FailWriter();
            ConnectionClosedException.class, () -> stub.send(SessionReq.getDefaultInstance()));
    assertThat(resp.hasGetTlsConfigurationResp()).isTrue();
  @Test
                            .addCiphersuites(

    SessionReq req =
                S2A_ADDRESS, InsecureChannelCredentials.create()));

  public void send_clientTlsConfiguration_receiveOkStatus() throws Exception {
  public void setUp() {

      assertThat(t).isInstanceOf(S2AConnectionException.class);
import java.io.InputStream;
 * distributed under the License is distributed on an "AS IS" BASIS,
      cert2String = FakeWriter.convertInputStreamToString(cert2);
        InputStream cert2 = classLoader.getResourceAsStream("int_cert2_ec.pem");
import org.junit.Before;
    SessionResp resp = stub.send(req);
        assertThrows(IOException.class, () -> stub.send(SessionReq.getDefaultInstance()));

        SessionReq.newBuilder()

    expect



    ClassLoader classLoader = S2AStubTest.class.getClassLoader();

            .build();
                Status.newBuilder()
  }
import io.grpc.Channel;
  public void send_withUnavailableService_throwsDeadlineExceeded() throws Exception {
  public void send_receiveErrorResponse() throws InterruptedException {
 *     http://www.apache.org/licenses/LICENSE-2.0
    writer.setBehavior(FakeWriter.Behavior.COMPLETE_STATUS);
  }
/** Unit tests for {@link S2AStub}. */
    String cert2String = "";
 *
        assertThrows(
  @Test
    assertThat(resp).isEqualTo(expected);
  @Test
    IOException expected =
    }
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384)


        assertThrows(IOException.class, () -> stub.send(SessionReq.getDefaultInstance()));
    SessionResp resp = stub.send(req);
    ConnectionClosedException expected =
import static org.junit.Assert.assertThrows;
        .hasCauseThat()

import java.io.IOException;
@RunWith(JUnit4.class)
  /** Fails whenever a write is attempted. */
                            .addCertificateChain(cert2String)
/*

            .build();
        SharedResourcePool.forResource(
    SessionResp expected =
        InputStream cert1 = classLoader.getResourceAsStream("int_cert1_ec.pem");
  private static final String S2A_ADDRESS = "localhost:8080";
    expect.that(expected).hasMessageThat().contains("Intended ERROR from FakeWriter.");
public class S2AStubTest {
    writer = new FakeWriter();
                            .setMaxTlsVersion(TLSVersion.TLS_VERSION_1_3)

                        GetTlsConfigurationResp.ClientTlsConfiguration.newBuilder()
            .build();
            .build();
    @Override
        .contains("Received an unexpected response from a host at the S2A's address.");
  public void send_receiveOkStatus() throws Exception {

    writer.sendIoError();

    writer.setBehavior(FakeWriter.Behavior.ERROR_STATUS);
import com.google.common.truth.Expect;
  public void send_failToWrite() throws Exception {

 * See the License for the specific language governing permissions and
    }

 * Unless required by applicable law or agreed to in writing, software
    expect.that(expected).hasCauseThat().isInstanceOf(RuntimeException.class);
                    .setClientTlsConfiguration(
    assertThat(resp).ignoringRepeatedFieldOrder().isEqualTo(expected);
                Status.newBuilder().setCode(1).setDetails("Intended ERROR Status from FakeWriter."))

        SessionReq.newBuilder()
                GetTlsConfigurationReq.newBuilder()

import com.google.s2a.proto.v2.Ciphersuite;
                    .setCode(255)
import org.junit.runner.RunWith;
import io.grpc.s2a.internal.channel.S2AHandshakerServiceChannel;
        .contains(
    ) {
                + " unavailable.");
import io.grpc.internal.ObjectPool;

import com.google.s2a.proto.v2.TLSVersion;


    assertThat(expected)
    writer.sendIoError();
    String cert1String = "";
  @Rule public final Expect expect = Expect.create();
import io.grpc.internal.SharedResourcePool;
import org.junit.runners.JUnit4;
package io.grpc.s2a.internal.handshaker;
            ConnectionClosedException.class, () -> stub.send(SessionReq.getDefaultInstance()));
        assertThrows(IOException.class, () -> stub.send(SessionReq.getDefaultInstance()));
                            .addCiphersuites(
 * You may obtain a copy of the License at
} * limitations under the License.
        InputStream leafCert = classLoader.getResourceAsStream("leaf_cert_ec.pem");
 * Copyright 2024 The gRPC Authors
      cert1String = FakeWriter.convertInputStreamToString(cert1);
                GetTlsConfigurationResp.newBuilder()
            .setGetTlsConfigurationReq(
  }
  private FakeWriter writer;
    assertThat(resp.getGetTlsConfigurationResp().hasClientTlsConfiguration()).isTrue();
            "Received an unexpected response from a host at the S2A's address. The S2A might be"
    try (

  @Test
  @Test

  @Test
 *
  }
  @Before
    }
    expect.that(writer.isFakeWriterClosed()).isTrue();
  }
  }
            .setGetTlsConfigurationReq(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import com.google.s2a.proto.v2.SessionResp;
        .hasMessageThat()
    stub.close();
        .isEqualTo("Could not send request to S2A.");
    ConnectionClosedException expected =
    assertThat(expectedException)
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256)
                    .setConnectionSide(ConnectionSide.CONNECTION_SIDE_SERVER))
        .hasMessageThat()
    assertThat(stub.getResponses()).isEmpty();


    stub = S2AStub.newInstanceForTesting(writer);
                + " unavailable.");

    @Override
                    .setConnectionSide(ConnectionSide.CONNECTION_SIDE_CLIENT))
import io.grpc.InsecureChannelCredentials;
    stub = S2AStub.newInstanceForTesting(failWriter);
    S2AServiceGrpc.S2AServiceStub serviceStub = S2AServiceGrpc.newStub(channelPool.getObject());
        SessionResp.newBuilder()
    SessionReq req =
import com.google.s2a.proto.v2.ConnectionSide;

    @Override

    SessionResp resp = stub.send(SessionReq.getDefaultInstance());

        assertThrows(IOException.class, () -> stub.send(SessionReq.getDefaultInstance()));
        .hasMessageThat()

  @Test
        assertThrows(IOException.class, () -> newStub.send(SessionReq.getDefaultInstance()));
            S2AHandshakerServiceChannel.getChannelResource(
    IOException expected =
    }
    public void onError(Throwable t) {
  }
                            .addCiphersuites(

import io.grpc.stub.StreamObserver;
    assertThat(expected).hasMessageThat().contains("DEADLINE_EXCEEDED");
import com.google.s2a.proto.v2.GetTlsConfigurationReq;
  }
 * you may not use this file except in compliance with the License.
    SessionResp expected =
 */

                            .addCertificateChain(cert1String)
import org.junit.Rule;
            .setStatus(
            .build();
      assertThat(req).isNotNull();


    SessionResp resp = stub.send(req);
        SessionReq.newBuilder()

    S2AStub newStub = S2AStub.newInstanceWithDeadline(serviceStub, 1);

        assertThrows(
            .setStatus(
    SessionReq req =
                GetTlsConfigurationReq.newBuilder()
    public void onNext(SessionReq req) {
  @Test
import com.google.s2a.proto.v2.SessionReq;
        .that(expected)
        .contains(
    ObjectPool<Channel> channelPool =
  @Test
  }
    public void onCompleted() {
import com.google.s2a.proto.v2.S2AServiceGrpc;
        assertThrows(IOException.class, () -> stub.send(SessionReq.getDefaultInstance()));
    expect.that(expected).hasCauseThat().isInstanceOf(S2AConnectionException.class);
    assertThat(stub.getResponses()).isEmpty();
  }
                GetTlsConfigurationReq.newBuilder()
  public void send_receiveUnexpectedResponse() throws Exception {
  public void send_afterEarlyClose_receivesClosedException() throws InterruptedException {
      leafCertString = FakeWriter.convertInputStreamToString(leafCert);
import static com.google.common.truth.extensions.proto.ProtoTruth.assertThat;
    writer.sendIoError();
    writer.sendIoError();
            .setGetTlsConfigurationReq(
            .build();
import com.google.s2a.proto.v2.Status;
            "Received an unexpected response from a host at the S2A's address. The S2A might be"
