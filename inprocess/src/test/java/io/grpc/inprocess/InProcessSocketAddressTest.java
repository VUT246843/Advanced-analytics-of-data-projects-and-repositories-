 * you may not use this file except in compliance with the License.
            new InProcessSocketAddress(""),
  }
        .addEqualityGroup(
import org.junit.runners.JUnit4;
  @Test
  }
 * You may obtain a copy of the License at
            new InProcessSocketAddress("z"))
    new EqualsTester()
            new InProcessSocketAddress("z"),
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
package io.grpc.inprocess;
        .isEqualTo(new InProcessSocketAddress(new String("a")).hashCode());
        .testEquals();
  public void equal() {
import com.google.common.testing.EqualsTester;
public class InProcessSocketAddressTest {
        .addEqualityGroup(
 * Unless required by applicable law or agreed to in writing, software
  @Test
    assertThat(new InProcessSocketAddress("a").hashCode())
        .addEqualityGroup(
 *
}
 * distributed under the License is distributed on an "AS IS" BASIS,
            new InProcessSocketAddress("a"),
 * Copyright 2018 The gRPC Authors
 * limitations under the License.



            new InProcessSocketAddress("")
 * See the License for the specific language governing permissions and
/*

import static com.google.common.truth.Truth.assertThat;

 *
            new InProcessSocketAddress(new String("a")))
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void hash() {

 * Licensed under the Apache License, Version 2.0 (the "License");
@RunWith(JUnit4.class)
import org.junit.Test;
        )
 *
