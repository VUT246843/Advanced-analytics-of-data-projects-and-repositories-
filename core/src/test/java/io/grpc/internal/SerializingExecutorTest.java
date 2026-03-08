        testExecutor.setExecutor(singleExecutor);
    Executor executor;

    });
    assertThat(runs).isEqualTo(Arrays.asList(1, -2));
  public void firstExecuteThrows() {
  public void testFirstRunnableThrows() {
import com.google.common.util.concurrent.MoreExecutors;
    assertEquals(Arrays.asList(1, 2, 3), runs);
    assertEquals(Arrays.asList(1), runs);
    executor.execute(new AddToRuns(3));
    testExecutor.execute(new Runnable() {
  public void notSwitch() {
    final RuntimeException ex = new RuntimeException();
  }
      public void execute(Runnable command) {
    });
      }
      @Override
  @Test
  }
    singleExecutor.drain();
    executor.execute(new AddToRuns(2));
    // Ensure that the runnable enqueued was actually removed on the failed execute above.
  public void switchable() {
  }
    executor.execute(new AddToRuns(2));
        if (runCount == 1) {
      this.val = val;
    private final int val;
    assertEquals(Arrays.asList(1, 2, 3), runs);
  }
      @Override

  @Test
    executor.execute(new AddToRuns(3));
    final RuntimeException ex = new RuntimeException();
  public void serial() {
        throw ex;
import java.util.List;
      public void run() {

 * limitations under the License.
    });
        command.run();
      @Override
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
    assertEquals(Arrays.asList(1), runs);

    executor.execute(new AddToRuns(2));
        throw ex;
    singleExecutor.drain();
    try {
    executor.execute(new AddToRuns(-2));
      public void execute(Runnable r) {
    assertEquals(Collections.<Integer>emptyList(), runs);
 *
    public void drain() {
 *

        r.run();
  }
    ForwardingExecutor forwardingExecutor = new ForwardingExecutor(new Executor() {
    }
        runCount++;
  @Test
        throw ex;
    singleExecutor.drain();

  @Test
    assertEquals(Collections.<Integer>emptyList(), runs);
      }
    });
  public void reentrant() {

      public void run() {
      }

    public void execute(Runnable r) {
    }
    executor.execute(new AddToRuns(2));
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  private static class SingleExecutor implements Executor {
    executor.execute(new AddToRuns(1));
import org.junit.runner.RunWith;
  public void direct() {

 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test

      public void run() {
}
    executor.execute(new Runnable() {
    class CoyExecutor implements Executor {
    executor = new SerializingExecutor(MoreExecutors.directExecutor());
    assertEquals(Arrays.asList(2, 3), runs);
    }
      }
 * Licensed under the Apache License, Version 2.0 (the "License");

        runs.add(1);

      public void run() {
        executor.execute(new AddToRuns(2));
    assertThat(runs).containsExactly(2);
    final SerializingExecutor testExecutor =
    }
    @Override
 */
    executor.execute(new AddToRuns(2));
    @Override
    executor.execute(new AddToRuns(3));
    try {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    assertEquals(Arrays.asList(1, 2, 3), runs);
  public void lastRunnableThrows() {
        runs.add(1);
    assertThat(runs).isEqualTo(Collections.emptyList());
  }
public class SerializingExecutorTest {
    executor.execute(new Runnable() {


  private class AddToRuns implements Runnable {
    executor.execute(new AddToRuns(2));
    executor.execute(new Runnable() {
    assertEquals(Arrays.asList(1, 2), runs);
/*
  public void parallel() {
      fail();
      }
    });
    private Runnable runnable;
    assertThat(runs).isEqualTo(Arrays.asList(1, -2));
    @Override
      @Override

 * See the License for the specific language governing permissions and
        runnable = null;
    public AddToRuns(int val) {
  public void resumable() {
    singleExecutor.drain();
    singleExecutor.drain();
    assertThat(runs).isEqualTo(Arrays.asList(1));
    executor.execute(new AddToRuns(2));
    executor.execute(new Runnable() {
import java.util.concurrent.Executor;

@RunWith(JUnit4.class)
    public void execute(Runnable r) {
    }
    // Scheduling more still works

    } catch (RuntimeException expected) {
      fail("expected exception");
    }
  }
    executor.execute(new AddToRuns(1));
      executor.execute(new AddToRuns(1));
  @Test
        executor.execute(new AddToRuns(3));
    assertEquals(Arrays.asList(1, 2, 3), runs);
    assertEquals(Arrays.asList(1), runs);
        runs.add(1);
 * Copyright 2017 The gRPC Authors
import java.util.Collections;
import static org.junit.Assert.fail;
    executor.execute(new AddToRuns(4));
    }
      if (runnable != null) {
    assertEquals(Arrays.asList(1, 2, 3), runs);
      @Override
      @Override
      }
            new SerializingExecutor(MoreExecutors.directExecutor());
 * you may not use this file except in compliance with the License.
      this.executor = executor;
    executor.execute(new AddToRuns(2));
    singleExecutor.drain();

package io.grpc.internal;

    } catch (RuntimeException e) {
 *
        fail("Already have runnable scheduled");

        executor.setExecutor(singleExecutor);
    executor.execute(new AddToRuns(3));
      executor.execute(new AddToRuns(1));
      int runCount;
import static org.junit.Assert.assertEquals;
import org.junit.Test;
  }
  private List<Integer> runs = new ArrayList<>();
      if (runnable != null) {
import static com.google.common.truth.Truth.assertThat;
    assertEquals(Arrays.asList(1, 2), runs);
    assertEquals(Collections.<Integer>emptyList(), runs);
      assertSame(ex, e);
    executor.execute(new Runnable() {

    forwardingExecutor.executor = singleExecutor;
    assertEquals(Arrays.asList(1, 2), runs);
  private static class ForwardingExecutor implements Executor {
        Runnable r = runnable;
        runs.add(3);
    singleExecutor.drain();
          throw new RuntimeException();

  @Test
      @Override
import java.util.ArrayList;
      public void run() {
    executor.execute(new AddToRuns(3));
      runs.add(val);
  @Test
  @Test
    singleExecutor.drain();
  }
        runs.add(1);
    testExecutor.execute(new AddToRuns(-2));
        runs.add(1);


    executor = new SerializingExecutor(forwardingExecutor);
    assertEquals(Collections.<Integer>emptyList(), runs);
      runnable = r;
      public void run() {

    executor.execute(new AddToRuns(1));
    });
      }
    assertEquals(Arrays.asList(1, 2, 3), runs);
    }
        }


    });

  }

      }

    singleExecutor.drain();
    public ForwardingExecutor(Executor executor) {
  }
    assertEquals(Arrays.asList(1, 2, 3), runs);

import static org.junit.Assert.assertSame;
    public void run() {
  }
    assertEquals(Arrays.asList(1, 2, 3, 4), runs);
import java.util.Arrays;
      @Override
  @Test
    executor = new SerializingExecutor(MoreExecutors.directExecutor());
    executor.execute(new AddToRuns(1));
  private SingleExecutor singleExecutor = new SingleExecutor();

    executor = new SerializingExecutor(new CoyExecutor());

    singleExecutor.drain();
  private SerializingExecutor executor = new SerializingExecutor(singleExecutor);

      }
    }
      executor.execute(r);
    final RuntimeException ex = new RuntimeException();
      }
 * You may obtain a copy of the License at
  public void testDirectReentrant() {
