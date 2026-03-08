 */
    FUTURE(ClientCalls.StubType.FUTURE);
 * See the License for the specific language governing permissions and
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    return callOptions.withOption(ClientCalls.STUB_TYPE_OPTION, stubType.internalType);

 * Licensed under the Apache License, Version 2.0 (the "License");
  public static CallOptions.Key<ClientCalls.StubType> getStubTypeOption() {

@Internal
  }
    private final ClientCalls.StubType internalType;

      for (StubType value : StubType.values()) {


 *

    /** Returns companion enum value of passed internal enum equivalent. */

import io.grpc.Internal;
  }
  /** Companion enum for internal enum {@link ClientCalls.StubType}. */
          return value;
public final class InternalClientCalls {
 * Internal {@link ClientCalls} accessor.  This is intended for usage internal to the gRPC
import io.grpc.CallOptions;
    return ClientCalls.STUB_TYPE_OPTION;
      }
        if (value.internalType == internal) {
 *
      throw new AssertionError("Unknown StubType: " + internal.name());
  }

 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
  public enum StubType {
package io.grpc.stub;
/**
    return StubType.of(callOptions.getOption(ClientCalls.STUB_TYPE_OPTION));
}

  }
        }
    BLOCKING(ClientCalls.StubType.BLOCKING),
/*
 */
  public static StubType getStubType(CallOptions callOptions) {
 * Copyright 2019 The gRPC Authors
  /** Returns {@link StubType} from call options. */
  public static CallOptions setStubType(CallOptions callOptions, StubType stubType) {
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
 * team.  If you *really* think you need to use this, contact the gRPC team first.
    StubType(ClientCalls.StubType internalType) {
    ASYNC(ClientCalls.StubType.ASYNC),
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Internal accessor for {@link ClientCalls#STUB_TYPE_OPTION}. */
  /** Returns {@link CallOptions} with the corresponding {@link ClientCalls.StubType} set. */
      this.internalType = internalType;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public static StubType of(ClientCalls.StubType internal) {
