    }
import io.grpc.Status;
 * Unless required by applicable law or agreed to in writing, software
            ResolutionResult.newBuilder()

import io.grpc.NameResolverProvider;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  protected int priority() {
  public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {

    private FakeNameResolver(SocketAddress address) {
import io.grpc.StatusOr;
      this.address = address;
        listener.onResult2(
  }
 * limitations under the License.
      }

  }
      shutdown = true;
  protected boolean isAvailable() {
    return 10; // High priority
    private final SocketAddress address;
  @Override
  @Override
    @Override
  @Override
      return new FakeNameResolver(address);

/** A name resolver to always resolve the given URI into the given address. */
import io.grpc.NameResolver;
                    StatusOr.fromValue(ImmutableList.of(new EquivalentAddressGroup(address))))
 *
 *
      if (shutdown) {
 * Copyright 2021 The gRPC Authors
  private final URI targetUri;
                .setAddressesOrError(
    if (targetUri.equals(this.targetUri)) {
    public String getServiceAuthority() {
public final class FakeNameResolverProvider extends NameResolverProvider {
/*
package io.grpc.internal.testing;
    return targetUri.getScheme();
 * See the License for the specific language governing permissions and
      return AUTHORITY;
    }

    return null;
 * distributed under the License is distributed on an "AS IS" BASIS,
    }

  }
  }
 */
    public void shutdown() {
  /** A single name resolver. */
    this.address = address;
 *
  private final SocketAddress address;
  public FakeNameResolverProvider(String targetUri, SocketAddress address) {
  }

 *     http://www.apache.org/licenses/LICENSE-2.0
    return Collections.singleton(address.getClass());

import com.google.common.collect.ImmutableList;
    @Override
    this.targetUri = URI.create(targetUri);

 * You may obtain a copy of the License at
  public String getDefaultScheme() {


    }
import java.net.SocketAddress;
  public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
    private volatile boolean shutdown;
    }
                .build());
  @Override
    @Override
      } else {

import io.grpc.EquivalentAddressGroup;
  @Override
  private static final class FakeNameResolver extends NameResolver {

  }
}
    return true;
import java.util.Collections;
import java.net.URI;
import java.util.Collection;
        listener.onError(Status.FAILED_PRECONDITION.withDescription("Resolver is shutdown"));
  }



    private static final String AUTHORITY = "fake-authority";
    public void start(Listener2 listener) {
