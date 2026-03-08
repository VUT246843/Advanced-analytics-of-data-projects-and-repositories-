
public class NoopClientStreamListener implements ClientStreamListener {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
 * No-op base class for testing.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,

 *
import io.grpc.Metadata;
  public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {}
 *
  @Override
  public void onReady() {}
  @Override
 * Copyright 2015 The gRPC Authors
 * See the License for the specific language governing permissions and
  public void headersRead(Metadata headers) {}
 * limitations under the License.
  @Override
/**
  @Override
  public void messagesAvailable(MessageProducer producer) {}
 */
import io.grpc.Status;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.

package io.grpc.internal;
/*
}
 */
 *


 * Unless required by applicable law or agreed to in writing, software

