

 * list and sticking to the first that works.
    switch (newState) {
    return Status.OK;
 */
    public PickFirstLoadBalancerConfig(@Nullable Boolean shuffleAddressList) {
    }
  }
    }
    // If we are transitioning from a TRANSIENT_FAILURE to CONNECTING or IDLE we ignore this state
              .setAddresses(servers)

    this.helper = checkNotNull(helper, "helper");
            processSubchannelState(subchannel, stateInfo);
 *
      this.randomSeed = randomSeed;
  /** Picker that requests connection during the first pick, and returns noResult. */
      // let LB report CONNECTION and call subchannel.requestConnection() immediately.
      subchannel = null;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // TRANSIENT_FAILURE. If the state is IDLE we additionally request a new connection so that we
        servers = PickFirstLeafLoadBalancer.shuffle(

        picker = new FixedResultPicker(PickResult.withNoResult());
  private final class RequestConnectionPicker extends SubchannelPicker {

      return unavailableStatus;
  @Override
    }
final class PickFirstLoadBalancer extends LoadBalancer {
 * limitations under the License.
 *
  }
  private Subchannel subchannel;
  }
  @Override
    }

    }
            servers, config.randomSeed != null ? new Random(config.randomSeed) : new Random());
    public PickResult pickSubchannel(PickSubchannelArgs args) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.Nullable;
      } else if (newState == IDLE) {

    }
      case IDLE:
      }
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      handleNameResolutionError(unavailableStatus);
      updateBalancingState(CONNECTING, new FixedResultPicker(PickResult.withNoResult()));
import io.grpc.LoadBalancer;
      this.shuffleAddressList = shuffleAddressList;

 * Unless required by applicable law or agreed to in writing, software
        break;
  private ConnectivityState currentState = IDLE;
    updateBalancingState(newState, picker);
    helper.updateBalancingState(state, picker);
        return;
 * you may not use this file except in compliance with the License.
  @Override
      this(shuffleAddressList, null);
      subchannel.requestConnection();
      final Subchannel subchannel = helper.createSubchannel(
import io.grpc.Status;
    if (subchannel != null) {
import static io.grpc.ConnectivityState.SHUTDOWN;
        });
    } else {
    if (subchannel != null) {

  }


      PickFirstLoadBalancerConfig config
      return;

      subchannel.start(new SubchannelStateListener() {
    // transition and still keep the LB in TRANSIENT_FAILURE state. This is referred to as "sticky
    List<EquivalentAddressGroup> servers = resolvedAddresses.getAddresses();
  public void requestConnection() {
      }
    }
    // For testing purposes only, not meant to be parsed from a real config.
      helper.refreshNameResolution();

        break;
    }
          }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
        break;
      if (config.shuffleAddressList != null && config.shuffleAddressList) {

      subchannel.updateAddresses(servers);
  }
        picker = new RequestConnectionPicker();
    public final Boolean shuffleAddressList;
    SubchannelPicker picker;
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;

  private void processSubchannelState(Subchannel subchannel, ConnectivityStateInfo stateInfo) {


import io.grpc.ConnectivityState;
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
  public void handleNameResolutionError(Status error) {
import java.util.concurrent.atomic.AtomicBoolean;
  private void updateBalancingState(ConnectivityState state, SubchannelPicker picker) {
}
 *
  @Override
        throw new IllegalArgumentException("Unsupported state:" + newState);
      subchannel.requestConnection();
                      + ", attrs=" + resolvedAddresses.getAttributes());
import io.grpc.ConnectivityStateInfo;
    @Override

              "NameResolver returned no usable address. addrs=" + resolvedAddresses.getAddresses()
    if (resolvedAddresses.getLoadBalancingPolicyConfig() instanceof PickFirstLoadBalancerConfig) {
  private final Helper helper;
      case CONNECTING:

    if (currentState == TRANSIENT_FAILURE) {
          @Override
      default:


    // NB(lukaszx0) Whether we should propagate the error unconditionally is arguable. It's fine
        // It's safe to use RequestConnectionPicker here, so when coming from IDLE we could leave
    currentState = state;
        // the current picker in-place. But ignoring the potential optimization is simpler.
    if (newState == SHUTDOWN) {
        helper.getSynchronizationContext().execute(PickFirstLoadBalancer.this::requestConnection);
      if (connectionRequested.compareAndSet(false, true)) {
    }
  public void shutdown() {
    if (subchannel != null) {

import static com.google.common.base.Preconditions.checkNotNull;
/**
      if (newState == CONNECTING) {
        break;
    }
package io.grpc.internal;
        requestConnection();
    if (subchannel == null) {
          CreateSubchannelArgs.newBuilder()
    // transient failure". Only a subchannel state change to READY will get the LB out of
      subchannel.shutdown();
    }
 * io.grpc.NameResolver}.  The channel's default behavior is used, which is walking down the address
 */
 * Copyright 2015 The gRPC Authors
      case READY:
  }
    PickFirstLoadBalancerConfig(@Nullable Boolean shuffleAddressList, @Nullable Long randomSeed) {
      // The channel state does not get updated when doing name resolving today, so for the moment
 * A {@link LoadBalancer} that provides no load-balancing over the addresses from the {@link
  }

      subchannel.shutdown();
      case TRANSIENT_FAILURE:
        picker = new FixedResultPicker(PickResult.withSubchannel(subchannel));
import io.grpc.EquivalentAddressGroup;
    // We can optionally be configured to shuffle the address list. This can help better distribute
          = (PickFirstLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
              .build());
  PickFirstLoadBalancer(Helper helper) {

      this.subchannel = subchannel;
      return PickResult.withNoResult();
    // for time being.
    if (servers.isEmpty()) {
import java.util.Random;
import java.util.List;
          public void onSubchannelState(ConnectivityStateInfo stateInfo) {
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
    private final AtomicBoolean connectionRequested = new AtomicBoolean(false);

import static io.grpc.ConnectivityState.IDLE;
  public static final class PickFirstLoadBalancerConfig {
/*
    // the load.
  }
    @Nullable final Long randomSeed;
    // keep retrying for a connection.
        return;
    @Nullable
    ConnectivityState newState = stateInfo.getState();
    }
        picker = new FixedResultPicker(PickResult.withError(stateInfo.getStatus()));
    updateBalancingState(TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));

  }
import static io.grpc.ConnectivityState.CONNECTING;
    }
    if (newState == TRANSIENT_FAILURE || newState == IDLE) {
 * You may obtain a copy of the License at
