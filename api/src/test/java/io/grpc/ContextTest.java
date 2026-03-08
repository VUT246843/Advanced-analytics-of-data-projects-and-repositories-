    Object fav = new Object();
import static org.junit.Assert.assertTrue;
      @Override
    Context child = base.withCancellation();
    try {



    Context toRestore2 = Context.ROOT.attach();
    assertEquals(1, listener.observedContexts.size());
  }
    assertSame(base, observed);
    Context base = Context.current().withDeadline(Deadline.after(1, TimeUnit.SECONDS), scheduler);
  /**
        if (thrown != null) {
      public Object call() {

  /**

        @Override
  public void tearDown()  {

    assertSame("fish", FOOD.get());
    assertEquals("cat", PET.get());
    assertEquals("dog", PET.get());
      logger.addHandler(handler);
    assertNull(fork.cancellationCause());
    final Deadline sooner = Deadline.after(100, TimeUnit.MILLISECONDS);
  }
    Context grandChildOfCancel = childOfCancel.withValue(FOOD, "lasagna");
    assertSame(child, listenerNotifedContext);
  @SuppressWarnings("deprecation")

    assertFalse(base.cancel(null));
 * Copyright 2015 The gRPC Authors
    Class<?> lazyStorageClass = Class.forName("io.grpc.Context$LazyStorage");
        public void close() throws SecurityException {
    ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(1);
              }
  public void attachedCancellableContextCannotBeCastFromCurrent() {

    assertEquals("blue", COLOR.get());
    assertTrue(attached.isCancelled());
      base.addListener(cancellationListener, new Executor() {
        return null;
    assertFalse(base.isCancelled());
    public void run() {
    Context.CancellableContext parent = Context.current().withCancellation();
      assertEquals(Context.ROOT, Context.current());
  private static final Context.Key<String> PET = Context.key("pet");
import java.util.List;
    });
    assertNull(observed2.get());
      @Override
      fail("Excepted exception");
  private static final Context.Key<Object> FAVORITE = Context.key("favorite");

    assertNull(COLOR.get());
    Context.CancellableContext parent = Context.ROOT.withDeadline(deadline, scheduler);
    assertFalse(child.isCancelled());
      base.addListener(cancellationListener, new Executor() {
    assertTrue(context.isCancelled());
          assertFalse(later.isExpired());
    } finally {

    Handler logHandler = new Handler() {
      assertEquals(1, executor.getQueue().size());
        Future<String> workerThreadVal = scheduler
  public void valuesAndOverrides() {
          assertTrue(sooner.isExpired());
    try {
  @Test
    // Graceful version check. Run the test if the version undetermined.
  }
    Callable<Object> callable = new Callable<Object>() {
    assertFalse(fork.isCancelled());
import org.junit.Test;
    Context base = Context.current().withValues(PET, "dog", COLOR, "blue");
                  assertNotNull(toRestore);
  }

    Deadline sooner = Deadline.after(1, TimeUnit.HOURS);
    assertSame(t, attached.cancellationCause());
    deadlineLatch = new CountDownLatch(1);


      javaVersion = 0;
    Context.CancellableContext base = Context.current().withCancellation();


 *     http://www.apache.org/licenses/LICENSE-2.0
    queuedExecutor.runnables.remove().run();
      });
    assertSame(initial, base.attach());

    }
      assertSame(initial, Context.current());
    final AtomicBoolean childAfterParent = new AtomicBoolean();
      public SetContextCancellationListener(AtomicReference<Context> observed) {
  @Test
  @Test
    root.addListener(cancellationListener, MoreExecutors.directExecutor());
        assertNotNull(Context.ROOT);
    assertNull(blue.cancellableAncestor);
    assertSame(base, observed);
    @Override

        @Override
    assertSame(contextOfThisThread, Context.current());
    assertTrue(base.cancellationCause() instanceof TimeoutException);
    Context.CancellableContext base = Context.current().withCancellation();
  }
      private final List<Context> observedContexts;
        public void execute(Runnable runnable) {
        this.observed = observed;

      executor.execute(runner);
      Context ctx = Context.current();
  @Test
  @Test
          throw err;
        @Override
                } finally {
    assertSame(base, observed2.get());
    final SettableFuture<Context> contextOfNewThread = SettableFuture.create();
      @Override
      fail("Expected exception");
import java.util.concurrent.TimeUnit;
}
  public void initContextWithCustomClassLoaderWithCustomLogger() throws Exception {
   */
    assertNull(cancellable.cancellableAncestor);
    Executor executor = Context.currentContextExecutor(queuedExecutor);
  public void cancellableContext_closeCancelsWithNullCause() {
import java.util.concurrent.Executor;
      }
   * Similar to {@link #newThreadAttachContext()} but without giving the new thread a specific ctx.
    assertFalse(child.isCancelled());
    assertEquals("cheese", FOOD.get());
        if (parentCalled.get()) {
  @After
        @Override

    child.addListener(cancellationListener, MoreExecutors.directExecutor());
    } finally {
    } finally {
  public void cancellableAncestorTest() {
    assertEquals(withCancellation, cancellableAncestor(grandChild));
    assertSame(current, observed);
    final AtomicReference<Context> observed2 = new AtomicReference<>();
    };
    assertEquals(0, base.listenerCount());
      assertSame(err, loggedThrowable.get());
    assertSame(child, listener.observedContexts.get(0));

      public void flush() {}
    Context child = base.withValues(PET, "cat", FOOD, "cheese", FAVORITE, fav);
    Context toRestore = contextOfThisThread.attach();
 * Tests for {@link Context}.
  @Test
import java.util.Collections;
  @Test
      assertEquals(Context.ROOT, toRestore);
    child.addListener(cancellationListener, MoreExecutors.directExecutor());
    Context base = initial.withValue(PET, "dog");
          throw err;
            loggedThrowable.set(new RuntimeException("Too many exceptions", thrown));
 * See the License for the specific language governing permissions and

    assertEquals(withCancellation, cancellableAncestor(withCancellation));
    final AtomicReference<LogRecord> logRef = new AtomicReference<>();
      @Override
  @Test
    base.addListener(listener, MoreExecutors.directExecutor());
    childOfChild.addListener(listener, MoreExecutors.directExecutor());

    Context previous = base.attach();
 * distributed under the License is distributed on an "AS IS" BASIS,
    Context.CancellableContext cancellableContext =
    current.attach();
    final TestError err = new TestError();
import static org.junit.Assert.assertSame;
    final SetContextCancellationListener listener = new SetContextCancellationListener();
    base.addListener(new SetContextCancellationListener(observed2), MoreExecutors.directExecutor());
 * you may not use this file except in compliance with the License.
      public void cancelled(Context context) {
  @Test
  }
    base.attach();

      };
        assertEquals("blue", COLOR.get());
  /** Allows more precise catch blocks than plain Error to avoid catching AssertionError. */
  }
  public void defaultContext() throws Exception {
      });
  public void forkingContextDoesNotCarryDeadline() {
  public void cancellableAncestorIntegrationTest() {
                assertNotNull(initial);
import com.google.common.util.concurrent.SettableFuture;
    }
  @Test
  @Test
      }
