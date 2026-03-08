          callbackRuns.add("callback1");
  public void multipleCallbacks() {
  @Test
        @Override
    assertEquals(2, callbackRuns.size());
          callbackRuns.add("callback2");
        public void run() {
  }

    assertEquals(TRANSIENT_FAILURE, state.getState());
    Runnable callback = new Runnable() {
  }
    assertEquals(0, executor.numPendingTasks());
      }, executor.getScheduledExecutorService(), IDLE);
    assertEquals(0, sink.size());
    assertEquals(0, executor.numPendingTasks());
 * Copyright 2016 The gRPC Authors
    assertEquals(CONNECTING, sink.poll());
    assertEquals(1, executor.runDueTasks());
      };
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final FakeClock executor = new FakeClock();
  public void shutdownThenReady() {
    assertEquals(0, executor.numPendingTasks());
    // Second transition doesn't trigger the callback
  }
    assertEquals(1, sink.size());
  @Test
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
      }, executor.getScheduledExecutorService(), CONNECTING);
  @Test
    state.notifyWhenStateChanged(newRecursiveCallback(MoreExecutors.directExecutor()),
        }
import static io.grpc.ConnectivityState.CONNECTING;
 */
    assertEquals(1, executor.runDueTasks());
          sink.add(state.getState());
    state.gotoState(CONNECTING);

          sink.add(state.getState());
import io.grpc.ConnectivityState;

    state.gotoState(CONNECTING);

import static io.grpc.ConnectivityState.SHUTDOWN;
        }
    assertEquals(IDLE, sink.poll());
 *
import com.google.common.util.concurrent.MoreExecutors;
/*
 * limitations under the License.
  }
@RunWith(JUnit4.class)
import static io.grpc.ConnectivityState.READY;
    state.gotoState(TRANSIENT_FAILURE);

        executor.getScheduledExecutorService(), state.getState());
  private final ConnectivityStateManager state = new ConnectivityStateManager();
    assertEquals(1, executor.runDueTasks());
 *
public class ConnectivityStateManagerTest {
        @Override
    state.notifyWhenStateChanged(callback, executor.getScheduledExecutorService(), IDLE);
import org.junit.Test;
  @Test
    assertEquals(SHUTDOWN, state.getState());
    // It will see the second state
      }, executor.getScheduledExecutorService(), IDLE);
          sink.add(state.getState());
  }
  private final LinkedList<ConnectivityState> sink = new LinkedList<>();

    assertEquals(1, sink.size());
    assertEquals(1, sink.size());
    assertEquals(1, executor.runDueTasks());
import java.util.LinkedList;
          sink.add(state.getState());

        @Override
    // callback3 is run immediately because the source state is already different from the current

 *

    state.gotoState(TRANSIENT_FAILURE);
        }

        sink.add(state.getState());
      @Override

    assertEquals(IDLE, sink.poll());
    assertEquals(1, executor.runDueTasks());

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(1, callbackRuns.size());
    assertEquals(0, executor.numPendingTasks());
  @Test
    assertEquals(2, sink.size());
    assertEquals("callback2", callbackRuns.poll());
    // Make sure the callback is run in the executor
    state.gotoState(CONNECTING);
 * You may obtain a copy of the License at
    assertEquals(0, executor.numPendingTasks());
    assertEquals(0, executor.numPendingTasks());
    // Register another callback
      }, executor.getScheduledExecutorService(), READY);

        public void run() {
      }
    state.gotoState(READY);
    state.notifyWhenStateChanged(new Runnable() {
    assertEquals(SHUTDOWN, state.getState());
    state.notifyWhenStateChanged(newRecursiveCallback(executor.getScheduledExecutorService()),
    assertEquals(CONNECTING, state.getState());
        @Override
 */
