}
package io.grpc;
  }
  }
 *
  @Override
import io.grpc.Metadata;
  @Override
    return ArgumentMatchers.argThat(new PickSubchannelArgsMatcher(method, headers, callOptions));
        && method.equals(args.getMethodDescriptor())

    this.headers = Preconditions.checkNotNull(headers, "headers");
 * Unless required by applicable law or agreed to in writing, software
 */
 * Licensed under the Apache License, Version 2.0 (the "License");

import io.grpc.MethodDescriptor;
  public static PickSubchannelArgs eqPickSubchannelArgs(
  }


      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.method = Preconditions.checkNotNull(method, "method");
        && headers.equals(args.getHeaders())
public final class PickSubchannelArgsMatcher implements ArgumentMatcher<PickSubchannelArgs> {
/**
 *
 *

 * you may not use this file except in compliance with the License.
  private final Metadata headers;
 * You may obtain a copy of the License at
 * Copyright 2024 The gRPC Authors
    this.callOptions = Preconditions.checkNotNull(callOptions, "callOptions");
  public final String toString() {
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.mockito.ArgumentMatcher;
import io.grpc.CallOptions;
import io.grpc.LoadBalancer.PickSubchannelArgs;

  public PickSubchannelArgsMatcher(
  private final CallOptions callOptions;
 * Mockito Matcher for {@link PickSubchannelArgs}.
 * See the License for the specific language governing permissions and
import org.mockito.ArgumentMatchers;
/*
    return "[method=" + method + " headers=" + headers + " callOptions=" + callOptions + "]";
  }
import com.google.common.base.Preconditions;
    return args != null
        && callOptions.equals(args.getCallOptions());
  private final MethodDescriptor<?, ?> method;
 * limitations under the License.
  public boolean matches(PickSubchannelArgs args) {
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions) {

