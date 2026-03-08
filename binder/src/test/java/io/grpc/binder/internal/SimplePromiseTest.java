  }
    assertThrows(NullPointerException.class, () -> promise.set(null));
        assertThrows(
    promise.runWhenSet(mockListener1);
    promise.runWhenSet(mockListener1);
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(e).hasMessageThat().isEqualTo("Already set!");
    Listener<String> throwingListener =
    // A listener that will throw when notified.
@RunWith(JUnit4.class)
    assertThat(e).hasMessageThat().isEqualTo("Not yet set!");


          throw new UnsupportedOperationException("Listener failed");

        };
import static com.google.common.truth.Truth.assertThat;


 *
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.mockito.InOrder;
  @Test
import org.junit.Before;
  @Mock private Listener<String> mockListener2;


  @Test
import static org.mockito.Mockito.never;
 * you may not use this file except in compliance with the License.
    InOrder inOrder = inOrder(mockListener1, mockListener2);
  }
    IllegalStateException e = assertThrows(IllegalStateException.class, () -> promise.get());
    // Should have been called immediately.
 *
  @Test
        assertThrows(IllegalStateException.class, () -> promise.set("another value"));
import static org.mockito.Mockito.verify;
  }
import org.mockito.junit.MockitoJUnit;
  }
  public void get_beforeFulfilled_throws() {
    UnsupportedOperationException e =
  public void set_calledTwice_throws() {
  @Before
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
        };
 */
  public void listenerThrows_whenAddedAfterSet_propagatesException() {
import org.junit.runner.RunWith;
    Listener<String> throwingListener =
  @Test
  }
/*
            UnsupportedOperationException.class, () -> promise.runWhenSet(throwingListener));
    promise.set(FULFILLED_VALUE);
  public void set_withNull_throws() {
  }



  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void setUp() {
import static org.junit.Assert.assertThrows;
}
    // Should not have been called yet.
import org.junit.Test;

        (value) -> {
  @Mock private Listener<String> mockListener1;
  @Test
  @Test
    assertThat(e).hasMessageThat().isEqualTo("Listener failed");
    promise.set(FULFILLED_VALUE);
    // A listener that will throw when notified.
 * You may obtain a copy of the License at
import org.junit.runners.JUnit4;

    // Running the listener should throw immediately because the promise is already fulfilled.
    assertThat(e).hasMessageThat().isEqualTo("Listener failed");
  private SimplePromise<String> promise = new SimplePromise<>();
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Fulfilling the promise should now throw the exception from the listener.
    promise.set(FULFILLED_VALUE);
 * Copyright 2025 The gRPC Authors
  public void runWhenSet_beforeFulfill_listenerIsNotifiedUponSet() {

    assertThat(promise.get()).isEqualTo(FULFILLED_VALUE);

    promise.runWhenSet(throwingListener);
    IllegalStateException e =
    promise.runWhenSet(mockListener2);

  }
        assertThrows(UnsupportedOperationException.class, () -> promise.set(FULFILLED_VALUE));
  public void runWhenSet_afterSet_listenerIsNotifiedImmediately() {
import org.mockito.Mock;

    inOrder.verify(mockListener2).notify(FULFILLED_VALUE);
import org.mockito.junit.MockitoRule;
  }
 *
  @Test
package io.grpc.binder.internal;



  }
  public void multipleListeners_addedBeforeSet_allNotifiedInOrder() {
    UnsupportedOperationException e =
  public void get_afterFulfilled_returnsValue() {
  public void listenerThrows_duringSet_propagatesException() {
  @Test
    // Now it should be called.

  private static final String FULFILLED_VALUE = "a fulfilled value";
          throw new UnsupportedOperationException("Listener failed");


    promise.set(FULFILLED_VALUE);
        (value) -> {
    promise.set(FULFILLED_VALUE);
import org.junit.Rule;

 * Unless required by applicable law or agreed to in writing, software
    promise.runWhenSet(mockListener1);
public final class SimplePromiseTest {
    verify(mockListener1, times(1)).notify(FULFILLED_VALUE);
  @Test
    inOrder.verify(mockListener1).notify(FULFILLED_VALUE);

import io.grpc.binder.internal.SimplePromise.Listener;

import static org.mockito.Mockito.inOrder;
 * See the License for the specific language governing permissions and

    promise.set(FULFILLED_VALUE);
    verify(mockListener1, times(1)).notify(FULFILLED_VALUE);
    verify(mockListener1, never()).notify(FULFILLED_VALUE);
import static org.mockito.Mockito.times;
