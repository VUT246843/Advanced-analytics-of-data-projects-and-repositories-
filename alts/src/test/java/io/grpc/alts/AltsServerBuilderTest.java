package io.grpc.alts;
 * See the License for the specific language governing permissions and
  public void buildsNettyServer() throws Exception {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * you may not use this file except in compliance with the License.
 * Copyright 2018 The gRPC Authors
 */
public final class AltsServerBuilderTest {
import org.junit.runners.JUnit4;
 *
@RunWith(JUnit4.class)
 *
    AltsServerBuilder.forPort(1234).enableUntrustedAltsForTesting().build();

 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software

 *
  @Test
 * You may obtain a copy of the License at
import org.junit.runner.RunWith;
}
import org.junit.Test;

/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.

