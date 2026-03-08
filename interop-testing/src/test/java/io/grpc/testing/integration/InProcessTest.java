 * You may obtain a copy of the License at

 * Licensed under the Apache License, Version 2.0 (the "License");
    InternalInProcessServerBuilder.setStatsEnabled(builder, false);
import io.grpc.inprocess.InternalInProcessChannelBuilder;
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    // Metrics values are not expected, but custom census module is still used.

  protected InProcessChannelBuilder createChannelBuilder() {
    return builder.intercept(createCensusStatsClientInterceptor());
  @Override
  @Override
 *
 * limitations under the License.
  @Override

package io.grpc.testing.integration;

import io.grpc.ServerBuilder;
    // noop, not enforced.
    // Starts the in-process server.
  public void maxOutboundSize_tooBig() {
    return true;
 */
  protected boolean customCensusModulePresent() {
    InternalInProcessChannelBuilder.setStatsEnabled(builder, false);
 *
import org.junit.runner.RunWith;
    // Disable the default census stats tracer, use testing tracer instead.
import io.grpc.inprocess.InternalInProcessServerBuilder;
  @Override
/** Unit tests for {@link io.grpc.inprocess}. */
 * Copyright 2015 The gRPC Authors
    InProcessChannelBuilder builder = InProcessChannelBuilder.forName(SERVER_NAME);
  }
    // Disable the default census stats interceptor, use testing interceptor instead.
  @Override
  protected boolean metricsExpected() {
  protected ServerBuilder<?> getServerBuilder() {
  private static final String SERVER_NAME = "test";
    return false;
    // noop, not enforced.

  }
  @Override
}
  }
 * See the License for the specific language governing permissions and
import io.grpc.inprocess.InProcessServerBuilder;
    return builder.addStreamTracerFactory(createCustomCensusTracerFactory());
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    // not counted. (https://github.com/grpc/grpc-java/issues/2284)
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runners.JUnit4;
 *
@RunWith(JUnit4.class)
 * you may not use this file except in compliance with the License.
  public void maxInboundSize_tooBig() {
 * Unless required by applicable law or agreed to in writing, software
public class InProcessTest extends AbstractInteropTest {
import io.grpc.inprocess.InProcessChannelBuilder;
/*

    // TODO(zhangkun83): InProcessTransport by-passes framer and deframer, thus message sizes are

    InProcessServerBuilder builder = InProcessServerBuilder.forName(SERVER_NAME);



