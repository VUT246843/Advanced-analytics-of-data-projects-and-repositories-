 *
    TokenAttachingTracerFactory factory = new TokenAttachingTracerFactory(delegate);
    assertThat(headers.get(GrpclbConstants.TOKEN_METADATA_KEY)).isNull();
package io.grpc.grpclb;
    Attributes transportAttrs =
    @Override
    ClientStreamTracer tracer = factory.newClientStreamTracer(info, headers);
    Attributes transportAttrs;
      this.headers = headers;
public class TokenAttachingTracerFactoryTest {
 *     http://www.apache.org/licenses/LICENSE-2.0
    Metadata headers;
    ClientStreamTracer.StreamInfo info = ClientStreamTracer.StreamInfo.newBuilder().build();
import static com.google.common.truth.Truth.assertThat;
 * distributed under the License is distributed on an "AS IS" BASIS,
    headers.put(GrpclbConstants.TOKEN_METADATA_KEY, "preexisting-token");
 * you may not use this file except in compliance with the License.
  public void noToken() {
        headers);

  }


    headers.put(GrpclbConstants.TOKEN_METADATA_KEY, "preexisting-token");
        Attributes.newBuilder().set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, Attributes.EMPTY).build();
    assertThat(headers.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("token0001");
import io.grpc.ClientStreamTracer;
  }
  public void nullDelegate() {
import io.grpc.internal.GrpcAttributes;
import static org.mockito.Mockito.mock;
    assertThat(fakeTracer.headers).isSameInstanceAs(headers);

  public void hasToken() {
      ClientStreamTracer.Factory.class,
/** Unit tests for {@link TokenAttachingTracerFactory}. */
import io.grpc.Attributes;
                ClientStreamTracer.StreamInfo info, Metadata headers) {
  private static final class FakeClientStreamTracer extends ClientStreamTracer {
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
 *
/*
        Attributes.newBuilder().set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, eagAttrs).build();
    tracer.streamCreated(transportAttrs, headers);

    public void streamCreated(Attributes transportAttrs, Metadata headers) {

          }));
        .set(GrpclbConstants.TOKEN_ATTRIBUTE_KEY, "token0001").build();
        Attributes.newBuilder().set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, Attributes.EMPTY).build(),
}
    TokenAttachingTracerFactory factory = new TokenAttachingTracerFactory(null);
 * You may obtain a copy of the License at

    // Preexisting token should be removed

    // Preexisting token should be replaced
    Attributes transportAttrs =
 * See the License for the specific language governing permissions and


    verify(delegate).newClientStreamTracer(same(info), same(headers));
  private static final FakeClientStreamTracer fakeTracer = new FakeClientStreamTracer();
    assertThat(headers.get(GrpclbConstants.TOKEN_METADATA_KEY)).isNull();
 * limitations under the License.

            public ClientStreamTracer newClientStreamTracer(
            }
    ClientStreamTracer.StreamInfo info = ClientStreamTracer.StreamInfo.newBuilder().build();
    assertThat(fakeTracer.transportAttrs).isSameInstanceAs(transportAttrs);
 * Unless required by applicable law or agreed to in writing, software
          new ClientStreamTracer.Factory() {
    ClientStreamTracer tracer = factory.newClientStreamTracer(info, headers);
      delegatesTo(
@RunWith(JUnit4.class)
    ClientStreamTracer.StreamInfo info = ClientStreamTracer.StreamInfo.newBuilder().build();
            @Override
import org.junit.Test;
import org.junit.runners.JUnit4;
    verify(delegate).newClientStreamTracer(same(info), same(headers));
    Metadata headers = new Metadata();
              return fakeTracer;
    assertThat(fakeTracer.transportAttrs).isSameInstanceAs(transportAttrs);
import static org.mockito.Mockito.verify;
    Metadata headers = new Metadata();
  }
  @Test
    ClientStreamTracer tracer = factory.newClientStreamTracer(info, headers);
  @Test
    Metadata headers = new Metadata();
    assertThat(tracer).isNotNull();

      this.transportAttrs = transportAttrs;
    TokenAttachingTracerFactory factory = new TokenAttachingTracerFactory(delegate);

import io.grpc.Metadata;

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
  private final ClientStreamTracer.Factory delegate = mock(
    }
 *
import static org.mockito.ArgumentMatchers.same;
    assertThat(fakeTracer.headers).isSameInstanceAs(headers);
    Attributes eagAttrs = Attributes.newBuilder()

    tracer.streamCreated(
    tracer.streamCreated(transportAttrs, headers);
import static org.mockito.AdditionalAnswers.delegatesTo;
 * Copyright 2019 The gRPC Authors
