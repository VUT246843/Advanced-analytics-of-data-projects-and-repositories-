      }
 * you may not use this file except in compliance with the License.
      try {
        return KeyFactory.getInstance("EC").generatePrivate(keySpec);
    } catch (InvalidKeySpecException ignore) {
 *
import java.security.NoSuchAlgorithmException;
      }
    }
import java.io.UnsupportedEncodingException;
  /**
import java.io.BufferedReader;
   * (e.g. -----BEGIN CERTIFICATE----- and -----END CERTIFICATE-----).
  public static PrivateKey getPrivateKey(InputStream inputStream)
   * The key should be PKCS #8 formatted. The key algorithm should be "RSA" or "EC".
import java.security.cert.X509Certificate;
 * distributed under the License is distributed on an "AS IS" BASIS,
      InvalidKeySpecException {
   *
    CertificateFactory factory = CertificateFactory.getInstance("X.509");
  }
      if ("-----END PRIVATE KEY-----".equals(line)) {
import java.security.KeyFactory;
      return KeyFactory.getInstance("RSA").generatePrivate(keySpec);
    try {
   * Generates a {@link PrivateKey} from a PEM file.
    PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decodedKeyBytes);
  }
 */
   * Generates X509Certificate array from a PEM file.
import java.io.InputStream;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8024")
   * (e.g. -----BEGIN PRIVATE KEY----- and -----END PRIVATE KEY-----).
        break;
 * You may obtain a copy of the License at
      throws UnsupportedEncodingException, IOException, NoSuchAlgorithmException,
 *
    String line;
    while ((line = reader.readLine()) != null) {
      }
public final class CertificateUtils {
import io.grpc.ExperimentalApi;
 * Copyright 2021 The gRPC Authors
    Collection<? extends Certificate> certs = factory.generateCertificates(inputStream);
import java.security.PrivateKey;


        break;
    StringBuilder keyContent = new StringBuilder();
 *
import java.util.Collection;
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
import java.io.IOException;
   * plain-text headers and footers
package io.grpc.util;
   * @param inputStream is a {@link InputStream} from the certificate files
   * @param inputStream is a {@link InputStream} from the private key file
   */
 * Unless required by applicable law or agreed to in writing, software

import java.security.spec.InvalidKeySpecException;
    byte[] decodedKeyBytes = BaseEncoding.base64().decode(keyContent.toString());
    }

   * The PEM file should contain one or more items in Base64 encoding, each with
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
    return certs.toArray(new X509Certificate[0]);
  /**
      } catch (InvalidKeySpecException e) {
import java.security.cert.CertificateFactory;
   * The PEM file should contain one item in Base64 encoding, with plain-text headers and footers
      keyContent.append(line);
import com.google.common.io.BaseEncoding;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
   *
import java.io.InputStreamReader;
 * See the License for the specific language governing permissions and
/**
      if ("-----BEGIN PRIVATE KEY-----".equals(line)) {
/*
   */
}
        throw new InvalidKeySpecException("Neither RSA nor EC worked", e);
import java.security.cert.Certificate;
      throws CertificateException {
  public static X509Certificate[] getX509Certificates(InputStream inputStream)

import java.security.cert.CertificateException;
 * Contains certificate/key PEM file utility method(s).
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
import java.security.spec.PKCS8EncodedKeySpec;
    while ((line = reader.readLine()) != null) {
