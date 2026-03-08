 * distributed under the License is distributed on an "AS IS" BASIS,
 */

import io.grpc.Context;

    static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY = Metadata.Key.of("Authorization", ASCII_STRING_MARSHALLER);
import io.grpc.Metadata;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software


 *
 * Copyright 2019 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static io.grpc.Metadata.ASCII_STRING_MARSHALLER;
 *
    static final String JWT_SIGNING_KEY = "L8hHXsaQOUjk5rg7XPGv4eL36anlCrkMz8CJ0i/8E/0=";

 */
}
 * You may obtain a copy of the License at
package io.grpc.examples.jwtauth;
 * you may not use this file except in compliance with the License.
 * Constants definition
    private Constant() {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
/**

 *
 * See the License for the specific language governing permissions and
        throw new AssertionError();
final class Constant {
 * limitations under the License.
/*
    static final Context.Key<String> CLIENT_ID_CONTEXT_KEY = Context.key("clientId");
    static final String BEARER_TYPE = "Bearer";
