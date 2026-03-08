    try {
    assertFalse(scs.shouldWaitOnServiceConfig());
    scs.update(noConfig);

  }

    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
      assertThat(e).hasMessageThat().contains("unexpected service config update");

    scs.update(config1);
import static org.junit.Assert.assertFalse;
    assertTrue(scs.expectUpdates());
  }

    scs.update(noConfig);
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
  }
 * you may not use this file except in compliance with the License.
    assertNull(scs.getCurrent());
  public void noLookup_default() {
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    scs.update(error1);

    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
    scs.update(error1);
    }
    assertFalse(scs.shouldWaitOnServiceConfig());
    scs.update(error1);
    try {
 * You may obtain a copy of the License at
  @Test
  public void lookup_default_onError_onError() {
      fail();
    try {
    assertSame(config2, scs.getCurrent());
    scs.update(noConfig);
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    scs.update(error1);
  public void lookup_default_onAbsent() {

    scs.update(config1);
      scs.getCurrent();
  private final ConfigOrError config2 = ConfigOrError.fromConfig(serviceConfig2);

  }

    assertSame(config2, scs.getCurrent());

    scs.update(config2);
    assertSame(error1, scs.getCurrent());

    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
  @Test
    assertFalse(scs.shouldWaitOnServiceConfig());

      Collections.<String, MethodInfo>emptyMap(),
    assertFalse(scs.shouldWaitOnServiceConfig());

    assertNull(scs.getCurrent()); //ignores future errors
  @Test

    assertSameConfig(config1, scs.getCurrent());
  }
    assertFalse(scs.shouldWaitOnServiceConfig());
    assertSameConfig(config1, scs.getCurrent());
    scs.update(config2);
import org.junit.Test;
  public void lookup_default_onAbsent_onError() {

      scs.update(noConfig);

    assertSameConfig(config1, scs.getCurrent());
    assertSameConfig(config1, scs.getCurrent());
import static org.junit.Assert.assertTrue;
    assertFalse(scs.shouldWaitOnServiceConfig());
    assertFalse(scs.shouldWaitOnServiceConfig());
        null);

    scs.update(error1);

    assertSameConfig(config1, scs.getCurrent());
      scs.update(config2);

    assertNull(scs.getCurrent());
    scs.update(error1);
    scs.update(error1);

    scs.update(error2);
  public void lookup_default_onAbsent_onAbsent() {
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, false);
    assertTrue(scs.expectUpdates());
    assertSame(config1, scs.getCurrent()); //ignores future errors

    assertSame(config1, scs.getCurrent());
import io.grpc.NameResolver.ConfigOrError;

    try {
    assertSameConfig(config1, scs.getCurrent());
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
    assertSame(config3, scs.getCurrent());
  public void lookup_default_onError_onAbsent() {
    } catch (IllegalStateException e) {
      Collections.<String, MethodInfo>emptyMap(),
    scs.update(noConfig);
  private static void assertSameConfig(ConfigOrError expected, ConfigOrError actual) {
    assertFalse(scs.shouldWaitOnServiceConfig());
    scs.update(config2);
    } catch (IllegalStateException e) {
}
      assertThat(e).hasMessageThat().contains("still waiting on service config");
  }
      null,
/**
    assertSame(config2, scs.getCurrent());
    ConfigOrError config3 = ConfigOrError.fromConfig(serviceConfig3);
    assertFalse(scs.shouldWaitOnServiceConfig());
      fail();
    assertNull(scs.getCurrent());
    } catch (IllegalStateException e) {
    assertFalse(scs.shouldWaitOnServiceConfig());
 *
    scs.update(noConfig);
    scs.update(error2);
    assertFalse(scs.shouldWaitOnServiceConfig());
    assertTrue(scs.shouldWaitOnServiceConfig());
    assertSame(config1, scs.getCurrent());
public class ServiceConfigStateTest {
  @Test
  }

    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    scs.update(error1);
    assertNull(scs.getCurrent());
    assertFalse(scs.shouldWaitOnServiceConfig());
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
  @Test
      assertThat(e).hasMessageThat().contains("unexpected service config update");

 * limitations under the License.
    } catch (IllegalStateException e) {
      fail();
    scs.update(noConfig);
  @Test
import static com.google.common.truth.Truth.assertWithMessage;
    scs.update(config1);
  @Test
    assertNull(scs.getCurrent());
    assertFalse(scs.shouldWaitOnServiceConfig());
  public void lookup_default_onPresent_onAbsent() {
        Collections.<String, MethodInfo>emptyMap(),
  @Test

    assertFalse(scs.shouldWaitOnServiceConfig());
  public void lookup_noDefault_onAbsent_onPresent() {

    scs.update(error2);
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);

  public void lookup_default_onPresent_onPresent() {
  private final ConfigOrError error1 = ConfigOrError.fromError(serviceConfigError1);

      scs.update(error1);
    assertSame(config2, scs.getCurrent());



    scs.update(error1);
  private final Status serviceConfigError2 = Status.INTERNAL.withDescription("boom");
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);


  }
    assertSameConfig(config1, scs.getCurrent());

    assertFalse(scs.shouldWaitOnServiceConfig());

  public void lookup_default_onAbsent_onPresent() {


    } catch (IllegalStateException e) {
  private final ConfigOrError error2 = ConfigOrError.fromError(serviceConfigError2);
    assertNull(scs.getCurrent());
      null,
    assertSame(config1, scs.getCurrent());
      assertThat(e).hasMessageThat().contains("unexpected service config update");

    assertNull(scs.getCurrent());
      scs.update(error1);

    assertNull(scs.getCurrent());
    scs.update(config1);
    assertFalse(scs.shouldWaitOnServiceConfig());
    assertNull(scs.getCurrent());
  public void lookup_default_onError_onPresent() {

    }
  @Test
      scs.update(noConfig);

import static org.junit.Assert.assertNull;
    assertSame(error1, scs.getCurrent());
    scs.update(noConfig);

  }
    assertSameConfig(config1, scs.getCurrent());
  public void lookup_noDefault_onError_onError() {

    assertFalse(scs.shouldWaitOnServiceConfig());
  @Test
      assertThat(e).hasMessageThat().contains("unexpected service config update");


    assertSame(config2, scs.getCurrent());


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertSame(error2, scs.getCurrent());

    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
    assertFalse(scs.shouldWaitOnServiceConfig());
      Collections.<String, MethodInfo>emptyMap(),
  public void lookup_noDefault() {
  }
  public void lookup_default_onPresent_onError() {
    assertFalse(scs.shouldWaitOnServiceConfig());
    }
  @Test

    assertSame(config1, scs.getCurrent());
      assertSame(expected, actual);
  }

  }
    scs.update(error2);
    assertFalse(scs.shouldWaitOnServiceConfig());
    assertSameConfig(config1, scs.getCurrent());
  public void noLookup_noDefault() {
  @Test
  }
    scs.update(config2);
    try {
  @Test



        null,
    assertSame(config1, scs.getCurrent());
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    assertSame(error1, scs.getCurrent());

    scs.update(config2);
  }
  public void noLookup_noDefault_allUpdatesFail() {
    assertFalse(scs.expectUpdates());
      fail();
    assertSame(config2, scs.getCurrent());
    assertSameConfig(config1, scs.getCurrent());

  }

    assertNull(scs.getCurrent());
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
      scs.update(error1);
  @Test
    scs.update(noConfig);
    } catch (IllegalStateException e) {

      null);
      fail();
  }
    scs.update(noConfig);
    assertFalse(scs.shouldWaitOnServiceConfig());
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);


  }
  private final Status serviceConfigError1 = Status.UNKNOWN.withDescription("bang");


  public void lookup_noDefault_onPresent_onPresent() {
      null,
    scs.update(noConfig);
  @Test
  public void lookup_noDefault_onPresent_onAbsent() {
import static org.junit.Assert.assertSame;

    assertFalse(scs.shouldWaitOnServiceConfig());
  public void lookup_noDefault_onAbsent_onError() {
      Collections.<String, MethodInfo>emptyMap(),
    assertFalse(scs.shouldWaitOnServiceConfig());
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);

        null,
    assertSame(config1, scs.getCurrent());

 *
  @Test


    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
      null,

    assertNull(scs.getCurrent());
  }
  public void noLookup_default_allUpdatesFail() {
    assertSame(config2, scs.getCurrent());
 * See the License for the specific language governing permissions and

    }
 * Tests for {@link ServiceConfigState}.
  }
      null,
      fail();
      fail();
      null,
    assertSame(config1, scs.getCurrent());
    } catch (IllegalStateException e) {
    assertFalse(scs.expectUpdates());
  @Test
    assertSameConfig(config1, scs.getCurrent());


        Collections.<String, MethodInfo>emptyMap(),
  public void lookup_noDefault_onAbsent() {
    assertFalse(scs.shouldWaitOnServiceConfig());
  @Test
    }
      scs.getCurrent();
    scs.update(config1);
import org.junit.runner.RunWith;

  }
    scs.update(noConfig);
    assertSameConfig(config1, scs.getCurrent());
        null,
import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, false);
  private final ManagedChannelServiceConfig noServiceConfig = null;
    }
  @Test
import org.junit.runners.JUnit4;
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
  @Test
    scs.update(noConfig);
    }
 */
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, false);
      assertThat(e).hasMessageThat().contains("unexpected service config update");
    scs.update(error1);
    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
@RunWith(JUnit4.class)
    scs.update(noConfig);
    scs.update(config1);

  public void lookup_noDefault_onError_onPresent() {
    assertFalse(scs.shouldWaitOnServiceConfig());
/*
  private final ConfigOrError config1 = ConfigOrError.fromConfig(serviceConfig1);

    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, false);
    scs.update(config2);

  }
  }
  public void lookup_noDefault_onError_onAbsent() {
  private final ManagedChannelServiceConfig serviceConfig1 = new ManagedChannelServiceConfig(
  private final ManagedChannelServiceConfig serviceConfig2 = new ManagedChannelServiceConfig(
      fail();
    scs.update(error1);
      null);
    scs.update(config3);
import io.grpc.Status;
  }
    assertFalse(scs.shouldWaitOnServiceConfig());
    } catch (IllegalStateException e) {
 * Copyright 2019 The gRPC Authors
  public void lookup_noDefault_onPresent() {
  public void lookup_default() {
    }
        .isSameInstanceAs(expected.getConfig());

 */
 * Unless required by applicable law or agreed to in writing, software

package io.grpc.internal;
  private final ConfigOrError noConfig = null;
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertFalse(scs.shouldWaitOnServiceConfig());
    try {
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
    try {
  }
    assertFalse(scs.shouldWaitOnServiceConfig());
    try {
    assertSameConfig(config1, scs.getCurrent());
  @Test
    assertFalse(scs.shouldWaitOnServiceConfig());
  }

  @Test


    assertFalse(scs.shouldWaitOnServiceConfig());
    scs.update(noConfig);
  @Test
  @Test
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
  public void lookup_default_onError() {
    assertSameConfig(config1, scs.getCurrent());
  public void lookup_default_onPresent() {



  @Test


import java.util.Collections;

    assertNull(scs.getCurrent());
  public void lookup_noDefault_onAbsent_onAbsent() {

    assertFalse(scs.shouldWaitOnServiceConfig());
import static com.google.common.truth.Truth.assertThat;
  @Test
  public void lookup_noDefault_onPresent_onError() {
    assertSameConfig(config1, scs.getCurrent());
  }
      assertThat(e).hasMessageThat().contains("unexpected service config update");

  @Test

    ServiceConfigState scs = new ServiceConfigState(serviceConfig1, true);
    assertSameConfig(config1, scs.getCurrent());
    }
    scs.update(config2);
    ServiceConfigState scs = new ServiceConfigState(noServiceConfig, true);
    assertTrue(scs.shouldWaitOnServiceConfig());
    assertSameConfig(config1, scs.getCurrent());
  }
    ManagedChannelServiceConfig serviceConfig3 = new ManagedChannelServiceConfig(
  }
    assertSame(config2, scs.getCurrent());

    assertWithMessage(actual.toString()).that(actual.getConfig())
      assertThat(e).hasMessageThat().contains("still waiting on service config");
  @Test
  @Test
import static org.junit.Assert.fail;
    if (actual == null || expected == null) {
  }
