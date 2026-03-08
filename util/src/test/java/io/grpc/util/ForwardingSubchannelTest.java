 * See the License for the specific language governing permissions and
        Arrays.asList(Subchannel.class.getMethod("getAddresses")));
 * Unless required by applicable law or agreed to in writing, software
import org.junit.Test;
  }

    ForwardingTestUtil.testMethodsForwarded(
public class ForwardingSubchannelTest {
}
import io.grpc.LoadBalancer.Subchannel;
    @Override
/*
package io.grpc.util;

@RunWith(JUnit4.class)
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ForwardingTestUtil;
 * you may not use this file except in compliance with the License.
        Subchannel.class,
/** Unit tests for {@link ForwardingSubchannel}. */
  public void allMethodsForwarded() throws Exception {
      return mockDelegate;
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
 *

 *
import static org.mockito.Mockito.mock;
    }
import java.util.Arrays;
 * Copyright 2018 The gRPC Authors
  @Test
        mockDelegate,

    protected Subchannel delegate() {
  private final class TestSubchannel extends ForwardingSubchannel {
  }
 * limitations under the License.

import org.junit.runner.RunWith;
 */
import org.junit.runners.JUnit4;

 * You may obtain a copy of the License at
 *
  private final Subchannel mockDelegate = mock(Subchannel.class);
        new TestSubchannel(),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
