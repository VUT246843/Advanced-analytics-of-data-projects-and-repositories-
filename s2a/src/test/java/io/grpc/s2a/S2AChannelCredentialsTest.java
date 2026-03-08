import org.junit.runners.JUnit4;
import static org.junit.Assert.assertThrows;
  }
  public void newBuilder_nullChannelCreds_throwsException() throws Exception {
  @Test
 * You may obtain a copy of the License at
    return TlsChannelCredentials.newBuilder()
package io.grpc.s2a;
/*
    ChannelCredentials s2aChannelCredentials = getTlsChannelCredentials();
  }
        InsecureChannelCredentials.create()));
        .isNotNull();
  @Test
/** Unit tests for {@code S2AChannelCredentials}. */
    assertThrows(NullPointerException.class, () -> S2AChannelCredentials
  public void setLocalSpiffeId_nullArgument_throwsException() throws Exception {
                .setLocalSpiffeId("spiffe://test")
        InsecureChannelCredentials.create()).setLocalUid("local_uid").build())


 * Copyright 2024 The gRPC Authors

  @Test
                .build())
            InsecureChannelCredentials.create()).setLocalHostname(null));
    assertThrows(

    assertThat(
    InputStream certChain = classLoader.getResourceAsStream("client_cert.pem");
}  }
        .isNotNull();
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(S2AChannelCredentials.newBuilder("s2a_address",

                .setLocalUid("local_uid")
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
  }
  @Test
            InsecureChannelCredentials.create()).setLocalUid(null));

  }
    ChannelCredentials s2aChannelCredentials = getTlsChannelCredentials();
    ClassLoader classLoader = S2AChannelCredentialsTest.class.getClassLoader();

                .build())
  public void setLocalUid_nullArgument_throwsException() throws Exception {
    assertThrows(IllegalArgumentException.class, () -> S2AChannelCredentials.newBuilder("",
  }
            InsecureChannelCredentials.create()).setLocalSpiffeId(null));
            S2AChannelCredentials.newBuilder("s2a_address", InsecureChannelCredentials.create())
        () -> S2AChannelCredentials.newBuilder("s2a_address",

  @Test
import static com.google.common.truth.Truth.assertThat;
 */
      .keyManager(certChain, privateKey)
        () -> S2AChannelCredentials.newBuilder("s2a_address",
  }
  private static ChannelCredentials getTlsChannelCredentials() throws Exception {
import org.junit.runner.RunWith;
    assertThat(

  public void build_withUseMtlsToS2AWithLocalUid_success() throws Exception {
    InputStream privateKey = classLoader.getResourceAsStream("client_key.pem");
 *     http://www.apache.org/licenses/LICENSE-2.0
        NullPointerException.class,

 * Unless required by applicable law or agreed to in writing, software
  }
        NullPointerException.class,
import java.io.InputStream;
    assertThat(S2AChannelCredentials.newBuilder("s2a_address",
                .setLocalHostname("local_hostname")
 *
 * limitations under the License.
import org.junit.Test;
    assertThrows(
  public void build_withUseMtlsToS2ANoLocalIdentity_success() throws Exception {
                .build())

  }

        .isNotNull();
  }
  @Test
 *
    assertThrows(
    assertThrows(IllegalArgumentException.class, () -> S2AChannelCredentials.newBuilder(null,
  @Test
        InsecureChannelCredentials.create()));
public final class S2AChannelCredentialsTest {

        InsecureChannelCredentials.create()).build())
  public void build_withLocalUid_succeeds() throws Exception {
      .build();
                .build())
            S2AChannelCredentials.newBuilder("s2a_address", s2aChannelCredentials)
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ChannelCredentials;
    InputStream trustBundle = classLoader.getResourceAsStream("root_cert.pem");

 *

  public void build_withNoLocalIdentity_succeeds() throws Exception {
        NullPointerException.class,
        .isNotNull();
      .trustManager(trustBundle)
  public void newBuilder_emptyAddress_throwsException() throws Exception {
  }
            S2AChannelCredentials.newBuilder("s2a_address", InsecureChannelCredentials.create())
  public void build_withLocalHostname_succeeds() throws Exception {
 * you may not use this file except in compliance with the License.
@RunWith(JUnit4.class)
  public void build_withLocalSpiffeId_succeeds() throws Exception {
  public void newBuilder_nullAddress_throwsException() throws Exception {
  }
    assertThat(
        .isNotNull();

  }
        () -> S2AChannelCredentials.newBuilder("s2a_address",
        .isNotNull();
import io.grpc.InsecureChannelCredentials;
            S2AChannelCredentials.newBuilder("s2a_address", s2aChannelCredentials)
  @Test
    assertThat(
import io.grpc.TlsChannelCredentials;
  public void setLocalHostname_nullArgument_throwsException() throws Exception {
        .newBuilder("s2a_address", null));
  @Test
  @Test
  @Test
