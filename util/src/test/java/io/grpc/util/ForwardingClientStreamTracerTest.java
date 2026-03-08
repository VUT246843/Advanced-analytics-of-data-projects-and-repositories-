import java.lang.reflect.Method;
public class ForwardingClientStreamTracerTest {
 * Copyright 2019 The gRPC Authors


}
/** Unit tests for {@link ForwardingClientStreamTracer}. */
/*
import java.util.Collections;
      return mockDelegate;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @SuppressWarnings("deprecation")
 * See the License for the specific language governing permissions and
  private final class TestClientStreamTracer extends ForwardingClientStreamTracer {
 *
  @Test
 * Unless required by applicable law or agreed to in writing, software
  public void allMethodsForwarded() throws Exception {

 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc.util;
import static org.mockito.Mockito.mock;
        Collections.<Method>emptyList());
import io.grpc.ClientStreamTracer;
import io.grpc.ForwardingTestUtil;
import org.junit.runners.JUnit4;
 * limitations under the License.
    }
 *

  }
 */
import org.junit.Test;
        ClientStreamTracer.class,

import org.junit.runner.RunWith;
        new ForwardingClientStreamTracerTest.TestClientStreamTracer(),
        mockDelegate,
@RunWith(JUnit4.class)
    @Override
 *
    protected ClientStreamTracer delegate() {
 *     http://www.apache.org/licenses/LICENSE-2.0

 * You may obtain a copy of the License at
    ForwardingTestUtil.testMethodsForwarded(
 * you may not use this file except in compliance with the License.
  private final ClientStreamTracer mockDelegate = mock(ClientStreamTracer.class);
  }
