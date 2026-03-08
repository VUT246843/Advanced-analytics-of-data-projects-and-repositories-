 *
 * you may not use this file except in compliance with the License.

package io.grpc.okhttp;
 *
 * Unless required by applicable law or agreed to in writing, software
public class OkHttpClientTransportFactoryTest extends AbstractClientTransportFactoryTest {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
  protected ClientTransportFactory newClientTransportFactory() {

    return OkHttpChannelBuilder.forAddress("localhost", 0)
 * Copyright 2016 The gRPC Authors
 * You may obtain a copy of the License at
@RunWith(JUnit4.class)
  }
import io.grpc.internal.ClientTransportFactory;

 */
import org.junit.runners.JUnit4;
 * See the License for the specific language governing permissions and
 *
        .buildTransportFactory();
import org.junit.runner.RunWith;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
}
import io.grpc.internal.AbstractClientTransportFactoryTest;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
