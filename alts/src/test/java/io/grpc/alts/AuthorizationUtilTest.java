    }
    }
    public void sendHeaders(Metadata headers) {
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
    assertThat(status.getDescription()).startsWith("Peer ALTS AuthContext not found");
        attrsBuilder.set(AltsProtocolNegotiator.AUTH_CONTEXT_KEY, altsContext);
    assertThat(status.getCode()).isEqualTo(Status.Code.OK);
      throw new AssertionError("Should not be called");
import io.grpc.ServerCall;
    @Override
    @Override

    @Override

/*

    public void close(Status status, Metadata trailers) {
    public Attributes getAttributes() {
    }

      throw new AssertionError("Should not be called");
    }
public final class AuthorizationUtilTest {
      if (peerServiceAccount != null) {
        AuthorizationUtil.clientAuthorizationCheck(
    assertThat(status.getCode()).isEqualTo(Status.Code.PERMISSION_DENIED);
import io.grpc.Status;
    public String getAuthority() {
    public void sendMessage(String message) {
import org.junit.Test;
    Status status =
      return attrs;
      throw new AssertionError("Should not be called");
  private static class FakeServerCall extends ServerCall<String, String> {
      }
        AuthorizationUtil.clientAuthorizationCheck(

      attrs = attrsBuilder.build();
    }
            new FakeServerCall(null), Lists.newArrayList("Alice"));
  @Test

    assertThat(status.getDescription()).endsWith("not authorized");

    @Override
/** Unit tests for {@link AuthorizationUtil}. */

import static com.google.common.truth.Truth.assertThat;
import io.grpc.alts.internal.Identity;
import io.grpc.alts.internal.HandshakerResult;

        AuthorizationUtil.clientAuthorizationCheck(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Metadata;
  }
    assertThat(status.getCode()).isEqualTo(Status.Code.PERMISSION_DENIED);
 * you may not use this file except in compliance with the License.
    @Override
    FakeServerCall(@Nullable String peerServiceAccount) {
                .setPeerIdentity(Identity.newBuilder().setServiceAccount(peerServiceAccount))
      throw new AssertionError("Should not be called");
  public void altsAuthorizationCheck() throws Exception {
@RunWith(JUnit4.class)

 */
import org.junit.runner.RunWith;
        HandshakerResult handshakerResult =
import io.grpc.MethodDescriptor;
 * limitations under the License.
    public MethodDescriptor<String, String> getMethodDescriptor() {

import com.google.common.collect.Lists;
    @Override
import javax.annotation.Nullable;
      throw new AssertionError("Should not be called");
 * You may obtain a copy of the License at
import io.grpc.Attributes;
    @Override
    }
    }
}
 *
    }
  }
    status =
            HandshakerResult.newBuilder()

            new FakeServerCall("Alice"), Lists.newArrayList("Alice", "Bob"));
    public void request(int numMessages) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runners.JUnit4;
      Attributes.Builder attrsBuilder = Attributes.newBuilder();
 * Copyright 2019 The gRPC Authors
package io.grpc.alts;
    final Attributes attrs;

 *
 *     http://www.apache.org/licenses/LICENSE-2.0
    status =
                .build();
      throw new AssertionError("Should not be called");
    public boolean isCancelled() {
        AltsInternalContext altsContext = new AltsInternalContext(handshakerResult);
      throw new AssertionError("Should not be called");
    @Override

            new FakeServerCall("Alice"), Lists.newArrayList("Bob", "Joe"));
 * See the License for the specific language governing permissions and
import io.grpc.alts.internal.AltsInternalContext;
import io.grpc.alts.internal.AltsProtocolNegotiator;

