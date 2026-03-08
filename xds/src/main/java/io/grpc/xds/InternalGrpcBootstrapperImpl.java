import java.util.Map;
import io.grpc.Internal;

 * limitations under the License.
 * See the License for the specific language governing permissions and
  }
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 * Internal accessors for GrpcBootstrapperImpl.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
@Internal
  private InternalGrpcBootstrapperImpl() {} // prevent instantiation
 *
      throws XdsInitializationException {
}
/*
 *     http://www.apache.org/licenses/LICENSE-2.0

 * You may obtain a copy of the License at
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
 * Copyright 2024 The gRPC Authors
/**

package io.grpc.xds;
 *
import io.grpc.xds.client.XdsInitializationException;
    return new GrpcBootstrapperImpl().bootstrap(bootstrap);

  public static BootstrapInfo parseBootstrap(Map<String, ?> bootstrap)
public final class InternalGrpcBootstrapperImpl {
