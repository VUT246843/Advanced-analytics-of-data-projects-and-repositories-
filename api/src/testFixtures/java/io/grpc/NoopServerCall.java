   * default, all methods are noops, and designed to be overridden.
 * See the License for the specific language governing permissions and
  public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
  }
 *
 *

 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
 * in places where a scriptable call is necessary.  By default, all methods are noops, and designed

  }
   * {@link NoopServerCall.NoopServerCallListener} is a class that is designed for use in tests.
  public void sendHeaders(Metadata headers) {}
/**
 * limitations under the License.
/*

    return false;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
 */


  public void close(Status status, Metadata trailers) {}


package io.grpc;
   * It is designed to be used in places where a scriptable call listener is necessary.  By
  public boolean isCancelled() {
  /**
  @Override
  }
   */
  @Override
  @Override
 * Unless required by applicable law or agreed to in writing, software
  public void sendMessage(RespT message) {}
 *
 */
}
    return null;

 * Copyright 2016 The gRPC Authors
  public void request(int numMessages) {}
 * {@link NoopServerCall} is a class that is designed for use in tests.  It is designed to be used
  public static class NoopServerCallListener<T> extends ServerCall.Listener<T> {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");

  @Override
  @Override
public class NoopServerCall<ReqT, RespT> extends ServerCall<ReqT, RespT> {
  @Override
 * to be overridden.
