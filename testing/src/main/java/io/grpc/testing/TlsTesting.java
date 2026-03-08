 */
   * {@code InputStream}.
 * Unless required by applicable law or agreed to in writing, software
public final class TlsTesting {

    return TestUtils.class.getResourceAsStream("/certs/" + name);
 * Copyright 2017 The gRPC Authors
 * limitations under the License.
package io.grpc.testing;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
/** Convenience utilities for using TLS in tests. */
 *
import java.io.InputStream;
   * @param name name of a file in src/main/resources/certs/, e.g., {@code "ca.key"}.
/*

}
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  }
  public static InputStream loadCert(String name) {
 * You may obtain a copy of the License at
  private TlsTesting() {}
   * @since 1.8.0

  /**

   */
import io.grpc.ExperimentalApi;
   *
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1791")
   * Retrieves the specified test certificate or key resource in src/main/resources/certs/ as an
   *
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
