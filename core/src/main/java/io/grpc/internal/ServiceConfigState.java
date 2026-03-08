  void update(@Nullable ConfigOrError coe) {
   *   <li>There is a valid default service config and a service config error from the name

  // Has there been at least one update?
   * </ul>
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private boolean updated;
 */
    return !(updated || !expectUpdates());
  boolean expectUpdates() {
  @Nullable
      } else {
    }
 *


        }
      @Nullable ManagedChannelServiceConfig defaultServiceConfig,

   *   <li>There is a valid service config from the name resolver
      this.defaultServiceConfig = ConfigOrError.fromConfig(defaultServiceConfig);
 * you may not use this file except in compliance with the License.
        } else {
}
  ServiceConfigState(
        currentServiceConfigOrError = coe;
  }
  }
      } else if (coe.getError() != null) {
          // discard
 *
  @Nullable private ConfigOrError currentServiceConfigOrError;
        }
      this.defaultServiceConfig = null;
   *
   *
  /**
   */
  boolean shouldWaitOnServiceConfig() {
   * current service config.
   *
   *   <li>No service config from the name resolver, and no intent to lookup a service config.
 * Copyright 2019 The gRPC Authors
   * @param defaultServiceConfig The initial service config, or {@code null} if absent.
    updated = true;
  ConfigOrError getCurrent() {
   */
          currentServiceConfigOrError = defaultServiceConfig;
    } else {

      } else {
 *

    if (firstUpdate) {
        }
   * <ul>
    }
    checkState(!shouldWaitOnServiceConfig(), "still waiting on service config");
   * Returns {@code true} if it RPCs should wait on a service config resolution.  This can return
  private final boolean lookUpServiceConfig;
          currentServiceConfigOrError = null;
        assert coe.getConfig() != null;
  /**
import io.grpc.NameResolver.ConfigOrError;
      this.currentServiceConfigOrError = this.defaultServiceConfig;
      } else if (coe.getError() != null) {
    if (!lookUpServiceConfig) {
   * Gets the current service config or error.
 * and read from {@link ManagedChannelImpl} constructor or the provided syncContext.
      if (coe == null) {
        currentServiceConfigOrError = coe;
      if (coe == null) {
      }

    return lookUpServiceConfig;
   * @param lookUpServiceConfig {@code true} if service config updates might occur.
 *     http://www.apache.org/licenses/LICENSE-2.0
        assert coe.getConfig() != null;
  }
    checkState(expectUpdates(), "unexpected service config update");
          currentServiceConfigOrError = defaultServiceConfig;
  // mutable state
   *       resolver
        } else {
        if (defaultServiceConfig != null) {
 * Unless required by applicable law or agreed to in writing, software
        if (defaultServiceConfig != null) {
    boolean firstUpdate = !updated;
 * {@link ServiceConfigState} holds the state of the current service config.  It must be mutated
 * You may obtain a copy of the License at
   *
   */
/*
/**
  /**
  }
  @Nullable private final ConfigOrError defaultServiceConfig;
        if (currentServiceConfigOrError != null && currentServiceConfigOrError.getError() != null) {
import javax.annotation.Nullable;
    } else {

import static com.google.common.base.Preconditions.checkState;
 * distributed under the License is distributed on an "AS IS" BASIS,
final class ServiceConfigState {
    if (defaultServiceConfig == null) {
    return currentServiceConfigOrError;

 * See the License for the specific language governing permissions and
   * {@code false} if:
        } else {
      }
      boolean lookUpServiceConfig) {
          currentServiceConfigOrError = coe;
        currentServiceConfigOrError = defaultServiceConfig;
package io.grpc.internal;
 * limitations under the License.
          currentServiceConfigOrError = coe;
    }
   * <p>In the final case, the default service config may be present or absent, and will be the
 */
  }
   * @throws IllegalStateException if the service config has not yet been updated.

   * Construct new instance.
 * Licensed under the Apache License, Version 2.0 (the "License");
    this.lookUpServiceConfig = lookUpServiceConfig;
