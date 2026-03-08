    public void run() {
 *
 *
  private static final ServerInterceptor DUMMY_TEST_INTERCEPTOR =
public class ServerImplBuilderTest {

      assertThat(InternalConfiguratorRegistry.getConfigurators()).isEmpty();
        }
    builder.setStatsEnabled(false);

    assertThat(factories).containsExactly(DUMMY_USER_TRACER);
        .isEqualTo("io.grpc.census.CensusTracingModule$ServerTracerFactory");

        new ClientTransportServersBuilder() {
    builder = new ServerImplBuilder(
  @Before
 * distributed under the License is distributed on an "AS IS" BASIS,
    List<? extends ServerStreamTracer.Factory> factories = builder.getTracerFactories();
    assertThat(factories.get(1)).isSameInstanceAs(DUMMY_USER_TRACER);
          new ServerImplBuilder(
      };

            ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    assertEquals(3, factories.size());
          new ServerImplBuilder(
          }));
import static org.junit.Assert.assertEquals;
import static com.google.common.truth.Truth.assertThat;
      ServerImplBuilder builder =
    builder.addStreamTracerFactory(DUMMY_USER_TRACER);
}
      assertThat(builder.interceptors).containsExactly(DUMMY_TEST_INTERCEPTOR);

/** Unit tests for {@link ServerImplBuilder}. */
              "io\\.grpc\\.InternalConfigurator|io\\.grpc\\.Configurator|"
  public void getTracerFactories_disableTracing() {
    assertThat(factories.get(0).getClass().getName())
  public void getTracerFactories_disableStats() {
      ServerImplBuilder builder =
  public void getTracerFactories_disableBoth() {
import io.grpc.internal.ServerImplBuilder.ClientTransportServersBuilder;
      InternalConfiguratorRegistry.setConfigurators(
 * Copyright 2020 The gRPC Authors
    List<? extends ServerStreamTracer.Factory> factories = builder.getTracerFactories();

    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
        public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(

 * limitations under the License.
  private static final ServerStreamTracer.Factory DUMMY_USER_TRACER =

      assertThat(builder.interceptors).isEmpty();
              builder.addStreamTracerFactory(DUMMY_USER_TRACER);
            @Override
    builder.setTracingEnabled(false);
              streamTracerFactories -> {
  @Test
import io.grpc.ServerCallHandler;
import io.grpc.InternalConfiguratorRegistry;
 * See the License for the specific language governing permissions and
      assertThat(builder.interceptors).hasSize(0);

          new ServerImplBuilder(
              List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
import io.grpc.Metadata;
  private final StaticTestingClassLoader classLoader =

 * you may not use this file except in compliance with the License.
            }
                throw new UnsupportedOperationException();
  }
    assertEquals(2, factories.size());
  public static final class StaticTestingClassLoaderCallsGet implements Runnable {
          Pattern.compile(
  }
            throw new UnsupportedOperationException();
        });

              });
      new ServerInterceptor() {
      InternalConfiguratorRegistry.setConfigurators(Collections.emptyList());
          }
  }
import org.junit.runners.JUnit4;
        .isEqualTo("io.grpc.census.CensusStatsModule$ServerTracerFactory");

import io.grpc.ServerStreamTracer;
        public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
  @Test
    builder.setTracingEnabled(false);
import io.grpc.StaticTestingClassLoader;
          throw new UnsupportedOperationException();
  }
import org.junit.Before;
      assertThat(builder.getTracerFactories()).containsExactly(DUMMY_USER_TRACER);
              streamTracerFactories -> {
@RunWith(JUnit4.class)
      ServerImplBuilder builder =
              streamTracerFactories -> {
 * Licensed under the Apache License, Version 2.0 (the "License");
      new ServerStreamTracer.Factory() {

    assertThat(factories.get(1).getClass().getName())
        .isEqualTo("io.grpc.census.CensusTracingModule$ServerTracerFactory");

import io.grpc.ServerInterceptor;
  public void getTracerFactories_callsSet() throws Exception {
                throw new UnsupportedOperationException();
  }
                throw new UnsupportedOperationException();
    public void run() {
    @Override
            public void configureServerBuilder(ServerBuilder<?> builder) {
      assertThat(builder.getTracerFactories()).isEmpty();
package io.grpc.internal;

      assertThat(InternalConfiguratorRegistry.getConfiguratorsCallCountBeforeSet()).isEqualTo(1);
      InternalConfiguratorRegistry.setConfigurators(Collections.emptyList());
    Class<?> runnable = classLoader.loadClass(StaticTestingClassLoaderCallsSet.class.getName());

      };
  @Test

          getClass().getClassLoader(),

          public InternalServer buildClientTransportServers(

 * Unless required by applicable law or agreed to in writing, software
    public void run() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.ServerCall;
              });
  @Test
  }

  public void getTracerFactories_default() {
    }
    assertEquals(2, factories.size());
  }
    builder.addStreamTracerFactory(DUMMY_USER_TRACER);
    @Override
import java.util.Collections;
        @Override
import io.grpc.ServerBuilder;
    Class<?> runnable = classLoader.loadClass(StaticTestingClassLoaderCallsGet.class.getName());
  public void setUp() throws Exception {
          Arrays.asList(new InternalConfigurator() {
    assertThat(factories.get(2)).isSameInstanceAs(DUMMY_USER_TRACER);
 *
import java.util.Arrays;
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
                  + "io\\.grpc\\.InternalConfiguratorRegistry|io\\.grpc\\.ConfiguratorRegistry|"
  public void getTracerFactories_callsGet() throws Exception {
    }
  @Test
  public void getEffectiveInterceptors_setEmpty() throws Exception {
    builder.setStatsEnabled(false);
  }
                  + "io\\.grpc\\.internal\\.[^.]+"));
    Class<?> runnable =
 * You may obtain a copy of the License at
    assertThat(factories.get(1)).isSameInstanceAs(DUMMY_USER_TRACER);
    List<? extends ServerStreamTracer.Factory> factories = builder.getTracerFactories();
      new StaticTestingClassLoader(
  public static final class StaticTestingClassLoaderCallsSet implements Runnable {
  public static final class StaticTestingClassLoaderCallsSetEmpty implements Runnable {
        }
/*
    builder.addStreamTracerFactory(DUMMY_USER_TRACER);
    @Override
 */
  }
      assertThat(builder.getTracerFactories()).hasSize(2);
        .isEqualTo("io.grpc.census.CensusStatsModule$ServerTracerFactory");
          throw new UnsupportedOperationException();
    assertThat(factories.get(0).getClass().getName())
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
import io.grpc.InternalConfigurator;
  }
              builder.intercept(DUMMY_TEST_INTERCEPTOR);
          @Override
import org.junit.runner.RunWith;
    }
import org.junit.Test;
import java.util.regex.Pattern;
    List<? extends ServerStreamTracer.Factory> factories = builder.getTracerFactories();
  }

  private ServerImplBuilder builder;
  // UsedReflectively
        @Override


import java.util.List;
    assertThat(factories.get(0).getClass().getName())

        classLoader.loadClass(StaticTestingClassLoaderCallsSetEmpty.class.getName());
              });
    builder.addStreamTracerFactory(DUMMY_USER_TRACER);
  @Test
