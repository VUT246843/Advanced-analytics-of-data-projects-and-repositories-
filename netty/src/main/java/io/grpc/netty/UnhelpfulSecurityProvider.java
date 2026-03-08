
}
  }
  private static final long serialVersionUID = 0;
 * limitations under the License.
 *
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0

 *
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.netty;
 * You may obtain a copy of the License at
import java.security.Provider;
 */
 * See the License for the specific language governing permissions and
 * Copyright 2021 The gRPC Authors
final class UnhelpfulSecurityProvider extends Provider {
    super("UnhelpfulSecurityProvider", 0.0, "A Provider that provides nothing");
 * distributed under the License is distributed on an "AS IS" BASIS,

/**
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
 */
  public UnhelpfulSecurityProvider() {

/*
  @SuppressWarnings("deprecation") // double-based constructor deprecated in Java 9
 * A stand-in provider when you must provide a provider but you don't actually have one.
