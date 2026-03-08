
 *

 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
import static org.junit.Assert.assertEquals;
 * Copyright 2016 The gRPC Authors
/*

 * limitations under the License.
import org.junit.runners.JUnit4;
public class OkHttpTlsUpgraderTest {
    assertEquals("[::1]", canonicalizeHost("[[::1]]"));
package io.grpc.okhttp;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.Test;
 *
@RunWith(JUnit4.class)
}
 * You may obtain a copy of the License at
import static io.grpc.okhttp.OkHttpTlsUpgrader.canonicalizeHost;

    assertEquals("127.0.0.1", canonicalizeHost("127.0.0.1"));
 * you may not use this file except in compliance with the License.
    assertEquals("::1", canonicalizeHost("::1"));
 * See the License for the specific language governing permissions and
  @Test public void canonicalizeHosts() {
import org.junit.runner.RunWith;
 *


    assertEquals("some.long.url.com", canonicalizeHost("some.long.url.com"));
/** Unit tests for {@link io.grpc.okhttp.OkHttpTlsUpgrader}. */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Extra square brackets in a malformed URI are retained
    assertEquals("::1", canonicalizeHost("[::1]"));
