      Method m = clazz.getMethod("newInstance");
import java.util.ArrayList;
  private static final int DEFAULT_CHANNELZ_MAX_PAGE_SIZE = 100;
  private static final Logger logger = Logger.getLogger(AdminInterface.class.getName());
 * services.
package io.grpc.services;


    if (csds != null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.concurrent.ThreadSafe;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.BindableService;
      logger.log(Level.FINE, "Unable to find CSDS service", e);
import io.grpc.protobuf.services.ChannelzService;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
    } catch (InvocationTargetException e) {
      logger.log(Level.FINE, "Unable to load CSDS service", e);
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/7929")
    List<ServerServiceDefinition> services = new ArrayList<>();
    } catch (ClassNotFoundException e) {
import io.grpc.ExperimentalApi;
/*
public final class AdminInterface {
      services.add(csds.bindService());
    services.add(ChannelzService.newInstance(DEFAULT_CHANNELZ_MAX_PAGE_SIZE).bindService());
 * See the License for the specific language governing permissions and
      csds = (BindableService) m.invoke(null);
      logger.log(Level.FINE, "Unable to load CSDS service", e);
 * Unless required by applicable law or agreed to in writing, software
import java.lang.reflect.Method;
    } catch (IllegalAccessException e) {
 * you may not use this file except in compliance with the License.
import io.grpc.ServerServiceDefinition;
      logger.log(Level.FINE, "Unable to load CSDS service", e);
 */
  // Do not instantiate.
    BindableService csds = null;
  private AdminInterface() {}
/**
 * Copyright 2021 The gRPC Authors
import java.util.List;
import java.util.logging.Level;
 *
 * Admin Interface provides a class of services for exposing the overall state of gRPC
   *
 */
import java.util.logging.Logger;
}

      Class<?> clazz = Class.forName("io.grpc.xds.CsdsService");
 * You may obtain a copy of the License at
    }

    try {
    } catch (NoSuchMethodException e) {
 * limitations under the License.
  /**
 *
   * @return list of standard admin services
    }
  public static List<ServerServiceDefinition> getStandardServices() {
   */
import java.lang.reflect.InvocationTargetException;
   * Returns a list of gRPC's built-in admin services.

 * activity in a given binary. It aims to be a convenient API that provides available admin
@ThreadSafe
    return Collections.unmodifiableList(services);
import java.util.Collections;
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
