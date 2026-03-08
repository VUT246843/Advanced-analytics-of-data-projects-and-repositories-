
  private static final String CA_PEM_FILE = "ca.pem";
/*
  private File serverCert1File;


    log.removeHandler(handler);
      LogRecord logRecord = Iterables.find(handler.getRecords(),
import java.util.logging.Level;
  public void updateTrustCredentials_replacesIssuers() throws Exception {
import org.junit.runner.RunWith;
import io.grpc.internal.FakeClock;

    serverCert0 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SERVER_0_PEM_FILE));
import java.security.cert.CertificateException;

 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.junit.Assert.assertArrayEquals;
    try {
 *
    } catch (NoSuchElementException e) {
    }
    CertificateException ce = assertThrows(CertificateException.class, () -> trustManager
    }
  }
        .updateTrustCredentials(caCertFile, 1, null, null));
    trustManager.updateTrustCredentials(serverCert0File, 1, TimeUnit.MINUTES,
    public List<LogRecord> getRecords() {
    caCertFile = TestUtils.loadCert(CA_PEM_FILE);

    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());

      return records;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    trustManager.updateTrustCredentials(caCert);
    fakeClock.forwardTime(1, TimeUnit.MINUTES);
  public void systemDefaultDelegateManagerInstantiation() throws Exception {
    trustManager.updateTrustCredentials(serverCert0File);
    }
import java.util.logging.Logger;
  public void setUp() throws IOException, GeneralSecurityException {
    SSLSocket sslSocket = mock(SSLSocket.class);

        executor);
    trustManager.updateTrustCredentials(serverCert0File);
  @Test
  private static final String SERVER_0_PEM_FILE = "server0.pem";
import java.util.logging.Handler;
import java.io.IOException;
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());
    @Override
  private X509Certificate[] serverCert0;

  public void clientTrustedWithSocketTest() throws Exception {

      assertNotNull(logRecord);
import io.grpc.internal.testing.TestUtils;
import org.junit.Before;
      throw new AssertionError("Log message related to setting default values not found");
import java.util.ArrayList;
import com.google.common.collect.Iterables;
/** Unit tests for {@link AdvancedTlsX509TrustManager}. */
    assertEquals("executor", npe.getMessage());
 * Unless required by applicable law or agreed to in writing, software
    trustManager.updateTrustCredentials(serverCert0File);
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());

  private ScheduledExecutorService executor;
 * you may not use this file except in compliance with the License.
        .updateTrustCredentials(null, 1, null, null));
    when(sslSocket.getHandshakeSession()).thenReturn(null);
    // Overall happy path checking of public API.
    assertArrayEquals(caCert, trustManager.getAcceptedIssuers());
  private X509Certificate[] caCert;

  private static final String SERVER_1_PEM_FILE = "server1.pem";
    public void publish(LogRecord record) {

}
    log.setUseParentHandlers(false);
package io.grpc.util;
  }
  public void updateTrustCredentials_rotate() throws GeneralSecurityException, IOException {

    File nonExistentFile = new File("missing_cert.pem");
import java.util.NoSuchElementException;
        .checkServerTrusted(serverCert0, "RSA", new Socket()));
    Files.copy(serverCert1File, serverCert0File);
  @Test
      records.add(record);
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder()
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());
  }
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder().build();
    assertEquals("socket is not a type of SSLSocket", ce.getMessage());
import java.security.GeneralSecurityException;
    Logger log = Logger.getLogger(AdvancedTlsX509TrustManager.class.getName());
    log.addHandler(handler);
import java.util.concurrent.TimeUnit;
    assertEquals("trustCertFile", npe.getMessage());
    CertificateException ce = assertThrows(CertificateException.class, () -> trustManager
import static org.junit.Assert.assertThrows;
    private final List<LogRecord> records = new ArrayList<>();
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder().build();
  }
