
 * Unless required by applicable law or agreed to in writing, software
  @Test(expected = IllegalArgumentException.class)
    assertEquals(IDLE, info.getState());
package io.grpc;
    assertFalse(info1.equals(null));

  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Test;
    ConnectivityStateInfo info3 = ConnectivityStateInfo.forNonError(IDLE);
    assertEquals(info5.hashCode(), info6.hashCode());

 * Copyright 2016 The gRPC Authors
  @Test
 * you may not use this file except in compliance with the License.
  }
    assertFalse(((Object) info1).equals(this));
import static org.junit.Assert.assertNotSame;
}
import static io.grpc.ConnectivityState.IDLE;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(Status.OK, info.getStatus());
    ConnectivityStateInfo info6 = ConnectivityStateInfo.forTransientFailure(Status.INTERNAL);
import static org.junit.Assert.assertFalse;

  }
    assertEquals(info1, info3);
    ConnectivityStateInfo info = ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE);
    assertNotSame(info1, info3);
@RunWith(JUnit4.class)
import org.junit.runner.RunWith;
/*
    ConnectivityStateInfo info = ConnectivityStateInfo.forNonError(IDLE);
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertEquals(info5, info6);
  @Test
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 */
    ConnectivityStateInfo info4 = ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE);
    ConnectivityStateInfo info5 = ConnectivityStateInfo.forTransientFailure(Status.INTERNAL);

    assertEquals(Status.UNAVAILABLE, info.getStatus());

 *
  public void forTransientFailure() {

import static io.grpc.ConnectivityState.CONNECTING;
import org.junit.runners.JUnit4;
/** Unit tests for {@link ConnectivityStateInfo}. */
public class ConnectivityStateInfoTest {

import static org.junit.Assert.assertEquals;

  public void equality() {
 * You may obtain a copy of the License at
  @Test(expected = IllegalArgumentException.class)
    ConnectivityStateInfo info2 = ConnectivityStateInfo.forNonError(CONNECTING);
    ConnectivityStateInfo.forTransientFailure(Status.OK);
    assertNotEquals(info4, info6);
  public void forNonError() {
  public void forNonErrorInvalid() {
  }
  }
    ConnectivityStateInfo info1 = ConnectivityStateInfo.forNonError(IDLE);

    assertNotEquals(info1, info4);
  public void forTransientFailureInvalid() {
import static org.junit.Assert.assertNotEquals;
    assertEquals(TRANSIENT_FAILURE, info.getState());
    ConnectivityStateInfo.forNonError(TRANSIENT_FAILURE);
    assertEquals(info1.hashCode(), info3.hashCode());
    // Extra cast to avoid ErrorProne EqualsIncompatibleType failure
    assertNotSame(info5, info6);
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
 * See the License for the specific language governing permissions and
    assertNotEquals(info1, info2);
 *
  }
