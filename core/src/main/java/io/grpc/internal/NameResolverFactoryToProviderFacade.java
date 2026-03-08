 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  }
 * limitations under the License.
  @Override
import io.grpc.NameResolver;
  @Override
    return 5;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
import java.net.URI;
  }
import io.grpc.NameResolver.Args;
  protected boolean isAvailable() {
import io.grpc.NameResolverProvider;


  public String getDefaultScheme() {
 * Unless required by applicable law or agreed to in writing, software
  private NameResolver.Factory factory;
  }
  public NameResolver newNameResolver(URI targetUri, Args args) {

  @Override




    return true;
 * Copyright 2023 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
public class NameResolverFactoryToProviderFacade extends NameResolverProvider {
    return factory.getDefaultScheme();
  protected int priority() {
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  }

/*
    return factory.newNameResolver(targetUri, args);
  }
    this.factory = factory;
 *
  NameResolverFactoryToProviderFacade(NameResolver.Factory factory) {
package io.grpc.internal;
}
 * See the License for the specific language governing permissions and

