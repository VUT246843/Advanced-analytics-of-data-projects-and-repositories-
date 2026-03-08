        args[i] = Defaults.defaultValue(argTypes[i]);
          public Object get(Method method, int argPos, Class<?> clazz) {
      }
      }

        continue;
      if (method.getName().equals("build")) {
  }
@RunWith(JUnit4.class)
  private final ForwardingChannelBuilder2<?> testChannelBuilder = new TestBuilder();
    for (Method method : ManagedChannelBuilder.class.getDeclaredMethods()) {
  }

 *
import static org.mockito.Mockito.doReturn;
import com.google.common.base.Defaults;

 *
  public void allMethodsForwarded() throws Exception {
    ManagedChannel mockChannel = mock(ManagedChannel.class);
        new ForwardingTestUtil.ArgumentProvider() {
      if (method.getName().equals("maxInboundMetadataSize")) {
      assertThat(returnedValue).isSameInstanceAs(testChannelBuilder);
              return 1; // an arbitrary positive number
      if (Modifier.isStatic(method.getModifiers()) || Modifier.isPrivate(method.getModifiers())) {
              assertThat(argPos).isEqualTo(0);
package io.grpc;
        testChannelBuilder,
    doReturn(mockChannel).when(mockDelegate).build();
      Object returnedValue = method.invoke(testChannelBuilder, args);

      Object[] args = new Object[argTypes.length];

import java.lang.reflect.Method;
  }

      }
          }
 * limitations under the License.


import org.junit.runners.JUnit4;
        });
 * Copyright 2023 The gRPC Authors
  public void allBuilderMethodsReturnThis() throws Exception {
/**
      return mockDelegate;
    }
  @Test
  public void buildReturnsDelegateBuildByDefault() {
            }
      Class<?>[] argTypes = method.getParameterTypes();
import org.junit.Test;
/*
    assertThat(testChannelBuilder.build()).isSameInstanceAs(mockChannel);
    protected ManagedChannelBuilder<?> delegate() {
}
import org.junit.runner.RunWith;
            if (method.getName().equals("maxInboundMetadataSize")) {
public class ForwardingChannelBuilder2Test {

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
      }

  }
 * You may obtain a copy of the License at
import static com.google.common.truth.Truth.assertThat;
        mockDelegate,
 *
import java.lang.reflect.Modifier;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
    }
        args[0] = 1; // an arbitrary positive number
import java.util.Collections;
        Collections.emptyList(),
 */
        continue;
    ForwardingTestUtil.testMethodsForwarded(
    @Override
 */
 * Unless required by applicable law or agreed to in writing, software
        ManagedChannelBuilder.class,
      for (int i = 0; i < argTypes.length; i++) {


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final class TestBuilder extends ForwardingChannelBuilder2<TestBuilder> {
  @Test
          @Override
  private final ManagedChannelBuilder<?> mockDelegate = mock(ManagedChannelBuilder.class);
import static org.mockito.Mockito.mock;
  @Test
 * Unit tests for {@link ForwardingChannelBuilder2}.
            return null;
 * you may not use this file except in compliance with the License.
