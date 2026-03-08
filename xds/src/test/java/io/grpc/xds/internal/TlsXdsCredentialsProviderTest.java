 * limitations under the License.
  @Test
 *
          XdsCredentialsProvider.class, getClass().getClassLoader())) {
  }
 * See the License for the specific language governing permissions and
import static org.junit.Assert.fail;
import static org.junit.Assert.assertTrue;
 *
        provider.newChannelCredentials(null).getClass());
 * Licensed under the Apache License, Version 2.0 (the "License");
      if (current instanceof TlsXdsCredentialsProvider) {
import org.junit.Test;
    }
/** Unit tests for {@link TlsXdsCredentialsProvider}. */
}

 * Copyright 2022 The gRPC Authors

 * Unless required by applicable law or agreed to in writing, software
public class TlsXdsCredentialsProviderTest {
    assertTrue(provider.isAvailable());
 * you may not use this file except in compliance with the License.
import io.grpc.TlsChannelCredentials;
        return;
  @Test
        : InternalServiceProviders.getCandidatesViaServiceLoader(
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void channelCredentials() {
  public void isAvailable() {
  private TlsXdsCredentialsProvider provider = new TlsXdsCredentialsProvider();
    for (XdsCredentialsProvider current
import org.junit.runner.RunWith;
/*


      }
 *
  }
  }
 * You may obtain a copy of the License at
  public void provided() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.InternalServiceProviders;

import org.junit.runners.JUnit4;
import io.grpc.xds.XdsCredentialsProvider;
 */
    assertSame(TlsChannelCredentials.class,

  @Test
import static org.junit.Assert.assertSame;
package io.grpc.xds.internal;
    fail("ServiceLoader unable to load TlsXdsCredentialsProvider");

 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
