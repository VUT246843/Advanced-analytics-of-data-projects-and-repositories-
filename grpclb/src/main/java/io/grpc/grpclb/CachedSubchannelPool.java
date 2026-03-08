/*
 *
  }
import io.grpc.LoadBalancer.Subchannel;
  private static class CacheEntry {
import static com.google.common.base.Preconditions.checkState;

    CacheEntry(Subchannel subchannel, ScheduledHandle shutdownTimer, ConnectivityStateInfo state) {
                  .build());
import io.grpc.SynchronizationContext.ScheduledHandle;
    }
        helper.getSynchronizationContext().schedule(
      subchannel = entry.subchannel;
  public void registerListener(PooledSubchannelStateListener listener) {
  private void updateCachedSubchannelState(
 */
      subchannel =
import com.google.common.annotations.VisibleForTesting;
  @Override
      EquivalentAddressGroup eag, Attributes defaultAttributes) {
      // Given subchannel is not cached.  Not our responsibility.
      entry.shutdownTimer.cancel();

        }
  }
    cache.clear();
import io.grpc.Attributes;
                  .setAddresses(eag)
    this.listener = checkNotNull(listener, "listener");
  @Override
  @VisibleForTesting
      new HashMap<>();
      // in the cache.
      checkState(entry.subchannel == subchannel, "Inconsistent state");
      this.state = checkNotNull(state, "state");
  @VisibleForTesting
  public void returnSubchannel(Subchannel subchannel, ConnectivityStateInfo lastKnownState) {
    CacheEntry cached = cache.get(subchannel.getAddresses());
 * You may obtain a copy of the License at
 */
              CreateSubchannelArgs.newBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final Helper helper;
            helper.getScheduledExecutorService());

    return subchannel;

    @Override

import java.util.concurrent.TimeUnit;
    }
      this.shutdownTimer = checkNotNull(shutdownTimer, "shutdownTimer");
      entry.subchannel.shutdown();
                  .setAttributes(defaultAttributes)
          }
  @Override
        public void onSubchannelState(ConnectivityStateInfo newState) {
/**
    }
import java.util.HashMap;

    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // Returning the same Subchannel twice has no effect.
package io.grpc.grpclb;
    if (cached == null || cached.subchannel != subchannel) {
          helper.createSubchannel(
      this.subchannel = checkNotNull(subchannel, "subchannel");
 * Copyright 2018 The gRPC Authors
    cache.put(subchannel.getAddresses(), entry);
    final Subchannel subchannel;
    final CacheEntry entry = cache.remove(eag);
      Subchannel subchannel, ConnectivityStateInfo newStateInfo) {
      helper.getSynchronizationContext().execute(new Runnable() {
  }

    }
    CacheEntry entry = new CacheEntry(subchannel, shutdownTimer, lastKnownState);
  }

import io.grpc.ConnectivityStateInfo;
      return;
 * you may not use this file except in compliance with the License.
          listener.onSubchannelState(subchannel, newState);
 * See the License for the specific language governing permissions and
  static final long SHUTDOWN_TIMEOUT_MS = 10000;
    // This runs in channelExecutor
 * distributed under the License is distributed on an "AS IS" BASIS,
    CacheEntry prev = cache.get(subchannel.getAddresses());
  @Override
      }
 *
      entry.shutdownTimer.cancel();
      // Returning a different Subchannel for an already cached EAG will cause the
 * limitations under the License.
import io.grpc.LoadBalancer.Helper;
}

 * shut down by the pool.
    final ShutdownSubchannelTask shutdownTask = new ShutdownSubchannelTask(subchannel);

    ConnectivityStateInfo state;
  }
  public void clear() {

        });


      CacheEntry entry = cache.remove(subchannel.getAddresses());
    }
    private final Subchannel subchannel;
          @Override
final class CachedSubchannelPool implements SubchannelPool {
    public void run() {
  }
import static com.google.common.base.Preconditions.checkNotNull;
    if (prev != null) {
  public Subchannel takeOrCreateSubchannel(
        subchannel.shutdown();
          public void run() {
            shutdownTask, SHUTDOWN_TIMEOUT_MS, TimeUnit.MILLISECONDS,
    } else {
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.LoadBalancer.CreateSubchannelArgs;
      // Make the balancer up-to-date with the latest state in case it has changed while it's

    private ShutdownSubchannelTask(Subchannel subchannel) {
    }
      });

    this.helper = checkNotNull(helper, "helper");

      // latter Subchannel to be shutdown immediately.
  private PooledSubchannelStateListener listener;

        @Override
 * A {@link SubchannelPool} that keeps returned {@link Subchannel}s for a given time before it's
      return;
  final class ShutdownSubchannelTask implements Runnable {
import io.grpc.LoadBalancer.SubchannelStateListener;
  public CachedSubchannelPool(Helper helper) {
    ScheduledHandle shutdownTimer =
    if (entry == null) {
  }
  }
      this.subchannel = checkNotNull(subchannel, "subchannel");
      subchannel.shutdown();
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final HashMap<EquivalentAddressGroup, CacheEntry> cache =
import io.grpc.EquivalentAddressGroup;
 *
    final ScheduledHandle shutdownTimer;
    cached.state = newStateInfo;
    final Subchannel subchannel;
      subchannel.start(new SubchannelStateListener() {
            listener.onSubchannelState(subchannel, entry.state);
      if (prev.subchannel != subchannel) {
    for (CacheEntry entry : cache.values()) {
          updateCachedSubchannelState(subchannel, newState);
