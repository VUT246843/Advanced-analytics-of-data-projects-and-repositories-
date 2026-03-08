import com.google.common.base.Defaults;
            UnsupportedOperationException.class, ex.getCause().getClass());
@RunWith(JUnit4.class)
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.lang.reflect.Method;
 *
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
import java.lang.reflect.Modifier;
/** Unit tests for {@link AbstractHttp2Headers}. */

      Object[] args = new Object[params.length];
import static org.junit.Assert.fail;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      for (int i = 0; i < params.length; i++) {
        throw new AssertionError("Failure with method: " + method, ex);
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runner.RunWith;
      } catch (InvocationTargetException ex) {
        method.invoke(headers, args);
  public void allMethodsAreUnsupported() {
    }
package io.grpc.netty;
    Http2Headers headers = new AbstractHttp2Headers() {};
 *
        continue;
import static org.junit.Assert.assertEquals;
      try {

      }
  @Test

import java.lang.reflect.InvocationTargetException;
 * Copyright 2016 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
 *
      if (!Modifier.isAbstract(method.getModifiers())) {
import org.junit.Test;
      Class<?>[] params = method.getParameterTypes();
import org.junit.runners.JUnit4;

  }
}
 */
public class AbstractHttp2HeadersTest {
import io.netty.handler.codec.http2.Http2Headers;
/*
        fail("Expected exception for method: " + method);
        assertEquals("For method: " + method,
      }
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
    for (Method method : Http2Headers.class.getMethods()) {
        args[i] = Defaults.defaultValue(params[i]);
      // Avoid Java 8 default methods, without requiring Java 8 with isDefault()
 * You may obtain a copy of the License at
      } catch (Exception ex) {
