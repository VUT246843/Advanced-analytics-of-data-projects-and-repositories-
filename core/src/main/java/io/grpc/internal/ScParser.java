 */
      // TODO(ejona): We really don't want parsers throwing exceptions; they should return an error.
import io.grpc.NameResolver;
      // "unexpected" and the INTERNAL status code makes it clear a bug needs to be fixed.
  private final boolean retryEnabled;
/** The library built-in implementation of service config parser. */
  public ConfigOrError parseServiceConfig(Map<String, ?> rawServiceConfig) {
          ManagedChannelServiceConfig.fromServiceConfig(
      return ConfigOrError.fromError(
          Status.UNKNOWN.withDescription("failed to parse service config").withCause(e));
  @Override
  public ScParser(


import java.util.Map;
    this.retryEnabled = retryEnabled;
    try {
        return ConfigOrError.fromError(choiceFromLoadBalancer.getError());
import io.grpc.NameResolver.ConfigOrError;
 * Licensed under the Apache License, Version 2.0 (the "License");
        loadBalancingPolicySelection = choiceFromLoadBalancer.getConfig();
      // However, right now ManagedChannelServiceConfig itself uses exceptions like
 *
      // Even catch Errors, since broken config parsing could trigger AssertionError,
              maxHedgedAttemptsLimit,
      if (choiceFromLoadBalancer == null) {
    } catch (Throwable t) {
import com.google.common.annotations.VisibleForTesting;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } catch (RuntimeException e) {

 * you may not use this file except in compliance with the License.
      boolean retryEnabled,
      return ConfigOrError.fromError(

      // StackOverflowError, and other errors we can reasonably safely recover. Since the config
      return ConfigOrError.fromConfig(
    this.parser = checkNotNull(parser, "parser");
package io.grpc.internal;
      } else {
          Status.INTERNAL.withDescription("Unexpected error parsing service config").withCause(t));
              rawServiceConfig,
 *
              retryEnabled,
@VisibleForTesting
      // return null and it will need tweaking to ManagedChannelImpl.defaultServiceConfig to fix.
 * Unless required by applicable law or agreed to in writing, software
              maxRetryAttemptsLimit,
      // could be untrusted, we want to error on the side of recovering.
    }
      int maxRetryAttemptsLimit,
}
      }
      LoadBalancerProvider parser) {
 *
 * See the License for the specific language governing permissions and
    this.maxHedgedAttemptsLimit = maxHedgedAttemptsLimit;
      int maxHedgedAttemptsLimit,
          parser.parseLoadBalancingPolicyConfig(rawServiceConfig);
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.maxRetryAttemptsLimit = maxRetryAttemptsLimit;
import io.grpc.Status;
import io.grpc.LoadBalancerProvider;
      ConfigOrError choiceFromLoadBalancer =
  }
  private final LoadBalancerProvider parser;

 * You may obtain a copy of the License at
        loadBalancingPolicySelection = null;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
      // TODO(ejona): The Provider API doesn't allow null, but AutoConfiguredLoadBalancerFactory can
      // ManagedChannelServiceConfig and then get rid of this case. Then all exceptions are
public final class ScParser extends NameResolver.ServiceConfigParser {
import static com.google.common.base.Preconditions.checkNotNull;
  private final int maxHedgedAttemptsLimit;
              loadBalancingPolicySelection));

 * limitations under the License.
  /** Creates a parse with global retry settings and an auto configured lb factory. */
  private final int maxRetryAttemptsLimit;

      // ClassCastException. We should handle those with a graceful return within
      Object loadBalancingPolicySelection;
 * Copyright 2019 The gRPC Authors
      } else if (choiceFromLoadBalancer.getError() != null) {
/*
