
 * limitations under the License.
  @Test
 *
import org.junit.Test;
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
    TestServiceClient client = new TestServiceClient();
  public void emptyArgumentListShouldNotThrowException() throws Exception {
 * Copyright 2017 The gRPC Authors
 * See the License for the specific language governing permissions and
    client.setUp();
package io.grpc.testing.integration;
}
 *
 */
public class TestServiceClientTest {
@RunWith(JUnit4.class)
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
    client.parseArgs(new String[0]);
  }
 *     http://www.apache.org/licenses/LICENSE-2.0


/*
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import org.junit.runner.RunWith;

/** Unit tests for {@link TestServiceClient}. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
