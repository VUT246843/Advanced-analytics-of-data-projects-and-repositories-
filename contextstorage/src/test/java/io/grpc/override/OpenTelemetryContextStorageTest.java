        io.grpc.Context grpcContext2 = io.grpc.Context.current().withValue(username, "frank");
public class OpenTelemetryContextStorageTest {
        }
  }
      new Thread(
import io.opentelemetry.context.ContextKey;
    Context otelContext = Context.current().with(password, "valentine");
 *
  private final ContextKey<String> password = ContextKey.named("password");
    try {
    }
    Assert.assertEquals(spanPropagated.get(5, TimeUnit.SECONDS), parentSpan);
          spanPropagated.set(Span.fromContext(io.opentelemetry.context.Context.current()));
          grpcContext.detach(previous);
    Assert.assertEquals(grpcContextPropagated.get(5, TimeUnit.SECONDS), "jeff");
    }).start();
package io.grpc.override;
    new Thread(new Runnable() {
        try {
    final SettableFuture<Span> spanPropagated = SettableFuture.create();
      @Override
  private Tracer tracerRule = openTelemetryRule.getOpenTelemetry().getTracer(
 * Copyright 2024 The gRPC Authors
      grpcContext.detach(previous);
    final SettableFuture<String> grpcContextDetached = SettableFuture.create();
 *
import io.opentelemetry.context.Context;
    final SettableFuture<String> grpcContextPropagated = SettableFuture.create();
import static org.junit.Assert.assertEquals;
 * You may obtain a copy of the License at
    final AtomicReference<String> otelPropagation = new AtomicReference<>();

        io.grpc.Context previous = grpcContext.attach();
            try (Scope scope = original.makeCurrent()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    Assert.assertEquals(spanDetached.get(5, TimeUnit.SECONDS), Span.getInvalid());
        } finally {

          spanDetached.set(Span.fromContext(io.opentelemetry.context.Context.current()));

  }
import io.opentelemetry.context.Scope;
    io.grpc.Context previous = grpcContext.attach();

  private final io.grpc.Context.Key<String> username = io.grpc.Context.key("username");
    }
  @Test

  public void otelContextPropagation() throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.opentelemetry.api.trace.Span;
    io.grpc.Context previous = grpcContext.attach();
/*
      grpcContext.detach(previous);
import org.junit.Rule;
          grpcContext2.detach(previous2);
import org.junit.Assert;
    } finally {
import org.junit.runners.JUnit4;
        }
 * See the License for the specific language governing permissions and
      try (Scope scope = otelContext.makeCurrent()) {
    } finally {
          () -> {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      assertEquals(username.get(io.grpc.Context.current()), "jeff");

import static org.junit.Assert.assertNull;
  @Test
 *
  }
          assertEquals(username.get(io.grpc.Context.current()), "frank");
    io.grpc.Context previous = grpcContext.attach();
 * you may not use this file except in compliance with the License.
            }
  @Rule
    try {
          }
    Assert.assertNull(Context.current().get(password));
    io.grpc.Context grpcContext = io.grpc.Context.current().withValue(username, "jeff");
        Assert.assertEquals(Context.current().get(password), "valentine");
  public void grpcContextPropagation() throws Exception {
        assertNull(username.get(io.grpc.Context.current()));
              grpcPropagated.set(username.get(io.grpc.Context.current()));
    final SettableFuture<String> grpcPropagated = SettableFuture.create();
        io.grpc.Context previous2 = grpcContext2.attach();
    Assert.assertNull(username.get(io.grpc.Context.current()));
import org.junit.runner.RunWith;
    try {
    } finally {
      "context-storage-test");
    Assert.assertEquals(grpcPropagated.get(5, TimeUnit.SECONDS), "jeff");
    Assert.assertNull(Context.current().get(password));
    io.grpc.Context grpcContext;
    }
      }
      assertEquals(username.get(io.grpc.Context.current()), "jeff");
import io.opentelemetry.sdk.testing.junit4.OpenTelemetryRule;
          Assert.assertEquals(Context.current().get(password), "valentine");
    Assert.assertNull(username.get(io.grpc.Context.current()));
    final Span parentSpan = tracerRule.spanBuilder("test-context").startSpan();
    final SettableFuture<Span> spanDetached = SettableFuture.create();
    Assert.assertEquals(otelPropagation.get(), "valentine");

    }

      grpcContext.detach(previous);
  @Test
    Assert.assertNull(grpcContextDetached.get(5, TimeUnit.SECONDS));
      }
import io.opentelemetry.api.trace.Tracer;
}

      previous.detach(grpcContext);
    Context original = Context.current().with(password, "valentine");
  public final OpenTelemetryRule openTelemetryRule = OpenTelemetryRule.create();
    io.grpc.Context grpcContext = io.grpc.Context.current().withValue(username, "jeff");
 * Unless required by applicable law or agreed to in writing, software
      public void run() {
    try (Scope scope = Context.current().with(parentSpan).makeCurrent()) {

import org.junit.Test;
 */
          grpcContextDetached.set(username.get(io.grpc.Context.current()));
import java.util.concurrent.TimeUnit;
        Assert.assertEquals(Context.current().get(password), "valentine");
        try {
import java.util.concurrent.atomic.AtomicReference;
      ).start();

import com.google.common.util.concurrent.SettableFuture;
          grpcContextPropagated.set(username.get(io.grpc.Context.current()));
      grpcContext = io.grpc.Context.current().withValue(username, "jeff");
        } finally {
        assertNull(username.get(io.grpc.Context.current()));
  @Test
  public void grpcContextDetachError() {
    io.grpc.Context grpcContext = io.grpc.Context.current().withValue(username, "jeff");
@RunWith(JUnit4.class)
              otelPropagation.set(Context.current().get(password));
  public void grpcOtelMix() {
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
