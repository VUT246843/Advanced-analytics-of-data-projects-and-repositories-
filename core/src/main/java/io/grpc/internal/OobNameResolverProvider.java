  // Only accessed from parentSyncContext
    void updateAddresses(List<EquivalentAddressGroup> eags) {
          return;
            .build());

    return 5; // Doesn't matter, as we expect only one provider in the registry
 * See the License for the specific language governing permissions and


    return true;
  }
    }
            .setAddressesOrError(StatusOr.fromValue(lastEags))
    this.parentSyncContext = requireNonNull(syncContext, "syncContext");
      this.syncContext = requireNonNull(syncContext, "syncContext");
  public String getDefaultScheme() {
import io.grpc.NameResolverProvider;

/*
 *
  @Override
        resolvers.add(this);
    });
    @Override
      }
    this.authority = requireNonNull(authority, "authority");
 * you may not use this file except in compliance with the License.
 * A provider that is passed addresses and relays those addresses to its created resolvers.
 *
    @Override
 *     http://www.apache.org/licenses/LICENSE-2.0

}
  // Only accessed from parentSyncContext
import java.util.List;
    }
 *

    return "oob";
    public void shutdown() {
    }
  public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
  public OobNameResolverProvider(
  }
  private final Collection<OobNameResolver> resolvers = new LinkedList<>();

        }
      parentSyncContext.execute(() -> resolvers.remove(this));
import io.grpc.SynchronizationContext;
  protected int priority() {

import java.net.URI;
        if (listener == null) {
import java.util.LinkedList;

  @Override
 * Copyright 2025 The gRPC Authors
import io.grpc.StatusOr;
      parentSyncContext.throwIfNotInThisSynchronizationContext();
    private Listener2 listener;

    this.lastEags = requireNonNull(eags, "eags");
    private final SynchronizationContext syncContext;
      this.listener = null;
import io.grpc.EquivalentAddressGroup;
  private final String authority;
final class OobNameResolverProvider extends NameResolverProvider {
  @Override
      syncContext.execute(() -> {
package io.grpc.internal;
    public OobNameResolver(SynchronizationContext syncContext) {
      this.listener = requireNonNull(listener, "listener");
    return new OobNameResolver(args.getSynchronizationContext());
  private final SynchronizationContext parentSyncContext;
  }


      String authority, List<EquivalentAddressGroup> eags, SynchronizationContext syncContext) {
    public void start(Listener2 listener) {
    parentSyncContext.execute(() -> {

 * limitations under the License.
    requireNonNull(eags, "eags");
  }
 */
  @SuppressWarnings("JdkObsolete") // LinkedList uses O(n) memory, including after deletions
import java.util.Collection;
  final class OobNameResolver extends NameResolver {

 * distributed under the License is distributed on an "AS IS" BASIS,
      return authority;
      this.lastEags = eags;
  @Override
  }
  }
    public String getServiceAuthority() {
 * You may obtain a copy of the License at
    // Null before started, and after shutdown. Only accessed from syncContext

/**
      for (OobNameResolver resolver : resolvers) {
  }
 * Unless required by applicable law or agreed to in writing, software
  private List<EquivalentAddressGroup> lastEags;
      parentSyncContext.execute(() -> {
import io.grpc.NameResolver;
    @Override
    }
    }
        listener.onResult2(ResolutionResult.newBuilder()
        updateAddresses(lastEags);
 */
 * Licensed under the Apache License, Version 2.0 (the "License");

        resolver.updateAddresses(eags);
      });
import static java.util.Objects.requireNonNull;
      });
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  protected boolean isAvailable() {
  public void updateAddresses(List<EquivalentAddressGroup> eags) {
