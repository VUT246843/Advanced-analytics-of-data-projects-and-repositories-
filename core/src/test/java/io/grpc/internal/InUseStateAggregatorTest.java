
    aggregator.updateObjectInUse(objectTwo, false);
import org.junit.Before;
  @Test
      }
  @Before
  private InUseStateAggregator<String> aggregator;
@RunWith(JUnit4.class)
}
 * Unit tests for {@link InUseStateAggregator}.
      }
 */
    aggregator.updateObjectInUse(objectTwo, true);
 *

 */
 *
    aggregator.updateObjectInUse(objectThree, true);
    String objectThree = "3";

    aggregator.updateObjectInUse(objectOne, true);
  }
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
  public void setUp() {

package io.grpc.internal;
      protected void handleNotInUse() {
 * you may not use this file except in compliance with the License.
/*
    String objectTwo = "2";
    String objectOne = "1";
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2021 The gRPC Authors
public class InUseStateAggregatorTest {

    };
import static org.junit.Assert.assertTrue;
  }

      protected void handleInUse() {
    assertTrue(aggregator.anyObjectInUse(objectOne));

import org.junit.runners.JUnit4;
import org.junit.runner.RunWith;
    assertTrue(aggregator.anyObjectInUse(objectOne, objectThree));
 * Licensed under the Apache License, Version 2.0 (the "License");

 * You may obtain a copy of the License at

import org.junit.Test;
    aggregator = new InUseStateAggregator<String>() {

  public void anyObjectInUse() {

      @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
      @Override
    assertTrue(aggregator.anyObjectInUse(objectOne, objectTwo, objectThree));
 *