import java.util.logging.Logger;
      // undo the changes
    modifiersField.setAccessible(true);

  @Before
      public void cancelled(Context context) {
    parent.call(new Callable<Object>() {
    assertSame(base, initial.attach());
    assertFalse(child.isCancelled());
  @Test
    }, MoreExecutors.directExecutor());
  private final Runnable runner = new Runnable() {
      base.cancel(null);
      storage.set(null, originalStorage);
   * when logging.
   */
    IllegalStateException cause = new IllegalStateException();
@SuppressWarnings("CheckReturnValue") // false-positive in test for current ver errorprone plugin
    Context initial = Context.current();
      }
    Handler handler = new Handler() {
  }

  public void cancellationDoesNotExpireDeadline() {

            });
      Context initial = Context.current();
import java.util.logging.Level;
    };
      }
    Throwable t = new Throwable();
    Context initial = Context.current();
          Context previous = ctx.attach();
import java.util.concurrent.TimeoutException;
    final AtomicReference<Context> observed3 = new AtomicReference<>();
    }

    modifiersField.set(storage, storageModifiers & ~Modifier.FINAL);
    Context.CancellableContext parent = Context.ROOT.withDeadline(later, scheduler);
              }

      public void close() {}
    assertSame(initial, Context.current());
  private Context observed;
  }
      assertEquals(0, executor.getQueue().size());
    scheduler.shutdown();
    double javaVersion;
