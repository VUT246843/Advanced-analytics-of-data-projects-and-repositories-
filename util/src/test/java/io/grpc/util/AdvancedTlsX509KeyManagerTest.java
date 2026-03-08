/*
  }
import java.security.cert.X509Certificate;
import java.util.logging.Handler;
        .updateIdentityCredentials(null, serverKey0File));
 *
    assertEquals(serverKey0, serverKeyManager.getPrivateKey(ALIAS));
            TimeUnit.SECONDS, executor);
    assertEquals("keyFile", npe.getMessage());
    npe = assertThrows(NullPointerException.class, () -> serverKeyManager
@RunWith(JUnit4.class)
    private final List<LogRecord> records = new ArrayList<>();
  private static class TestHandler extends Handler {
            executor));
    assertEquals("key", npe.getMessage());


  }

    }
  public void credentialSettingParameterValidity() throws Exception {
      records.add(record);
import static org.junit.Assert.assertThrows;
  private PrivateKey clientKey0;
    assertEquals("certFile", npe.getMessage());
  private File serverKey0File;
    public void publish(LogRecord record) {
    for (LogRecord record : handler.getRecords()) {
    log.setUseParentHandlers(false);
  @Test
 * See the License for the specific language governing permissions and


 * limitations under the License.
    serverKeyManager.updateIdentityCredentials(serverCert0File, serverKey0File, -1,
  private File clientKey0File;
        .updateIdentityCredentials(serverCert0File, null));
    serverKeyManager.updateIdentityCredentials(serverCert0File, serverKey0File,1,
    assertArrayEquals(serverCert0, serverKeyManager.getCertificateChain(ALIAS));
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2024 The gRPC Authors
    assertEquals("certs", npe.getMessage());
import static org.junit.Assert.assertArrayEquals;
        .updateIdentityCredentials(serverCert0File, serverKey0File, 1, null,


 *
        assertTrue(true);
    serverCert0File = TestUtils.loadCert(SERVER_0_PEM_FILE);

    @Override
import java.util.logging.Logger;
        return;
    assertEquals("executor", npe.getMessage());
import org.junit.Test;

  public void setUp() throws Exception {

import org.junit.runners.JUnit4;

    clientCert0 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(CLIENT_0_PEM_FILE));
  private X509Certificate[] serverCert0;
    serverKeyManager.updateIdentityCredentials(serverCert0, serverKey0);
  public void updateTrustCredentials_replacesIssuers() throws Exception {

    // Overall happy path checking of public API.

    log.removeHandler(handler);
    log.addHandler(handler);
import static org.junit.Assert.assertTrue;
    serverKeyManager.updateIdentityCredentials(clientCert0File, clientKey0File);
import java.util.ArrayList;
  private static final String SERVER_0_KEY_FILE = "server0.key";
import io.grpc.internal.testing.TestUtils;

    npe = assertThrows(NullPointerException.class, () -> serverKeyManager
  private static final String CLIENT_0_PEM_FILE = "client.pem";
    public void close() throws SecurityException {
    fail("Log message related to setting default values not found");

      return records;
        .updateIdentityCredentials(serverCert0, null));
        .updateIdentityCredentials(null, serverKey0));
  }
import org.junit.Before;
    clientKey0 = CertificateUtils.getPrivateKey(TlsTesting.loadCert(CLIENT_0_KEY_FILE));
    public void flush() {
    // Checking edge cases of public API parameter setting.
    }
import java.util.concurrent.TimeUnit;
  private static final String CLIENT_0_KEY_FILE = "client.key";
    assertArrayEquals(clientCert0, serverKeyManager.getCertificateChain(ALIAS));
    serverCert0 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SERVER_0_PEM_FILE));


 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
import java.util.List;
    assertEquals(clientKey0, serverKeyManager.getPrivateKey(ALIAS));
    npe = assertThrows(NullPointerException.class, () -> serverKeyManager
  private X509Certificate[] clientCert0;
  private PrivateKey serverKey0;
    }
import io.grpc.internal.FakeClock;
    assertArrayEquals(serverCert0, serverKeyManager.getCertificateChain(ALIAS));
    serverKey0 = CertificateUtils.getPrivateKey(TlsTesting.loadCert(SERVER_0_KEY_FILE));
  }

import static org.junit.Assert.fail;
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runner.RunWith;
    }
    assertArrayEquals(serverCert0, serverKeyManager.getCertificateChain(ALIAS));
    log.setLevel(Level.FINE);
    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();
    npe = assertThrows(NullPointerException.class, () -> serverKeyManager
import java.security.PrivateKey;
import java.util.logging.LogRecord;
  private ScheduledExecutorService executor;
import java.io.File;
    assertEquals(serverKey0, serverKeyManager.getPrivateKey(ALIAS));
 *     http://www.apache.org/licenses/LICENSE-2.0

    clientCert0File = TestUtils.loadCert(CLIENT_0_PEM_FILE);
import java.util.logging.Level;
      }
  @Test
    }
    clientKey0File = TestUtils.loadCert(CLIENT_0_KEY_FILE);
  @Before
    assertEquals("unit", npe.getMessage());
        TimeUnit.MINUTES, executor);

public class AdvancedTlsX509KeyManagerTest {
import io.grpc.testing.TlsTesting;

import java.util.concurrent.ScheduledExecutorService;
}

    TestHandler handler = new TestHandler();
    @Override
    public List<LogRecord> getRecords() {

            TimeUnit.MINUTES, null));
  private File clientCert0File;
    Logger log = Logger.getLogger(AdvancedTlsX509KeyManager.class.getName());
/** Unit tests for {@link AdvancedTlsX509KeyManager}. */
    assertEquals(serverKey0, serverKeyManager.getPrivateKey(ALIAS));

  private File serverCert0File;
  private static final String ALIAS = "default";
    npe = assertThrows(NullPointerException.class, () -> serverKeyManager
    serverKeyManager.updateIdentityCredentials(serverCert0, serverKey0);
    serverKey0File = TestUtils.loadCert(SERVER_0_KEY_FILE);

 * You may obtain a copy of the License at

package io.grpc.util;
import static org.junit.Assert.assertEquals;
    NullPointerException npe = assertThrows(NullPointerException.class, () -> serverKeyManager
    executor = new FakeClock().getScheduledExecutorService();
      if (record.getMessage().contains("Default value of ")) {
  private static final String SERVER_0_PEM_FILE = "server0.pem";
 * Unless required by applicable law or agreed to in writing, software
 *
    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();
 */
        .updateIdentityCredentials(serverCert0File, serverKey0File, 1,
