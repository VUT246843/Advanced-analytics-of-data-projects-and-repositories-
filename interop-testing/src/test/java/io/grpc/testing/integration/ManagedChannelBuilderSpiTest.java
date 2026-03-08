  }
  public void forTarget_isntObviouslyBroken() {
import org.junit.runner.RunWith;
}
/** Tests for integration between {@link ManagedChannelBuilder} and providers. */
  @Test
 *
 * Copyright 2020 The gRPC Authors

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
/*
import org.junit.runners.JUnit4;
 */
 * limitations under the License.
  }
 * You may obtain a copy of the License at

 * See the License for the specific language governing permissions and
  public void forAddress_isntObviouslyBroken() {
 *
import io.grpc.ManagedChannelBuilder;
    ManagedChannelBuilder.forAddress("localhost", 443).build().shutdownNow();
@RunWith(JUnit4.class)
  @Test
package io.grpc.testing.integration;

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
    ManagedChannelBuilder.forTarget("localhost:443").build().shutdownNow();
public final class ManagedChannelBuilderSpiTest {
import org.junit.Test;

