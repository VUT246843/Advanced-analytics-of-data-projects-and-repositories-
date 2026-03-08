 * you may not use this file except in compliance with the License.
import io.grpc.internal.ManagedClientTransport;

      List<ServerStreamTracer.Factory> streamTracerFactories) {
/*
  }


  @Override
 *

        address, GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
  protected InternalServer newServer(
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
/** Unit tests for {@link InProcessTransport} with an anonymous server. */
  @Override
  }
}
import io.grpc.ServerStreamTracer;
  @After
@RunWith(JUnit4.class)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    assertThat(address.getServer()).isNull();
  }
 * limitations under the License.
package io.grpc.inprocess;
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.List;
import static com.google.common.truth.Truth.assertThat;
  public void tearDown() throws InterruptedException {
import org.junit.After;

    InProcessServerBuilder builder = InProcessServerBuilder.forAddress(address)
import org.junit.runner.RunWith;

 * Copyright 2021 The gRPC Authors

import io.grpc.internal.InternalServer;
  protected ManagedClientTransport newClientTransport(InternalServer server) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
        testAuthority(server), USER_AGENT, eagAttrs(), false, -1);
 *
    return new InProcessServer(builder, streamTracerFactories);
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;
 *
    super.tearDown();
import io.grpc.internal.GrpcUtil;
        .maxInboundMetadataSize(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE);
    return new InProcessTransport(
 */
public final class AnonymousInProcessTransportTest extends InProcessTransportTest {
  private AnonymousInProcessSocketAddress address = new AnonymousInProcessSocketAddress();
