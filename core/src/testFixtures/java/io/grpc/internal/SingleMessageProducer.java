 *
 * limitations under the License.
  @Nullable
 * You may obtain a copy of the License at
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
  }
 * distributed under the License is distributed on an "AS IS" BASIS,



import javax.annotation.Nullable;
    InputStream messageToReturn = message;
  public SingleMessageProducer(InputStream message) {
}
 *
  private InputStream message;
 *
 * you may not use this file except in compliance with the License.
  @Override

public class SingleMessageProducer implements StreamListener.MessageProducer {

package io.grpc.internal;
    this.message = message;
import java.io.InputStream;
  public InputStream next() {
 * Copyright 2017 The gRPC Authors
    message = null;
    return messageToReturn;
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
