  @Test
    counter.add(2);
 * Copyright 2017 The gRPC Authors
    counter.add(2);
    counter.add(2);
 *
public class ReflectionLongAdderCounterTest {

 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at

}
  @Test

  public void testIncrementMulti() {
  }
@RunWith(JUnit4.class)

    counter.add(1);
    counter.add(-2);
 */
    assertEquals(2, counter.value());
 * you may not use this file except in compliance with the License.

  }
    assertEquals(0, counter.value());
  @Test
  }
  }
 * Unless required by applicable law or agreed to in writing, software
  public void testInitialValue() {

 *
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void testNegativeValue() {
  public void testIncrement() {
 * limitations under the License.
  }
  public void testIncrementDelta() {
    assertEquals(3, counter.value());
  }
    counter.add(-1);
  private ReflectionLongAdderCounter counter = new ReflectionLongAdderCounter();
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;
import org.junit.runner.RunWith;
    assertEquals(1, counter.value());
package io.grpc.internal;

    assertEquals(-2, counter.value());
  @Test
import org.junit.Test;
/*

    counter.add(1);
import static org.junit.Assert.assertEquals;
  public void testDecrement() {
 *
  @Test
    assertEquals(1, counter.value());
