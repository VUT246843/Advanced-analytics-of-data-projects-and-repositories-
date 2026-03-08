 * Unless required by applicable law or agreed to in writing, software
   * @param tlsVersion the {@link TLSVersion} object to be converted.
      if (versionNumber >= minTlsVersion.getNumber()
import com.google.s2a.proto.v2.TLSVersion;
   *
      case TLS_VERSION_1_1:
        continue;
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      default:
  @VisibleForTesting
 *
  static String convertTlsProtocolVersion(TLSVersion tlsVersion) {
   * Converts a {@link TLSVersion} object to its {@link String} representation.
        versionNumber = tlsVersion.getNumber();
  }
  }
   * @return a {@link String} representation of the TLS version.
        }
      } catch (IllegalArgumentException e) {
/** Converts proto messages to Netty strings. */
  private ProtoUtil() {}
 * Copyright 2024 The gRPC Authors
    return tlsVersions.build();
package io.grpc.s2a.internal.handshaker;
}          && versionNumber <= maxTlsVersion.getNumber()) {
  /**
    for (TLSVersion tlsVersion : TLSVersion.values()) {

   */
            String.format("TLS version %d is not supported.", tlsVersion.getNumber()));
/*

 * Licensed under the Apache License, Version 2.0 (the "License");
      }
 *
   *     the supported TLS versions.
 * limitations under the License.
    ImmutableSet.Builder<String> tlsVersions = ImmutableSet.<String>builder();

 */
      int versionNumber;
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
    switch (tlsVersion) {
        try {
 *
import com.google.common.annotations.VisibleForTesting;
   * Builds a set of strings representing all {@link TLSVersion}s between {@code minTlsVersion} and
        } catch (IllegalArgumentException e) {
   * @throws IllegalArgumentException if the {@code tlsVersion} is not one of
        return "TLSv1";
    }
 * you may not use this file except in compliance with the License.
      try {
   */

final class ProtoUtil {
    }
import com.google.common.collect.ImmutableSet;
          tlsVersions.add(convertTlsProtocolVersion(tlsVersion));
      case TLS_VERSION_1_3:
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
      TLSVersion minTlsVersion, TLSVersion maxTlsVersion) {
      }

      case TLS_VERSION_1_0:

        return "TLSv1.2";
        throw new IllegalArgumentException(
  static ImmutableSet<String> buildTlsProtocolVersionSet(
        return "TLSv1.1";
      case TLS_VERSION_1_2:
          continue;
   * {@code maxTlsVersion}.
        return "TLSv1.3";
