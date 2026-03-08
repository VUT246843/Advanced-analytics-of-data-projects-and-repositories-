import static org.mockito.ArgumentMatchers.same;
public final class TransactionUtilsTest {
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
package io.grpc.binder.internal;

      p.recycle();
 * Copyright 2025 The gRPC Authors
    }
import org.junit.Rule;
import org.robolectric.shadows.ShadowBinder;
  @Test
import static com.google.common.truth.Truth.assertThat;

 * Licensed under the Apache License, Version 2.0 (the "License");
      when(mockHandler.handleTransaction(eq(1234), same(p))).thenReturn(true);
      ShadowBinder.setCallingUid(originalUid);
      assertThat(result).isFalse();
import static org.mockito.ArgumentMatchers.any;
    } finally {
import org.mockito.junit.MockitoRule;
 *
import static org.mockito.ArgumentMatchers.eq;
import android.os.Parcel;

 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
/*
import static org.mockito.Mockito.never;
  @Rule public MockitoRule mocks = MockitoJUnit.rule();
 * distributed under the License is distributed on an "AS IS" BASIS,
      result = uid100OnlyHandler.handleTransaction(1234, p);

import org.robolectric.RobolectricTestRunner;
    try {
          newCallerFilteringHandler(1000, mockHandler);
    Parcel p = Parcel.obtain();
import static org.mockito.Mockito.when;
import org.mockito.Mock;
      verify(mockHandler, never()).handleTransaction(anyInt(), any());
 *     http://www.apache.org/licenses/LICENSE-2.0
      ShadowBinder.setCallingUid(9999);

      assertThat(result).isTrue();
  public void shouldIgnoreTransactionFromWrongUid() {
 *
import android.os.Binder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * you may not use this file except in compliance with the License.
 */

  }
      boolean result = uid100OnlyHandler.handleTransaction(1234, p);

import org.junit.runner.RunWith;
      verify(mockHandler).handleTransaction(1234, p);
import org.junit.Test;
  @Mock LeakSafeOneWayBinder.TransactionHandler mockHandler;
 * See the License for the specific language governing permissions and
import org.mockito.junit.MockitoJUnit;
}
import static io.grpc.binder.internal.TransactionUtils.newCallerFilteringHandler;
      LeakSafeOneWayBinder.TransactionHandler uid100OnlyHandler =
 * You may obtain a copy of the License at
      ShadowBinder.setCallingUid(1000);
@RunWith(RobolectricTestRunner.class)

 *
    int originalUid = Binder.getCallingUid();
