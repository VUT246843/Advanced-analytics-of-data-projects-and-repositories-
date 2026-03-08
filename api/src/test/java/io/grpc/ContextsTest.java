    assertSame(origContext, Context.current());
      fail("Expected exception");
import java.util.concurrent.ScheduledFuture;
    final ServerCall.Listener<Object> listener = new ServerCall.Listener<Object>() {

    }
    assertSame(origContext, Context.current());

    }
        methodCalls.add(4);
import static io.grpc.Contexts.statusFromCancelled;
 * you may not use this file except in compliance with the License.
      interceptCall(uniqueContext, call, headers, new ServerCallHandler<Object, Object>() {
  @Test
      fail("Exception expected");
 */
import static org.junit.Assert.assertSame;
    Context.CancellableContext cancellableContext = Context.current()
    assertEquals(Status.Code.DEADLINE_EXCEEDED, status.getCode());
  }
    final TimeUnit expectedUnit = TimeUnit.SECONDS;
    assertSame(origContext, Context.current());
    assertSame(e, status.getCause());
    try {
      @Override public void onReady() {
    executorService.command.run();

        throw new RuntimeException();
    Exception e = Status.UNKNOWN.asException();


 *
      fail("Exception expected");
    try {
  /** This is a whitebox test, to verify a special case of the implementation. */
import org.junit.Test;
    try {
      @Override public void onHalfClose() {
        @Override

        throw new RuntimeException();
        return super.schedule(command, delay, unit);
      @Override public void onReady() {

        methodCalls.add(5);
  }
    class MockScheduledExecutorService extends ForwardingScheduledExecutorService {
        assertSame(message, messageIn);
        methodCalls.add(2);

  @Test
        });
    assertNotNull(status);
    Status status = statusFromCancelled(cancellableContext);

          @Override
 *
  public void interceptCall_restoresIfNextThrows() {


  private Context uniqueContext = Context.ROOT.withValue(contextKey, new Object());
      }
          public ServerCall.Listener<Object> startCall(
    assertEquals(Status.Code.CANCELLED, status.getCode());
      @Override public void onMessage(Object messageIn) {
    assertEquals("foo bar", status.getDescription());
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
  @Test
    assertTrue(cancellableContext.isCancelled());
    wrapped.onReady();
      }
      }
      assertEquals("context must not be null", npe.getMessage());
        assertSame(uniqueContext, Context.current());
 */
      }
    assertNotNull(status);
  public void statusFromCancelled_returnCancelledIfCauseIsNull() {
import static org.junit.Assert.assertEquals;
    ServerCall.Listener<Object> wrapped = interceptCall(uniqueContext, call, headers,
import java.util.concurrent.TimeoutException;
        new ServerCallHandler<Object, Object>() {
 * Copyright 2016 The gRPC Authors
import java.util.concurrent.ScheduledExecutorService;
      fail("NPE expected");
    wrapped.onCancel();
    };
      fail("Exception expected");
 * Tests for {@link Contexts}.
    };
  }
    final long expectedDelay = 100;

  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
import static io.grpc.Contexts.interceptCall;
      @Override public void onComplete() {
      Runnable command;
  public void statusFromCancelled_shouldThrowIfCtxIsNull() {
    assertSame(origContext, Context.current());
import static org.junit.Assert.assertNull;
    Status status = statusFromCancelled(cancellableContext);
      wrapped.onCancel();
    Status status = statusFromCancelled(cancellableContext);
        }
package io.grpc;
/**
            assertSame(ContextsTest.this.headers, headers);
import static org.junit.Assert.fail;
    wrapped.onMessage(message);
    assertEquals(Arrays.asList(1, 2, 3, 4, 5), methodCalls);
        this.command = command;
        throw new RuntimeException();
  }

/*
 *
  @Test

    final List<Integer> methodCalls = new ArrayList<>();
    final ServerCall.Listener<Object> listener = new ServerCall.Listener<Object>() {

import static com.google.common.truth.Truth.assertThat;
        assertSame(uniqueContext, Context.current());

    try {
    } catch (RuntimeException expected) {
    assertNotNull(status);
  }
    Status status = statusFromCancelled(cancellableContext);
          public ServerCall.Listener<Object> startCall(
          fail("Delay larger than expected: " + delay + " " + unit);
  public void statusFromCancelled_returnNullIfCtxNotCancelled() {


    } catch (RuntimeException expected) {
  public void interceptCall_restoresIfListenerThrows() {
    Status status = statusFromCancelled(cancellableContext);
  }
    try {
      @Override public void onMessage(Object messageIn) {
    assertNotNull(status);

      wrapped.onComplete();
  @SuppressWarnings("unchecked")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
  public void statusFromCancelled_shouldReturnStatusWithCauseAttached() {
import java.util.Arrays;
    cancellableContext.cancel(t);
      @Override public void onComplete() {
    } catch (RuntimeException expected) {
    assertEquals(Status.Code.DEADLINE_EXCEEDED, status.getCode());
    ServerCall.Listener<Object> wrapped = interceptCall(uniqueContext, call, headers,
      private ScheduledExecutorService delegate = TestingExecutors.noOpScheduledExecutor();
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
    Context context = Context.current();
        .withDeadlineAfter(expectedDelay, expectedUnit, executorService);
      }
            ServerCall<Object, Object> call, Metadata headers) {
    try {
import org.junit.runner.RunWith;
 * limitations under the License.
  public void statusFromCancelled_TimeoutExceptionShouldMapToDeadlineExceeded() {
    }
          throw new RuntimeException();
    assertFalse(context.isCancelled());
  }
    Context.CancellableContext cancellableContext = Context.current().withCancellation();
  private Metadata headers = new Metadata();
import static org.junit.Assert.assertNotNull;
      @Override public ScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit) {
 * Licensed under the Apache License, Version 2.0 (the "License");

public class ContextsTest {
        throw new RuntimeException();
      @Override public void onHalfClose() {
        assertSame(uniqueContext, Context.current());
  }
    assertTrue(cancellableContext.isCancelled());

        });
      statusFromCancelled(null);
        methodCalls.add(3);
    } catch (RuntimeException expected) {
    }
import java.util.List;
import static org.junit.Assert.assertFalse;
    Context origContext = Context.current();
}
    cancellableContext.cancel(null);
          }
        if (delay > unit.convert(expectedDelay, expectedUnit)) {
    cancellableContext.cancel(Status.DEADLINE_EXCEEDED.withDescription("foo bar").asException());
    final Object message = new Object();
  @Test
              ServerCall<Object, Object> call, Metadata headers) {

        new ServerCallHandler<Object, Object>() {

    assertEquals(Status.Code.UNKNOWN, status.getCode());
    } catch (RuntimeException expected) {
    wrapped.onHalfClose();
            assertSame(uniqueContext, Context.current());
      }
    cancellableContext.cancel(e);
      });
        throw new RuntimeException();
  public void interceptCall_basic() {
    Context origContext = Context.current();
  @Test

        return delegate;
 * Unless required by applicable law or agreed to in writing, software
    assertSame(t, status.getCause());
      }
      fail("Exception expected");
import com.google.common.util.concurrent.testing.TestingExecutors;
  }
    Context.CancellableContext cancellableContext = Context.current().withCancellation();
  @Test
      @Override public ScheduledExecutorService delegate() {
        assertSame(uniqueContext, Context.current());

        public ServerCall.Listener<Object> startCall(
          @Override
  /** For use in comparing context by reference. */
            return listener;
    } catch (NullPointerException npe) {

      }
 * See the License for the specific language governing permissions and
  }
    assertEquals("context timed out", status.getDescription());
 *     http://www.apache.org/licenses/LICENSE-2.0
            return listener;
        }
      }
  public void statusFromCancelled_returnStatusAsSetOnCtx() {
              ServerCall<Object, Object> call, Metadata headers) {
      }
      wrapped.onMessage(new Object());
import static org.junit.Assert.assertTrue;

  private ServerCall<Object, Object> call = new NoopServerCall<>();
    Context.CancellableContext cancellableContext = Context.current().withCancellation();
        methodCalls.add(1);
    }
        assertSame(uniqueContext, Context.current());
    Context origContext = Context.current();

    Context.CancellableContext cancellableContext = Context.current().withCancellation();
      wrapped.onHalfClose();
    assertEquals(Status.Code.CANCELLED, status.getCode());

 * You may obtain a copy of the License at
      wrapped.onReady();
    }
      }
    wrapped.onComplete();
    try {
      @Override public void onCancel() {
    }
      fail("Exception expected");
    assertNull(statusFromCancelled(context));
  private static Context.Key<Object> contextKey = Context.key("key");
    assertThat(cancellableContext.cancellationCause()).isInstanceOf(TimeoutException.class);
    assertNotNull(status);

    Throwable t = new Throwable();
@RunWith(JUnit4.class)
    }
    } catch (RuntimeException expected) {
      @Override public void onCancel() {
            assertSame(ContextsTest.this.call, call);
  public void statusFromCancelled_StatusUnknownShouldWork() {
      }
  @Test
import org.junit.runners.JUnit4;
    assertTrue(cancellableContext.isCancelled());
          }
