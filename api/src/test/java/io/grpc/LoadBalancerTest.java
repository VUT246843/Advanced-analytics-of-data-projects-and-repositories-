    assertThat(result.isDrop()).isFalse();
        .setAttributes(attrs).build();
    assertThat(result.getStreamTracerFactory()).isSameInstanceAs(tracerFactory);
    balancer.handleResolvedAddresses(addresses);

  public void subchannel_getAddresses_delegates() {
    CreateSubchannelArgs args = CreateSubchannelArgs.newBuilder()
    assertThat(result.getStreamTracerFactory()).isNull();
        .setAttributes(attrs)
    CreateSubchannelArgs.Key<String> testKey = CreateSubchannelArgs.Key.create("test-key");
        .setAttributes(attrs)
    }
    }
    assertThat(args.getOption(testKey)).isEqualTo(testValue);
    assertThat(args.getOption(testKey)).isNull();
  @Deprecated

    assertThat(error1).isNotEqualTo(drop1);
    ResolvedAddresses addresses = ResolvedAddresses.newBuilder().setAddresses(servers)
      boolean ran;
    PickResult drop3 = PickResult.withDrop(status2);

        return Arrays.asList(eag);
import java.util.Arrays;
  }
        return Arrays.asList(eag, eag);
 * See the License for the specific language governing permissions and
  private final Subchannel subchannel2 = mock(Subchannel.class);
        .addOption(testKey, testValue)
    };
  public void pickResult_withError() {
    CreateSubchannelArgs args = CreateSubchannelArgs.newBuilder()
    ResolvedAddresses addresses = ResolvedAddresses.newBuilder().setAddresses(servers)
    assertThat(addressesCapture.get(0).getAddresses()).isEqualTo(servers);
    assertThat(rebuildedArgs.getOption(testKey)).isSameInstanceAs(testValue);
  private final ClientStreamTracer.Factory tracerFactory = mock(ClientStreamTracer.Factory.class);
        public void handleSubchannelState(Subchannel subchannel, ConnectivityStateInfo state) {


    @Override

    PickResult drop1 = PickResult.withDrop(status);
      // expected
        .setAttributes(attrs)
 * you may not use this file except in compliance with the License.
  @Test
        }
      @Override
 * Copyright 2017 The gRPC Authors
      public void handleResolvedAddresses(ResolvedAddresses addresses) {
        new EquivalentAddressGroup(new SocketAddress(){}),
    String str = args.toString();
          .setAttributes(attrs)
        .setAttributes(attrs)
    public void updateBalancingState(
    assertThat(error2).isEqualTo(error3);

  public void pickResult_withStreamTracerFactory() {
    assertThat(drop1).isEqualTo(drop2);
  public void createSubchannelArgs_build() {
    final List<ResolvedAddresses> addressesCapture = new ArrayList<>();
    assertThat(result.getStatus()).isSameInstanceAs(Status.OK);
      return null;
        ran = true;
    assertThat(result.getStatus()).isSameInstanceAs(Status.OK);

  @Test
        .setAttributes(attrs)
    assertThat(result.isDrop()).isFalse();
  private final Attributes attrs = Attributes.newBuilder()
    CreateSubchannelArgs.Key<String> testKey = CreateSubchannelArgs.Key.create("test-key");
        .copyWithSubchannel(subchannel2);
  public void acceptResolvedAddresses_noInfiniteLoop() {
    PickResult error2 = PickResult.withError(status2);
    assertThat(result.getStreamTracerFactory()).isSameInstanceAs(tracerFactory);

      };
    Object testValue = new Object();
    CreateSubchannelArgs args = CreateSubchannelArgs.newBuilder()
import static org.junit.Assert.fail;
  }
          addressesCapture.set(addresses);

  }
        }
    PickResult error3 = PickResult.withError(status2);

          return Status.OK;
        @Override
      }
        // Doubling up eag is technically a bad idea, but nothing here cares
    PickResult sc1 = PickResult.withSubchannel(subchannel);
    LoadBalancer balancer = new LoadBalancer() {

        }
    ResolvedAddresses addresses = ResolvedAddresses.newBuilder().setAddresses(servers)
        @Override
    PickResult drop2 = PickResult.withDrop(status);
 * limitations under the License.
    assertThat(result.getStatus()).isSameInstanceAs(Status.OK);
        public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
}
      };
