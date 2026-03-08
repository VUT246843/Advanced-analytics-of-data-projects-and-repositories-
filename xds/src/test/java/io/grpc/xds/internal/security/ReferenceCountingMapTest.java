    SslContextProvider valueFor3 = getTypedMock();
    verify(valueFor3, never()).close();
    SslContextProvider val = map.get(3);
    val = map.get(3);

    SslContextProvider valueFor4a = getTypedMock();
    SslContextProvider valueFor4 = getTypedMock();
import org.junit.Before;
      throws InterruptedException {

    try {
    when(mockFactory.create(4)).thenReturn(valueFor4);

    SslContextProvider valueFor3 = getTypedMock();

import org.junit.Rule;
  }
 * Unless required by applicable law or agreed to in writing, software
    SslContextProvider valueFor4 = getTypedMock();
    verify(valueFor4, times(1)).close();
import static com.google.common.truth.Truth.assertThat;
    verify(valueFor4, never()).close();
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    }
  @Mock
/*
    assertThat(val).isSameInstanceAs(valueFor3);
import org.mockito.junit.MockitoRule;
  ReferenceCountingMap<Integer, SslContextProvider> map;
    verify(valueFor3, times(1)).close();
  @Test
    // at this point ref-count is 1
    assertThat(val).isSameInstanceAs(valueFor4);
      assertThat(expected).hasMessageThat().contains("Releasing the wrong instance");
 * Copyright 2019 The gRPC Authors
  public void referenceCountingMap_distinctElements() throws InterruptedException {
      map.release(3, val4);
    assertThat(val).isSameInstanceAs(valueFor3);
      assertThat(expected).hasMessageThat().contains("No cached instance found for 4");
import static org.mockito.Mockito.times;
import org.junit.Test;
  @Test
  public void referenceCountingMap_excessRelease_expectException() throws InterruptedException {
    assertThat(map.release(3, val)).isNull();
    assertThat(val).isSameInstanceAs(valueFor4);
    SslContextProvider valueFor4 = getTypedMock();
 *
    when(mockFactory.create(3)).thenReturn(valueFor3);
    SslContextProvider val = map.get(4);
import io.grpc.xds.internal.security.ReferenceCountingMap.ValueFactory;
  @Rule public final MockitoRule mockitoRule = MockitoJUnit.rule();
 *
import org.mockito.junit.MockitoJUnit;
  @Test
    verify(valueFor3, times(1)).close();
  }
    SslContextProvider val4 = map.get(4);
import static org.mockito.Mockito.verify;
    // at this point ref-count is 0

    when(mockFactory.create(4)).thenReturn(valueFor4a);
      fail("exception expected");

package io.grpc.xds.internal.security;
  public void referenceCountingMap_releaseWrongElement_expectException()
/** Unit tests for {@link ReferenceCountingMap}. */

      fail("exception expected");
    try {
import static org.mockito.Mockito.never;
    // at this point ref-count is 2
    assertThat(valueFor4).isNotSameInstanceAs(valueFor4a);
}
  public void referenceCountingMap_releaseAndGet_differentInstance() throws InterruptedException {
    when(mockFactory.create(3)).thenReturn(valueFor3);
import static org.mockito.Mockito.mock;
  @Test
    SslContextProvider valueFor3 = getTypedMock();
 * you may not use this file except in compliance with the License.
 * limitations under the License.
    return mock(SslContextProvider.class);
    SslContextProvider unused = map.get(3);
    assertThat(val4).isSameInstanceAs(valueFor4);
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    val = map.get(4);
  private static SslContextProvider getTypedMock() {
    verify(valueFor3, never()).close();

  @Before
    assertThat(map.release(3, val3)).isNull();
  }
    // at this point ref-count is 0 and val is removed
    SslContextProvider val3 = map.get(3);
    when(mockFactory.create(4)).thenReturn(valueFor4);
    assertThat(val3).isSameInstanceAs(valueFor3);
    // at this point ref-count is 1

    SslContextProvider val = map.get(4);
  public void setUp() {
    // should get another instance for 4
    when(mockFactory.create(4)).thenReturn(valueFor4);
 */
    // now provide wrong key (3) and value (val4) combination
 * You may obtain a copy of the License at
    assertThat(map.release(4, val4)).isNull();
    assertThat(map.release(3, val)).isNull(); // after this ref-count is 0
  ValueFactory<Integer, SslContextProvider> mockFactory;
  }
  @Test
    map = new ReferenceCountingMap<>(mockFactory);
    when(mockFactory.create(4)).thenReturn(valueFor4);
import static org.junit.Assert.fail;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } catch (IllegalArgumentException expected) {
    SslContextProvider valueFor4 = getTypedMock();
  public void referenceCountingMap_getAndRelease_closeCalled() throws InterruptedException {

  }
      map.release(4, val);
    when(mockFactory.create(3)).thenReturn(valueFor3);


import org.junit.runner.RunWith;
import org.mockito.Mock;
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runners.JUnit4;
    } catch (IllegalArgumentException expected) {
    assertThat(val).isSameInstanceAs(valueFor4a);
import static org.mockito.Mockito.when;
public class ReferenceCountingMapTest {
@RunWith(JUnit4.class)

    map.release(4, val);
    }
    // verify it is a different instance from before
    SslContextProvider val4 = map.get(4);
    map.release(4, val);
 *

