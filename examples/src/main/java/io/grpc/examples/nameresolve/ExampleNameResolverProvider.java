 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0

    }
import io.grpc.NameResolver;
 */
}
 *
package io.grpc.examples.nameresolve;
    // gRPC choose the first NameResolverProvider that supports the target URI scheme.

 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
/*
public class ExampleNameResolverProvider extends NameResolverProvider {

    }
    @Override

    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2022 The gRPC Authors
import static io.grpc.examples.loadbalance.LoadBalanceClient.exampleScheme;
        return true;
    @Override
    }

 *
        return exampleScheme;
 *
        return 5;
 * Licensed under the Apache License, Version 2.0 (the "License");
    protected boolean isAvailable() {
 * Unless required by applicable law or agreed to in writing, software
    @Override
        return new ExampleNameResolver(targetUri);
    }
import io.grpc.NameResolverProvider;


 * You may obtain a copy of the License at
import java.net.URI;
    public String getDefaultScheme() {
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {

 * distributed under the License is distributed on an "AS IS" BASIS,
    protected int priority() {
