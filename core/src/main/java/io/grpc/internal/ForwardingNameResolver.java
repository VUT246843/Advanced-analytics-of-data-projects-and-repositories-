 */

  public String toString() {
  }
abstract class ForwardingNameResolver extends NameResolver {
    delegate.shutdown();
 * you may not use this file except in compliance with the License.
 */

/*
    delegate.refresh();
 *
 * limitations under the License.

  @Override
    return MoreObjects.toStringHelper(this).add("delegate", delegate).toString();
 * You may obtain a copy of the License at

  @Deprecated
    return delegate.getServiceAuthority();
  @Override
  ForwardingNameResolver(NameResolver delegate) {
  }
  public void shutdown() {
  @Override





  private final NameResolver delegate;
  @Override
    delegate.start(listener);
  @Override
    this.delegate = delegate;
import static com.google.common.base.Preconditions.checkNotNull;
  }
 * See the License for the specific language governing permissions and
  public void start(Listener2 listener) {
    delegate.start(listener);
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void start(Listener listener) {
 * Copyright 2017 The gRPC Authors
  }
/**
 *     http://www.apache.org/licenses/LICENSE-2.0

package io.grpc.internal;
  }
import io.grpc.NameResolver;
  }
  }

 * Unless required by applicable law or agreed to in writing, software
    checkNotNull(delegate, "delegate can not be null");
 *
}
 *
  public String getServiceAuthority() {
* A forwarding class to ensure non overridden methods are forwarded to the delegate.
import com.google.common.base.MoreObjects;
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void refresh() {
 * distributed under the License is distributed on an "AS IS" BASIS,