/*
 * limitations under the License.
    assertSame(cancellable, grandChildOfCancel.cancellableAncestor);
  public void rootIsNotCancelled() {
        assertEquals("blue", COLOR.get());
  public void contextWithDeadlineHasDeadline() {
    Context current = Context.current().withValue(PET, "fish");
  }
    assertSame(child, listenerNotifedContext);
      }
    base.cancel(cause);


    assertTrue(childAfterParent.get());
        }
  public void nonCascadingCancellationDoesNotNotifyForked() {
  // to be visible only for testing. The deprecation is meant for users.
        final Context child = Context.current().withValue(COLOR, "red");
              public String call() {
            loggedThrowable.set(thrown);
    assertEquals(0, child.listenerCount());
    Context.CancellableContext cancellable = Context.current().withCancellation();

  }
import static org.hamcrest.core.IsInstanceOf.instanceOf;
    child.addListener(cancellationListener, MoreExecutors.directExecutor());
    Deadline later = Deadline.after(1, TimeUnit.DAYS);
    final AtomicReference<Throwable> loggedThrowable = new AtomicReference<>();
      storage.setAccessible(false);
  public void expiredDeadlineShouldCancelContextImmediately() {
      storage.set(null, new Context.Storage() {
  public void childContextListenerNotifiedAfterParentListener() {
          listenerNotifedContext = context;
    assertSame(attached, listenerNotifedContext);
    final Deadline later = Deadline.after(1, TimeUnit.MINUTES);
import java.util.concurrent.atomic.AtomicBoolean;

    Context childOfChild = base.withValue(PET, "lion");
    current.wrap(runner).run();
    assertEquals(1, base.listenerCount()); // child is now listening to base
      });
  public void typicalCancellableTryCatchFinallyHandling() {
      Handler handler = new Handler() {


    assertEquals(0, root.listenerCount());

    //   Until we have a good solution for setting a custom storage for testing purposes,
    // Should have values from base

    // TODO(sergiitk): JDK-8210522 changes the behaviour of Java reflection to filter out
    Context base = Context.current().withValue(PET, "cat");
  }
      @Override
    Context.CancellableContext parent = Context.ROOT.withDeadline(sooner, scheduler);


    assertSame(base, observed);
    child.detach(base);
      @Override
    Context child = parent.withValue(COLOR, "red");
import java.util.ArrayList;
      assertEquals(Context.ROOT, Context.current());
    assertEquals(1, queuedExecutor.runnables.size());
      }
      assertNotNull(logRef.get());
    assertTrue(child.isCancelled());
      assertEquals(Level.SEVERE, logRef.get().getLevel());
import com.google.common.util.concurrent.MoreExecutors;
    assertTrue(base.isCancelled());

    Context base = Context.current().withValue(COLOR, "blue");
  @Test
        Context.ROOT.withDeadlineAfter(1, TimeUnit.SECONDS, scheduler);
      final Error err2 = new Error();
  @Test

    assertSame(cause, child.cancellationCause());
    assertNotNull(base.cancellationCause());
    Throwable t = new Throwable();
  public void typicalTryFinallyHandling() {
    current.detach(Context.ROOT);
                return COLOR.get();
      public void flush() {
  }
      }
      private final AtomicReference<Context> observed;
import static org.junit.Assert.assertEquals;
    assertSame(current, Context.current());
        observedContexts.add(context);
        }

import java.util.concurrent.Executors;
import org.junit.runner.RunWith;
    assertNull(COLOR.get());
  @Test
        }
    assertFalse(parent.isCancelled());
      assertNotNull(observed2.get());
  @Test
import static org.junit.Assert.assertNull;
    assertTrue(fork.isCurrent());
      assertNotNull(logRef.get());
    assertSame(ret, base.wrap(callable).call());
  }
import java.util.concurrent.ScheduledThreadPoolExecutor;
    assertSame(cancellable, childOfCancel.cancellableAncestor);
    current.detach(Context.ROOT);
  }
    final AtomicReference<Context> observed1 = new AtomicReference<>();
  private static final Context.Key<Integer> LUCKY = Context.key("lucky");
                  assertEquals(initial, Context.current());
  }
      Context toRestore = blueContext.attach();
      throw new IllegalStateException("Argh");

                  child.detach(toRestore);
    assertNull(observed1.get());
        logRef.set(record);
import java.util.concurrent.Callable;
    assertSame(base, observed);
      loggedThrowable.set(null);

    assertNull(cancellableAncestor(c));
    parent.addListener(new Context.CancellationListener() {
    Context.CancellableContext base = Context.current().withCancellation();
@RunWith(JUnit4.class)
    Object fav = new Object();
  @Test

  @Test
      throw error.get();
    assertFalse(base.isCancelled());

      modifiersField.set(storage, storageModifiers | Modifier.FINAL);
import org.junit.Before;

      base.detachAndCancel(previous, null);

      base.detach(previous);
    // Root is not cancellable so we can't cascade from it
    final Object ret = new Object();
import java.util.concurrent.ScheduledExecutorService;
 * Unless required by applicable law or agreed to in writing, software
    assertTrue(child.isCancelled());
    assertSame(child.getDeadline(), sooner);
      assertSame(err2, loggedThrowable.get());
  @Test
    } catch (TestError ex) {
    assertTrue(base.isCancelled());
    } catch (TestError ex) {
        public void cancelled(Context context) {
      assertNotNull(observed1.get());
      final AtomicReference<Runnable> observed1 = new AtomicReference<>();
                  return COLOR.get();

    assertEquals("dog", PET.get());
    Context previous = base.attach();
    Deadline deadline = Deadline.after(1, TimeUnit.HOURS);
    //   security-sensitive fields in the java.lang.reflect.Field. This prohibits
  public void storageReturnsNullTest() throws Exception {
    assertFalse(parent.isCancelled());
    Context base = Context.current().withValues(PET, "dog", COLOR, "blue");
      public void flush() {
      }
      final AtomicReference<Runnable> observed2 = new AtomicReference<>();
    final CountDownLatch latch = new CountDownLatch(1);
 * You may obtain a copy of the License at
  }
        } catch (Exception e) {
    base.detach(Context.ROOT);
      javaVersion = Double.parseDouble(System.getProperty("java.specification.version", "0"));

      base.wrap(new Callable<Object>() {
    }

        classLoader.loadClass(LoadMeWithStaticTestingClassLoader.class.getName());
    base.detachAndCancel(initial, null);
    assertNull(fork.cancellableAncestor);
    Field modifiersField = Field.class.getDeclaredField("modifiers");
import java.util.concurrent.atomic.AtomicReference;
        public Object call() {
        try {
      blueContext.detach(toRestore);
    assertTrue(base.isCancelled());

    Context base = Context.current().withDeadline(Deadline.after(1, TimeUnit.SECONDS), scheduler);
        assertNull(logRef.get());
    assertTrue(context.isCancelled());
    assertTrue(child.isCancelled());
      logger.addHandler(handler);
      // final sanity check
    private final Queue<Runnable> runnables = new ArrayDeque<>();
    assertTrue(Modifier.isFinal(storage.getModifiers()));
    Context parent = Context.current().withValue(COLOR, "blue");
      }
  }
  private final Context.CancellationListener cancellationListener =
          return null;
import static org.junit.Assert.fail;
        public void run() {
  @Test
    assertSame(current, Context.current());
    assertSame(parent.getDeadline(), sooner);
      @Override
    assertTrue(deadlineLatch.await(2, TimeUnit.SECONDS));

    }

    child.addListener(cancellationListener, MoreExecutors.directExecutor());


    child.addListener(new Context.CancellationListener() {
    child.addListener(listener, MoreExecutors.directExecutor());
      logger.setLevel(Level.ALL);
          Context ctx = Context.current();
  private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    @Override
    assertSame(cause, child.cancellationCause());
        @Override
                try {
      assertEquals(0, executor.getQueue().size());
    assertFalse(base.isCurrent());
    assertTrue(base.isCancelled());
    assertSame(parent.getDeadline(), later);
    assertEquals("cat", PET.get());
  }
  public void absoluteDeadlineTriggersAndPropagates() throws Exception {
    assertEquals("lasagna", FOOD.get());
    assertFalse(base.isCancelled());


    Context.ROOT.detach(toRestore2);
    assertTrue("cancellation failed", latch.await(3, TimeUnit.SECONDS));
  }

    parent.cancel(null);

        observed.set(context);
    fork.detach(toRestore1);
    assertSame(base, observed3.get());
  @Test

        @Override
    final AtomicReference<Exception> error = new AtomicReference<>();
    child.addListener(new Context.CancellationListener() {
    assertEquals(0, child.listenerCount());
    Context fork = parent.fork();
          }
        }
  public void cancelReturnsFalseIfAlreadyCancelled() {
import org.junit.runners.JUnit4;
    Context.CancellableContext context = parent.withDeadlineAfter(0, TimeUnit.SECONDS, scheduler);
  public void rootHasNoDeadline() {
        @Override
    public void run() {
    assertNotNull(contextOfNewThread.get(5, TimeUnit.SECONDS));
    } finally {
  }
  public void cancellableContextCascadesFromCancellableParent() {
    }
    assertEquals("lasagna", FOOD.get());
    assertTrue(deadlineLatch.await(2, TimeUnit.SECONDS));
    assertTrue(cancellable.isCancelled());
    assertFalse(base.isCurrent());
    base.attach();
    }
    assertNotSame(base, Context.current());
  public void newThreadWithoutContext() throws Exception {
    public void execute(Runnable r) {

      ctx.fork();
      public Object call() throws Exception {
   * Ensure that newly created threads can attach/detach a context.
import java.lang.reflect.Modifier;
  @Test

    }
  }
  @Test
      }
    }, MoreExecutors.directExecutor());

      assertNull(observed1.get());
    assertEquals(0, fork.listenerCount());
              @Override
      // doAttach() returning null gets transformed into ROOT
    Context child = base.withValues(PET, "cat", FOOD, "cheese", FAVORITE, fav, LUCKY, 7);
  @Test

      logger.removeHandler(handler);
    fork.addListener(cancellationListener, MoreExecutors.directExecutor());
    assertEquals(Context.ROOT, Context.current());
    assertNull(COLOR.get());
    Context child = base.withValue(FOOD, "lasagna");
  public void cancellationCancelsScheduledTask() {
        Future<String> workerThreadVal = scheduler
        }

    assertEquals(1, queuedExecutor.runnables.size());
      }
      }

  }
import java.util.logging.Handler;
    Context.Storage originalStorage = (Context.Storage) o;

    attached.addListener(cancellationListener, MoreExecutors.directExecutor());
    base.cancel(t);
      for (int i = 0; i < Context.CONTEXT_DEPTH_WARN_THRESH ; i++) {
    Context.CancellableContext base = initial.withCancellation();
    Deadline deadline = Deadline.after(-10, TimeUnit.SECONDS);
    assertEquals(fav, FAVORITE.get());
  }
    Context child = base.withValues(PET, null, FOOD, "cheese");
    Context.CancellableContext child = parent.withDeadline(sooner, scheduler);
    assertSame(current, Context.current());
    Context current = Context.current().withValue(PET, "fish");
  public void innerDeadlineCompletesBeforeOuter() throws Exception {
      runnables.add(r);
  public void withValuesThree() {
      base.cancel(ise);
    assertTrue(child.isCancelled());
    assertTrue(parentCalled.get());
    assertNull(COLOR.get());
  @Test
    Context base = Context.current().withValue(PET, "cat");

import org.junit.After;
    Context c = Context.current();
    base.cancel(t);
    Context parent = Context.current().withValue(COLOR, "blue");
          error.set(e);
    assertTrue(base.cancel(new Throwable()));
    // Root is not cancellable so we can't cascade from it
    Context.CancellableContext base = Context.current().withCancellation();

 */
