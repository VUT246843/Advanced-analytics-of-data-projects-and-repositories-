import java.nio.charset.StandardCharsets;
/** Unit tests for {@link CertificateUtilsTest}. */
import java.security.spec.InvalidKeySpecException;
    assertThat(key.getAlgorithm()).isEqualTo("RSA");
  public static final String ECDSA_KEY_FILE = "ecdsa.key";
    assertThat(cert[0].getSerialNumber()).isEqualTo(new BigInteger(
      + "-----END PRIVATE KEY-----";
    InputStream in = new ByteArrayInputStream(BAD_PEM_CONTENT.getBytes(StandardCharsets.UTF_8));
    }
        "5ab3f456f1dccbe2cfe94b9836d88bf600610f9a", 16));
 */
/*
import org.junit.Test;
      // The error messages for OpenJDK 11 and 8 are different, and for Windows it will generate a
    try {
    assertThat(cert[0].getSubjectX500Principal().toString()).isEqualTo(
import java.io.IOException;
    InputStream in = TestUtils.class.getResourceAsStream("/certs/" + ECDSA_KEY_FILE);

import org.junit.runner.RunWith;
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
import java.security.cert.CertificateException;
  public static final String SERVER_0_KEY_FILE = "server0.key";
      CertificateUtils.getPrivateKey(in);

 * See the License for the specific language governing permissions and
  }
    assertThat(key.getFormat()).isEqualTo("PKCS#8");
    assertThat(cert[0].getSerialNumber()).isEqualTo(new BigInteger(
  }

    // Checks some information on the test key.
      + "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDvdzKDTYvRgjBO\n"
import java.io.InputStream;
  public void readBadFormatKeyFile() throws Exception {
    // Checks some information on the test certificate.
import static com.google.common.truth.Truth.assertThat;

import org.junit.Assert;
    assertThat(cert.length).isEqualTo(1);
  public static final String BAD_PEM_CONTENT = "----BEGIN PRIVATE KEY-----\n"
    assertThat(cert[0].getSubjectX500Principal().toString()).isEqualTo(
        "CN=testca, O=Internet Widgits Pty Ltd, ST=Some-State, C=AU");
 * you may not use this file except in compliance with the License.
  }
  @Test
        "6c97d344427a93affea089d6855d4ed63dd94f38", 16));
  public void readPemKeyFile() throws Exception {

    try {
  }
    X509Certificate[] cert = CertificateUtils.getX509Certificates(in);
    PrivateKey key = CertificateUtils.getPrivateKey(in);
  public void readPemCertFile() throws CertificateException, IOException {

import java.security.PrivateKey;

    } catch (Exception expected) {
    InputStream in = TestUtils.class.getResourceAsStream("/certs/" + SERVER_0_PEM_FILE);
  public void readEcdsaKeyFile() throws Exception {
  }
    InputStream in = new ByteArrayInputStream(BAD_PEM_FORMAT.getBytes(StandardCharsets.UTF_8));
import java.math.BigInteger;
 *
    assertThat(key.getAlgorithm()).isEqualTo("EC");
  public static final String SERVER_0_PEM_FILE = "server0.pem";
 *
package io.grpc.util;
}
  public void readCaPemFile() throws CertificateException, IOException {
    } catch (InvalidKeySpecException expected) {
import org.junit.runners.JUnit4;
    assertThat(key.getFormat()).isEqualTo("PKCS#8");
  }
      // The error messages for OpenJDK 11 and 8 are different, and for Windows it will generate a
  public static final String CA_PEM_FILE = "ca.pem";
import java.security.cert.X509Certificate;

 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
 *
@RunWith(JUnit4.class)
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      // different exception, so we only check if a general exception is thrown.
    // Checks some information on the test certificate.
  @Test
        "CN=*.test.google.com.au, O=Internet Widgits Pty Ltd, ST=Some-State, C=AU");
    X509Certificate[] cert = CertificateUtils.getX509Certificates(in);
  @Test
    // Checks some information on the test key.
 * distributed under the License is distributed on an "AS IS" BASIS,
      CertificateUtils.getPrivateKey(in);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public class CertificateUtilsTest {
    PrivateKey key = CertificateUtils.getPrivateKey(in);
      // different exception, so we only check if a general exception is thrown.
    InputStream in = TestUtils.class.getResourceAsStream("/certs/" + CA_PEM_FILE);

import java.io.ByteArrayInputStream;
  @Test
      Assert.fail("no exception thrown");
    assertThat(cert.length).isEqualTo(1);

    InputStream in = TestUtils.class.getResourceAsStream("/certs/" + SERVER_0_KEY_FILE);
  @Test
 * Copyright 2021 The gRPC Authors
import io.grpc.internal.testing.TestUtils;
      Assert.fail("no exception thrown");
  public static final String BAD_PEM_FORMAT = "This is a bad key pem format";
  public void readBadContentKeyFile() {

