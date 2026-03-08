  public void setUp() {
  @Rule
          protected ServerCall<Integer, Integer> delegate() {
/**
import java.util.Collections;
import org.junit.runner.RunWith;
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
  private ForwardingServerCall<Integer, Integer> forwarder;
        new ForwardingServerCall<Integer, Integer>() {
  }
  @Test
package io.grpc;
public class ForwardingServerCallTest {
        };
 * See the License for the specific language governing permissions and
import org.mockito.junit.MockitoRule;

 */
  public void sendMessage() {
import org.mockito.Mock;
  @Before
import org.junit.runners.JUnit4;
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  public final MockitoRule mocks = MockitoJUnit.rule();
        ServerCall.class, serverCall, forwarder, Collections.<Method>emptyList());
 * You may obtain a copy of the License at
            return serverCall;
import org.junit.Rule;
import org.junit.Test;
    verify(serverCall).sendMessage(12345);
@RunWith(JUnit4.class)
import org.junit.Before;

 *


 * you may not use this file except in compliance with the License.
 * Unit tests for {@link ForwardingServerCall}.
}
    forwarder.sendMessage(12345);
import org.mockito.junit.MockitoJUnit;

          @Override

 * Unless required by applicable law or agreed to in writing, software

import java.lang.reflect.Method;
          }

 *
  }
 * Copyright 2023 The gRPC Authors
  public void allMethodsForwarded() throws Exception {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * limitations under the License.
  }
  @Test
  @Mock private ServerCall<Integer, Integer> serverCall;
import static org.mockito.Mockito.verify;

    ForwardingTestUtil.testMethodsForwarded(
    forwarder =
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
