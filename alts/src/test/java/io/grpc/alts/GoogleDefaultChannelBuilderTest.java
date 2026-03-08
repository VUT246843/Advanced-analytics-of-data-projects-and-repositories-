 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
import org.junit.runners.JUnit4;
 *
 * See the License for the specific language governing permissions and
import org.junit.runner.RunWith;


/*
 * Copyright 2018 The gRPC Authors
 *
  public void buildsNettyChannel() throws Exception {
 */
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,

 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
    builder.build();
 * Unless required by applicable law or agreed to in writing, software

    GoogleDefaultChannelBuilder builder = GoogleDefaultChannelBuilder.forTarget("localhost:8080");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
}
package io.grpc.alts;
 * limitations under the License.
import org.junit.Test;
public final class GoogleDefaultChannelBuilderTest {
 * You may obtain a copy of the License at
