/*
      private Builder() {}
    public Status getStatus() {
      public Result build() {
    }
      return interceptor;
     */
 *
     * ServiceConfigParser.parseServiceConfig().getConfig()
      this.interceptor = interceptor;
    public Object getConfig() {
 * you may not use this file except in compliance with the License.

       */
       * Sets the parsed config. This field is required.
        checkState(config != null, "config is not set");
 */
       * Build this {@link Result}.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
    @Nullable
      private Object config;

    /**
  public static final Attributes.Key<io.grpc.InternalConfigSelector> KEY
      public Builder setConfig(Object config) {
    }
       * @return this

    public static final class Builder {
      this.config = config;
       */
 * You may obtain a copy of the License at
package io.grpc;
      /**
        return this;
}
  public static final class Result {
       */
     * Returns the status of the config selection operation. If status is not {@link Status#OK},
    public static Builder newBuilder() {
    private final Object config;
    }
import static com.google.common.base.Preconditions.checkArgument;
/**

 * limitations under the License.
     * Returns an interceptor that will be applies to calls.
      return status;
      }
      return new Result(status, null, null);
     */
    private Result(
      }

    public ClientInterceptor interceptor;
// The class can not be located in io.grpc.internal since it is used as a cross-module API.
  public abstract Result selectConfig(LoadBalancer.PickSubchannelArgs args);
    }

        return this;
       * @return this
       *
      this.status = checkNotNull(status, "status");
    /**
public abstract class InternalConfigSelector {
      return new Builder();
 * Licensed under the Apache License, Version 2.0 (the "License");

    }
      /**
    private final Status status;
        this.interceptor = checkNotNull(interceptor, "interceptor");
    /**
 * Copyright 2020 The gRPC Authors

 * See the License for the specific language governing permissions and

 * config or take config related actions for an RPC.

import javax.annotation.Nullable;
 * distributed under the License is distributed on an "AS IS" BASIS,
    /**

  }
@Internal
 *     http://www.apache.org/licenses/LICENSE-2.0
       *
      = Attributes.Key.create("internal:io.grpc.config-selector");
     * Returns a parsed config. Must have been returned via
 */
    public static Result forError(Status status) {
      /**
     * Creates a {@code Result} with the given error status.
    }
  // Use PickSubchannelArgs for SelectConfigArgs for now. May change over time.
 *

// Otherwise, shading would break it.
      }
        return new Result(Status.OK, config, interceptor);
       * Sets the interceptor. This field is optional.
        this.config = checkNotNull(config, "config");
import static com.google.common.base.Preconditions.checkState;

  /** Selects the config for an RPC. */
    public ClientInterceptor getInterceptor() {
    @Nullable
     * this result should not be used.
     */
      public Builder setInterceptor(ClientInterceptor interceptor) {
    }

      private ClientInterceptor interceptor;
 *
        Status status, Object config, ClientInterceptor interceptor) {
      checkArgument(!status.isOk(), "status is OK");


     */
import static com.google.common.base.Preconditions.checkNotNull;
      return config;
 * Per method config selector that the channel or load balancers will use to choose the appropriate
  @NameResolver.ResolutionResultAttr
