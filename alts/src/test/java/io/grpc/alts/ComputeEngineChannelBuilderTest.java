 * You may obtain a copy of the License at
@RunWith(JUnit4.class)
  public void buildsNettyChannel() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
}
 * Unless required by applicable law or agreed to in writing, software
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
public final class ComputeEngineChannelBuilderTest {
 *
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

package io.grpc.alts;
 *

import org.junit.runners.JUnit4;
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");

 * you may not use this file except in compliance with the License.

 * limitations under the License.
    builder.build();
  @Test
 */
 * Copyright 2019 The gRPC Authors
import org.junit.runner.RunWith;
import org.junit.Test;
    ComputeEngineChannelBuilder builder = ComputeEngineChannelBuilder.forTarget("localhost:8080");
  }
