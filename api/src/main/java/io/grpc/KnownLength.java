  /**
 *
 * An {@link java.io.InputStream} or alike whose total number of bytes that can be read is known
 *
   * bytes have been read out.
 */
import java.io.IOException;
 * limitations under the License.
public interface KnownLength {
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");

 * You may obtain a copy of the License at
package io.grpc;
 * upfront.
 * <p>Usually it's a {@link java.io.InputStream} that also implements this interface, in which case

/*
 * Copyright 2014 The gRPC Authors
   * Returns the total number of bytes that can be read (or skipped over) from this object until all
}
 * {@link java.io.InputStream#available()} has a stronger semantic by returning an accurate number
 * See the License for the specific language governing permissions and
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 * instead of an estimation.

  int available() throws IOException;
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
 * Unless required by applicable law or agreed to in writing, software
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
