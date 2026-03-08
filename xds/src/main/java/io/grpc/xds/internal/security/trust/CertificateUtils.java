/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2019 The gRPC Authors
  /** Generates a {@link PrivateKey} from the {@link InputStream}. */
}
    return io.grpc.util.CertificateUtils.getPrivateKey(inputStream);
  private CertificateUtils() {}
import java.security.cert.CertificateException;
  }
          throws Exception {
import java.io.FileInputStream;
public final class CertificateUtils {
 * you may not use this file except in compliance with the License.
 * limitations under the License.
 * See the License for the specific language governing permissions and
 *
 * Licensed under the Apache License, Version 2.0 (the "License");


import io.grpc.internal.GrpcUtil;
 */
  public static X509Certificate[] toX509Certificates(InputStream inputStream)

import java.io.InputStream;
import java.security.PrivateKey;

    return io.grpc.util.CertificateUtils.getX509Certificates(inputStream);
      throws CertificateException, IOException {
   */
 *
      = GrpcUtil.getFlag("GRPC_USE_CHANNEL_AUTHORITY_IF_NO_SNI_APPLICABLE", false);
   * Generates X509Certificate array from a file on disk.
package io.grpc.xds.internal.security.trust;
 * Unless required by applicable law or agreed to in writing, software

   *
 *
import java.io.File;
  public static boolean useChannelAuthorityIfNoSniApplicable
  /**
  }
    }
  public static PrivateKey getPrivateKey(InputStream inputStream)
 *     http://www.apache.org/licenses/LICENSE-2.0
    try (FileInputStream fis = new FileInputStream(file);
  /** Generates X509Certificate array from the {@link InputStream}. */
      return toX509Certificates(bis);
 */

import java.io.IOException;
/*
        BufferedInputStream bis = new BufferedInputStream(fis)) {
  }

 * Contains certificate utility method(s).
 * You may obtain a copy of the License at
  static X509Certificate[] toX509Certificates(File file) throws CertificateException, IOException {
   * @param file a {@link File} containing the cert data
import java.io.BufferedInputStream;
import java.security.cert.X509Certificate;
