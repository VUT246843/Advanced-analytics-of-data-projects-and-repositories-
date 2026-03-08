 */
package io.grpc.util;
  }
import org.junit.runner.RunWith;
    @Override
    }
 *
      return mockDelegate;
            LoadBalancer.class.getMethod("acceptResolvedAddresses", ResolvedAddresses.class)));

 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
        mockDelegate,
 * You may obtain a copy of the License at
/*

import io.grpc.LoadBalancer;

public class ForwardingLoadBalancerTest {
import static org.mockito.Mockito.mock;
 *

import org.junit.Test;
/** Unit tests for {@link ForwardingLoadBalancer}. */
        Arrays.asList(

@RunWith(JUnit4.class)
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2018 The gRPC Authors
}
 * limitations under the License.

import io.grpc.ForwardingTestUtil;
import io.grpc.LoadBalancer.ResolvedAddresses;
  public void allMethodsForwarded() throws Exception {
 * See the License for the specific language governing permissions and
  private final LoadBalancer mockDelegate = mock(LoadBalancer.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Arrays;
  private final class TestBalancer extends ForwardingLoadBalancer {
 * you may not use this file except in compliance with the License.
        LoadBalancer.class,
        new TestBalancer(),
    ForwardingTestUtil.testMethodsForwarded(
    protected LoadBalancer delegate() {