import static org.mockito.Mockito.when;
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());
    trustManager.useSystemDefaultTrustCerts();
    serverCert0File = TestUtils.loadCert(SERVER_0_PEM_FILE);
    when(sslSocket.isConnected()).thenReturn(true);
    assertEquals("No handshake session", ce.getMessage());

  public void missingFile_throwsFileNotFoundException() throws Exception {
  @Test
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder().build();
    }

import static org.junit.Assert.assertNotNull;
    serverCert0File.setLastModified(beforeModify);
 * You may obtain a copy of the License at

    serverCert0File.setLastModified(serverCert0File.lastModified() - 2000);

    assertEquals(thrown.getMessage(),
        executor);

    trustManager.updateTrustCredentials(caCert);
    serverCert1 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
        .updateTrustCredentials(caCertFile, 1, TimeUnit.MINUTES, null));
  private FakeClock fakeClock;

  private File caCertFile;
  public void credentialSettingParameterValidity() throws Exception {
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.io.File;
    serverCert1File = TestUtils.loadCert(SERVER_1_PEM_FILE);
    assertArrayEquals(serverCert1, trustManager.getAcceptedIssuers());
    npe = assertThrows(NullPointerException.class, () -> trustManager

    // Checking edge cases of public API parameter setting.
  private X509Certificate[] serverCert1;
    long beforeModify = serverCert0File.lastModified();
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());
    }

    fakeClock.forwardTime(1, TimeUnit.MINUTES);
        .checkClientTrusted(serverCert0, "RSA", sslSocket));
  }

@IgnoreJRERequirement
    TestHandler handler = new TestHandler();
        assertThrows(Exception.class, () -> trustManager.updateTrustCredentials(nonExistentFile));
    serverCert0File.setLastModified(beforeModify + 2000);


    executor = fakeClock.getScheduledExecutorService();
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder().build();
    fakeClock.forwardTime(1, TimeUnit.MINUTES);
    npe = assertThrows(NullPointerException.class, () -> trustManager
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
    assertEquals("unit", npe.getMessage());
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION).build();
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());
 *
 * Copyright 2024 The gRPC Authors
    assertArrayEquals(serverCert0, trustManager.getAcceptedIssuers());
import java.util.List;
import com.google.common.io.Files;

import java.security.cert.X509Certificate;
    caCert = CertificateUtils.getX509Certificates(TlsTesting.loadCert(CA_PEM_FILE));
  private File serverCert0File;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 * limitations under the License.
    // although file content changed, file modification time is not changed
    NullPointerException npe = assertThrows(NullPointerException.class, () -> trustManager
import java.util.concurrent.ScheduledExecutorService;
@RunWith(JUnit4.class)


  @Test

  }
  }
    @Override
import static org.mockito.Mockito.mock;
import org.junit.runners.JUnit4;
    assertNotNull(thrown);
  @Test
    fakeClock.forwardTime(1, TimeUnit.MINUTES);
          record -> record.getMessage().contains("Default value of "));
  private static class TestHandler extends Handler {
import javax.net.ssl.SSLSocket;
import java.net.Socket;
public class AdvancedTlsX509TrustManagerTest {
    log.setLevel(Level.FINE);
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder().build();

    public void flush() {
import org.junit.Test;

 * See the License for the specific language governing permissions and


    Exception thrown =
import java.util.logging.LogRecord;
    @Override
import io.grpc.util.AdvancedTlsX509TrustManager.Verification;
  @Before
    trustManager.updateTrustCredentials(serverCert0File, 1, TimeUnit.MINUTES,
 */
import io.grpc.testing.TlsTesting;
    public void close() throws SecurityException {
        "Certificate file not found or not readable: " + nonExistentFile.getAbsolutePath());


    fakeClock = new FakeClock();
    trustManager.updateTrustCredentials(serverCert0File, -1, TimeUnit.SECONDS, executor);
    // file modification time changed
import static org.junit.Assert.assertEquals;
