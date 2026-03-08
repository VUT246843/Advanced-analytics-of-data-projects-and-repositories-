 *

public class ForwardingClientStreamTracerTest {
package io.grpc.internal;
  public void allMethodsForwarded() throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,
    protected ClientStreamTracer delegate() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
import java.lang.reflect.Method;
import org.junit.runner.RunWith;
import java.util.Collections;
    @Override

        ClientStreamTracer.class,
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ClientStreamTracer;
 * limitations under the License.
 */
import org.junit.runners.JUnit4;
/*
  }
 * you may not use this file except in compliance with the License.
        mockDelegate,
        Collections.<Method>emptyList());
        new ForwardingClientStreamTracerTest.TestClientStreamTracer(),

  }
    ForwardingTestUtil.testMethodsForwarded(
import io.grpc.ForwardingTestUtil;
 * See the License for the specific language governing permissions and

  @Test
      return mockDelegate;

/** Unit tests for {@link ForwardingClientStreamTracer}. */
  private final ClientStreamTracer mockDelegate = mock(ClientStreamTracer.class);
 *
@RunWith(JUnit4.class)
}
import org.junit.Test;
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  private final class TestClientStreamTracer extends ForwardingClientStreamTracer {
import static org.mockito.Mockito.mock;
 * You may obtain a copy of the License at

 * Copyright 2021 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
