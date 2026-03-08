@RunWith(JUnit4.class)
      public void onAddresses(List<EquivalentAddressGroup> servers, Attributes attributes) { }
    };
 */
  }
  public void allMethodsForwarded() throws Exception {
import java.lang.reflect.Method;
    String auth = "example.com";
import io.grpc.ForwardingTestUtil;
import io.grpc.Status;

  @Test
    verify(delegate).start(listener);
import io.grpc.NameResolver;
    forwarder.start(listener);
 * You may obtain a copy of the License at

      public void onError(Status error) { }
 * Unit tests for {@link ForwardingNameResolver}.
 *
  private final NameResolver delegate = mock(NameResolver.class);
    };
/**
/*
import static org.mockito.Mockito.verify;
    ForwardingTestUtil.testMethodsForwarded(
    assertEquals(auth, forwarder.getServiceAuthority());
import static org.mockito.Mockito.when;
  @Test
import org.junit.runner.RunWith;
 * Copyright 2017 The gRPC Authors
 *


  @SuppressWarnings("deprecation") // this will be removed in 1.21.0
import org.junit.Test;

import static org.junit.Assert.assertEquals;
  @Test
      @Override
 * Unless required by applicable law or agreed to in writing, software

 * you may not use this file except in compliance with the License.
}
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.EquivalentAddressGroup;

import java.util.Collections;

  @Test
      public void onResult(ResolutionResult result) {
package io.grpc.internal;
        Collections.<Method>emptyList());
  }
        forwarder,
      public void onError(Status error) { }
        delegate,
      @Override

      @Override
import java.util.List;
  public void start_observer() {
import io.grpc.NameResolver.ResolutionResult;
 * limitations under the License.

  }
 * See the License for the specific language governing permissions and
public class ForwardingNameResolverTest {
  public void getServiceAuthority() {
 */
import static org.mockito.Mockito.mock;
 * Licensed under the Apache License, Version 2.0 (the "License");

    NameResolver.Listener listener = new NameResolver.Listener() {
    forwarder.start(listener);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }
    NameResolver.Listener2 listener = new NameResolver.Listener2() {
  };

import io.grpc.Attributes;
    verify(delegate).start(listener);
import org.junit.runners.JUnit4;
  public void start_listener() {
    when(delegate.getServiceAuthority()).thenReturn(auth);

      @Override

        NameResolver.class,
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final NameResolver forwarder = new ForwardingNameResolver(delegate) {
 *
  }
