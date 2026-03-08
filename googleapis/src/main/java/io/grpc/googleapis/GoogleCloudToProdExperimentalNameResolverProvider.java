  }
    return delegate.priority();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
  private final GoogleCloudToProdNameResolverProvider delegate =
package io.grpc.googleapis;

import io.grpc.NameResolver;
  protected boolean isAvailable() {
  @Override
@Internal
  }
 *
import io.grpc.NameResolverProvider;
 * Copyright 2022 The gRPC Authors
  @Override

    return delegate.isAvailable();
/*
  }
import io.grpc.NameResolver.Args;
  }
 *
 * A provider for {@link GoogleCloudToProdNameResolver}, with experimental scheme.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *

  @Override
 * See the License for the specific language governing permissions and

 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  public NameResolver newNameResolver(URI targetUri, Args args) {

    return delegate.newNameResolver(targetUri, args);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
  @Override
 * You may obtain a copy of the License at
  protected int priority() {

import java.net.URI;
public final class GoogleCloudToProdExperimentalNameResolverProvider extends NameResolverProvider {
  public String getDefaultScheme() {
/**
}
      new GoogleCloudToProdNameResolverProvider("google-c2p-experimental");
import io.grpc.Internal;
    return delegate.getDefaultScheme();

