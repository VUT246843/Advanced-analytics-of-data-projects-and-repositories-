import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
            } else if (clazz.equals(List.class)) {
        new ForwardingTestUtil.ArgumentProvider() {
          }
 *
import io.grpc.LoadBalancer;
          @Override
 * limitations under the License.
        LoadBalancer.Helper.class,
            if (clazz.equals(EquivalentAddressGroup.class)) {
import org.junit.Test;
import java.util.Arrays;

@RunWith(JUnit4.class)
    }
 *
 * Copyright 2018 The gRPC Authors
          public Object get(Method method, int argPos, Class<?> clazz) {
        Collections.<Method>emptyList(),
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final LoadBalancer.Helper mockDelegate = mock(LoadBalancer.Helper.class);
 * You may obtain a copy of the License at
              return Collections.emptyList();

 */
 * distributed under the License is distributed on an "AS IS" BASIS,
public class ForwardingLoadBalancerHelperTest {
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
    @Override
  }
        new TestHelper(),
 * you may not use this file except in compliance with the License.
    ForwardingTestUtil.testMethodsForwarded(


  }
/*
            return null;
              return new EquivalentAddressGroup(Arrays.asList(mockAddr));
    final SocketAddress mockAddr = mock(SocketAddress.class);
            }
  private final class TestHelper extends ForwardingLoadBalancerHelper {
      return mockDelegate;
/** Unit tests for {@link ForwardingLoadBalancerHelper}. */
    protected LoadBalancer.Helper delegate() {
package io.grpc.util;
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void allMethodsForwarded() throws Exception {
import java.lang.reflect.Method;
import io.grpc.EquivalentAddressGroup;
import io.grpc.ForwardingTestUtil;
        });
import java.util.List;
import java.util.Collections;
        mockDelegate,

import static org.mockito.Mockito.mock;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
import java.net.SocketAddress;

}
