  private InsecureXdsCredentialsProvider provider = new InsecureXdsCredentialsProvider();



    assertSame(InsecureChannelCredentials.class,
  }
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
    fail("ServiceLoader unable to load InsecureXdsCredentialsProvider");
import org.junit.runners.JUnit4;
 *
import org.junit.Test;
public class InsecureXdsCredentialsProviderTest {
 * Unless required by applicable law or agreed to in writing, software
    }
      if (current instanceof InsecureXdsCredentialsProvider) {
import static org.junit.Assert.fail;
 * You may obtain a copy of the License at

 *     http://www.apache.org/licenses/LICENSE-2.0

  public void channelCredentials() {
import io.grpc.InsecureChannelCredentials;
 * Copyright 2022 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    for (XdsCredentialsProvider current
  }
/** Unit tests for {@link InsecureXdsCredentialsProvider}. */
import static org.junit.Assert.assertSame;
    assertTrue(provider.isAvailable());
          XdsCredentialsProvider.class, getClass().getClassLoader())) {
  @Test
  public void isAvailable() {
  }


import static org.junit.Assert.assertTrue;
 *
import io.grpc.InternalServiceProviders;
import io.grpc.xds.XdsCredentialsProvider;
      }
 */
/*
import org.junit.runner.RunWith;
 * limitations under the License.
  @Test
        : InternalServiceProviders.getCandidatesViaServiceLoader(
        provider.newChannelCredentials(null).getClass());
@RunWith(JUnit4.class)
        return;
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
}
package io.grpc.xds.internal;
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void provided() {
