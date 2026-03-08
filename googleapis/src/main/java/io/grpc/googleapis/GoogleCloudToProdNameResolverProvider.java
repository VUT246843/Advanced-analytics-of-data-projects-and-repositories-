 * See the License for the specific language governing permissions and
import java.net.InetSocketAddress;
  protected int priority() {
/*
  }
  public GoogleCloudToProdNameResolverProvider() {
  }
 * Unless required by applicable law or agreed to in writing, software
  @Override
  protected boolean isAvailable() {
import java.net.SocketAddress;


import com.google.common.base.Preconditions;
  }
import io.grpc.NameResolver;
import java.util.Collection;
    }
  @Override
    return scheme;
  }
 * limitations under the License.
    if (scheme.equals(targetUri.getScheme())) {
 *
  @Override

 *
 *     http://www.apache.org/licenses/LICENSE-2.0

      return new GoogleCloudToProdNameResolver(


 * You may obtain a copy of the License at
  private static final String SCHEME = "google-c2p";
    return Collections.singleton(InetSocketAddress.class);
}
 * you may not use this file except in compliance with the License.
    return true;
  private final String scheme;
 * A provider for {@link GoogleCloudToProdNameResolver}.

  public NameResolver newNameResolver(URI targetUri, Args args) {
  }
 *
  @Override

 */

  GoogleCloudToProdNameResolverProvider(String scheme) {
  }
public final class GoogleCloudToProdNameResolverProvider extends NameResolverProvider {
    return 4;
import io.grpc.NameResolver.Args;
  public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
import io.grpc.NameResolverProvider;
import java.net.URI;
@Internal
import io.grpc.internal.GrpcUtil;
          targetUri, args, GrpcUtil.SHARED_CHANNEL_EXECUTOR);
  }
 */
 * Licensed under the Apache License, Version 2.0 (the "License");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    this.scheme = Preconditions.checkNotNull(scheme, "scheme");
import io.grpc.Internal;
  @Override
/**
package io.grpc.googleapis;
    this(SCHEME);
  public String getDefaultScheme() {
import java.util.Collections;

 * Copyright 2021 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
    return null;
