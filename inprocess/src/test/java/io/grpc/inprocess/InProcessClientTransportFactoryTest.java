 * See the License for the specific language governing permissions and
 *
 */
 * You may obtain a copy of the License at
import io.grpc.internal.ClientTransportFactory;

  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
/*
package io.grpc.inprocess;
 * Copyright 2016 The gRPC Authors
import org.junit.runner.RunWith;
 * Licensed under the Apache License, Version 2.0 (the "License");

  @Override
 * Unless required by applicable law or agreed to in writing, software
}
 *

 *     http://www.apache.org/licenses/LICENSE-2.0
 *
@RunWith(JUnit4.class)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return InProcessChannelBuilder.forName("test-transport").buildTransportFactory();
  protected ClientTransportFactory newClientTransportFactory() {
import org.junit.runners.JUnit4;

public class InProcessClientTransportFactoryTest extends AbstractClientTransportFactoryTest {
 * you may not use this file except in compliance with the License.
import io.grpc.internal.AbstractClientTransportFactoryTest;
