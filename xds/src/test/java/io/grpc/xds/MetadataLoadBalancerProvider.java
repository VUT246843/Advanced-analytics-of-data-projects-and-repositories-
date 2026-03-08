      return delegateHelper;
  static class MetadataPicker extends SubchannelPicker {
    void setMetadata(String metadataKey, String metadataValue) {
          = (MetadataLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
    return true;

      this.metadataKey = metadataKey;
public class MetadataLoadBalancerProvider extends LoadBalancerProvider {
      this.metadataKey = metadataKey;
  public NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(
  /**
    String metadataKey = JsonUtil.getString(rawLoadBalancingPolicyConfig, "metadataKey");
    String metadataValue = JsonUtil.getString(rawLoadBalancingPolicyConfig, "metadataValue");
   * Includes the rpc-behavior metadata entry on each subchannel pick.
        new MetadataLoadBalancerConfig(metadataKey, metadataValue));
    MetadataLoadBalancerConfig(String metadataKey, String metadataValue) {
import io.grpc.LoadBalancerProvider;
    @Override
      this.helper = helper;
import io.grpc.NameResolver;
/**
  static class MetadataHelper extends ForwardingLoadBalancerHelper {
 * You may obtain a copy of the License at
import io.grpc.internal.JsonUtil;
    }
  }
    private String metadataKey;
  @Override


          new MetadataPicker(newPicker, metadataKey, metadataValue));

  }
    if (metadataKey == null) {
      helper.setMetadata(config.metadataKey, config.metadataValue);
      this.metadataValue = metadataValue;
  public int getPriority() {
 */
    MetadataHelper metadataHelper = new MetadataHelper(helper);
import io.grpc.Metadata;
    MetadataHelper(Helper delegateHelper) {
          Status.UNAVAILABLE.withDescription("no 'metadataValue' defined"));
 * Unless required by applicable law or agreed to in writing, software
import javax.annotation.Nonnull;
      return delegateLb.acceptResolvedAddresses(resolvedAddresses);


      args.getHeaders()
    @Override
    return 5;
    }
    }
    }
      delegateHelper.updateBalancingState(newState,
  /**
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * A custom LB for testing purposes that simply delegates to round_robin and adds a metadata entry
    public void updateBalancingState(@Nonnull ConnectivityState newState,
 * to each request.

    }
    @Override

      return delegateLb;
  public String getPolicyName() {
    private String metadataValue;
    private final SubchannelPicker delegatePicker;

    protected LoadBalancer delegate() {
    }
 */

  }
      this.metadataKey = metadataKey;


package io.grpc.xds;
    private final LoadBalancer delegateLb;
 *
import java.util.Map;
   * Wraps the picker that is provided when the balancing change updates with the {@link
      this.delegatePicker = delegatePicker;
import io.grpc.Status;
  public LoadBalancer newLoadBalancer(Helper helper) {
    }
          .put(Metadata.Key.of(metadataKey, Metadata.ASCII_STRING_MARSHALLER), metadataValue);
    }
      delegateLb.handleResolvedAddresses(resolvedAddresses);

    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    private final MetadataHelper helper;
    private final String metadataValue;
import io.grpc.util.ForwardingLoadBalancer;
/*

  }
    MetadataLoadBalancer(MetadataHelper helper, LoadBalancer delegateLb) {
  static class MetadataLoadBalancer extends ForwardingLoadBalancer {
import io.grpc.LoadBalancer;

  }
    }
        @Nonnull SubchannelPicker newPicker) {
import io.grpc.LoadBalancer.Helper;
import io.grpc.LoadBalancer.SubchannelPicker;
 * See the License for the specific language governing permissions and
          Status.UNAVAILABLE.withDescription("no 'metadataKey' defined"));


   */
  @Override
}

  @Override
    if (metadataValue == null) {
    private final String metadataKey;
      return delegatePicker.pickSubchannel(args);

    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
  }
    @Override
import io.grpc.util.ForwardingLoadBalancerHelper;
 *
      this.delegateLb = delegateLb;
    }
    final String metadataKey;
        LoadBalancerRegistry.getDefaultRegistry().getProvider("round_robin")
          = (MetadataLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
      Map<String, ?> rawLoadBalancingPolicyConfig) {
  }
      MetadataLoadBalancerConfig config
    private final Helper delegateHelper;
      return NameResolver.ConfigOrError.fromError(
 *
   */
    final String metadataValue;


            .newLoadBalancer(metadataHelper));
  @Override
  public boolean isAvailable() {
 * Licensed under the Apache License, Version 2.0 (the "License");

 * you may not use this file except in compliance with the License.
      helper.setMetadata(config.metadataKey, config.metadataValue);


    protected Helper delegate() {
import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer.PickResult;
    return "test.MetadataLoadBalancer";
      MetadataLoadBalancerConfig config
    MetadataPicker(SubchannelPicker delegatePicker, String metadataKey, String metadataValue) {

    @Override
    public void handleResolvedAddresses(ResolvedAddresses resolvedAddresses) {

 * limitations under the License.
 * distributed under the License is distributed on an "AS IS" BASIS,

  }

    return NameResolver.ConfigOrError.fromConfig(
import io.grpc.LoadBalancerRegistry;

      this.delegateHelper = delegateHelper;
   * MetadataPicker} that injects the metadata entry.
import io.grpc.LoadBalancer.PickSubchannelArgs;
      this.metadataValue = metadataValue;
    @Override
    public PickResult pickSubchannel(PickSubchannelArgs args) {
      this.metadataValue = metadataValue;
    }
      return NameResolver.ConfigOrError.fromError(
  static class MetadataLoadBalancerConfig {
  @Override
 * Copyright 2022 The gRPC Authors
    return new MetadataLoadBalancer(metadataHelper,
    }
