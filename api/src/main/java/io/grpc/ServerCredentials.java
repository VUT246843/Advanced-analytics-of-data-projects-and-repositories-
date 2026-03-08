 *
 * would only be used after {@code instanceof} checks (which must consider
 * <p>A {@code ServerCredential} provides server identity. They can also influence types of
 * limitations under the License.
/*
 * See the License for the specific language governing permissions and
 * <em>must</em> at least fully support {@link ChoiceServerCredentials}.
 * all types or even all possible configurations for types that are partially supported, but they
 *
 * implementation decision. Users should generally use the {@code ServerCredentials} type for
 */
 * encryption used and similar security configuration.
 * Represents a security configuration to be used for servers. There is no generic mechanism for
 * must support each implementation explicitly and separately. Consumers are not required to support
 *
 * Licensed under the Apache License, Version 2.0 (the "License");

package io.grpc;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
public abstract class ServerCredentials {}
 * <p>The concrete credential type should not be relevant to most users of the API and may be an
 * {@code ChoiceServerCredentials}!).
 * {@code ServerCredentials} instead of a concrete type to encourage this pattern. Concrete types
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
 *
 * variables instead of the concrete type. Freshly-constructed credentials should be returned as
 * you may not use this file except in compliance with the License.
 * processing arbitrary {@code ServerCredentials}; the consumer of the credential (the server)
/**
 * Copyright 2020 The gRPC Authors