package io.grpc.internal;

    state.notifyWhenStateChanged(new Runnable() {
    assertEquals(CONNECTING, sink.poll());

  @Test

    // Now change the state.
 * you may not use this file except in compliance with the License.
    assertEquals(1, sink.size());
  }
    assertEquals(CONNECTING, state.getState());
    state.gotoState(SHUTDOWN);

    assertEquals(CONNECTING, sink.poll());

    // state.

    assertEquals(CONNECTING, sink.poll());
  }
    state.gotoState(READY);
    assertEquals(1, sink.size());
    assertEquals(CONNECTING, state.getState());
    assertEquals(0, sink.size());
          sink.add(state.getState());

    assertEquals(0, sink.size());
        state.notifyWhenStateChanged(newRecursiveCallback(executor), executor, state.getState());
    state.gotoState(IDLE);
  public void callbackOnlyCalledOnTransition() {
    assertEquals(CONNECTING, sink.poll());

    state.gotoState(CONNECTING);
/**
    assertEquals("callback1", callbackRuns.poll());
  public void registerCallbackBeforeStateChanged() {
  private Runnable newRecursiveCallback(final Executor executor) {
 * Unit tests for {@link ConnectivityStateManager}.
import org.junit.runners.JUnit4;


    assertEquals(READY, sink.poll());
    state.gotoState(READY);
  public void registerCallbackAfterStateChanged() {

    state.notifyWhenStateChanged(new Runnable() {
        callback, executor.getScheduledExecutorService(), TRANSIENT_FAILURE);
  }
          sink.add(state.getState());
    assertEquals(0, executor.numPendingTasks());
}
    final LinkedList<String> callbackRuns = new LinkedList<>();
import java.util.concurrent.Executor;
    };
    state.gotoState(CONNECTING);
      }, executor.getScheduledExecutorService(), IDLE);
 * Licensed under the Apache License, Version 2.0 (the "License");
        @Override
    assertEquals(CONNECTING, sink.poll());
    assertEquals(1, sink.size());
    assertEquals(1, executor.runDueTasks());
    state.notifyWhenStateChanged(new Runnable() {
    assertEquals("callback3", callbackRuns.poll());
      }, executor.getScheduledExecutorService(), IDLE);
        public void run() {

    assertEquals(READY, sink.poll());
        MoreExecutors.directExecutor(), state.getState());
    // Callback loses the race with the second stage change
 * Unless required by applicable law or agreed to in writing, software
    assertEquals(TRANSIENT_FAILURE, sink.poll());
        public void run() {

    assertEquals(1, sink.size());
    assertEquals(0, executor.numPendingTasks());
    state.notifyWhenStateChanged(
  public void registerCallbackFromCallbackDirectExecutor() {
  public void registerCallbackFromCallback() {
    state.notifyWhenStateChanged(new Runnable() {
    state.gotoState(TRANSIENT_FAILURE);

  @Test
    state.gotoState(CONNECTING);
        }
    assertEquals(2, executor.runDueTasks());
import static io.grpc.ConnectivityState.IDLE;
    // Make sure the callback is run in the executor
        @Override
        @Override
        }
    state.gotoState(IDLE);
    // First transition triggers the callback
        }
    assertEquals(1, executor.runDueTasks());

 * distributed under the License is distributed on an "AS IS" BASIS,
          sink.add(state.getState());

import static org.junit.Assert.assertEquals;
      public void run() {
    state.notifyWhenStateChanged(new Runnable() {

import org.junit.runner.RunWith;
 * See the License for the specific language governing permissions and
        public void run() {
    assertEquals(0, sink.size());
  }
    assertEquals(0, executor.numPendingTasks());
        public void run() {
    state.gotoState(READY);
    assertEquals(0, executor.numPendingTasks());
    assertEquals(1, sink.size());
        public void run() {
        }
    return new Runnable() {

    state.gotoState(CONNECTING);
  @Test
          callbackRuns.add("callback3");
  public void noCallback() {
    assertEquals(1, sink.size());
  public void callbacksAreOneShot() {
  }
  @Test
