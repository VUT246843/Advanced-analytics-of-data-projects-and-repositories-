  static class OutOfProcessImpl extends OneWayBinderProxy {
   */
 * </ul>

   *

  protected final IBinder delegate;
   *     if necessary
  /** A {@link Decorator} that does nothing. */
 * out-of-process "oneway" semantics are always in effect:

    return (iBinder instanceof Binder)
    @Override
  }
 * you with an {@link IBinder} that proxies your transactions to the remote {@link
   * An abstract function that decorates instances of {@link OneWayBinderProxy}.
   *
   *
  }

 *   <li>transact() may fail for programming errors or transport-layer errors that are immediately
 * <p>Wrap your {@link IBinder}s with an instance of this class to ensure the following
 * consequences with respect to reentrancy, locking, and transaction dispatch order can be
      data.recycle();
                // onTransact() in our same process returned this. Ignore it, just like Android

 *       to complete.
import android.os.IBinder;
    }
                // would have if the android.os.Binder was in another process.
 *
import io.grpc.internal.SerializingExecutor;
 *
        ? new InProcessImpl(iBinder, inProcessThreadHopExecutor)
import android.os.Parcel;
                logger.log(Level.FINEST, "A oneway transaction was not understood - ignoring");
    }
   * @return a new instance of {@link OneWayBinderProxy}
    public void transact(int code, ParcelHolder data) throws RemoteException {

    OneWayBinderProxy decorate(OneWayBinderProxy input);
 * <ul>
        // handle it along with all the other possible transport-layer errors.

import java.util.logging.Level;
   * <p>NB: Unlike {@link IBinder#transact}, implementations of this method take ownership of the

      // Transfer ownership, taking care to handle any RuntimeException from execute().
          () -> {
   * IBinder#transact(int, Parcel, Parcel, int)}.
   * should still unconditionally {@link ParcelHolder#close()} it to avoid a leak in case they or
    /**
 * <p>NB: One difference that this class can't conceal is that calls to onTransact() are serialized
  public abstract void transact(int code, ParcelHolder data) throws RemoteException;
  public interface Decorator {
  /**
              }
  private static final Logger logger = Logger.getLogger(OneWayBinderProxy.class.getName());
    } finally {
   * @param code identifies the type of this transaction
            } catch (Exception e) {
 *   <li>onTransact() runs without holding any of the locks held by the thread calling transact().
 *       obvious on the caller's side, but never for an Exception or false return value from

   * <p>See https://en.wikipedia.org/wiki/Decorator_pattern.
  }

      executor.execute(
      return delegate.transact(code, data, null, IBinder.FLAG_ONEWAY);
   * Returns a new instance of {@link OneWayBinderProxy} that wraps {@code iBinder}.
  }
   * Enqueues a transaction for the wrapped {@link IBinder} with guaranteed "oneway" semantics.
    }
 *   <li>transact() merely enqueues the transaction for processing. It doesn't wait for onTransact()
    InProcessImpl(IBinder binder, Executor executor) {
     * behavior.
  }
              // have if the android.os.Binder was in another process.
 * android.os.Binder} instance. But when the target Service is hosted in the same process, Android

  static class InProcessImpl extends OneWayBinderProxy {
   */
 * also had out-of-process callers.
      if (!transactAndRecycleParcel(code, data.release())) {
    return delegate;
 * android.os.Binder with in-process callers could still receive concurrent calls to onTransact() on
   * @param iBinder the binder to wrap
 *
              // onTransact() in our same process threw this. Ignore it, just like Android would
  protected OneWayBinderProxy(IBinder iBinder) {
    try {

   * Returns the wrapped {@link IBinder} for the purpose of calling methods other than {@link
     * Returns an instance of {@link OneWayBinderProxy} that decorates {@code input} with some new
 * per {@link OneWayBinderProxy} instance, not per instance of the wrapped {@link IBinder}. An
    OutOfProcessImpl(IBinder iBinder) {
            try {
   */
 * surprising and dangerous.
      Parcel parcel = wrappedParcel.get();
/**
import android.os.Binder;
              logger.log(Level.FINEST, "A oneway transaction threw - ignoring", e);
}
  /**
   *     Failures from {@link Binder#onTransact} are *never* reported this way.
 * when the {@link IBinder#FLAG_ONEWAY} flag is set. Even though this behavior is documented, its
 *       onTransact().
  /**
   *
package io.grpc.binder.internal;
  }
 * supplies you with that local instance of {@link android.os.Binder} directly. This in-process
        throw new RemoteException("BinderProxy#transact(" + code + ", FLAG_ONEWAY) returned false");
 * <p>When the target of your bindService() call is hosted in a different process, Android supplies
 *
   * @throws RemoteException if the transaction could not even be queued for dispatch on the server.
   * @param inProcessThreadHopExecutor a non-direct Executor used to dispatch calls to onTransact(),
import android.os.RemoteException;
    }
  public static OneWayBinderProxy wrap(IBinder iBinder, Executor inProcessThreadHopExecutor) {
   * the implementation throws before ownership is transferred.
  protected boolean transactAndRecycleParcel(int code, Parcel data) throws RemoteException {
 * different threads if callers used different {@link OneWayBinderProxy} instances or if that Binder
  public static final Decorator IDENTITY_DECORATOR = (x) -> x;
     */
 *   <li>onTransact() calls are dispatched one at a time in the same happens-before order as the
  /**
import java.util.logging.Logger;

   * {@code data} Parcel. When this method returns, {@code data} will normally be empty, but callers
      }
      super(iBinder);
    }
  }
      wrappedParcel.release();
    this.delegate = iBinder;
   * @param data a non-empty container of the Parcel to be sent
            }
 */
    public void transact(int code, ParcelHolder wrappedParcel) {
   */
              if (!transactAndRecycleParcel(code, parcel)) {
 *       corresponding calls to transact().
 * Wraps an {@link IBinder} with a safe and uniformly asynchronous transaction API.
  public IBinder getDelegate() {
          });
public abstract class OneWayBinderProxy {
import java.util.concurrent.Executor;
 * semantics because its transact() method simply invokes onTransact() on the caller's thread, even

        : new OutOfProcessImpl(iBinder);
      super(binder);
      this.executor = new SerializingExecutor(executor);
 * implementation of {@link IBinder} is problematic for clients that want "oneway" transaction
        // This cannot happen (see g/android-binder/c/jM4NvS234Rw) but, just in case, let the caller
    private final SerializingExecutor executor;
    @Override
