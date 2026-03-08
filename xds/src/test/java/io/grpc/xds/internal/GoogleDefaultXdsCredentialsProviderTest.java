 * You may obtain a copy of the License at
    assertTrue(provider.isAvailable());

        return;
 *
        : InternalServiceProviders.getCandidatesViaServiceLoader(
  @Test
 *
/** Unit tests for {@link GoogleDefaultXdsCredentialsProvider}. */
    fail("ServiceLoader unable to load GoogleDefaultXdsCredentialsProvider");
    for (XdsCredentialsProvider current
import io.grpc.InternalServiceProviders;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.junit.Assert.assertTrue;
        provider.newChannelCredentials(null).getClass());

    }

import org.junit.Test;
    assertSame(CompositeChannelCredentials.class,
 *
/*
import io.grpc.xds.XdsCredentialsProvider;
  public void channelCredentials() {
  @Test
  private GoogleDefaultXdsCredentialsProvider provider = new GoogleDefaultXdsCredentialsProvider();
import static org.junit.Assert.assertSame;
  public void isAvailable() {
import io.grpc.CompositeChannelCredentials;

      }
import org.junit.runner.RunWith;
import static org.junit.Assert.fail;
      if (current instanceof GoogleDefaultXdsCredentialsProvider) {

          XdsCredentialsProvider.class, getClass().getClassLoader())) {
@RunWith(JUnit4.class)
 * Copyright 2022 The gRPC Authors
  }
  }
  }
}
package io.grpc.xds.internal;
import org.junit.runners.JUnit4;
 * See the License for the specific language governing permissions and
public class GoogleDefaultXdsCredentialsProviderTest {
 */

  public void provided() {
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test

 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
