        .addEqualityGroup(new PeerUid(456))
    new EqualsTester()
}
  public void shouldImplementEqualsAndHashCode() {
 *     http://www.apache.org/licenses/LICENSE-2.0

 * Copyright 2023 The gRPC Authors

  }
 *
 * See the License for the specific language governing permissions and
import org.junit.runners.JUnit4;
  @Test
 *
import org.junit.runner.RunWith;
import org.junit.Test;
 */
public class PeerUidTest {
 * limitations under the License.
        .addEqualityGroup(new PeerUid(123), new PeerUid(123))
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * Unless required by applicable law or agreed to in writing, software
@RunWith(JUnit4.class)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.binder;
/*

import com.google.common.testing.EqualsTester;
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
        .testEquals();
 * You may obtain a copy of the License at
