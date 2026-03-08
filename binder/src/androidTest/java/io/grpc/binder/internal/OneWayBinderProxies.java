    ThrowingOneWayBinderProxy(OneWayBinderProxy wrapped) {

 */
    private final BlockingQueue<OneWayBinderProxy> requests = new LinkedBlockingQueue<>();
      super(wrapped.getDelegate());
import javax.annotation.Nullable;

    }
        requests.put(in);
      super(wrapped.getDelegate());
     * Causes all future invocations of transact to throw `remoteException`.

        Thread.currentThread().interrupt();
      implements OneWayBinderProxy.Decorator {
  /** A {@link OneWayBinderProxy} decorator whose transact method can artificially throw. */
  /**
 * you may not use this file except in compliance with the License.
      this.remoteException = remoteException;
      } catch (InterruptedException e) {
     *
     *
 * See the License for the specific language governing permissions and
      try {
 *
        return results.take();
    private boolean dropAllTransactions;
   */
    public void putNextResult(T next) throws InterruptedException {
      this.wrapped = wrapped;
import android.os.RemoteException;
    @Override

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      results.put(next);
  public static final class BlackHoleOneWayBinderProxy extends OneWayBinderProxy {
  private OneWayBinderProxies() {}
     * {@link #transact(int, ParcelHolder)}.

      if (remoteException != null) {
  ;
 * You may obtain a copy of the License at

   */
    @Override
    public OneWayBinderProxy takeNextRequest() throws InterruptedException {

package io.grpc.binder.internal;
/*
 *     http://www.apache.org/licenses/LICENSE-2.0

      this.wrapped = wrapped;
     * Causes all future invocations of transact to be silently dropped.
import java.util.concurrent.BlockingQueue;
    public OneWayBinderProxy decorate(OneWayBinderProxy in) {
        throw remoteException;
    }
     * Returns the next {@link OneWayBinderProxy} that needs decorating, blocking if it hasn't yet
 *

     */

  }
 * distributed under the License is distributed on an "AS IS" BASIS,
     * <p>Users are responsible for ensuring their calls "happen-before" the relevant calls to

     * of {@link #decorate} and unblock the waiting caller.
    }
  // Cannot be instantiated.
        throw new RuntimeException(e);
    }
  public static final class ThrowingOneWayBinderProxy extends OneWayBinderProxy {
    public void transact(int code, ParcelHolder data) throws RemoteException {
}
     * been provided to {@link #decorate}.
 * Copyright 2024 The gRPC Authors
/** A collection of {@link OneWayBinderProxy}-related test helpers. */
import java.util.concurrent.LinkedBlockingQueue;
  public static final class BlockingBinderDecorator<T extends OneWayBinderProxy>
    /** Provides the next value to return from {@link #decorate}. */
    }
   * A {@link OneWayBinderProxy} decorator whose transact method can be configured to silently drop.
      this.dropAllTransactions = dropAllTransactions;
     */
      if (!dropAllTransactions) {
public final class OneWayBinderProxies {
      wrapped.transact(code, data);
     * <p>Follow this with a call to {@link #putNextResult(OneWayBinderProxy)} to provide the result

    public void dropAllTransactions(boolean dropAllTransactions) {
    }
    }
    }

    /**
     * {@link #transact(int, ParcelHolder)}.
    BlackHoleOneWayBinderProxy(OneWayBinderProxy wrapped) {
      }
     */
    }
     *
 *
   * A {@link OneWayBinderProxy.Decorator} that blocks calling threads while an (external) test
        wrapped.transact(code, data);
      }

    @Nullable private RemoteException remoteException;
 * limitations under the License.
    private final OneWayBinderProxy wrapped;
  /**

    private final BlockingQueue<T> results = new LinkedBlockingQueue<>();
    public void transact(int code, ParcelHolder data) throws RemoteException {
 * Unless required by applicable law or agreed to in writing, software
     * <p>Users are responsible for ensuring their calls "happen-before" the relevant calls to
      return requests.take();
    private final OneWayBinderProxy wrapped;
    /**
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
   * provides the actual decoration.
  }
    @Override
    public void setRemoteException(RemoteException remoteException) {
    /**
  }
