    return delegate.doAttach(toAttach);
  @Override

 * Copyright 2024 The gRPC Authors
/**
 * Unless required by applicable law or agreed to in writing, software
public final class ContextStorageOverride extends Context.Storage {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 */
  }
  public Context doAttach(Context toAttach) {

  }
    delegate.detach(toDetach, toRestore);
 */
 * io.grpc.context.

 * Including this class in your dependencies will override the default gRPC context storage using
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
    return delegate.current();
 * {@link io.opentelemetry.context.Context}, i.e. propagating io.grpc.context.Context also

 * reflection. It is a bridge between {@link io.grpc.Context} and
/*
 *
package io.grpc.override;

 * you may not use this file except in compliance with the License.
 * propagates io.opentelemetry.context, and propagating io.opentelemetry.context will also propagate
  public void detach(Context toDetach, Context toRestore) {
  @Override
  public Context current() {

 * limitations under the License.
  @Override
}
import io.grpc.Context;
  private final Context.Storage delegate = new OpenTelemetryContextStorage();
