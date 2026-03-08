 *
  public void toString_value() {
 * Copyright 2015 The gRPC Authors
  }

        "StatusOr{error=Status{code=ABORTED, description=null, cause=null}}");

  public void equals_sameStatuses() {
import org.junit.Test;
 *
  @Test
    assertThat(StatusOr.fromValue(1).toString()).isEqualTo("StatusOr{value=1}");
  @SuppressWarnings("TruthIncompatibleType")
  @Test
 * Unless required by applicable law or agreed to in writing, software
      fail("Expected exception.");

  public void toString_nullValue() {
  public void equals_differentStatuses() {
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
  public void toString_errorStatus() {
/** Unit tests for {@link StatusOr}. **/
/*
@RunWith(JUnit4.class)
    assertThat(StatusOr.fromValue(null).toString()).isEqualTo("StatusOr{value=null}");
import static com.google.common.truth.Truth.assertThat;
  @Test
  }
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(StatusOr.fromValue(1)).isEqualTo(StatusOr.fromValue(1));
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test

import static junit.framework.TestCase.fail;
 * you may not use this file except in compliance with the License.

  public void equals_differentValueTypes() {
  public void getValue_throwsIfNoValuePresent() {
    assertThat(StatusOr.fromStatus(Status.ABORTED)).isNotEqualTo(
import org.junit.runner.RunWith;

    assertThat(StatusOr.fromValue(1)).isNotEqualTo(StatusOr.fromValue(2));
  @Test

import org.junit.runners.JUnit4;
    assertThat(StatusOr.fromStatus(Status.ABORTED)).isEqualTo(StatusOr.fromStatus(Status.ABORTED));
  }
    } catch (IllegalStateException expected) { }
 * Licensed under the Apache License, Version 2.0 (the "License");

  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  @Test

package io.grpc;
    assertThat(StatusOr.fromValue(1)).isNotEqualTo(StatusOr.fromValue("1"));

        StatusOr.fromStatus(Status.CANCELLED));
public class StatusOrTest {
} *

      StatusOr.fromStatus(Status.ABORTED).getValue();
  }
  }
  }


    assertThat(StatusOr.fromStatus(Status.ABORTED).toString()).isEqualTo(
  }
  }

  @Test
    try {
  @Test
 */
  public void equals_sameValues() {
  public void equals_differentValues() {
