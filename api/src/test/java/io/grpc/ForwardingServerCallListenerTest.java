  public final MockitoRule mocks = MockitoJUnit.rule();
 */
/*
import org.junit.Rule;
import org.junit.Before;
        ServerCall.Listener.class, serverCallListener, forwarder, Collections.<Method>emptyList());
}
 * distributed under the License is distributed on an "AS IS" BASIS,
  private ForwardingServerCallListener<Integer> forwarder;

 * Unless required by applicable law or agreed to in writing, software
import java.lang.reflect.Method;
import io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener;
  @Test
 *

  }

  @Test
import org.junit.runner.RunWith;
    forwarder = new SimpleForwardingServerCallListener<Integer>(serverCallListener) {};
  @Mock private ServerCall.Listener<Integer> serverCallListener;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
 *
  public void onMessage() {
@RunWith(JUnit4.class)
  public void allMethodsForwarded() throws Exception {
 *
  }
    verify(serverCallListener).onMessage(12345);
    ForwardingTestUtil.testMethodsForwarded(
import org.junit.runners.JUnit4;

 */
 * Copyright 2015 The gRPC Authors
import org.mockito.Mock;


  @Before
package io.grpc;
import org.junit.Test;
import static org.mockito.Mockito.verify;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Rule

 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0

 * Unit tests for {@link ForwardingServerCallListener}.
 * limitations under the License.
public class ForwardingServerCallListenerTest {

 * You may obtain a copy of the License at
import org.mockito.junit.MockitoRule;
  public void setUp() {

    forwarder.onMessage(12345);
import org.mockito.junit.MockitoJUnit;
import java.util.Collections;
