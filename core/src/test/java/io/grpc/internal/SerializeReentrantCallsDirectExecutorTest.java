
          @Override
      @Override
  SerializeReentrantCallsDirectExecutor executor;
 * Copyright 2015 The gRPC Authors

import java.util.ArrayList;
    final AtomicInteger callsExecuted = new AtomicInteger();
    });
        executes.add(1);

    final AtomicBoolean executed2 = new AtomicBoolean();

  }
    assertTrue(executed1.get());
        callsExecuted.incrementAndGet();
 * limitations under the License.
}
import java.util.List;
      @Override
import static org.junit.Assert.assertEquals;
 * you may not use this file except in compliance with the License.
    executor.execute(new Runnable() {
    assertEquals(asList(1,2), executes);
 * distributed under the License is distributed on an "AS IS" BASIS,
import static java.util.Arrays.asList;
  }
  }
            executor.execute(new Runnable() {

        throw new RuntimeException("One");
    Thread.interrupted();
import org.junit.Test;
          }
        callsExecuted.incrementAndGet();
    executor.execute(new Runnable() {
import org.junit.Before;
  @Test
          public void run() {

    executor = new SerializeReentrantCallsDirectExecutor();
    });
 *
                callOrder.add(4);
import org.junit.runner.RunWith;
        });
    });
                callOrder.add(3);
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
            executed2.set(true);
    });
import java.util.concurrent.atomic.AtomicInteger;
      @Override
@RunWith(JUnit4.class)
  public void setup() {
  public void executeCanBeRepeated() {
    assertEquals(asList(1, 2, 3, 4), callOrder);
            executed1.set(true);
import static org.junit.Assert.assertTrue;
          public void run() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }

          @Override
    executor.execute(new Runnable() {

import org.junit.runners.JUnit4;
          @Override
      public void run() {
          }
import java.util.concurrent.atomic.AtomicBoolean;
          public void run() {
package io.grpc.internal;
 * Unless required by applicable law or agreed to in writing, software
  @Before
    executor.execute(new Runnable() {
      }

  }

    executor.execute(new Runnable() {
  public void interruptDoesNotAffectExecution() {
    // clear interrupted flag
    final AtomicBoolean executed1 = new AtomicBoolean();
    executor.execute(new Runnable() {

        executor.execute(new Runnable() {
          }
      @Override
  @Test
      public void run() {
 *
      @Override
              @Override public void run() {
        Thread.currentThread().interrupt();
        });
    Thread.currentThread().interrupt();
  @Test(expected = NullPointerException.class)
      public void run() {
      }
/*

    executor.execute(null);
        });

  }
 * You may obtain a copy of the License at

    });
 * See the License for the specific language governing permissions and
            throw new RuntimeException("Two");


    });
    assertTrue(executed2.get());
        executes.add(2);
              }
            });
  }
            executor.execute(new Runnable() {
 */


            callOrder.add(2);
  public void executingNullShouldFail() {
      @Override
            });
        executor.execute(new Runnable() {
              @Override public void run() {
        executor.execute(new Runnable() {
    final List<Integer> callOrder = new ArrayList<>(4);
              }
      }

        callOrder.add(1);
      public void run() {
  @Test public void reentrantCallsShouldBeSerialized() {
  @Test

 * Licensed under the Apache License, Version 2.0 (the "License");
      public void run() {
      }
 *
public class SerializeReentrantCallsDirectExecutorTest {

      public void run() {
  public void exceptionShouldNotCancelQueuedTasks() {
    final List<Integer> executes = new ArrayList<>();
