                | Context.BIND_INCLUDE_CAPABILITIES
    assertThat(BindServiceFlags.newBuilder().setAutoCreate(true).build())
  }
                .setAutoCreate(true)
import org.junit.runner.RunWith;
 * See the License for the specific language governing permissions and

  @Test
    assertThat(
 *
 *
  public void shouldReflectResetFlags() {
                .setAutoCreate(false)
  }

    assertThat(
        .isEqualTo(Context.BIND_AUTO_CREATE);
                | Context.BIND_NOT_PERCEPTIBLE
            Context.BIND_AUTO_CREATE

                | Context.BIND_IMPORTANT
}
    assertThat(BindServiceFlags.DEFAULTS).isEqualTo(BindServiceFlags.DEFAULTS.toBuilder().build());
                | Context.BIND_ALLOW_ACTIVITY_STARTS);
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                .setAllowOomManagement(true)
 * you may not use this file except in compliance with the License.
            BindServiceFlags.newBuilder()
                .setAutoCreate(false)
                | Context.BIND_ALLOW_OOM_MANAGEMENT
  @Test
                .toInteger())
            BindServiceFlags.newBuilder()


                | Context.BIND_ABOVE_CLIENT
    assertThat(BindServiceFlags.DEFAULTS.toInteger() & Context.BIND_AUTO_CREATE).isNotEqualTo(0);
  }
 *
                .setAboveClient(true)
 * Licensed under the Apache License, Version 2.0 (the "License");
        .isEqualTo(
                .toInteger())
  }
  }
        .isNotEqualTo(BindServiceFlags.newBuilder().build());
  public void shouldReflectSetFlags() {
public final class BindServiceFlagsTest {

  public void shouldCheckForInequality() {
  }
                .toInteger())
                | Context.BIND_WAIVE_PRIORITY
import org.junit.runners.JUnit4;
  @Test
                .setAutoCreate(true)
 * Copyright 2021 The gRPC Authors
 * limitations under the License.
                .build()
                .setAutoCreate(true)
import static com.google.common.truth.Truth.assertThat;
                .setNotPerceptible(true)
                .build()
                .setAutoCreate(true)


                .setAdjustWithActivity(true)
            BindServiceFlags.newBuilder()
 * You may obtain a copy of the License at
                | Context.BIND_ADJUST_WITH_ACTIVITY
                .setNotForeground(true)
                .setAutoCreate(false)
@RunWith(JUnit4.class)
                .setWaivePriority(true)
/*
import android.content.Context;
                .setAllowActivityStarts(true)
  public void shouldCheckForEquality() {
                .build()
import org.junit.Test;
                .setIncludeCapabilities(true)
                .setImportant(true)
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
  public void shouldAutoCreateByDefault() {
 */
 * Unless required by applicable law or agreed to in writing, software

package io.grpc.binder;
    assertThat(
                | Context.BIND_NOT_FOREGROUND
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
        .isEqualTo(0);
  public void shouldReflectReclearedFlags() {

