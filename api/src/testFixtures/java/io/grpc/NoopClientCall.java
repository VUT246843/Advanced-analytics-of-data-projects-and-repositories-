   */
  public void start(ClientCall.Listener<RespT> listener, Metadata headers) {}
  @Override
 */

 * you may not use this file except in compliance with the License.
 */

 * {@link NoopClientCall} is a class that is designed for use in tests.  It is designed to be used
  public void halfClose() {}
  @Override
   * It is designed to be used in places where a scriptable call listener is necessary.  By
  public static class NoopClientCallListener<T> extends ClientCall.Listener<T> {
 * limitations under the License.
  /**
 * to be overridden.
  public void cancel(String message, Throwable cause) {}
/**
 *
public class NoopClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
  public void sendMessage(ReqT message) {}

 * Unless required by applicable law or agreed to in writing, software
   * {@link NoopClientCall.NoopClientCallListener} is a class that is designed for use in tests.

  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
}
   * default, all methods are noops, and designed to be overridden.
 *
  @Override
  }
  public void request(int numMessages) {}
 * Licensed under the Apache License, Version 2.0 (the "License");

 * in places where a scriptable call is necessary.  By default, all methods are noops, and designed
  @Override

 * Copyright 2016 The gRPC Authors
package io.grpc;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and

 * You may obtain a copy of the License at
/*

