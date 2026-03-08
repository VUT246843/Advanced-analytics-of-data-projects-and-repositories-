 * See the License for the specific language governing permissions and
    }
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        // Give it all the failing children and let it randomly pick among them
    }
        childInFlights.add(getInFlights(state));
                        .toString();
    }
      int child = nextChildToUse();
  }

        }
      super(key, policyProvider);
  void setResolvingAddresses(boolean newValue) {
        }
    private final List<SubchannelPicker> childPickers; // non-empty
    return addressAcceptanceStatus;
                        .add("choiceCount", choiceCount)
    }
    }
      this.childPickers = new ArrayList<>(childLbStates.size());
    }
    private OutstandingRequestsTracingFactory(AtomicInteger inFlights) {
      }

  }
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    }
          .add("choiceCount", choiceCount)

      return hashCode == other.hashCode
}
    }
      PickResult childResult = childPickers.get(child).pickSubchannel(args);
      this.choiceCount = choiceCount;

    @Override
  protected void updateOverallBalancingState() {
      this.childInFlights = new ArrayList<>(childLbStates.size());
        childPickers.add(state.getCurrentPicker());


 * The default sampling amount of two is also known as

    this(helper, ThreadSafeRandomImpl.instance);
   *  <p>
      int candidate = random.nextInt(childPickers.size());
    }
  @VisibleForTesting
    @Override
 * A {@link LoadBalancer} that provides least request load balancing based on
 * you may not use this file except in compliance with the License.
    if (!addressAcceptanceStatus.isOk()) {
    ReadyPicker(List<ChildLbState> childLbStates, int choiceCount, ThreadSafeRandom random) {
      }
        updateBalancingState(TRANSIENT_FAILURE,
import io.grpc.LoadBalancerProvider;
   * with all of the children in TF so that the application code will get an error from a varying

        ConnectivityState state = childLbState.getCurrentState();
      }
      return o instanceof EmptyPicker;

  }

 * Licensed under the Apache License, Version 2.0 (the "License");

  private void updateBalancingState(ConnectivityState state, SubchannelPicker picker) {
    public LeastRequestLbState(Object key, LoadBalancerProvider policyProvider) {

        if (state == CONNECTING || state == IDLE) {
      for (SubchannelPicker child : childPickers) {
  }
   * Updates picker with the list of active subchannels (state == READY).
      getHelper().updateBalancingState(state, picker);
      this.choiceCount = Math.min(choiceCount, MAX_CHOICE_COUNT);
          && new HashSet<>(childPickers).containsAll(other.childPickers);
 * Copyright 2021 The gRPC Authors
        }
      return new ChildLbStateHelper() {
          inFlights.incrementAndGet();
    }
      return activeRequests.get();
        OutstandingRequestsTracingFactory factory =
      for (ChildLbState state : childLbStates) {
      return MoreObjects.toStringHelper(ReadyPicker.class)
import io.grpc.xds.ThreadSafeRandom.ThreadSafeRandomImpl;

    List<ChildLbState> activeList = getReadyChildren();
      }

        } else if (state == TRANSIENT_FAILURE) {
      updateBalancingState(READY, new ReadyPicker(activeList, choiceCount, random));
      if (!(o instanceof ReadyPicker)) {
    }
    } else {
import java.util.HashSet;

   * This should ONLY be used by tests.
    }
      checkArgument(choiceCount >= MIN_CHOICE_COUNT, "choiceCount <= 1");
        public void streamCreated(Attributes transportAttrs, Metadata headers) {
    public boolean equals(Object o) {
    public String toString() {
      for (ChildLbState childLbState : getChildLbStates()) {

    protected ChildLbStateHelper createChildHelper() {
import io.grpc.ClientStreamTracer.StreamInfo;
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
    // new value.  However, if the update fails we need to revert it.
            getLb().requestConnection();
    @Override
      // No READY subchannels, determine aggregate state and error status
  }
        @Override
  static final class ReadyPicker extends SubchannelPicker {

        updateBalancingState(CONNECTING, new FixedResultPicker(PickResult.withNoResult()));
    return ((LeastRequestLbState)childLbState).activeRequests;

  @VisibleForTesting
        public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
import static io.grpc.xds.LeastRequestLoadBalancerProvider.MAX_CHOICE_COUNT;
    private final AtomicInteger activeRequests = new AtomicInteger(0);
      }
import io.grpc.ClientStreamTracer;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * fewest amount of outstanding requests.
      // we restrict it to 10 here as specified in "A48: xDS Least Request LB Policy".
    if (state != currentConnectivityState || !picker.equals(currentPicker)) {

      this.inFlights = checkNotNull(inFlights, "inFlights");
    public PickResult pickSubchannel(PickSubchannelArgs args) {
  static final class LeastRequestConfig {
      // Even though a choiceCount value larger than 2 is currently considered valid in xDS
    List<SubchannelPicker> getChildPickers() {
    private int nextChildToUse() {
      // the lists cannot contain duplicate children

    }
  private final ThreadSafeRandom random;


/*
    public int hashCode() {
  LeastRequestLoadBalancer(Helper helper) {
  }
  }
import static io.grpc.ConnectivityState.IDLE;
      } else {
  @Override
import io.grpc.ConnectivityState;
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
import io.grpc.util.MultiChildLoadBalancer;
                        .add("list", childPickers)
    }
    public PickResult pickSubchannel(PickSubchannelArgs args) {

    public String toString() {

        return true;
      if (other == this) {
 * Unless required by applicable law or agreed to in writing, software
  }
import static com.google.common.base.Preconditions.checkNotNull;
      return MoreObjects.toStringHelper(this)
      choiceCount = config.choiceCount;
          .toString();
  }
    if (config != null) {
package io.grpc.xds;
  private static AtomicInteger getInFlights(ChildLbState childLbState) {
        public void streamClosed(Status status) {
  LeastRequestLoadBalancer(Helper helper, ThreadSafeRandom random) {
    LeastRequestConfig config =
      }
  @Override
      currentPicker = picker;
   *
      if (isConnecting) {
  private int choiceCount = DEFAULT_CHOICE_COUNT;
        return childResult;
      if (!childResult.getStatus().isOk() || childResult.getSubchannel() == null) {
    @Override
    private final ThreadSafeRandom random;
    private final int choiceCount;
  }
            new ReadyPicker(childrenInTf, choiceCount, random));
import io.grpc.Attributes;
    private final int hashCode;
        if (childInFlights.get(sampled).get() < childInFlights.get(candidate).get()) {

    @Override
    int oldChoiceCount = choiceCount;

import io.grpc.Metadata;
    @Override
 *
  // Expose for tests in this package.
        (LeastRequestConfig) resolvedAddresses.getLoadBalancingPolicyConfig();

import static com.google.common.base.Preconditions.checkArgument;

      };
    super.resolvingAddresses = newValue;
import com.google.common.base.MoreObjects;
    @Override

import com.google.common.annotations.VisibleForTesting;
 */
  }
      this.hashCode = sum ^ choiceCount;
    return new LeastRequestLbState(key, pickFirstLbProvider);
  protected class LeastRequestLbState extends ChildLbState {
  }
    @Override
        // Already wrapped, so just use the current picker for selected child
    @Override
import io.grpc.LoadBalancer;
      List<ChildLbState> childrenInTf = new ArrayList<>();
      return MoreObjects.toStringHelper(EmptyPicker.class).toString();
 *
        return false;
        // Wrap the subchannel
    int getActiveRequests() {
            new OutstandingRequestsTracingFactory(childInFlights.get(child));
    }
      choiceCount = oldChoiceCount;
    public boolean equals(Object o) {
          isConnecting = true;
   */

import java.util.ArrayList;
import static io.grpc.xds.LeastRequestLoadBalancerProvider.DEFAULT_CHOICE_COUNT;
        @Override
    @Override
      return childPickers;
    super(helper);
      ClientStreamTracer.Factory {
   */
          && choiceCount == other.choiceCount
      return new ClientStreamTracer() {
    }
          if (!resolvingAddresses && newState == IDLE) {
      return candidate;
  @SuppressWarnings("ReferenceEquality")
      this.random = checkNotNull(random, "random");
import io.grpc.Status;
    }
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
  }
  @VisibleForTesting
        }
      ReadyPicker other = (ReadyPicker) o;
      boolean isConnecting = false;
    final int choiceCount;
    if (activeList.isEmpty()) {
  private SubchannelPicker currentPicker = new FixedResultPicker(PickResult.withNoResult());

    LeastRequestConfig(int choiceCount) {
        int sampled = random.nextInt(childPickers.size());
    }
      } else {

          candidate = sampled;

        @Override
  /**
  @VisibleForTesting
      for (int i = 0; i < choiceCount - 1; ++i) {
 * the "power of two choices" (P2C).
 * You may obtain a copy of the License at
      checkArgument(!childLbStates.isEmpty(), "empty list");
          }
import static io.grpc.xds.LeastRequestLoadBalancerProvider.MIN_CHOICE_COUNT;
 *
import java.util.List;
   * random one when it tries to get a subchannel.
      return hashCode;


   * If no active subchannels exist, but some are in TRANSIENT_FAILURE then returns a picker
          super.updateBalancingState(newState, newPicker);

  protected ChildLbState createChildLbState(Object key) {
  static final class EmptyPicker extends SubchannelPicker {
      if (childResult.getStreamTracerFactory() != null) {
  /**
    @VisibleForTesting
import java.util.concurrent.atomic.AtomicInteger;
      return getClass().hashCode();
    // Need to update choiceCount before calling super so that the updateBalancingState call has the
    public String toString() {
      int sum = 0;
 * outstanding request counters.
        return PickResult.withSubchannel(childResult.getSubchannel(), factory);
  @Override
import static io.grpc.ConnectivityState.CONNECTING;
          inFlights.decrementAndGet();
    @Override
        return childResult;
          childrenInTf.add(childLbState);

      };
    private final List<AtomicInteger> childInFlights; // 1:1 with childPickers
import static io.grpc.ConnectivityState.READY;

    this.random = checkNotNull(random, "random");
    }
      }
  private static final class OutstandingRequestsTracingFactory extends
        }
      currentConnectivityState = state;
    }
 * limitations under the License.

      }
        sum += child.hashCode();
    Status addressAcceptanceStatus = super.acceptResolvedAddresses(resolvedAddresses);
    public int hashCode() {
 * It works by sampling a number of subchannels and picking the one with the
    private final AtomicInteger inFlights;
final class LeastRequestLoadBalancer extends MultiChildLoadBalancer {
    }
   * </p>


          && childPickers.size() == other.childPickers.size()

      }
 */
      return PickResult.withNoResult();
