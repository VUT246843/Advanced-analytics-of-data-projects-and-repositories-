 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private static final SecurityLevel SECURITY_LEVEL = SecurityLevel.PRIVACY_AND_INTEGRITY;
    @Override
import io.grpc.Attributes;
              ? Attributes.newBuilder()
      return TestMethodDescriptors.voidMethod();
        new DualCallCredentials(tlsCallCredentials, altsCallCredentials);
 * You may obtain a copy of the License at
    public String getAuthority() {
    RequestInfo requestInfo = new RequestInfoImpl(true);
    }
    }
import org.mockito.junit.MockitoRule;
    @Override
import org.mockito.Mock;
    verify(tlsCallCredentials, times(1)).applyRequestMetadata(requestInfo, null, null);
      return attrs;
  }
import io.grpc.CallCredentials.RequestInfo;
    verify(altsCallCredentials, times(1)).applyRequestMetadata(requestInfo, null, null);

import org.junit.Rule;
 */
      return SECURITY_LEVEL;
 * Unless required by applicable law or agreed to in writing, software
                  .build()

    }

  @Test
    public Attributes getTransportAttrs() {
    RequestInfoImpl(boolean hasAltsContext) {
        new DualCallCredentials(tlsCallCredentials, altsCallCredentials);

    verify(tlsCallCredentials, never()).applyRequestMetadata(any(), any(), any());
 * limitations under the License.

 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runner.RunWith;
      return AUTHORITY;
  public void invokeAltsCallCredentials() {
import io.grpc.MethodDescriptor;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
              : Attributes.EMPTY;
import io.grpc.alts.internal.AltsInternalContext;
 * you may not use this file except in compliance with the License.
    callCredentials.applyRequestMetadata(requestInfo, null, null);
  @Mock CallCredentials altsCallCredentials;
    DualCallCredentials callCredentials =
  private static final class RequestInfoImpl extends CallCredentials.RequestInfo {
 * Copyright 2024 The gRPC Authors
import static org.mockito.Mockito.any;
  @Mock CallCredentials tlsCallCredentials;
import io.grpc.alts.internal.AltsProtocolNegotiator;
import io.grpc.testing.TestMethodDescriptors;

    private Attributes attrs;



    public MethodDescriptor<?, ?> getMethodDescriptor() {
/** Unit tests for {@link DualCallCredentials}. */
    RequestInfo requestInfo = new RequestInfoImpl(false);
    @Override
                  .set(
  }
import org.junit.Test;
import static org.mockito.Mockito.times;


/*

import static org.mockito.Mockito.verify;
    }
public class DualCallCredentialsTest {
                      AltsInternalContext.getDefaultInstance())

 *     http://www.apache.org/licenses/LICENSE-2.0

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  @Test
 *
import io.grpc.CallCredentials;

import io.grpc.SecurityLevel;
    public SecurityLevel getSecurityLevel() {
package io.grpc.alts;
}
  }
 * See the License for the specific language governing permissions and
    @Override
      attrs =

                      AltsProtocolNegotiator.AUTH_CONTEXT_KEY,
@RunWith(JUnit4.class)

    }
    DualCallCredentials callCredentials =
          hasAltsContext
 *
    verify(altsCallCredentials, never()).applyRequestMetadata(any(), any(), any());
import org.mockito.junit.MockitoJUnit;
    callCredentials.applyRequestMetadata(requestInfo, null, null);
  private static final String AUTHORITY = "testauthority";
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.never;

  public void invokeTlsCallCredentials() {
