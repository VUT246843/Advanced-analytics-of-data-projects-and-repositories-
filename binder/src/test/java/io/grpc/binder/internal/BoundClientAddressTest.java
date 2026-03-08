  @Test
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  }
 * limitations under the License.

  private static final int OTHER_UID_2 = 1236;
 * you may not use this file except in compliance with the License.
 * Copyright 2020 The gRPC Authors

        .testEquals();
 *
    new EqualsTester()
        .addEqualityGroup(new BoundClientAddress(OTHER_UID))
 * Unless required by applicable law or agreed to in writing, software
import org.robolectric.RobolectricTestRunner;
 * See the License for the specific language governing permissions and
import org.junit.runner.RunWith;
  private static final int OTHER_UID = 1235;
package io.grpc.binder.internal;
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .addEqualityGroup(new BoundClientAddress(MY_UID), new BoundClientAddress(MY_UID))
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Test;
  public void testEquality() {

        .addEqualityGroup(new BoundClientAddress(OTHER_UID_2))
 *
  private static final int MY_UID = 1234;
@RunWith(RobolectricTestRunner.class)


public final class BoundClientAddressTest {
 */
import com.google.common.testing.EqualsTester;
