 * See the License for the specific language governing permissions and


  public void testPing() {
 *

    assertThat(handler.lastParcel).isSameInstanceAs(p);
    assertThat(handler.transactionsHandled).isEqualTo(0);
    assertThat(handler.transactionsHandled).isEqualTo(2);
    p.recycle();
 *
  }
  @Test

}
@RunWith(AndroidJUnit4.class)
 * you may not use this file except in compliance with the License.
import org.junit.Before;
      lastParcel = parcel;
    Parcel p = Parcel.obtain();
    int lastCode;
    assertThat(binder.onTransact(123, p, reply, 0)).isFalse();
  }

public final class LeakSafeOneWayBinderTest {
    assertThat(handler.transactionsHandled).isEqualTo(1);
 * limitations under the License.
import io.grpc.binder.internal.LeakSafeOneWayBinder.TransactionHandler;
    Parcel p = Parcel.obtain();

  }
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(binder.onTransact(456, p, null, FLAG_ONEWAY)).isTrue();
    assertThat(handler.lastCode).isEqualTo(123);
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
import android.os.Parcel;
package io.grpc.binder.internal;
    assertThat(binder.onTransact(456, p, null, FLAG_ONEWAY)).isTrue();

    p.recycle();
  private LeakSafeOneWayBinder binder;
    Parcel lastParcel;
    assertThat(binder.onTransact(456, p, null, FLAG_ONEWAY)).isFalse();
    binder.setHandler(handler2);
    Parcel p = Parcel.obtain();
/*

  private final FakeHandler handler = new FakeHandler();
 * Copyright 2020 The gRPC Authors
  }
 * You may obtain a copy of the License at
    Parcel reply = Parcel.obtain();

    reply.recycle();


      transactionsHandled++;
  }

import org.junit.runner.RunWith;
    FakeHandler handler2 = new FakeHandler();
    }
    assertThat(handler.lastCode).isEqualTo(456);

    binder = new LeakSafeOneWayBinder(handler);
  public void testDropsTwoWayTransactions() {
    assertThat(handler.lastParcel).isSameInstanceAs(p);

    p.recycle();
  @Test
 *
  public void testDetach() {

    Parcel p = Parcel.obtain();
    p.recycle();
      lastCode = code;
    assertThat(handler2.transactionsHandled).isEqualTo(1);

  @Test
import static android.os.IBinder.FLAG_ONEWAY;
  public void testPing_Detached() {
  }
    int transactionsHandled;

  public void testMultipleTransactions() {
  @Before
    binder.detach();
  public void testTransaction() {
import static com.google.common.truth.Truth.assertThat;
    p.recycle();
  }
  public void testReplace() {
    assertThat(binder.onTransact(123, p, null, FLAG_ONEWAY)).isTrue();
    binder = new LeakSafeOneWayBinder(handler);
    assertThat(binder.pingBinder()).isFalse();
  public void setUp() {
import org.junit.Test;
 */

    binder.detach();
    assertThat(handler.transactionsHandled).isEqualTo(0);
    assertThat(handler.transactionsHandled).isEqualTo(0);

    public boolean handleTransaction(int code, Parcel parcel) {
import androidx.test.ext.junit.runners.AndroidJUnit4;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  @Test
  @Test
  static class FakeHandler implements TransactionHandler {
  }
      return true;
 * Unless required by applicable law or agreed to in writing, software
    @Override
    // The transaction shouldn't have been processed.
    assertThat(binder.pingBinder()).isTrue();
    Parcel p = Parcel.obtain();
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(binder.onTransact(123, p, null, FLAG_ONEWAY)).isTrue();