import org.junit.Test;
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(attrs).build());
        .build();
  @Test
  public void pickResult_withSubchannelReplacement() {
    @Override public String getAuthority() {
    assertThat(result.getStreamTracerFactory()).isSameInstanceAs(tracerFactory);
          .setAddresses(eag)
    assertThat(result.getStreamTracerFactory()).isNull();
        @Override
    assertThat(sc1).isNotEqualTo(drop1);
    PickResult sc2 = PickResult.withSubchannel(subchannel);

        .setAddresses(eag)
public class LoadBalancerTest {
    PickResult result = PickResult.withNoResult();
    assertThat(str).contains("attrs=");

import io.grpc.LoadBalancer.CreateSubchannelArgs;
        public void shutdown() {
  }
    List<EquivalentAddressGroup> servers = Arrays.asList(
      @Override public List<EquivalentAddressGroup> getAllAddresses() {
  public void pickResult_withNoResult() {
        new EquivalentAddressGroup(new SocketAddress(){}),
    String testValue = "test-value";



  @Deprecated
    assertThat(subchannel.getAddresses()).isEqualTo(eag);

    String testValue2 = "test-value-2";
    assertThat(drop1).isNotEqualTo(drop3);
      @Override
  public void createSubchannelArgs_option_lastOneWins() {
    @Override public void shutdown() {}
        @Override
        new EquivalentAddressGroup(new SocketAddress(){}));
        }
    List<EquivalentAddressGroup> servers = Arrays.asList(
    CreateSubchannelArgs.Key<Object> testKey = CreateSubchannelArgs.Key.create("test-key");

 * distributed under the License is distributed on an "AS IS" BASIS,
        @Override
        super.handleResolvedAddresses(addresses);
    String testValue = "test-value";
  private static class EmptySubchannel extends LoadBalancer.Subchannel {
        .build();
    String testValue1 = "test-value-1";
    assertThat(addressesCapture.get(0).getAttributes()).isEqualTo(attrs);
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(result.getStatus()).isSameInstanceAs(status);
    assertThat(result.getSubchannel()).isSameInstanceAs(subchannel);
        .createWithDefault("test-key", testValue);

        .addOption(testKey, testValue)

  @Test
    PickResult nr = PickResult.withNoResult();
  }
    LoadBalancer balancer = new LoadBalancer() {
    assertThat(result.isDrop()).isFalse();
        .copyWithStreamTracerFactory(tracerFactory);
    assertThat(addressesCapture).hasSize(1);
      public void handleNameResolutionError(Status error) {
/** Unit tests for the inner classes in {@link LoadBalancer}. */
    assertThat(result.isDrop()).isFalse();
  public void pickResult_equals() {
        new EquivalentAddressGroup(new SocketAddress(){}));
    CreateSubchannelArgs args = CreateSubchannelArgs.newBuilder()
      }

    } catch (UnsupportedOperationException e) {

    assertThat(error1).isNotEqualTo(error2);
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final EquivalentAddressGroup eag = new EquivalentAddressGroup(new SocketAddress() {});
  @Test
import java.util.List;
        .addOption(testKey, testValue1)

      return null;
    }.getAddresses();

      fail("Should throw");
        .setAttributes(attrs).build();
      @Override
        }
    CreateSubchannelArgs.Key<String> testKey = CreateSubchannelArgs.Key.create("test-key");
  public void subchannel_getAddresses_throwsOnTwoAddrs() {



      }
  public void createSubchannelArgs_option_addGet() {
  public void handleResolvedAddresses_delegatesToAcceptResolvedAddresses() {
  @Test
        .setAddresses(eag)
  public void createSubchannelArgs_toString() {
  public void pickResult_withDrop() {
  @Test
  public void pickResult_withSubchannelAndTracer() {
        .setAttributes(attrs).build();
 *
      return null;

  }
        @Override
/*
import java.util.concurrent.atomic.AtomicReference;
  @Test
    assertThat(str).contains("customOptions=");
          .build());
import io.grpc.LoadBalancer.ResolvedAddresses;

  }

        new EquivalentAddressGroup(new SocketAddress(){}));
        .addOption(testKey, "test-value")
  @Deprecated
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(sc1).isNotEqualTo(sc3);
    assertThat(result.getSubchannel()).isSameInstanceAs(subchannel);
    try {
  }
        ConnectivityState newState, LoadBalancer.SubchannelPicker newPicker) {}
  }
    assertThat(str).contains("addrs=");
  }
      }
    assertThat(args.getOption(testKey)).isEqualTo(testValue2);
    CreateSubchannelArgs.Key<String> testWithDefaultKey = CreateSubchannelArgs.Key
    assertThat(subchannel.ran).isTrue();

import static com.google.common.truth.Truth.assertThat;
    assertThat(result.isDrop()).isTrue();
        addressesCapture.add(addresses);
  private final Subchannel subchannel = mock(Subchannel.class);
  public void createSubchannelArgs_option_keyOps() {
  @Test(expected = IllegalStateException.class)
 * Unless required by applicable law or agreed to in writing, software
        .setAddresses(eag)
  public void pickResult_withSubchannel() {
  }
    }
    assertThat(args.getOption(testWithDefaultKey)).isSameInstanceAs(testValue);

    @Override public void requestConnection() {}
        .build();

    PickResult result = PickResult.withSubchannel(subchannel)
      }


  }
    CreateSubchannelArgs args = CreateSubchannelArgs.newBuilder()
        public void handleNameResolutionError(Status error) {
    new EmptySubchannel() {
    assertThat(result.getStatus()).isSameInstanceAs(Status.OK);
        }
    final AtomicReference<ResolvedAddresses> resultCapture = new AtomicReference<>();
    PickResult error1 = PickResult.withError(status);
    assertThat(sc1).isNotEqualTo(nr);
    List<EquivalentAddressGroup> servers = Arrays.asList(
    }
      .build();
    @Override public Attributes getAttributes() {
        public void shutdown() {
        @Override
        @Override
  @Test
    }
    PickResult result = PickResult.withSubchannel(subchannel, tracerFactory);

    assertThat(result.getSubchannel()).isNull();

    assertThat(error1.getStatus()).isEqualTo(drop1.getStatus());
        .addOption(testKey, testValue2)
import static org.mockito.Mockito.mock;

    assertThat(sc1).isNotEqualTo(error1);
    assertThat(result.getStreamTracerFactory()).isNull();
      .set(Attributes.Key.create("trash"), new Object())
  }
package io.grpc;
    assertThat(result.getSubchannel()).isSameInstanceAs(subchannel2);
  @Test
  private static class NoopHelper extends LoadBalancer.Helper {

    assertThat(result.getStatus()).isSameInstanceAs(status);
    PickResult result = PickResult.withError(status);
        .setAddresses(eag)
  }

      @Override public List<EquivalentAddressGroup> getAllAddresses() {
    assertThat(result.isDrop()).isFalse();
        ran = true;
    }
  @Test
  }
        public void handleNameResolutionError(Status error) {

  @Test
@RunWith(JUnit4.class)
      return null;
    assertThat(result.isDrop()).isFalse();
  public void acceptResolvedAddresses_delegatesToHandleResolvedAddressGroups() {
        new EquivalentAddressGroup(new SocketAddress(){}),
  }
    assertThat(sc1).isEqualTo(sc2);
          resultCapture.set(resolvedAddresses);
  }
 *
  }
    balancer.handleResolvedAddresses(addresses);
import org.junit.runner.RunWith;
    OverrideGetAllAddresses subchannel = new OverrideGetAllAddresses();
    PickResult result = PickResult.withSubchannel(subchannel, tracerFactory)
  @Test
import io.grpc.LoadBalancer.PickResult;

    assertThat(sc1).isNotEqualTo(sc4);
 * You may obtain a copy of the License at

        }
 */
    class OverrideGetAllAddresses extends EmptySubchannel {
    assertThat(result.getSubchannel()).isNull();
  }


        public void handleResolvedAddresses(ResolvedAddresses addresses) {
        .build();
    PickResult sc4 = PickResult.withSubchannel(subchannel2);
        }
    @Override public SynchronizationContext getSynchronizationContext() {
    assertThat(rebuildedArgs.getAddresses()).containsExactly(eag);
    CreateSubchannelArgs rebuildedArgs = args.toBuilder().build();
        .setAddresses(eag)
    final AtomicReference<ResolvedAddresses> addressesCapture = new AtomicReference<>();

import java.util.ArrayList;
    assertThat(resultCapture.get()).isEqualTo(
  @Test
    assertThat(addressesCapture.get().getAttributes()).isEqualTo(attrs);
  private final Status status = Status.UNAVAILABLE.withDescription("for test");
    assertThat(result.getStreamTracerFactory()).isNull();
  }



  @Test
  @Test
import io.grpc.LoadBalancer.Subchannel;
  @Test
    CreateSubchannelArgs.Key<String> testKey = CreateSubchannelArgs.Key.create("test-key");
    assertThat(result.getStatus()).isSameInstanceAs(Status.OK);
      boolean ran;
    assertThat(result.getSubchannel()).isNull();
        .build();
        public void handleSubchannelState(Subchannel subchannel, ConnectivityStateInfo state) {
      new NoopHelper().createSubchannel(CreateSubchannelArgs.newBuilder()

    assertThat(result.getSubchannel()).isSameInstanceAs(subchannel);
    assertThat(addressesCapture.get().getAddresses()).isEqualTo(servers);
    assertThat(rebuildedArgs.getAttributes()).isSameInstanceAs(attrs);
      public void shutdown() {
    LoadBalancer balancer = new LoadBalancer() {
  }
    balancer.handleResolvedAddresses(addresses);
  public void helper_createSubchannelList_throws() {
import org.junit.runners.JUnit4;
import java.net.SocketAddress;
    PickResult result = PickResult.withDrop(status);
  private final Status status2 = Status.UNAVAILABLE.withDescription("for test 2");
    @Override
  @Test
    PickResult sc3 = PickResult.withSubchannel(subchannel, tracerFactory);
    PickResult result = PickResult.withSubchannel(subchannel);