import java.util.ArrayDeque;
          throw err;
    Context child = base.withDeadline(Deadline.after(1, TimeUnit.SECONDS), scheduler);
      Logger logger = Logger.getLogger(Context.class.getName());
      new Context.CancellationListener() {
    Context root = Context.current();
import java.util.logging.LogRecord;
    assertSame(ret, current.wrap(callable).call());
    try {
        public Context current() {
    Context base = Context.current().withDeadline(Deadline.after(3, TimeUnit.SECONDS), scheduler);
        }
    assertFalse(child.isCancelled());
    assertTrue(child.cancellationCause() instanceof TimeoutException);

  @Test
          } else {
    assertSame(t, child.cancellationCause());

  }

  private CountDownLatch deadlineLatch = new CountDownLatch(1);
      }
    assertTrue(child.isCancelled());
    assertFalse(attached.isCancelled());
    Context child = base.withValue(PET, "tiger");
    assertFalse(base.isCancelled());
    assertNull(fork.getDeadline());
  public void exceptionOfExecutorDoesntThrow() {
    });
        assertNull(workerThreadVal.get());
/**
    assertTrue(deadlineLatch.await(4, TimeUnit.SECONDS));
            .submit(new Callable<String>() {
    new Thread(new Runnable() {

        }
  private static final Context.Key<String> FOOD = Context.keyWithDefault("food", "lasagna");
  @Test
              public String call() {
      @Override
    try {
  @Test
    assertSame(current, Context.current());
      }).start();
    Context fork = base.fork();
      public void publish(LogRecord record) {

    Context fork = Context.ROOT.fork();
    assertTrue(deadlineLatch.await(2, TimeUnit.SECONDS));
      Context.CancellableContext base
    cancellable.close();
    Context toRestore = child.attach();
        this.observedContexts = Collections.synchronizedList(new ArrayList<Context>());

    parent.cancel(null);
  @Test
  public void cascadingCancellationNotifiesChild() {
              @Override
    base.removeListener(listener);

      @Override
  public void cascadingCancellationWithoutListener() {


    class SetContextCancellationListener implements Context.CancellationListener {
          // noop
    assertSame(cause, base.cancellationCause());
          childAfterParent.set(true);
      public void cancelled(Context context) {

    assertSame(current, Context.current());
    Deadline deadline = Deadline.after(1, TimeUnit.HOURS);
  public void newThreadAttachContext() throws Exception {
    Context toRestore = base.attach();
    final AtomicBoolean parentCalled = new AtomicBoolean();
    assertSame(base.cancellationCause(), child.cancellationCause());
    context = parent.withDeadline(deadline, scheduler);
    assertSame(cancellable, cancellable2.cancellableAncestor);
import java.util.regex.Pattern;
  public void rootCanNeverHaveAListener() {
    base.addListener(cancellationListener, MoreExecutors.directExecutor());
      assertEquals(Level.SEVERE, logRef.get().getLevel());
    child.detach(toRestore);
  public void setUp() {
  }
  }
      }

  }
            getClass().getClassLoader(), Pattern.compile("io\\.grpc\\.[^.]+"));
    assertNotSame(contextOfThisThread, contextOfNewThread.get());
        }
  @Test
    try {
        logRef.set(record);
    base.wrap(runner).run();
        }
    assertSame(child, listenerNotifedContext);
import static io.grpc.Context.cancellableAncestor;
      public void publish(LogRecord record) {
          observed1.set(runnable);
      @Override
      public void publish(LogRecord record) {
    base.detach(toRestore);

          = Context.current().withDeadline(Deadline.after(1, TimeUnit.DAYS), executor);

    assertEquals(0, base.listenerCount());
    Context contextOfThisThread = Context.ROOT.withValue(PET, "dog");
        logger.removeHandler(handler);
    Context.CancellableContext base = Context.current().withCancellation();
    assertFalse(Context.ROOT.isCancelled());
  public void relativeDeadlineTriggersAndPropagates() throws Exception {
      Context.CancellableContext base = Context.current().withCancellation();
        ctx = ctx.fork();
  }
    assertSame(current, Context.current());
      assertTrue(base.isCurrent());
    assertTrue(Context.ROOT.isCurrent());


    child.addListener(cancellationListener, MoreExecutors.directExecutor());
  public void cancellableAncestorFork() {
import static org.junit.Assert.assertNotNull;
  private static final class TestError extends Error {}

    assertEquals(0, base.listenerCount());
    Context base = Context.current().withValue(PET, "cat");
    }
                Context initial = Context.current();
    } finally {
  }
        assertEquals("red", workerThreadVal.get());
      @Override
    assertTrue(base.isCancelled());
        public void publish(LogRecord record) {
        }
    Context base = Context.current();
  }
      public void cancelled(Context context) {
    try {
        @Override
      Context base = initial.withValue(PET, "dog");
  public void fixedContextExecutor() {
  @Test
  @Test
  @Test
  public void detachingNonCurrentLogsSevereMessage() {
    assertNotSame(initial, Context.current());
    assertFalse(Context.current() instanceof Context.CancellableContext);
    assertSame(child, listenerNotifedContext);
      public void close() throws SecurityException {
      }).run();

    Logger logger = Logger.getLogger(Context.class.getName());
    } finally {
      modifiersField.setAccessible(false);
        parentCalled.set(true);
    assertEquals("cheese", FOOD.get());
  // Context#isCurrent() and Context.CancellableContext#isCurrent() are intended
    Logger logger = Logger.getLogger(Context.class.getName());
 *
    base.cancel(null);
    assertTrue(base.cancellationCause() instanceof TimeoutException);
    // use reflection to forcibly change the storage object to a test object
    assertThat(context.cancellationCause(), instanceOf(TimeoutException.class));
    assertEquals(withCancellation, cancellableAncestor(child));

    base.addListener(new SetContextCancellationListener(observed3), MoreExecutors.directExecutor());
    Context child = base.withValue(FOOD, "lasagna");
    }
      @Override
      }
      assertSame(err, ex);
    }
    Context.CancellableContext base = Context.current().withCancellation();
      base.detach(initial);
    assertEquals(fav, FAVORITE.get());
    Context.CancellableContext withCancellation = c.withCancellation();
    int storageModifiers = modifiersField.getInt(storage);
    }, MoreExecutors.directExecutor());
    assertNull(PET.get());
   */
            .submit(new Callable<String>() {
    Context grandChild = child.withValue(COLOR, "red");
    assertNull(PET.get());
   * The current test thread already has a context manually attached in {@link #setUp()}.
        }
    Context.CancellableContext child = parent.withDeadline(later, scheduler);
      logger.removeHandler(handler);
  public void removeListenersFromContextAndChildContext() {
  private static class QueuedExecutor implements Executor {
                }
    Context base = Context.current().withValue(PET, "cat");
    assertTrue(base.cancellationCause() instanceof TimeoutException);
  private Context listenerNotifedContext;
    Context.CancellableContext parent = Context.ROOT.withDeadline(deadline, scheduler);
 *
          deadlineLatch.countDown();
      final Error err = new Error();
    Handler handler = new Handler() {
    final TestError err = new TestError();
      @Override
  public void errorWhenAncestryLengthLong() {
      };
    QueuedExecutor queuedExecutor = new QueuedExecutor();
    assertSame(cancellable2, childOfCancellable2.cancellableAncestor);
    Context toRestore3 = fork.attach();
    Logger logger = Logger.getLogger(Context.storage().getClass().getName());
    assertSame(child.getDeadline(), sooner);
    assertEquals("blue", COLOR.get());
          throw err2;
   * Tests initializing the {@link Context} class with a custom logger which uses Context's storage
    assertTrue(base.isCurrent());
  }
  public void withValuesFour() {
    assertEquals(0, base.listenerCount());

    }
    class SetContextCancellationListener implements Context.CancellationListener {
    logger.addHandler(logHandler);

  }
    assertNull(cancellable.cancellationCause());

  @Test
    assertSame(base.cancellationCause(), child.cancellationCause());
    Class<?> runnable =
    if (error.get() != null) {

      @Override
    Context child = base.withCancellation();
        runner.run();
    assertNull(listenerNotifedContext);
  }
    fork.detach(toRestore3);
      }
    Context toRestore = child.attach();
      assertNotNull(logRef.get().getThrown());
    assertEquals("cheese", FOOD.get());

    assertSame(child, listenerNotifedContext);
  }
    Context toRestore1 = fork.attach();
          observed2.set(runnable);
    assertNull(Context.ROOT.cancellationCause());
      }
      }
  @Test
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
      SetContextCancellationListener() {
    assertTrue(deadline.isExpired());
    try {
    assertFalse(child.isCancelled());
  }
          return null;
    Context childOfCancel = cancellable.withValue(PET, "cat");
  }
    final AtomicReference<LogRecord> logRef = new AtomicReference<>();
      // Base is not attached


      @Override

  @Test
      }).call();
    Context blue = base.withValue(COLOR, "blue");
    assertFalse(base.isCancelled());
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
      @Override
          ctx.detach(previous);

        return ret;

  }
    Context childOfCancellable2 = cancellable2.withValue(PET, "dog");
      } finally {
    } catch (NumberFormatException e) {

  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    storage.setAccessible(true);
          if (loggedThrowable.get() == null) {
  public void cancellableContextIsAttached() {
import static com.google.common.truth.TruthJUnit.assume;
      executor.shutdown();
    Context.CancellableContext cancellable = blue.withCancellation();
    };
    assertTrue(attached.isCurrent());
  @Test
  }
    assertEquals(7, (int) LUCKY.get());
    assertNull(Context.ROOT.getDeadline());
    QueuedExecutor queuedExecutor = new QueuedExecutor();
  }

        @Override
    Field storage = lazyStorageClass.getDeclaredField("storage");
        public void detach(Context toDetach, Context toRestore) {
      base.cancel(null);
    assertNotNull(cancellableContext.getDeadline());
        return null;
    queuedExecutor.runnables.remove().run();
      assertSame(err, ex);

    base.cancel(null);
        @Override
    Context attached = Context.current();
      public void close() throws SecurityException {
    StaticTestingClassLoader classLoader =



  }
import java.util.concurrent.Future;
      base.detach(previous);
    base.addListener(new SetContextCancellationListener(observed1), MoreExecutors.directExecutor());
    try {
        assertEquals("blue", COLOR.get());
import static org.junit.Assert.assertNotSame;
    @Override
    Context previous = base.attach();
  }
    try {
    Context.CancellableContext cancellable2 = childOfCancel.withCancellation();
  }
      // current() returning null gets transformed into ROOT
  }
  public static final class LoadMeWithStaticTestingClassLoader implements Runnable {
  }
    } finally {
    assertFalse(base.isCancelled());
      base.wrap(new Runnable() {
  private static final Context.Key<String> COLOR = Context.key("color");
    current.attach();
  }
  @Test
      public void cancelled(Context context) {
    contextOfThisThread.detach(toRestore);
        Throwable thrown = record.getThrown();
import java.lang.reflect.Field;
      public Object call() throws Exception {
  @Test
      Context blueContext = Context.current().withValue(COLOR, "blue");
      }
    Context.CancellableContext base = Context.current().withCancellation();
    //   Field.class.getDeclaredFields("modifiers") call we rely on in this test.

    child.attach();
    childOfChild.removeListener(listener);
    assertSame(current, observed);
      executor.purge();
            });
    assertTrue(child.isCancelled());

  }
    Context fork = cancellable.fork();
    Context.CancellableContext base = Context.current().withCancellation();
  @Test
    assertNotSame(base.cancellationCause(), child.cancellationCause());
      assertNull(loggedThrowable.get());
    } finally {
      @Override
        }
      logger.addHandler(handler);
    }
