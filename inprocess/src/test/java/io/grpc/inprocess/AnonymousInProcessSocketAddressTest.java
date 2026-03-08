  }
    addr.clearServer(server);
/*
@RunWith(JUnit4.class)
    AnonymousInProcessSocketAddress addr = new AnonymousInProcessSocketAddress();
 * You may obtain a copy of the License at
    AnonymousInProcessSocketAddress addr = new AnonymousInProcessSocketAddress();
  }
    InProcessServer server = createAnonymousServer();
    AnonymousInProcessSocketAddress addrC = new AnonymousInProcessSocketAddress();
  }
    addrA.setServer(server);
  public void setServerTwice() throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void clearServerWrongInstance() throws Exception {
    }
  }
    assertThat(addr.getServer()).isNull();
 *
 *
import org.junit.Test;
      fail("Expected IllegalStateException on attempt to clear the wrong server");
import com.google.common.testing.EqualsTester;
    InProcessServerBuilder builder = InProcessServerBuilder.forAddress(unused);
    new EqualsTester()
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    AnonymousInProcessSocketAddress addr = new AnonymousInProcessSocketAddress();
      fail("Expected IOException on attempt to set server twice");


public class AnonymousInProcessSocketAddressTest {
import java.util.Collections;
    try {
    } catch (IOException ioe) {
        .addEqualityGroup(addrA)
  @Test
    } catch (IllegalStateException ise) {
    InProcessServer server = createAnonymousServer();

 * you may not use this file except in compliance with the License.
import static org.junit.Assert.fail;
  }
        .testEquals();
  public void equality() throws IOException {
    AnonymousInProcessSocketAddress addr = new AnonymousInProcessSocketAddress();
    AnonymousInProcessSocketAddress unused = new AnonymousInProcessSocketAddress();
        .addEqualityGroup(addrB)

        .addEqualityGroup(addrC)
    InProcessServer server = createAnonymousServer();

    try {
    }
  @Test
    AnonymousInProcessSocketAddress addrA = new AnonymousInProcessSocketAddress();
    addr.setServer(createAnonymousServer());
  }

  @Test
    assertThat(addr.getServer()).isNull();
import org.junit.runner.RunWith;
    AnonymousInProcessSocketAddress addr = new AnonymousInProcessSocketAddress();
package io.grpc.inprocess;
      addr.clearServer(createAnonymousServer());
import java.io.IOException;
    return new InProcessServer(builder, Collections.<ServerStreamTracer.Factory>emptyList());

    addr.setServer(server);
      // Expected.
  public void clearServer() throws Exception {
 *
    addr.setServer(server);
import org.junit.runners.JUnit4;

  public void setServer() throws Exception {
    AnonymousInProcessSocketAddress addrB = new AnonymousInProcessSocketAddress();
    InProcessServer server = createAnonymousServer();
}

  @Test
    addr.setServer(server);
 * Unless required by applicable law or agreed to in writing, software
import static com.google.common.truth.Truth.assertThat;
    assertThat(addr.getServer()).isSameInstanceAs(server);

 */
    // Ensure two addresses with the same server are still distinct from each other.
import io.grpc.ServerStreamTracer;

/** Unit tests for {@link AnonymousInProcessSocketAddress}. */
 *     http://www.apache.org/licenses/LICENSE-2.0
      addr.setServer(server);
 * limitations under the License.
  public void defaultState() {
  }

 * See the License for the specific language governing permissions and
 * Copyright 2021 The gRPC Authors
      // Expected.
 * distributed under the License is distributed on an "AS IS" BASIS,
  private InProcessServer createAnonymousServer() {
    addrB.setServer(server);
  @Test
