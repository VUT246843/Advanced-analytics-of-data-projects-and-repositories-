      public void transportReady() {}
 * See the License for the specific language governing permissions and
    listener.transportInUse(true);
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
}
      public void transportTerminated() {}
    assertEquals(attributes, listener.filterTransport(attributes));
      public void transportInUse(boolean inUse) {}

 *
      @Override
    assertNull(listener.filterTransport(null));
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
import io.grpc.Status;
        .set(Attributes.Key.create("foo"), "bar!")

import static org.junit.Assert.assertNull;
        .build();
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
      public void transportShutdown(Status s, DisconnectError e) {}
public class ManagedClientTransportTest {
 */
    listener.transportReady();
import static org.junit.Assert.assertEquals;
    // Test that the listener methods do not throw.
    ManagedClientTransport.Listener listener = new ManagedClientTransport.Listener() {
 * limitations under the License.
        .set(Attributes.Key.create("yolo"), "To be, or not to be?")
      @Override

    Attributes attributes = Attributes.newBuilder()
      @Override
import org.junit.Test;
@RunWith(JUnit4.class)
 * distributed under the License is distributed on an "AS IS" BASIS,
        .set(Attributes.Key.create("bar"), "foo?")
    listener.transportTerminated();

  }


  @Test
import io.grpc.Attributes;
import org.junit.runners.JUnit4;
    };

    listener.transportShutdown(Status.OK, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

package io.grpc.internal;
 *

 * Copyright 2024 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      @Override
  public void testListener() {


