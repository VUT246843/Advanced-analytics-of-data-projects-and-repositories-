  private final ForwardingChannelBuilder<?> testChannelBuilder = new TestBuilder();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unit tests for {@link ForwardingChannelBuilder}.
import java.lang.reflect.Method;
            if (method.getName().equals("maxInboundMetadataSize")) {
 * Copyright 2017 The gRPC Authors
            return null;
        args[i] = Defaults.defaultValue(argTypes[i]);

  }
 * You may obtain a copy of the License at

  }
  public void allBuilderMethodsReturnThis() throws Exception {
/*
  public void buildReturnsDelegateBuildByDefault() {
import org.junit.Test;
 * See the License for the specific language governing permissions and
  @Test
  private final ManagedChannelBuilder<?> mockDelegate = mock(ManagedChannelBuilder.class);
        });
 *
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0

            }
    @SuppressWarnings("deprecation")
      Class<?>[] argTypes = method.getParameterTypes();
}
    protected ManagedChannelBuilder<?> delegate() {
  private final class TestBuilder extends ForwardingChannelBuilder<TestBuilder> {

      if (method.getName().equals("maxInboundMetadataSize")) {
 */
  @Test
      }
 * Unless required by applicable law or agreed to in writing, software
  }
  }
 * you may not use this file except in compliance with the License.
import java.util.Collections;
/**
      if (method.getName().equals("build")) {
public class ForwardingChannelBuilderTest {
        args[0] = 1; // an arbitrary positive number
        testChannelBuilder,

    @Override

        new ForwardingTestUtil.ArgumentProvider() {
      Object returnedValue = method.invoke(testChannelBuilder, args);
          @Override
        mockDelegate,
      assertThat(returnedValue).isSameInstanceAs(testChannelBuilder);
        ManagedChannelBuilder.class,
      }
 *
      }
@RunWith(JUnit4.class)
        continue;
    assertThat(testChannelBuilder.build()).isSameInstanceAs(mockChannel);
import org.junit.runner.RunWith;
package io.grpc;

    }
        continue;
    }
        Collections.<Method>emptyList(),
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test

    for (Method method : ManagedChannelBuilder.class.getDeclaredMethods()) {

 */
import static org.mockito.Mockito.doReturn;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Object[] args = new Object[argTypes.length];
    ForwardingTestUtil.testMethodsForwarded(
          }
import com.google.common.base.Defaults;

import java.lang.reflect.Modifier;
import static org.mockito.Mockito.mock;
    ManagedChannel mockChannel = mock(ManagedChannel.class);
      return mockDelegate;
 *
    doReturn(mockChannel).when(mockDelegate).build();
import static com.google.common.truth.Truth.assertThat;
  public void allMethodsForwarded() throws Exception {
          public Object get(Method method, int argPos, Class<?> clazz) {

              assertThat(argPos).isEqualTo(0);
      for (int i = 0; i < argTypes.length; i++) {
      }
import org.junit.runners.JUnit4;
              return 1; // an arbitrary positive number
      if (Modifier.isStatic(method.getModifiers()) || Modifier.isPrivate(method.getModifiers())) {

