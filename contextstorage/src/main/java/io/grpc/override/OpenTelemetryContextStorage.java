 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
    Scope scope = otelContext.with(GRPC_CONTEXT_OVER_OTEL, toAttach).makeCurrent();
    if (scope == null) {
  private static final Logger logger = Logger.getLogger(
 * Unless required by applicable law or agreed to in writing, software
      scope.close();
    } else {
    }
    }
  public Context doAttach(Context toAttach) {
  @Override
 *

  private static final io.grpc.Context.Key<io.opentelemetry.context.Context> OTEL_CONTEXT_OVER_GRPC
    io.opentelemetry.context.Context otelCurrent = io.opentelemetry.context.Context.current();
      = io.grpc.Context.key("otel-context-over-grpc");

 * Bridge between {@link io.grpc.Context} and {@link io.opentelemetry.context.Context}.
    return previous.withValue(OTEL_SCOPE, scope);
      ContextKey.named("grpc-context-over-otel");

      otelContext = io.opentelemetry.context.Context.current();
    }
 * A Context.Storage implementation that attaches io.grpc.context to OpenTelemetry's context and
  public Context current() {
import io.opentelemetry.context.ContextKey;

import java.util.logging.Logger;
import java.util.logging.Level;
      grpcCurrent = Context.ROOT;

}
  }
 *
 * you may not use this file except in compliance with the License.
 * limitations under the License.
 * See the License for the specific language governing permissions and
  public void detach(Context toDetach, Context toRestore) {
    io.grpc.Context previous = current();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
 * You may obtain a copy of the License at
  private static final Context.Key<Scope> OTEL_SCOPE = Context.key("otel-scope");
  }
      OpenTelemetryContextStorage.class.getName());
      logger.log(
package io.grpc.override;
final class OpenTelemetryContextStorage extends Context.Storage {

import io.opentelemetry.context.Scope;
    Scope scope = OTEL_SCOPE.get(toRestore);
 */

 * distributed under the License is distributed on an "AS IS" BASIS,
 */
  @SuppressWarnings("MustBeClosedChecker")
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
    io.opentelemetry.context.Context otelContext = OTEL_CONTEXT_OVER_GRPC.get(toAttach);
          Level.SEVERE, "Detaching context which was not attached.");
  @Override
 *
    return grpcCurrent.withValue(OTEL_CONTEXT_OVER_GRPC, otelCurrent);
 * Copyright 2024 The gRPC Authors
    if (otelContext == null) {
    if (grpcCurrent == null) {
 * io.opentelemetry.context is also saved in the io.grpc.context.
  }
    io.grpc.Context grpcCurrent = otelCurrent.get(GRPC_CONTEXT_OVER_OTEL);
import io.grpc.Context;
  private static final ContextKey<io.grpc.Context> GRPC_CONTEXT_OVER_OTEL =
