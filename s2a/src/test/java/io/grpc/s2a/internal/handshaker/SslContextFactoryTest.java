/** Unit tests for {@link SslContextFactory}. */
  @Rule public final Expect expect = Expect.create();
        .isEqualTo("targetName should not be null on client side.");
  }
/*
            () ->

  @Test
import java.security.GeneralSecurityException;
import org.junit.Test;
    SslContext sslContext =
    writer = new FakeWriter();
import java.util.Optional;
 * you may not use this file except in compliance with the License.
    NullPointerException expected =
  public void createForClient_returnsValidSslContext() throws Exception {
    expect.that(sslContext.isClient()).isTrue();

  @Before
                SslContextFactory.createForClient(
    expect.that(sslContext).isNotNull();
    writer.sendUnexpectedResponse();
import com.google.common.truth.Expect;
    writer.setBehavior(FakeWriter.Behavior.ERROR_STATUS);
  @Test
                    stub, /* targetName= */ null, /* localIdentity= */ Optional.empty()));
  public void createForClient_getsErrorFromServer_throwsError() throws Exception {
        assertThrows(
import io.grpc.s2a.internal.handshaker.S2AIdentity;
    SslContext sslContext =

            S2AConnectionException.class,
import static com.google.common.truth.Truth.assertThat;
 * You may obtain a copy of the License at
        assertThrows(
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
    }
 * Unless required by applicable law or agreed to in writing, software

import static org.junit.Assert.assertThrows;
  private static final String FAKE_TARGET_NAME = "fake_target_name";
            NullPointerException.class,
    SSLSessionContext sslSessionContext = sslContext.sessionContext();
  public void setUp() {
                    /* stub= */ null, FAKE_TARGET_NAME, /* localIdentity= */ Optional.empty()));
    expect.that(sslContext.applicationProtocolNegotiator().protocols()).containsExactly("h2");
                SslContextFactory.createForClient(
            stub, FAKE_TARGET_NAME, /* localIdentity= */ Optional.empty());

                    stub, FAKE_TARGET_NAME, /* localIdentity= */ Optional.empty()));
    assertThat(expected)
package io.grpc.s2a.internal.handshaker;
        .hasMessageThat()
  }
  private FakeWriter writer;
  }
      OpenSslSessionContext openSslSessionContext = (OpenSslSessionContext) sslSessionContext;

  @Test
            GeneralSecurityException.class,
                    stub, FAKE_TARGET_NAME, /* localIdentity= */ Optional.empty()));
            stub, FAKE_TARGET_NAME, Optional.of(S2AIdentity.fromSpiffeId("fake-spiffe-id")));
    SSLSessionContext sslSessionContext = sslContext.sessionContext();
    if (sslSessionContext instanceof OpenSslSessionContext) {
import io.netty.handler.ssl.OpenSslSessionContext;

    assertThat(expected)
        assertThrows(

    writer.setReader(stub.getReader());
@RunWith(JUnit4.class)
  @Test
    expect.that(sslContext.isClient()).isTrue();

import org.junit.runner.RunWith;
    writer.sendUnexpectedResponse();
  private S2AStub stub;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      expect.that(openSslSessionContext.isSessionCacheEnabled()).isFalse();

        assertThrows(
import org.junit.Before;
    assertThat(expected).hasMessageThat().isEqualTo("stub should not be null.");

    GeneralSecurityException expected =
    S2AConnectionException expected =
 * Licensed under the Apache License, Version 2.0 (the "License");
                SslContextFactory.createForClient(
import org.junit.Rule;
            () ->
        .hasMessageThat()
            NullPointerException.class,
  public void createForClient_returnsEmptyResponse_error() throws Exception {
 *
    if (sslSessionContext instanceof OpenSslSessionContext) {

        .contains("Failed to get client TLS configuration from S2A.");
            () ->
    S2AConnectionException expected =
        .contains("Set of TLS versions received from S2A server is empty or not supported.");
  @Test
            S2AConnectionException.class,
      expect.that(openSslSessionContext.isSessionCacheEnabled()).isFalse();
  }
    stub = S2AStub.newInstanceForTesting(writer);
    assertThat(expected)
  public void createForClient_withLocalIdentity_returnsValidSslContext() throws Exception {
}    assertThat(expected).hasMessageThat().contains("Intended ERROR Status from FakeWriter.");
    expect.that(sslContext.sessionCacheSize()).isEqualTo(1);
  public void createForClient_returnsErrorStatus_error() throws Exception {
            S2AConnectionException.class,
                SslContextFactory.createForClient(
    expect.that(sslContext.applicationProtocolNegotiator().protocols()).containsExactly("h2");
    writer.setBehavior(FakeWriter.Behavior.BAD_TLS_VERSION_RESPONSE);
 *
        .contains("Response from S2A server does NOT contain ClientTlsConfiguration.");
  public void createForClient_getsBadTlsVersionsFromServer_throwsError() throws Exception {

    expect.that(sslContext.sessionTimeout()).isEqualTo(300);

  }
                    stub, FAKE_TARGET_NAME, /* localIdentity= */ Optional.empty()));

    S2AConnectionException expected =
    expect.that(sslContext).isNotNull();

  public void createForClient_nullTargetName_throwsError() throws Exception {
import io.netty.handler.ssl.SslContext;
import org.junit.runners.JUnit4;
                    stub, FAKE_TARGET_NAME, /* localIdentity= */ Optional.empty()));

        assertThrows(

      OpenSslSessionContext openSslSessionContext = (OpenSslSessionContext) sslSessionContext;
    writer.sendIoError();
 */
    expect.that(sslContext.sessionTimeout()).isEqualTo(300);

        .hasMessageThat()

 * Copyright 2024 The gRPC Authors
    expect.that(sslContext.sessionCacheSize()).isEqualTo(1);
  @Test
    writer.setBehavior(FakeWriter.Behavior.EMPTY_RESPONSE);
  }
        SslContextFactory.createForClient(
    }
import javax.net.ssl.SSLSessionContext;
 * See the License for the specific language governing permissions and

        assertThrows(
        .hasMessageThat()
  }
                SslContextFactory.createForClient(
 * distributed under the License is distributed on an "AS IS" BASIS,

  public void createForClient_nullStub_throwsError() throws Exception {
 *

            () ->

    NullPointerException expected =
            () ->

 * limitations under the License.
  }
                SslContextFactory.createForClient(
        SslContextFactory.createForClient(
public final class SslContextFactoryTest {
            () ->


    assertThat(expected)
  @Test
