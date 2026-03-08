/*
  @Override
 * The health producers should make state listener a pass-through and manipulate the
      delegate.start(new LoadBalancer.SubchannelStateListener() {
    LoadBalancer.Subchannel delegateSubchannel = super.createSubchannel(args);

 * class HealthProducerLB {
  private final LoadBalancer.Helper delegate;
 */
import static com.google.common.base.Preconditions.checkNotNull;
    HealthProducerPicker(LoadBalancer.SubchannelPicker delegate) {

 *       }
      return delegate;
 * the subchannel state change to both state listener and health listener.
 *  }
  }
/**
      ConnectivityState newState, LoadBalancer.SubchannelPicker newPicker) {
  // both the state listener and health listener.
 *   private final LoadBalancer.Helper helper;
        args.getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY);
 * <p>Example usage:

    delegate.updateBalancingState(newState, new HealthProducerPicker(newPicker));
    public LoadBalancer.PickResult pickSubchannel(LoadBalancer.PickSubchannelArgs args) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    public LoadBalancer.Subchannel delegate() {
 *         SubchannelStateListener myListener = MyHealthListener(originalListener);
 * }</pre>

 * <pre>{@code
}
 * You may obtain a copy of the License at
import static io.grpc.LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY;
    }
 *       if (hcListener != null) {
 *
    if (!alreadyParent) {

    return delegate;
          listener.onSubchannelState(newState);
  // The parent subchannel in the health check producer LB chain. It duplicates subchannel state to
      if (subchannel instanceof HealthProducerSubchannel) {
 * A new {@link io.grpc.LoadBalancer.Helper} used by health producer systems to build health

    @Override
      this.delegate = checkNotNull(delegate, "delegate");
 *       SubchannelStateListener originalListener =
    }
  }

 * Copyright 2023 The gRPC Authors
 *         args = args.toBuilder.setOption(HEALTH_CHECK_CONSUMER_LISTENER, myListener);
 * Unless required by applicable law or agreed to in writing, software

public final class HealthProducerHelper extends ForwardingLoadBalancerHelper {
import com.google.common.annotations.VisibleForTesting;
 */
    boolean alreadyParent = healthConsumerListener != null
 *     }
            .build();
      }
 * notification chain, via {@link io.grpc.LoadBalancer.CreateSubchannelArgs}.

 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override

package io.grpc.util;
import static io.grpc.LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY;

  }
  }
import io.grpc.Internal;
  protected LoadBalancer.Helper delegate() {
    @Override
                             LoadBalancer.SubchannelStateListener healthListener) {
import io.grpc.ConnectivityState;
    }
 *   public HealthProducer(Helper helper) {
 *
    }
 * The helper detects health listener parent. The root health producer in the chain will fan out
import io.grpc.ConnectivityStateInfo;
 *     this.helper = new MyHelper(HealthCheckUtil.HealthCheckHelper(helper));

  static final class HealthProducerSubchannel extends ForwardingSubchannel {
    HealthProducerSubchannel(LoadBalancer.Subchannel delegate,
      return result;
    }
import io.grpc.LoadBalancer;
    }
    return new HealthProducerSubchannel(delegateSubchannel, healthConsumerListener);
  private static final class HealthProducerPicker extends LoadBalancer.SubchannelPicker {
  public LoadBalancer.Subchannel createSubchannel(LoadBalancer.CreateSubchannelArgs args) {
        && delegateSubchannel.getAttributes().get(HAS_HEALTH_PRODUCER_LISTENER_KEY) == null;
      return super.getAttributes().toBuilder().set(HAS_HEALTH_PRODUCER_LISTENER_KEY, Boolean.TRUE)
      this.delegate = delegate;


 *     public void createSubchannel(CreateSubchannelArgs args) {
  @Override
    public void start(LoadBalancer.SubchannelStateListener listener) {
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
      return delegateSubchannel;
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.delegate = checkNotNull(helper, "helper");
@Internal
 * The leaf health consumer is pick first. Each health producer uses this helper.
      });
 *
 *   }
        @Override
  public HealthProducerHelper(LoadBalancer.Helper helper) {
  }
  @VisibleForTesting

 *         args.getAttributes(HEALTH_CHECK_CONSUMER_LISTENER);
  public void updateBalancingState(
            ((HealthProducerSubchannel) subchannel).delegate());
    LoadBalancer.SubchannelStateListener healthConsumerListener =
    private final LoadBalancer.Subchannel delegate;
 * {@link io.grpc.LoadBalancer.CreateSubchannelArgs} for health notifications.

 * you may not use this file except in compliance with the License.
      LoadBalancer.PickResult result = delegate.pickSubchannel(args);
 *   class MyHelper implements LoadBalancer.Helper {
    private final LoadBalancer.SubchannelPicker delegate;
 * See the License for the specific language governing permissions and
          healthListener.onSubchannelState(newState);
    private final LoadBalancer.SubchannelStateListener healthListener;
 *         // Implement a health listener that producers health check information.
    public Attributes getAttributes() {
import io.grpc.Attributes;
        }
 *   }

  @Override
    @Override
      LoadBalancer.Subchannel subchannel = result.getSubchannel();
 *
        public void onSubchannelState(ConnectivityStateInfo newState) {
        return result.copyWithSubchannel(
      this.healthListener = checkNotNull(healthListener, "healthListener");
 *       return super.createSubchannel(args);
