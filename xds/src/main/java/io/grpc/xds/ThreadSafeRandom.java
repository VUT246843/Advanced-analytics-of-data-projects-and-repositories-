 * you may not use this file except in compliance with the License.
    @Override
 * Unless required by applicable law or agreed to in writing, software
    }
    public int nextInt(int bound) {
package io.grpc.xds;
 * limitations under the License.
 *


}
    }
 *


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    static final ThreadSafeRandom instance = new ThreadSafeRandomImpl();
    @Override
import java.util.concurrent.ThreadLocalRandom;
 * See the License for the specific language governing permissions and

 * You may obtain a copy of the License at
      return ThreadLocalRandom.current().nextLong();
 * Copyright 2019 The gRPC Authors

/*
  }
interface ThreadSafeRandom {
  final class ThreadSafeRandomImpl implements ThreadSafeRandom {
 * Licensed under the Apache License, Version 2.0 (the "License");
    private ThreadSafeRandomImpl() {}

 */
  long nextLong(long bound);
 *
      return ThreadLocalRandom.current().nextInt(bound);
    @Override
      return ThreadLocalRandom.current().nextLong(bound);


 * distributed under the License is distributed on an "AS IS" BASIS,
    public long nextLong() {
@ThreadSafe // Except for impls/mocks in tests

  int nextInt(int bound);
import javax.annotation.concurrent.ThreadSafe;
    public long nextLong(long bound) {

    }
  long nextLong();
 *     http://www.apache.org/licenses/LICENSE-2.0
