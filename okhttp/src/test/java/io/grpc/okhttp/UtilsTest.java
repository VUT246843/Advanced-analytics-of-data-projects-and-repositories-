import static org.junit.Assert.assertTrue;
    assertTrue(spec.isTls());
  }
    socket.setKeepAlive(true);
        () -> Utils.convertSpec(plaintext));
    assertEquals("true", socketOptions.others.get("TCP_NODELAY"));
    socket.setTcpNoDelay(true);
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
  }
    if (!osName.startsWith("windows")) {
  public void convertSpecRejectsPlaintext() {

    assertEquals(3, (int) socketOptions.soTimeoutMillis);
 *
 */
  public void convertSpecKeepsAllData() {

}
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    }
@RunWith(JUnit4.class)
    int cipherSuitesSize = squareCipherSuites.size();

import static org.junit.Assert.assertThrows;
    socket.setTrafficClass(8); // note: see javadoc for valid input values
    SocketOptions socketOptions = Utils.getSocketOptions(socket);
import io.grpc.InternalChannelz.SocketOptions;
    assertEquals("true", socketOptions.others.get("SO_REUSEADDR"));
public class UtilsTest {
      assertEquals(CipherSuite.forJavaName(squareCipherSuites.get(i).name()), cipherSuites.get(i));
    List<TlsVersion> tlsVersions = spec.tlsVersions();
      assertEquals("8", socketOptions.others.get("IP_TOS"));
import java.net.Socket;
/**
 *
  }
    int versionsSize = squareTlsVersions.size();
    String osName = System.getProperty("os.name").toLowerCase(Locale.ENGLISH);
    Socket socket = new Socket();
 */
    socket.setReuseAddress(true);
    for (int i = 0; i < versionsSize; i++) {
import org.junit.Test;
    assertTrue(spec.supportsTlsExtensions());
    }
    assertEquals(versionsSize, tlsVersions.size());
  @Test

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.okhttp.internal.CipherSuite;
 * you may not use this file except in compliance with the License.
/*

    for (int i = 0; i < cipherSuitesSize; i++) {
package io.grpc.okhttp;
    socket.setSoTimeout(3);
 * You may obtain a copy of the License at
import io.grpc.okhttp.internal.TlsVersion;
    assertThat(e).hasMessageThat().isEqualTo("plaintext ConnectionSpec is not accepted");
import java.util.List;
    ConnectionSpec spec = Utils.convertSpec(squareSpec);

    socket.setReceiveBufferSize(4000);
    List<com.squareup.okhttp.TlsVersion> squareTlsVersions = squareSpec.tlsVersions();
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * limitations under the License.
 * Copyright 2016 The gRPC Authors
  public void getSocketOptions() throws Exception {
    com.squareup.okhttp.ConnectionSpec squareSpec = com.squareup.okhttp.ConnectionSpec.MODERN_TLS;
    }
    List<com.squareup.okhttp.CipherSuite> squareCipherSuites = squareSpec.cipherSuites();

 * Tests for {@link Utils}.
import org.junit.runner.RunWith;
      assertEquals(TlsVersion.forJavaName(squareTlsVersions.get(i).javaName()), tlsVersions.get(i));

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertEquals("4000", socketOptions.others.get("SO_RECVBUF"));
    List<CipherSuite> cipherSuites = spec.cipherSuites();
    assertEquals("true", socketOptions.others.get("SO_OOBINLINE"));
    socket.setSoLinger(true, 2);
    assertEquals(cipherSuitesSize, cipherSuites.size());
    socket.setSendBufferSize(5000);
 * See the License for the specific language governing permissions and
import static com.google.common.truth.Truth.assertThat;
import java.util.Locale;
  @Test
    com.squareup.okhttp.ConnectionSpec plaintext = com.squareup.okhttp.ConnectionSpec.CLEARTEXT;
    assertEquals("5000", socketOptions.others.get("SO_SNDBUF"));
    assertEquals(2, (int) socketOptions.lingerSeconds);
    socket.setOOBInline(true);
import io.grpc.okhttp.internal.ConnectionSpec;
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test

    assertEquals("true", socketOptions.others.get("SO_KEEPALIVE"));
import static org.junit.Assert.assertEquals;

