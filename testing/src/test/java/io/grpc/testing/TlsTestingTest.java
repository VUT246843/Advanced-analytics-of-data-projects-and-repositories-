public class TlsTestingTest {
    } finally {
 * See the License for the specific language governing permissions and

      is = TlsTesting.loadCert("ca.key");

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    InputStream is = null;
 */
@RunWith(JUnit4.class)
  public void loadCert() throws Exception {
package io.grpc.testing;
 * Unless required by applicable law or agreed to in writing, software
      }
  @Test
/*
 *
 * You may obtain a copy of the License at
        is.close();
      if (is != null) {
import org.junit.Test;
}
 * Copyright 2017 The gRPC Authors
 *
 * you may not use this file except in compliance with the License.

import static org.junit.Assert.assertNotNull;

 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 *
import org.junit.runners.JUnit4;
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runner.RunWith;
    try {
      assertNotNull(is);
import java.io.InputStream;
/** Unit tests for {@link TlsTesting}. */
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