import static org.junit.Assert.assertFalse;
        public void execute(Runnable runnable) {
  public void rootCanBeAttached() {
    Object o = storage.get(null);
    assertEquals(0, child.listenerCount());
    Context base = Context.current().withValue(PET, "dog");
    Context parent = Context.current();

    }

        assertEquals("blue", COLOR.get());

    base.cancel(cause);

  /**
    Context.CancellableContext base = Context.current().withValue(FOOD, "fish").withCancellation();
  public void notifyListenersOnCancel() {
 */

  @Test
  // UsedReflectively

    assertThat(context.cancellationCause(), instanceOf(TimeoutException.class));
  public void currentContextExecutor() {
  }
    base.fixedContextExecutor(queuedExecutor).execute(runner);
    IllegalStateException cause = new IllegalStateException();
    }
    assertEquals(1, child.listenerCount());
        latch.countDown();
    try {
                Context toRestore = child.attach();
    assertNull(attached.cancellationCause());


    child.detach(toRestore);
  }
    assume().that(javaVersion).isLessThan(11);
package io.grpc;
    assertSame(base, observed1.get());
  public void earlierParentDeadlineTakesPrecedenceOverLaterChildDeadline() throws Exception {
  @Test
        contextOfNewThread.set(Context.current());
        }
  public void attachingNonCurrentReturnsCurrent() {
  public void earlierChldDeadlineTakesPrecedenceOverLaterParentDeadline() {
import java.util.Queue;


    assertFalse(deadline.isExpired());
        new StaticTestingClassLoader(
    } catch (IllegalStateException ise) {
    Context.CancellableContext cancellable = Context.current().withCancellation();
    try {
    Context child = withCancellation.withValue(COLOR, "blue");

        public void flush() {

    assertTrue(base.isCancelled());
 *

    assertTrue(base.isCancelled());
  @Test
  @Test
    assertEquals("lasagna", FOOD.get());
    }
    Context child = base.withValue(FOOD, "lasagna");

    //   we'll have to skip this test for JDK >= 11. Ref https://bugs.openjdk.org/browse/JDK-8210522
      observed = Context.current();
  }
    parent.call(new Callable<Object>() {
    assertSame(cause, base.cancellationCause());
import static org.hamcrest.MatcherAssert.assertThat;
        }
  public void testWrapRunnable() {
        public Context doAttach(Context toAttach) {
    assertFalse(grandChild instanceof Context.CancellableContext);
      // Do something

  @Test
    };
      // Do something
      try {

  public void testWrapCallable() throws Exception {
    assertFalse(child instanceof Context.CancellableContext);
      logger.removeHandler(logHandler);
      public void run() {
  };
    assertTrue(base.cancel(null));
import java.util.concurrent.CountDownLatch;
      @Override

    Context.ROOT.attach();
        @Override
                assertNotNull(Context.current());
public class ContextTest {
    }
