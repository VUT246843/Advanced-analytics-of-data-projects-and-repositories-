import java.util.concurrent.ScheduledFuture;
  }
        listeners = null;
   * <p>This class must be cancelled by either calling {@link #close} or {@link #cancel}.
          if (listeners == null) {
    }
   * @param c {@link Callable} to call.
                    }
   *      .withDeadline(someReceivedDeadline, scheduler);
  }
      super(parent, parent.keyValueEntries);
   *   // Do work
    @Override
   * map with a large number of keys and values — combine multiple related items
   * {@code attach()}es and {@code detach()}es are called in matching pairs.  If this method finds
    Node<Key<?>, Object> newKeyValueEntries =
      newCtx.setUpDeadlineCancellation(newDeadline, scheduler);
    private CancellationListener parentListener;
    /**
/*
    }
  }
      @Override
    }
  static Storage storage() {
  // Visible For testing
    // cancellable ancestor), and uninitialized when listeners is uninitialized.

 * cause it to automatically cancel at the desired time.
     *
     * the same thing as {@link Context#ROOT}.
   * <p>Blocking code can use the try-with-resources idiom:
  /**
        }
   *       }
   * try (CancellableContext c = Context.current()
    }
    } finally {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * context (and its descendants) you first create a {@link CancellableContext} and when you need to
   * If the ancestry chain length is unreasonably long, then print an error to the log and record
      return cancellableAncestor.cancellationCause();
 * <pre>
      public void execute(Runnable r) {
   *
    if (prev == null) {
   *       .withDeadlineAfter(5, TimeUnit.SECONDS, scheduler);
  public <V> Context withValue(Key<V> k1, V v1) {
 *
   *         while (!current.isCancelled() &amp;&amp; moreWorkToDo()) {
   * be bound.  <strong>Never</strong> use {@code Context.current().detach()}, as this will
    public void detach(Context toAttach) {
   * map with a large number of keys and values — combine multiple related items
   * context.withValue(K1, V1).withValue(K2, V2);
   * Immediately call a {@link Callable} with this context as the {@link #current} context.
          return;
    private ArrayList<ExecutableListener> listeners;
            pendingDeadline = null;
   */
    /**
      }
   * is recommended to use the 'wrap' methods or to use a propagating executor.
    }
    }
      return deadline;
    checkNotNull(toAttach, "toAttach");
  /**
    @Override
   *           keepWorking();
   * @return result of call.
  public void run(Runnable r) {
  }

  }
  /**
  // It's very important to ensure that we do not accidentally retain listeners.

   * Create a new context with the given key value set. The new context will cascade cancellation

 * <p>Contexts are also used to represent a scoped unit of work. When the unit of work is done the
  public static final class Key<T> {
            listeners.add(executableListener);
        } finally {
  public static Context current() {
    if (cancellableAncestor == null) {
     */
    public void execute(Runnable command) {

    //TODO(spencerfang): The superclass's method is package-private, so this should really match.
 *        readUserRecords(userId, CRED_KEY.get());
   * The returned context will cascade cancellation of its parent. Callers may explicitly cancel
 * <p>Contexts can also be created with a timeout relative to the system nano clock which will
        AtomicReference<? super ClassNotFoundException> deferredStorageFailure) {
    static {
    cancellableAncestor.removeListenerInternal(cancellationListener, this);
  public Executor fixedContextExecutor(final Executor e) {
  public boolean isCancelled() {
    if (cancellableAncestor == null) {
      listener.cancelled(context);
    public T get() {
  public CancellableContext withDeadlineAfter(long duration, TimeUnit unit,
        cancel(super.cancellationCause());
   * previously current context is returned. It is allowed to attach contexts where {@link
          "Context ancestry chain length is abnormally long. "
    return prev;
    }
  /**

          triggeredCancel = true;
   *
   *   });
   *
    validateGeneration(generation);
     * @param toDetach the context to be detached. Should be, or be equivalent to, the current
  /**
    private CancellableContext(Context parent) {
     * @param toAttach context to make current.
    Deadline existingDeadline = getDeadline();
     *
   * cancellation.
   * served by using the {@link #run(Runnable)} or {@link #call(java.util.concurrent.Callable)} to

   * <pre>
  public CancellableContext withCancellation() {
              // Just remove the first matching listener, given that we allow duplicate
    try {
  private Context() {

  @CanIgnoreReturnValue
   *     withDeadline.run(new Runnable() {
 * current state a new context object must be created and then attached, replacing the previously
    this.generation = parent.generation + 1;

      // Logging must happen after storage has been set, as loggers may use Context.
    final class CurrentContextExecutor implements Executor {

  /**
    @CanIgnoreReturnValue
   * {@link #close} is equivalent to calling {@code cancel(null)}. It is safe to call the methods
   *   }
   * Immediately run a {@link Runnable} with this context as the {@link #current} context.
   *         }
              cancel(new TimeoutException("context timed out"));
  public <C> Callable<C> wrap(final Callable<C> c) {
     *        context of the current scope
 * leaks.
    @Override
    }
      }
        return new ThreadLocalContextStorage();
   * classpath, it will be used instead of the default implementation.
      return name;
    Key(String name, T defaultValue) {
      return get(Context.current());
      if (localPendingDeadline != null) {
        }
 * Unless required by applicable law or agreed to in writing, software
   * Construct for {@link #ROOT}.
  /**
      }
            // we can cascade listener notification.
      this.uncancellableSurrogate = new Context(this, keyValueEntries);
  public static Executor currentContextExecutor(final Executor e) {
      }
   * } finally {
    }
     * Create a cancellable context that has a deadline.
  }
      cancel(null);
    if (parent instanceof CancellableContext) {
      } catch (Exception e) {
    public abstract Context doAttach(Context toAttach);
   *
     * @param toAttach the context to be attached
  // much easier to avoid circular loading since there can still be references to Context as long as
   *   Context withCredential = Context.current().withValue(CRED_KEY, cred);
import java.util.concurrent.atomic.AtomicReference;
     *     object returned by {@link Context#current()}.
  /**
 *     public void run() {
        PersistentHashArrayMappedTrie.put(keyValueEntries, k1, v1);
 */
    public boolean isCurrent() {
    /**
     */

      // handling paradigm where the higher level unit of work knows it is cancelled and so can
import java.util.concurrent.Executor;
  /**
   * }}</pre>
            listeners.add(executableListener);
 * <p>Context objects are immutable and inherit state from their parent. To add or overwrite the
        throw new RuntimeException("Storage override failed to initialize", e);
 * Licensed under the Apache License, Version 2.0 (the "License");
     * Cancel this context and detach it as the current context.
   * Throwable)} are called at a later point, in order to allow this context to be garbage
  public Runnable wrap(final Runnable r) {
      if (super.isCancelled()) {
        e.execute(wrap(r));
   * context.withValues(K1, V1, K2, V2);


        }
   * @param r {@link Runnable} to run.
   * the same method:
   *
    @Override
   *   withCredential.run(new Runnable() {

    private static Storage createStorage(
      if (failure != null) {
    public boolean cancel(Throwable cause) {
        if (listeners != null) {
   * of work completes before the deadline, the context should be explicitly cancelled to allow
    Context previous = attach();
     */
  }
   */
   *     c.detach(toRestore);
    if (cancellableAncestor == null) {
      this.defaultValue = defaultValue;
    if (generation == CONTEXT_DEPTH_WARN_THRESH) {
   * That is,

            ExecutableListener executableListener = listeners.get(i);
      }
   */
    return withDeadline(Deadline.after(duration, unit), scheduler);
     * Get the value from the specified context for this key.
      try {
        synchronized (this) {
    }
    private final T defaultValue;
   */
   *                    Multiple different keys may have the same debugString.
   * Key for indexing values stored in a context. Keys use reference equality and Context does not
          detach(previous);
   *
        tmpListeners = listeners;
     * cancellation. This will trigger notification of listeners. It is safe to call this method
   * A context which inherits cancellation from its parent but which can also be independently
      deadline = parent.getDeadline();
    // parentListener is initialized when listeners is initialized (only if there is a
   *     withCancellation.cancel(null);
      ScheduledFuture<?> localPendingDeadline = null;
   *         Context current = Context.current();
   */

      boolean triggeredCancel = false;
      for (ExecutableListener tmpListener : tmpListeners) {
    newKeyValueEntries = PersistentHashArrayMappedTrie.put(newKeyValueEntries, k2, v2);
   *
 *
   */
   * @see #fixedContextExecutor(Executor)
import java.util.concurrent.TimeoutException;
   * are unrelated, have separate keys for them.
   * detaching correctly, and a SEVERE message will be logged but the context to attach will still
  }
  /**
  public void addListener(final CancellationListener cancellationListener,
     * <p>Caution: {@link Context} interprets a return value of {@code null} to mean the same
        if (isCancelled()) {
    newKeyValueEntries = PersistentHashArrayMappedTrie.put(newKeyValueEntries, k4, v4);
 *

    }
    if (reference == null) {
     *
   * context.withValue(K1, V1).withValue(K2, V2);
    @Override
    public boolean isCancelled() {
   * logging, otherwise it can trigger an infinite initialization loop. Extending classes must not
            // If we have a scheduled cancellation pending attempt to cancel it.
   *   try {
package io.grpc;
   * compromise this error-detecting mechanism.

   * more than once, but only the first call will have any effect. Because it's safe to call the
   * together into a single key instead of separating them. But if the items
        try {
  /**
   * Construct a context that cannot be cancelled and will not cascade cancellation from its parent.

   * If a context {@link #isCancelled()} then return the cause of the cancellation or
      return uncancellableSurrogate.attach();
   */
                  new CancellationListener() {
   * </pre>
    newKeyValueEntries = PersistentHashArrayMappedTrie.put(newKeyValueEntries, k3, v3);
        e.execute(Context.current().wrap(r));

        // The override's constructor is prohibited from triggering any code that can loop back to
  private static void validateGeneration(int generation) {
   * Wrap a {@link Callable} so that it executes with this context as the {@link #current} context.
        } finally {

      ArrayList<ExecutableListener> tmpListeners;
     *
    /**
        }
   * it is cancellable.
 * bound context. For example:

      return triggeredCancel;

    @Override
   */
      }
      this.deadline = deadline;
   *     });

  }
   */
        detach(toAttach);
   *   } finally {
    }
 *
          detach(previous);
  @interface CanIgnoreReturnValue {}
   *     withDeadline.run(new Runnable() {
   * instance, but it may create multiple and then throw away all but one.
     * Notifies that a context was cancelled.
      // cancellable context from Context.current()
      public void run() {
   *

  public abstract static class Storage {

      return cancellableAncestor.isCancelled();
    private void setUpDeadlineCancellation(Deadline deadline, ScheduledExecutorService scheduler) {
     */
  /**
      return c.call();
                && executableListener.context == context) {
      scheduleDeadlineCancellation = false;
   *
  }
    }
      return;
  /**
  public Context attach() {
    }
 *   });
  final int generation;
          if (listeners.isEmpty()) {
   * Create a new context which will cancel itself at the given {@link Deadline}.

          @Override
   */
    void deliver() {
  /**
    }
      checkNotNull(cancellationListener, "cancellationListener");
   */
   * <p>Never assume this is the default context for new threads, because {@link Storage} may define
   * the returned context prior to the deadline just as for {@link #withCancellation()}. If the unit
   * that this context is not {@link #current current}, either you or some code in-between are not
      Throwable failure = deferredStorageFailure.get();
  }
    newKeyValueEntries = PersistentHashArrayMappedTrie.put(newKeyValueEntries, k3, v3);

      if (!deadline.isExpired()) {
  public Context fork() {
   *     withCancellation.run(new Runnable() {
   */
    private final Deadline deadline;
    }
  private static final class ExecutableListener implements Runnable {
    public Throwable cancellationCause() {
   */
   * collected.
      }
   */
import java.util.logging.Logger;
      this.executor = executor;
    return new CurrentContextExecutor();
   * </pre>
    private final Context context;
  final CancellableContext cancellableAncestor;
    }
      }
  }
   * from its parent.
   *
   * and cancel the context at the appropriate time.
   * used more commonly than this method.
        executor.execute(this);
     *     If you must know whether a Context is the current context, check whether it is the same
        }
      synchronized (this) {
    if (scheduleDeadlineCancellation) {
    }
        notifyAndClearListeners();
            if (cancellableAncestor != null) {

              cancellableAncestor.addListenerInternal(
 * perfectly valid to {@link #attach()} an already cancelled context to make it current. To cancel a

  }
      throw new NullPointerException(String.valueOf(errorMessage));
   * <p>All calls to {@code attach()} should have a corresponding {@link #detach(Context)} within
   * Add a listener that will be notified when the context becomes cancelled.
    }
      this(name, null);
 * <ul>
    }

    public void detachAndCancel(Context toAttach, Throwable cause) {
  /**
   */
  }
        return clazz.asSubclass(Storage.class).getConstructor().newInstance();
              // adds we should allow for duplicates after remove.
        Context previous = attach();
   * extending classes <em>must not</em> trigger any activity that can use Context, which includes
  /**
    }

   */
   *   try {
      } catch (Throwable t) {
      @Override
            parentListener = null;
   *
            listeners = null;
  }
      if (cancellableAncestor != null) {
  /**
      log.log(
 *
      return uncancellableSurrogate.isCurrent();
   *   try {
import io.grpc.Context.CheckReturnValue;
            localPendingDeadline = pendingDeadline;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    cancellableAncestor.addListenerInternal(
  public <V1, V2, V3> Context withValues(Key<V1> k1, V1 v1, Key<V2> k2, V2 v2, Key<V3> k3, V3 v3) {
   * Defines the mechanisms for attaching and detaching the "current" context. The constructor for
    @Deprecated
    /**
  /**
    public void run() {
   *   } finally {
   * <p>Sample usage:
  private enum DirectExecutor implements Executor {
          tmpListener.deliver();
   *

   *
   *   Context toRestore = c.attach();
 *     }
 * A context propagation mechanism which can carry scoped-values across API boundaries and between
 *
   *
    newKeyValueEntries = PersistentHashArrayMappedTrie.put(newKeyValueEntries, k2, v2);
    this.cancellableAncestor = null;

    private CancellableContext(Context parent, Deadline deadline) {
      // Create a surrogate that inherits from this to attach so that you cannot retrieve a
   *     .withDeadlineAfter(100, TimeUnit.MILLISECONDS, executor)) {
     */
        log.log(Level.INFO, "Exception notifying context listener", t);

    }
 * <ul>
     *        as the {@code toRestore} parameter. {@code null} is a valid return value, but see
    return current;
  /**
    }
  }
   * the returned context prior to the deadline just as for {@link #withCancellation()}. If the unit
   * // is the same as
   * try {
    }
   * is not cancellable and so will not cascade cancellation or retain listeners.
      }
   * @return A {@link io.grpc.Deadline} or {@code null} if no deadline is set.
 * signal cancellation call {@link CancellableContext#cancel} or {@link
        cancel(new TimeoutException("context timed out"));
   * provided replacement should be what was returned by the same {@link #attach attach()} call.  If
        localPendingDeadline.cancel(false);
   *   }
  }
     * Returns true if the Context is the current context.
   * <p>Will never return {@link CancellableContext} even if one is attached, instead a
   * a Context without having access to the Key instance itself. This allows strong control over
    @Override
    /**
 * they store.</li>
    final CancellationListener listener;
      command.run();
   *
   *   try {

    validateGeneration(generation);
    };
   */
    return new Key<>(debugString);
          return true;
   * <p>The default implementation will put the current context in a {@link ThreadLocal}.  If an
   * Wrap a {@link Runnable} so that it executes with this context as the {@link #current} context.

    if (existingDeadline != null && existingDeadline.compareTo(newDeadline) <= 0) {
  public static final class CancellableContext extends Context implements Closeable {
   *     // do some blocking work
      // The new deadline won't have an effect, so ignore it
   * Return the context associated with the current scope, will never return {@code null}.
   * <p>It is expected that between any pair of matching {@code attach()} and {@code detach()}, all
    void cancelled(Context context);
   *     public void run() {
    Node<Key<?>, Object> newKeyValueEntries =

   */
    return new FixedContextExecutor();
  }
 *    <li>Every {@code attach()} should have a {@code detach()} in the same method. And every
  }
          r.run();
      storage = createStorage(deferredStorageFailure);
  /**
 * forms a <b>scope</b> for the context.  The scope is bound to the current thread.  Within a scope,
      this.context = context;
      this.listener = listener;
    /**
   * to multiple threads.
 *    <li>Do not mock this class.  Use {@link #ROOT} for a non-null instance.
        new ExecutableListener(executor, cancellationListener, this));
  /**
      try {
   */
   * </pre>
  /**
   */
      }
          // We have no listeners so no need to listen to our parent
 *   <li>Local and distributed tracing information.</li>
import java.util.concurrent.ScheduledExecutorService;
 * <p>Notes and cautions on use:
    public abstract Context current();
   */
              cancellableAncestor.removeListener(parentListener);
   * Create a new context which propagates the values of this context but does not cascade its
        try {
      } catch (ClassNotFoundException e) {

   * what code can get/set a key in the Context. For example, you might manage access to Key similar

  }
   *   someContext.detach(previous);
  public static <T> Key<T> keyWithDefault(String debugString, T defaultValue) {
 * Copyright 2015 The gRPC Authors
   *         while (!current.isCancelled()) {
  public Throwable cancellationCause() {
    public T get(Context context) {
   */
     *
  }
    }
  }
     *
   * // is the same as
  /**
    checkNotNull(executor, "executor");
  }
   * <p>Note that multiple calls to {@link #withValue} can be chained together.
  /**
  // VisibleForTesting
     * Implements {@link io.grpc.Context#detach}.
   *     withDeadline.cancel(null);
     * Create a cancellable context that does not have a deadline.
      }

   * are unrelated, have separate keys for them.
    @Override
      synchronized (this) {
   *
  public <V> V call(Callable<V> c) throws Exception {
/* @DoNotMock("Use ROOT for a non-null Context") // commented out to avoid dependencies  */
      synchronized (this) {
import java.util.logging.Level;
   * CancellableContext#cancel(Throwable)} or {@link CancellableContext#detachAndCancel(Context,
import java.util.concurrent.TimeUnit;
    }
 *   Context withCredential = Context.current().withValue(CRED_KEY, cred);

   * <pre>

   *         while (!current.isCancelled()) {

      return false;
    return new Callable<C>() {
   */
    Context prev = storage().doAttach(this);
        PersistentHashArrayMappedTrie.put(keyValueEntries, k1, v1);
    if (current == null) {
   * Remove a {@link CancellationListener}.

          }

  }
   * Is this context cancelled.
  // The number parents between this context and the root context.
  /**

          }
 * add a {@link CancellationListener} to a context to be notified when it or one of its ancestors
    return parent.cancellableAncestor;
     *        of the outer scope
    this.cancellableAncestor = cancellableAncestor(parent);
    /**
   *   Context.CancellableContext withCancellation = Context.current().withCancellation();
        return true;
   * its parent. Callers <em>must</em> ensure that either {@link
   * cancelled and which will propagate cancellation to its descendants. To avoid leaking memory,

    }
      return null;
            if (executableListener.listener == cancellationListener
    // Bypass the parent and reference the ancestor directly (may be null).
     * <p>Calling {@code cancel(null)} is the same as calling {@link #close}.
      // record it.
  // Lazy-loaded storage. Delaying storage initialization until after class initialization makes it
        deferredStorageFailure.set(e);
   * <p>Asynchronous code will have to manually track the end of the CancellableContext's lifetime,
              log.log(Level.SEVERE, "Cancel threw an exception, which should not happen", t);
  static final int CONTEXT_DEPTH_WARN_THRESH = 1000;
      return ROOT;
   *           keepWorking();
   *       }

     *
        }
    }
      if (triggeredCancel) {
      detach(previous);
 *    <li>While Context objects are immutable they do not place such a restriction on the state
   */

    Node<Key<?>, Object> newKeyValueEntries =
        PersistentHashArrayMappedTrie.put(keyValueEntries, k1, v1);
    }
        // Context
      uncancellableSurrogate.detach(toAttach);
    Context previous = attach();
   * <p>The cancellation cause is provided for informational purposes only and implementations
   */
        cancellableAncestor.removeListener(tmpParentListener);
  /**
     * <p>See also {@link #doAttach(Context)}.
    try {
    private final String name;
     *
 * CancellableContext should be cancelled at some point. Breaking these rules may lead to memory
  // The threshold is arbitrarily chosen.
                                              ScheduledExecutorService scheduler) {
    boolean scheduleDeadlineCancellation = true;
     */

   * #isCancelled()} is {@code true}.
          public void run() {
      }
    public abstract void detach(Context toDetach, Context toRestore);
  }
     * Cancel this context and optionally provide a cause (can be {@code null}) for the
  /**
    return cancellableAncestor.getDeadline();
     *         {@code false} if the context was already cancelled.
     * @return A {@link Context} that should be passed back into {@link #detach(Context, Context)}
        if (tmpListener.context == this) {

     * Get the value from the {@link #current()} context for this key.
            listeners = new ArrayList<>();
    Context current = storage().current();
   * @param debugString a name intended for debugging purposes and does not impact behavior.
   *         Context current = Context.current();
   *     withDeadline.cancel(null);
   *   } finally {
    this.generation = 0;
          }

   * @param debugString a name intended for debugging purposes and does not impact behavior.
    if (cancellableAncestor == null) {
      }
  }
     * thing as {@link Context#ROOT}.
          tmpListener.deliver();
     * @return {@code true} if this context cancelled the context and notified listeners,
        }
import io.grpc.PersistentHashArrayMappedTrie.Node;
    }
   * <pre>
          return c.call();
     * Cleans up this object by calling {@code cancel(null)}.
   *
        }
      } else {


     */
    return reference;

     * <p>See also: {@link #current()}.

          if (pendingDeadline != null) {
  public static <T> Key<T> key(String debugString) {
}
   *
    }
     *        caution note.
    final class FixedContextExecutor implements Executor {
          pendingDeadline = deadline.runOnExpiration(new CancelOnExpiration(), scheduler);

    newKeyValueEntries = PersistentHashArrayMappedTrie.put(newKeyValueEntries, k2, v2);
  boolean isCurrent() {
   *   }
   * Create a new context with the given key value set. The new context will cascade cancellation
  final Node<Key<?>, Object> keyValueEntries;
     */
      return null;
    public String toString() {
          cancelled = true;
     * Implements {@link io.grpc.Context#attach}.
   * <pre>
    this.keyValueEntries = keyValueEntries;
 * </pre>
   * <p>Nonetheless, {@link Context} should not be treated like a general purpose
  // Used in tests to ensure that listeners are defined and released when cancellation cascades.
   * context.withValues(K1, V1, K2, V2);
  // Long chains of contexts are suspicious and usually indicate a misuse of Context.
    }
    @Override

   * subject to change.
    @Override
   * Create a new context which is independently cancellable and also cascades cancellation from
  @CanIgnoreReturnValue
   * is called as the {@link #current} context of the {@code Runnable} scheduled. <em>Note that this
public class Context {

 * <p>A Context object can be {@link #attach attached} to the {@link Storage}, which effectively
      }
   * methods multiple times, users are encouraged to always call {@link #close} at the end of
   *
      public void execute(Runnable r) {
    private ScheduledFuture<?> pendingDeadline;
   * Construct a context that cannot be cancelled but will cascade cancellation from its parent if
  public <V1, V2> Context withValues(Key<V1> k1, V1 v1, Key<V2> k2, V2 v2) {
    this.generation = generation;
    }
      Key<V3> k3, V3 v3, Key<V4> k4, V4 v4) {

   * fields.
   * A context may have an associated {@link Deadline} at which it will be automatically cancelled.
   * <p>Nonetheless, {@link Context} should not be treated like a general purpose
        if (listeners == null) {
 *
  // introduce dependencies that some io.grpc.Context API consumers may not want.
     */
      return "Context.DirectExecutor";
   *     }
   */
  public <V1, V2, V3, V4> Context withValues(Key<V1> k1, V1 v1, Key<V2> k2, V2 v2,
     *
  /**
      super(parent, parent.keyValueEntries);
    INSTANCE;

            }
     * @param cause of cancellation, can be {@code null}.
      }
   *                    The value should be not null.
    return current() == this;
    /**
    public Context attach() {
    ExecutableListener(Executor executor, CancellationListener listener, Context context) {
          this.cancellationCause = cause;
    private final Context uncancellableSurrogate;
     */
   * <p>Sample usage:
    public String toString() {
import java.io.Closeable;
    if (cancellableAncestor == null) {
  }
   * <p>This context should be the same context that was previously {@link #attach attached}.  The
        return listeners == null ? 0 : listeners.size();

   * from its parent.
   * <p>For more than 4 key-value pairs, note that multiple calls to
      return value == null ? defaultValue : value;
   *
      @Override
    public void addListener(
@CheckReturnValue
    }
   *

    public void close() {
      // Deliver events to this context listeners before we notify child contexts. We do this
   * should generally assume that it has already been handled and logged properly.
    /**
   * will always return {@code null}.
     * <p>Caution: {@link Context#attach()} interprets a return value of {@code null} to mean
    checkNotNull(scheduler, "scheduler");
  }
    this.keyValueEntries = keyValueEntries;
   *
   * Create a {@link Key} with the given debug name and default value.
/**
          }

   * {@code null} if context was cancelled without a cause. If the context is not yet cancelled
    public Deadline getDeadline() {
   * together into a single key instead of separating them. But if the items
      checkNotNull(executor, "executor");
    }
      }
        }
      CancellationListener tmpParentListener;
  }
   */
 * </ul>
      r.run();
   * A listener notified on context cancellation.
      return false;
   * <p>One scenario in which this executor may be useful is when a single thread is sharding work
  /**
    return new Context(this, newKeyValueEntries);
        } else {
   * context. It is generally expected that {@link #currentContextExecutor(Executor)} would be
              + "Length exceeded: " + CONTEXT_DEPTH_WARN_THRESH,

        if (!cancelled) {
          for (int i = listeners.size() - 1; i >= 0; i--) {
      synchronized (this) {
    return cancellableAncestor.listenerCount();
        tmpParentListener = parentListener;
      return;
        Context previous = attach();
        log.log(Level.FINE, "Storage override doesn't exist. Using default", failure);
   * The logical root context which is the ultimate ancestor of all contexts. This context
    int listenerCount() {
    }
    storage().detach(this, toAttach);
   * provide a mechanism to loop over Keys. This means there is no way to access a Key's value from
        if (!(tmpListener.context == this)) {
      }
  static <T> T checkNotNull(T reference, Object errorMessage) {
      detach(previous);
   *        readUserRecords(userId, CRED_KEY.get());
      // ignore errors that bubble up as a result of cancellation of lower level units.
        PersistentHashArrayMappedTrie.put(keyValueEntries, k1, v1);
  static CancellableContext cancellableAncestor(Context parent) {

   * is a static method.</em>
  /**
  // to handle exceptions.
  public CancellableContext withDeadline(Deadline newDeadline, ScheduledExecutorService scheduler) {
      addListenerInternal(new ExecutableListener(executor, cancellationListener, this));
   * alternative implementation named {@code io.grpc.override.ContextStorageOverride} exists in the
 * take care to avoid excessive dependence on context when designing an API.</li>
          } else {
    public void removeListener(CancellationListener cancellationListener) {
        final class CancelOnExpiration implements Runnable {
  }
      AtomicReference<Throwable> deferredStorageFailure = new AtomicReference<>();
          Level.SEVERE,
   *   Context.CancellableContext withDeadline = Context.current()
 * limitations under the License.
      return ROOT;
    return newCtx;
          executableListener.deliver();
   * of work completes before the deadline, the context should be explicitly cancelled to allow
     *
    /**
import java.util.ArrayList;
            if (cancellableAncestor != null) {
import java.util.concurrent.Callable;
      public C call() throws Exception {

  }
    /**
   * <pre>

        cancel(cause);
  /**
   *       public void run() {
    return new Context(keyValueEntries, generation + 1);
    @Override
 *
    private void notifyAndClearListeners() {

                      CancellableContext.this.cancel(context.cancellationCause());
 * its Context is accessible even across API boundaries, through {@link #current}.  The scope is
   *   }
    static final Storage storage;
   *       public void run() {
     */
   *       }
   * cancelled.
      if (isCancelled()) {
    return new Context(this, newKeyValueEntries);
   * Create an executor that propagates the {@link #current} context when {@link Executor#execute}
  public static final Context ROOT = new Context();
    }
 * context must be cancelled. This cancellation will cascade to all descendant contexts. You can
                    public void cancelled(Context context) {
   *         }
     * @param toRestore the context to be the current.  Should be, or be equivalent to, the context
   *
 * threads. Examples of state propagated via context include:
          }
      this.name = checkNotNull(name, "name");
            // Now that we have a listener we need to listen to our parent so
   *         }
    }
      return null;
   * from its parent.
     * Notify all listeners that this context has been cancelled and immediately release
 *   withCredential.run(new Runnable() {
   *       public void run() {
    return new CancellableContext(this);
 *

  private Context(Node<Key<?>, Object> keyValueEntries, int generation) {
    Key(String name) {
   *   Context.CancellableContext withDeadline = Context.current()
    }
 * you may not use this file except in compliance with the License.
   * an {@code attach()} and a {@code detach()} meet above requirements, they match.
        if (cancelled) {
    }
      synchronized (this) {
              parentListener =
   * Attach this context, thus enter a new scope within which this context is {@link #current}.  The

    validateGeneration(generation);
    private Throwable cancellationCause;
        Context context) {
   * it to be garbage collected.
   * execute work immediately within a context's scope. If work needs to be done in other threads it
              listeners.remove(i);
   *     });
   */
  private static final class LazyStorage {
  /**
     */
   * <p>This API is <a href="https://github.com/grpc/grpc-java/issues/2462">experimental</a> and
   *         Context current = Context.current();

        }
            try {
                  new ExecutableListener(DirectExecutor.INSTANCE, parentListener, this));
   */
  // they don't depend on storage, like key() and currentContextExecutor(). It also makes it easier
  public void removeListener(CancellationListener cancellationListener) {
   *     });
      uncancellableSurrogate = new Context(this, keyValueEntries);
   * every CancellableContext must have a defined lifetime, after which it is guaranteed to be
      }
            }
    }
   * </pre>
    return LazyStorage.storage;
   *
   *                    The value should be not null.
  }


   * {@link #withValue} can be chained together. That is,
   * Create a new context with the given key value set. The new context will cascade cancellation
  }
   *   } finally {
 *    <li>Context is not intended for passing optional parameters to an API and developers should
    }
    }
    private void addListenerInternal(ExecutableListener executableListener) {
    // The parent simply cascades cancellations.
    }
        // Cancel immediately if the deadline is already expired.
   * Create a new context which will cancel itself after the given {@code duration} from now.
      removeListenerInternal(cancellationListener, this);

   *           keepWorking();
   * code stealing the ability to cancel arbitrarily.
 * has been cancelled. Cancellation does not release the state stored by a context and it's
      for (ExecutableListener tmpListener : tmpListeners) {
   * @see #currentContextExecutor(Executor)
   * to a ThreadLocal using Java visibility (private/protected). Generally Keys are stored in static
  private Context(Context parent, Node<Key<?>, Object> keyValueEntries) {
 * later exited by {@link #detach detaching} the Context.
  // Visible for testing
    this.cancellableAncestor = null;
   */
  int listenerCount() {
    private void removeListenerInternal(CancellationListener cancellationListener,
  /**
 *
   * Wrap an {@link Executor} so that it always executes with this context as the {@link #current}
    return new Runnable() {

    checkNotNull(cancellationListener, "cancellationListener");
   * Create a {@link Key} with the given debug name.

   * </pre>
  }
   * Reverse an {@code attach()}, restoring the previous context and exiting the current scope.
    };
   */
     * @deprecated This method violates some GRPC class encapsulation and should not be used.
            }
    checkNotNull(newDeadline, "deadline");
        parentListener = null;
   * a default context that is different from ROOT.
 * </ul>
        return cancellationCause;
    if (cancellableAncestor == null) {
  }
  @interface CheckReturnValue {}
      }
   * Create a new context with the given key value set. The new context will cascade cancellation
     * multiple times. Only the first call will have any effect.
  /**
   */
    @Override
  }
      }
   * it to be garbage collected.
   * <pre>
   * from its parent.
   * <pre>{@code Context previous = someContext.attach();
   <pre>
     * @return The context of the current scope. {@code null} is a valid return value, but see
   * the operation, and disregard whether {@link #cancel} was already called somewhere else.
   * Stores listener and executor pair.

     * Implements {@link io.grpc.Context#current}.
  /**
      }
      return (CancellableContext) parent;
    }
 * You may obtain a copy of the License at
    } finally {
   *
  // Not using the standard com.google.errorprone.annotations.CheckReturnValue because that will
     *
    Node<Key<?>, Object> newKeyValueEntries =

    } else {
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
                    @Override
   *
  }
            }
          new Exception());
   *                    Multiple different keys may have the same debugString.
        }
      } finally {
   *
      try {
  public interface CancellationListener {
            } catch (Throwable t) {
    return new Key<>(debugString, defaultValue);
      T value = (T) PersistentHashArrayMappedTrie.get(context.keyValueEntries, this);
                          final Executor executor) {
    private boolean cancelled;
   * the stack trace.
      newDeadline = existingDeadline;
        Class<?> clazz = Class.forName("io.grpc.override.ContextStorageOverride");
  }
    } else {
 * CancellableContext#detachAndCancel}.
   * <p>Instead of using {@code attach()} and {@link #detach(Context)} most use-cases are better
     *        caution note.
  static final Logger log = Logger.getLogger(Context.class.getName());


    CancellableContext newCtx = new CancellableContext(this, newDeadline);
 *   <li>Security principals and credentials.</li>
    this.keyValueEntries = null;
      // Detect cancellation of parent in the case where we have no listeners and
      // to cancel higher level units of work before child units. This allows for a better error
    }
    return new Context(this, newKeyValueEntries);
    @Override
   * {@link Context} is returned with the same properties and lifetime. This is to avoid
      @Override
   */
   * <p>Sample usage:
     */
  }
      synchronized (this) {
   */
     * @param context the newly cancelled context.
   * The returned context will cascade cancellation of its parent. Callers may explicitly cancel
 */

   */

   * Returns {@code parent} if it is a {@link CancellableContext}, otherwise returns the parent's
    /**
      return 0;
   * }</pre>
    @SuppressWarnings("unchecked")
   * {@link #cancellableAncestor}.
              break;
    @Override
    }
              + "This suggests an error in application code. "
   * </pre>

  public void detach(Context toAttach) {
     * any reference to them so that they may be garbage collected.

    private final Executor executor;
  public Deadline getDeadline() {
    return new Context(this, newKeyValueEntries);
   * assume that only one instance will be created; Context guarantees it will only use one
      }
        final CancellationListener cancellationListener, final Executor executor) {
                  };
