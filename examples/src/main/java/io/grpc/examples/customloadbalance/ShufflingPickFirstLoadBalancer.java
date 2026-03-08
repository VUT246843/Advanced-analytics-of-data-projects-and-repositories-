    this.helper = checkNotNull(helper, "helper");
    if (subchannel != null) {
    private final AtomicBoolean connectionRequested = new AtomicBoolean(false);

  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      return unavailableStatus;
  }

class ShufflingPickFirstLoadBalancer extends LoadBalancer {
/**
import java.util.List;
      subchannel.shutdown();
        = (Config) resolvedAddresses.getLoadBalancingPolicyConfig();
        helper.getSynchronizationContext().execute(
import com.google.common.base.MoreObjects;
  @Override
 *
    switch (currentState) {

    }
 */
  }
 * won't necessarily be the server the channel will connect to.
   * Picker that requests connection during the first pick, and returns noResult.
  static class Config {
        throw new IllegalArgumentException("Unsupported state:" + currentState);
    }
  @Override

 * An example {@link LoadBalancer} largely based on {@link ShufflingPickFirstLoadBalancer} that adds

  public void handleNameResolutionError(Status error) {
 *     http://www.apache.org/licenses/LICENSE-2.0

        break;
    }
      return;
        break;
    Config config
    if (subchannel != null) {
      subchannel.start(new SubchannelStateListener() {
  @Override
    @Override
          processSubchannelState(subchannel, stateInfo);


    if (currentState == SHUTDOWN) {
      }
import static io.grpc.ConnectivityState.IDLE;
    if (servers.isEmpty()) {


}

import io.grpc.ConnectivityStateInfo;
    }
  }
  }
        break;
        @Override
          "NameResolver returned no usable address. addrs=" + resolvedAddresses.getAddresses()
  public void shutdown() {
    }
 * Unless required by applicable law or agreed to in writing, software
 */
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.atomic.AtomicBoolean;

  private Subchannel subchannel;
    }
        break;

    }
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
import io.grpc.Status;
package io.grpc.examples.customloadbalance;
    return Status.OK;


          CreateSubchannelArgs.newBuilder()
      case READY:
      subchannel.requestConnection();
import java.util.Collections;
              .setAddresses(servers)


  }
 * See the License for the specific language governing permissions and
  public ShufflingPickFirstLoadBalancer(Helper helper) {
/*
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.EquivalentAddressGroup;
import java.util.Random;
  /**
      case CONNECTING:
  }
        picker = new RequestConnectionPicker();

    if (stateInfo.getState() == TRANSIENT_FAILURE || stateInfo.getState() == IDLE) {
    helper.updateBalancingState(currentState, picker);
    Collections.shuffle(servers,
      this.subchannel = subchannel;
        picker = new FixedResultPicker(PickResult.withNoResult());
      subchannel.requestConnection();
 *
        picker = new FixedResultPicker(PickResult.withError(stateInfo.getStatus()));
              .build());
    helper.updateBalancingState(
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
            ShufflingPickFirstLoadBalancer.this::requestConnection);
      return PickResult.withNoResult();
      subchannel.updateAddresses(servers);
  private final Helper helper;
  private void processSubchannelState(Subchannel subchannel, ConnectivityStateInfo stateInfo) {

              + ", attrs=" + resolvedAddresses.getAttributes());
    }
      });
  /**
      default:
   * This class defines the configuration used by this {@link LoadBalancer}. Note that no part of
      subchannel = null;
  }
  @Override
import static io.grpc.ConnectivityState.SHUTDOWN;
 * you may not use this file except in compliance with the License.
import java.util.ArrayList;
        public void onSubchannelState(ConnectivityStateInfo stateInfo) {
    List<EquivalentAddressGroup> servers = new ArrayList<>(resolvedAddresses.getAddresses());
        config.randomSeed != null ? new Random(config.randomSeed) : new Random());
   */
      if (connectionRequested.compareAndSet(false, true)) {
    }
    } else {
      this.randomSeed = randomSeed;
 * shuffling of the list of servers so that the first server provided in {@link ResolvedAddresses}
  public void requestConnection() {
    }
      final Subchannel subchannel = helper.createSubchannel(
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
      subchannel.shutdown();
      handleNameResolutionError(unavailableStatus);
    SubchannelPicker picker;
 * distributed under the License is distributed on an "AS IS" BASIS,
      helper.refreshNameResolution();
   */
  private final class RequestConnectionPicker extends SubchannelPicker {
   * the gRPC library is aware of this class, it will be populated by the
import io.grpc.ConnectivityState;
      helper.updateBalancingState(CONNECTING, new FixedResultPicker(PickResult.withNoResult()));
      case TRANSIENT_FAILURE:

import static com.google.common.base.Preconditions.checkNotNull;

    if (subchannel != null) {
 * Copyright 2023 The gRPC Authors
    if (subchannel == null) {
        }
    Config(Long randomSeed) {
    public PickResult pickSubchannel(PickSubchannelArgs args) {
    ConnectivityState currentState = stateInfo.getState();
 *
  }
import io.grpc.LoadBalancer;
   * {@link ShufflingPickFirstLoadBalancerProvider}.
 * limitations under the License.

      case IDLE:
        picker = new FixedResultPicker(PickResult.withSubchannel(subchannel));
import static io.grpc.ConnectivityState.CONNECTING;
    final Long randomSeed;


