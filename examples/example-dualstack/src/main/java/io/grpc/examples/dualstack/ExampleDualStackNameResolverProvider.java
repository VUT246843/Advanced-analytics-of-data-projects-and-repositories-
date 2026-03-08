 */
import io.grpc.NameResolverProvider;

        return exampleScheme;
    protected boolean isAvailable() {

    public String getDefaultScheme() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2024 The gRPC Authors
/*
    }
 *
        return true;
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
    // gRPC choose the first NameResolverProvider that supports the target URI scheme.
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
    }
import java.net.URI;
 * limitations under the License.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Override
}
 * distributed under the License is distributed on an "AS IS" BASIS,
    protected int priority() {
    }

import io.grpc.NameResolver;

    public static final String exampleScheme = "example";

    }
        return new ExampleDualStackNameResolver(targetUri);
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
    @Override

public class ExampleDualStackNameResolverProvider extends NameResolverProvider {
 *
        return 5;
 *
    @Override

package io.grpc.examples.dualstack;
    @Override
