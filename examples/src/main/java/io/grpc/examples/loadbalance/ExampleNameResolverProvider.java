 *


    @Override

 * You may obtain a copy of the License at
import java.net.URI;
    protected boolean isAvailable() {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
 * Copyright 2022 The gRPC Authors
import io.grpc.NameResolver;
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
package io.grpc.examples.loadbalance;
        return true;
 */
 * Unless required by applicable law or agreed to in writing, software
    @Override
}
    @Override
 *
 * limitations under the License.
    public String getDefaultScheme() {


        return exampleScheme;
 *
    }
        return 5;

 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.NameResolverProvider;
 * you may not use this file except in compliance with the License.

    protected int priority() {
 * See the License for the specific language governing permissions and
    }
    @Override
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
        return new ExampleNameResolver(targetUri);
 * distributed under the License is distributed on an "AS IS" BASIS,
import static io.grpc.examples.loadbalance.LoadBalanceClient.exampleScheme;
    }
public class ExampleNameResolverProvider extends NameResolverProvider {
    // gRPC choose the first NameResolverProvider that supports the target URI scheme.
