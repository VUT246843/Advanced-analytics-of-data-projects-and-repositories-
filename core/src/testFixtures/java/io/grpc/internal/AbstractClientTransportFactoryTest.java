    transportFactory.close();
        new InetSocketAddress("localhost", 12345),
 *


        }
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");

package io.grpc.internal;
    transportFactory.close();
    ClientTransportFactory transportFactory = newClientTransportFactory();
  protected abstract ClientTransportFactory newClientTransportFactory();
 */
 *
  }
          @Override


          @Override
public abstract class AbstractClientTransportFactoryTest {
 *
/*
import org.junit.runners.JUnit4;
@RunWith(JUnit4.class)
        new ClientTransportFactory.ClientTransportOptions(),

import io.grpc.ChannelLogger;
          public void log(ChannelLogLevel level, String message) {}
    );
  @Test(expected = IllegalStateException.class)
 * limitations under the License.
 * Copyright 2016 The gRPC Authors
    transportFactory.close();
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.net.InetSocketAddress;
  public void multipleCallsToCloseShouldNotThrow() {
 * you may not use this file except in compliance with the License.
    transportFactory.close();
    ClientTransportFactory transportFactory = newClientTransportFactory();
        new ChannelLogger() {

import org.junit.runner.RunWith;
          public void log(ChannelLogLevel level, String messageFormat, Object... args) {}
}
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
    transportFactory.newClientTransport(
  public void newClientTransportAfterCloseShouldThrow() {
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Test;
  }

