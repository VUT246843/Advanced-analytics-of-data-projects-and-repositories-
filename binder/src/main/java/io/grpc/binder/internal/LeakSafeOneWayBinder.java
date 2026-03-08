  @Override
    setHandler(null);
     *
 *
     * <p>{@code parcel} is only valid for the duration of this call. Ownership is retained by the
 * supports one-way calls.
 *     http://www.apache.org/licenses/LICENSE-2.0
@Internal

  /** Returns the current {@link TransactionHandler} or null if already detached. */
      try {
 *
    TransactionHandler handler = this.handler;
   * <p>{@link TransactionHandler} mutations race against incoming transactions except in the
  public void setHandler(@Nullable TransactionHandler handler) {
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
     *

 * <p>Since Binder objects can be anchored forever by a misbehaved remote process, any references
    } else {

  public void detach() {
  @Internal
 *
        return false;
  @Override
   * property of one-way Binder transactions as explained by {@link
  }
     */
/**
    return handler != null;
 * they hold can lead to significant memory leaks. To prevent that, the {@link #detach} method
        }
 * limitations under the License.
  public interface TransactionHandler {
import android.os.Parcel;

import android.os.Binder;
 * you may not use this file except in compliance with the License.
/*
 */
   * Replaces the current {@link TransactionHandler} with `handler`.

      } catch (RuntimeException re) {

import io.grpc.Internal;
public final class LeakSafeOneWayBinder extends Binder {
 * See the License for the specific language governing permissions and
  }
     *     result will not delivered to the caller of {@link IBinder#transact}
    }
          logger.log(Level.WARNING, "ignoring non-oneway transaction. flags=" + flags);
  public @Nullable TransactionHandler getHandler() {
  }

        if ((flags & IBinder.FLAG_ONEWAY) == 0) {
 * An extension of {@link Binder} which delegates all transactions to an internal handler, and only
 *
 * Copyright 2020 The gRPC Authors
import java.util.logging.Logger;
  @Nullable private TransactionHandler handler;
     * be thread-hostile as different calls can come in on different threads.
   * guaranteed to be used for the very next transaction. This follows from the one-at-a-time
          return false;
 * <p>Since two-way transactions block the calling thread on a remote process, this class only
   *
 * clears the reference to the delegate handler, ensuring that only this simple class is leaked.
      return false;
  private static final Logger logger = Logger.getLogger(LeakSafeOneWayBinder.class.getName());
    this.handler = handler;

    this.handler = handler;
    return handler;
    boolean handleTransaction(int code, Parcel data);
  protected boolean onTransact(int code, Parcel parcel, Parcel reply, int flags) {
import javax.annotation.Nullable;

     * @param code the transaction code originally passed to {@link IBinder#transact}
     * <p>Implementations need not be thread-safe. Each invocation "happens-before" the next in the
import androidx.annotation.BinderThread;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.logging.Level;
     * @return the value to return from {@link Binder#onTransact}. NB: "oneway" semantics mean this

import android.os.IBinder;
     * Delivers a binder transaction to this handler.
  }
  public LeakSafeOneWayBinder(TransactionHandler handler) {
     * @param code a copy of the parcel originally passed to {@link IBinder#transact}.
        return handler.handleTransaction(code, parcel);
}
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
     *
  /**

   */
  public boolean pingBinder() {
 * Once detached, this binder returns false from any future transactions (and pings).
    if (handler != null) {
package io.grpc.binder.internal;
     * same order that transactions were sent ("oneway" semantics). However implementations must not
  }
    @BinderThread
     * caller.
 * supports one way transactions.
  }
 */
   * LeakSafeOneWayBinder} instance. In that case, mutations are safe and the provided 'handler' is

    /**
 * Unless required by applicable law or agreed to in writing, software
 *
   * TransactionHandler#handleTransaction}.
   * special case where the caller is already handling an incoming transaction on this same {@link
        logger.log(Level.WARNING, "failure sending transaction " + code, re);
