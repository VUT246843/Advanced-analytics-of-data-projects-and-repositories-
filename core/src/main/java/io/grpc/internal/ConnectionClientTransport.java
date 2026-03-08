 *     http://www.apache.org/licenses/LICENSE-2.0
}
 * A {@link ManagedClientTransport} that is based on a connection.
/*
 * Copyright 2016 The gRPC Authors
   * should define in what states they will be present.
   * Returns a set of attributes, which may vary depending on the state of the transport. The keys
 * distributed under the License is distributed on an "AS IS" BASIS,
import javax.annotation.concurrent.ThreadSafe;
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
package io.grpc.internal;

 *
 * limitations under the License.
@ThreadSafe
import io.grpc.Attributes;
 * See the License for the specific language governing permissions and
 */
   */
 *

 * Licensed under the Apache License, Version 2.0 (the "License");
public interface ConnectionClientTransport extends ManagedClientTransport {

 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
  Attributes getAttributes();
/**
 */
  /**
