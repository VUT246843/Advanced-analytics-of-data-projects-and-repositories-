 *
public final class FilterChainSelectorManagerTest {
    manager.updateSelector(selector1);
/*

    assertThat(manager.getSelectorToUpdateSelector()).isNull();
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void updateSelector_callsCloserOnce() {
    assertThat(manager.register(new Closer(runnable1))).isNull();
 */
 *
    assertThat(manager.register(closer1)).isSameInstanceAs(selector1);
    manager.deregister(closer1);
      null, new AtomicReference<ServerRoutingConfig>());

import com.google.common.collect.ImmutableList;
  private FilterChainSelector selector1 = new FilterChainSelector(
  private CounterRunnable runnable1 = new CounterRunnable();
import org.junit.runners.JUnit4;
 * See the License for the specific language governing permissions and
    assertThat(manager.getRegisterCount()).isEqualTo(1);

  private FilterChainSelector selector2 = new FilterChainSelector(

    assertThat(manager.register(new Closer(runnable2))).isSameInstanceAs(selector1);
    manager.updateSelector(selector2);



import io.grpc.xds.XdsServerWrapper.ServerRoutingConfig;
  public void updateSelector_changesSelector() {
    Closer closer2 = new Closer(runnable2);
import io.grpc.ServerInterceptor;
 *
import java.util.Collections;
  public void deregister_removesCorrectCloser() {
  private static class CounterRunnable implements Runnable {
    assertThat(manager.register(closer2)).isSameInstanceAs(selector1);
    manager.updateSelector(selector2);

    assertThat(runnable2.counter).isEqualTo(0);
    manager.updateSelector(selector2);
    Closer closer1 = new Closer(runnable1);

  private FilterChainSelectorManager manager = new FilterChainSelectorManager();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(runnable1.counter).isEqualTo(0);
    assertThat(manager.getRegisterCount()).isEqualTo(1);
  @Test
    assertThat(manager.register(closer1)).isSameInstanceAs(selector1);
@RunWith(JUnit4.class)

import org.junit.Test;
  }
    assertThat(manager.getRegisterCount()).isEqualTo(2);
}
 * you may not use this file except in compliance with the License.

      ServerRoutingConfig.create(ImmutableList.<VirtualHost>of(),
  private CounterRunnable runnable2 = new CounterRunnable();
  }
import io.grpc.xds.FilterChainSelectorManager.Closer;
            Collections.<FilterChain,AtomicReference<ServerRoutingConfig>>emptyMap(),
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.xds.EnvoyServerProtoData.FilterChain;

    }

  }
      null, noopConfig);
    manager.updateSelector(selector1);
 * Copyright 2021 The gRPC Authors
    manager.updateSelector(selector1);
import org.junit.runner.RunWith;

  public void deregister_removesCloser() {
    assertThat(manager.getSelectorToUpdateSelector()).isSameInstanceAs(selector1);
 * limitations under the License.
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector;
    assertThat(runnable1.counter).isEqualTo(0);

  private AtomicReference<ServerRoutingConfig> noopConfig = new AtomicReference<>(
      ImmutableMap.<VirtualHost.Route, ServerInterceptor>of()));
    assertThat(runnable2.counter).isEqualTo(1);
    assertThat(manager.register(new Closer(runnable1))).isNull();
      counter++;
  }
import java.util.concurrent.atomic.AtomicReference;
package io.grpc.xds;
import static com.google.common.truth.Truth.assertThat;

    assertThat(runnable1.counter).isEqualTo(1);
    @Override public void run() {
 * Unless required by applicable law or agreed to in writing, software

import com.google.common.collect.ImmutableMap;
    manager.deregister(closer1);
  @Test
            Collections.<FilterChain,AtomicReference<ServerRoutingConfig>>emptyMap(),
 * Licensed under the Apache License, Version 2.0 (the "License");
    manager.updateSelector(selector1);
    Closer closer1 = new Closer(runnable1);
  }
    assertThat(runnable1.counter).isEqualTo(1);
  @Test
    int counter;
 * You may obtain a copy of the License at
  @Test

    assertThat(manager.getRegisterCount()).isEqualTo(0);
