  }
  @Test
import io.grpc.Attributes;
 *
        .build());
  }
/*
    AltsContext context = AltsContextUtil.createFrom(call);
  public void createFromClient_altsInternalContext() {
import io.grpc.alts.internal.Identity;
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, AltsInternalContext.getDefaultInstance())
    assertEquals(SecurityLevel.INTEGRITY_AND_PRIVACY, context.getSecurityLevel());
    AltsContext context = AltsContextUtil.createFrom(Attributes.newBuilder()
 * limitations under the License.
@RunWith(JUnit4.class)
  }
 *
  @Test

  public void check_unexpectedAttributeValueType() {

 * distributed under the License is distributed on an "AS IS" BASIS,
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, new AltsInternalContext(handshakerResult))

    assertEquals("remote@peer", context.getPeerServiceAccount());
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, new AltsInternalContext(handshakerResult))
 *
  }
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, new AltsInternalContext(handshakerResult))
  @Test
    assertTrue(AltsContextUtil.check(Attributes.newBuilder()
    HandshakerResult handshakerResult =
 */

  }
  }
import org.junit.Test;
    assertTrue(AltsContextUtil.check(call));

            .setLocalIdentity(Identity.newBuilder().setServiceAccount("local@peer"))
import org.junit.runner.RunWith;
            .setLocalIdentity(Identity.newBuilder().setServiceAccount("local@peer"))

  @Test(expected = IllegalArgumentException.class)

import io.grpc.alts.internal.AltsProtocolNegotiator;
  public void createFrom_noAttributeValue() {
public class AltsContextUtilTest {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        HandshakerResult.newBuilder()

import static org.mockito.Mockito.mock;
import io.grpc.alts.AltsContext.SecurityLevel;
  }
 * Unless required by applicable law or agreed to in writing, software
            .build();

        .build());
import io.grpc.alts.internal.HandshakerResult;
        HandshakerResult.newBuilder()
import static org.mockito.Mockito.when;
        .build()));
    assertEquals("remote@peer", context.getPeerServiceAccount());
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, new Object())
    ClientCall<?,?> call = mock(ClientCall.class);
import io.grpc.ClientCall;
  @Test
        .build()));
            .setLocalIdentity(Identity.newBuilder().setServiceAccount("local@peer"))
    ClientCall<?,?> call = mock(ClientCall.class);
            .setPeerIdentity(Identity.newBuilder().setServiceAccount("remote@peer"))
    when(call.getAttributes()).thenReturn(Attributes.newBuilder()
        .build());
}
import static org.junit.Assert.assertFalse;
    ServerCall<?,?> call = mock(ServerCall.class);
    assertEquals("local@peer", context.getLocalServiceAccount());
    assertFalse(AltsContextUtil.check(Attributes.newBuilder().build()));
 * you may not use this file except in compliance with the License.
    when(call.getAttributes()).thenReturn(Attributes.newBuilder()


    ServerCall<?,?> call = mock(ServerCall.class);
    assertEquals("remote@peer", context.getPeerServiceAccount());

        .build());
  }
  }
        HandshakerResult.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, AltsInternalContext.getDefaultInstance())
        .set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, AltsInternalContext.getDefaultInstance())
  @Test
  public void check_altsInternalContext() {
import io.grpc.ServerCall;
            .build();
    assertFalse(AltsContextUtil.check(Attributes.newBuilder()

    assertTrue(AltsContextUtil.check(call));

  public void createFromServer_altsInternalContext() {
            .setPeerIdentity(Identity.newBuilder().setServiceAccount("remote@peer"))
import org.junit.runners.JUnit4;
    when(call.getAttributes()).thenReturn(Attributes.newBuilder()
  @Test
  @Test

import static org.junit.Assert.assertEquals;
package io.grpc.alts;
 * See the License for the specific language governing permissions and
  public void check_noAttributeValue() {
  public void checkServer_altsInternalContext() {

import io.grpc.alts.internal.AltsInternalContext;

  @Test
/** Unit tests for {@link AltsContextUtil}. */

            .build();
        .build());
            .setPeerIdentity(Identity.newBuilder().setServiceAccount("remote@peer"))
import static org.junit.Assert.assertTrue;
 * You may obtain a copy of the License at

    HandshakerResult handshakerResult =
 *     http://www.apache.org/licenses/LICENSE-2.0
    when(call.getAttributes()).thenReturn(Attributes.newBuilder()
    AltsContextUtil.createFrom(Attributes.newBuilder().build());
  public void checkClient_altsInternalContext() {
 * Copyright 2018 The gRPC Authors
    HandshakerResult handshakerResult =
  public void createFrom_altsInternalContext() {

    AltsContext context = AltsContextUtil.createFrom(call);
