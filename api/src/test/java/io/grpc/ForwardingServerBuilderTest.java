  public void buildReturnsDelegateBuildByDefault() {
 * distributed under the License is distributed on an "AS IS" BASIS,

/*
public class ForwardingServerBuilderTest {

import org.junit.Test;
import com.google.common.base.Defaults;
import static com.google.common.truth.Truth.assertThat;
      return mockDelegate;
import org.junit.runners.JUnit4;
}
  @Test
        testServerBuilder,

@RunWith(JUnit4.class)
 *
  public void allMethodsForwarded() throws Exception {
        mockDelegate,
  private final ForwardingServerBuilder<?> testServerBuilder = new TestBuilder();
        ServerBuilder.class,
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.lang.reflect.Method;
      Class<?>[] argTypes = method.getParameterTypes();
 * Unless required by applicable law or agreed to in writing, software
package io.grpc;
import java.util.Collections;
 * limitations under the License.

import java.lang.reflect.Modifier;
          || Modifier.isFinal(method.getModifiers())) {
 * Copyright 2020 The gRPC Authors

    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        continue;
  private final ServerBuilder<?> mockDelegate = mock(ServerBuilder.class);
    Server server = mock(Server.class);
    ForwardingTestUtil.testMethodsForwarded(
 *
    }
      Object[] args = new Object[argTypes.length];
    for (Method method : ServerBuilder.class.getDeclaredMethods()) {
import static org.mockito.Mockito.doReturn;
  }
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
        args[i] = Defaults.defaultValue(argTypes[i]);
      }
  public void allBuilderMethodsReturnThis() throws Exception {
  @Test
      Object returnedValue = method.invoke(testServerBuilder, args);
  private final class TestBuilder extends ForwardingServerBuilder<TestBuilder> {
 */
      for (int i = 0; i < argTypes.length; i++) {
/**
import static org.mockito.Mockito.mock;

        Collections.<Method>emptyList());
 * you may not use this file except in compliance with the License.

 * You may obtain a copy of the License at
      if (method.getName().equals("build")) {
      }
    assertThat(testServerBuilder.build()).isSameInstanceAs(server);

    @Override
 * Unit tests for {@link ForwardingServerBuilder}.
      assertThat(returnedValue).isSameInstanceAs(testServerBuilder);
import org.junit.runner.RunWith;
          || Modifier.isPrivate(method.getModifiers())
      if (Modifier.isStatic(method.getModifiers())
  @Test
    doReturn(server).when(mockDelegate).build();

 * See the License for the specific language governing permissions and
      }
    protected ServerBuilder<?> delegate() {
  }

  }

  }
        continue;
