 *
import io.grpc.Attributes;
   *
  public static AltsContext createFrom(ClientCall<?, ?> call) {
    Object authContext = attributes.get(AltsProtocolNegotiator.AUTH_CONTEXT_KEY);
   *
/** Utility class for {@link AltsContext}. */
    return check(call.getAttributes());
   * @param attributes the {@link Attributes} to check
 * limitations under the License.

   * Checks if the {@link Attributes} contains ALTS information.
   * Checks if the {@link ClientCall} contains ALTS information.
  /**
    return createFrom(call.getAttributes());
 * You may obtain a copy of the License at
 */
   * @return the created {@link AltsContext}
   * @return true, if the {@link ClientCall} contains ALTS information and false otherwise.
   *
 *
package io.grpc.alts;


    return authContext instanceof AltsInternalContext;
 * Copyright 2018 The gRPC Authors
    Object authContext = attributes.get(AltsProtocolNegotiator.AUTH_CONTEXT_KEY);
 * Unless required by applicable law or agreed to in writing, software
  /**
    return createFrom(call.getAttributes());
}
  public static AltsContext createFrom(ServerCall<?, ?> call) {
  public static boolean check(Attributes attributes) {
   */
   */
   * @param call the {@link ClientCall} to check
   * @param call the {@link ServerCall} to check
   *
   * @throws IllegalArgumentException if the {@link ClientCall} has no ALTS information.
  /**
    return check(call.getAttributes());
  }
 * you may not use this file except in compliance with the License.
import io.grpc.ServerCall;
  public static boolean check(ClientCall<?, ?> call) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 *

  }
 * See the License for the specific language governing permissions and
   */
   *
  }
   * @throws IllegalArgumentException if the {@link ServerCall} has no ALTS information.
   * @return the created {@link AltsContext}
   */
    }
   * @param call the {@link ClientCall} containing the ALTS information
/*

 * Licensed under the Apache License, Version 2.0 (the "License");
  }
   * @return the created {@link AltsContext}
  public static AltsContext createFrom(Attributes attributes) {
import io.grpc.ExperimentalApi;
import io.grpc.alts.internal.AltsInternalContext;
import io.grpc.alts.internal.AltsProtocolNegotiator;
  /**
  /**

   */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/7864")
public final class AltsContextUtil {
   * @param attributes the {@link Attributes} containing the ALTS information

   *
    return new AltsContext((AltsInternalContext) authContext);
  public static boolean check(ServerCall<?, ?> call) {
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Creates an {@link AltsContext} from ALTS context information in the {@link ServerCall}.
   * Creates an {@link AltsContext} from ALTS context information in the {@link ClientCall}.

   * @throws IllegalArgumentException if the {@link Attributes} has no ALTS information.

      throw new IllegalArgumentException("No ALTS context information found");
  }
   * Creates an {@link AltsContext} from ALTS context information in the {@link Attributes}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Checks if the {@link ServerCall} contains ALTS information.
import io.grpc.ClientCall;
    if (!(authContext instanceof AltsInternalContext)) {
  private AltsContextUtil() {}
   */
   * @return true, if the {@link Attributes} contains ALTS information and false otherwise.
  /**
   * @return true, if the {@link ServerCall} contains ALTS information and false otherwise.

  }
   * @param call the {@link ServerCall} containing the ALTS information
