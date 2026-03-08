import io.grpc.internal.ClientTransportFactory;
  @Override protected ClientTransportFactory newClientTransportFactory() {
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
  }
 * Unless required by applicable law or agreed to in writing, software
import org.junit.runner.RunWith;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)

import org.junit.runners.JUnit4;
 * distributed under the License is distributed on an "AS IS" BASIS,
    return NettyChannelBuilder
        .forAddress("localhost", 0)

 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
/*
 */
package io.grpc.netty;
public class NettyClientTransportFactoryTest extends AbstractClientTransportFactoryTest {
        .buildTransportFactory();
}
 *
 * you may not use this file except in compliance with the License.

 * Copyright 2016 The gRPC Authors
import io.grpc.internal.AbstractClientTransportFactoryTest;
