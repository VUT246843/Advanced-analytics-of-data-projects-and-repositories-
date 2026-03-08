   */
 */
   *     This name can have no relation with the gRPC services that the server is running with.
    checkNotNull(status, "status");
  public BindableService getHealthService() {
  public HealthStatusManager() {
    healthService.enterTerminalState();
    healthService = new HealthServiceImpl();
 * limitations under the License.
  }
   * string.
   */
  public void setStatus(String service, ServingStatus status) {
    return healthService;
  /**
public final class HealthStatusManager {
   * The special "service name" that represent all services on a GRPC server.  It is an empty
 *
 * You may obtain a copy of the License at
   *     It can also be an empty String {@code ""} per the gRPC specification.
   * @param status is one of the values {@link ServingStatus#SERVING},

 * See the License for the specific language governing permissions and


 * {@link #getHealthService()} method.
import static com.google.common.base.Preconditions.checkNotNull;
  /**

  public void enterTerminalState() {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,

   * enterTerminalState causes the health status manager to mark all services as not serving, and

  /**
@io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/4696")
   * shutdown as a way to indicate that clients should redirect their traffic elsewhere.
   * Updates the status of the server.
  public static final String SERVICE_NAME_ALL_SERVICES = "";
  public void clearStatus(String service) {

  /**
 * Copyright 2016 The gRPC Authors
   * Creates a new health service instance.
 *
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * <p>The default, empty-string, service name, {@link #SERVICE_NAME_ALL_SERVICES}, is initialized to
   * @param service the name of some aspect of the server that is associated with a health status.
  }
 * created in the constructor of {@code HealthStatusManager}, and it can be retrieved by the
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    healthService.clearStatus(service);
   *     It can also be an empty String {@code ""} per the gRPC specification.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
   *     {@link ServingStatus#NOT_SERVING} and {@link ServingStatus#UNKNOWN}.
 *
   */
 */
  /**
 *

   */
 * {@link ServingStatus#SERVING}.
   */
    healthService.setStatus(service, status);

  /**
/*
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.protobuf.services;
  private final HealthServiceImpl healthService;
   * Gets the health check service created in the constructor.
   * Clears the health status record of a service. The health service will respond with NOT_FOUND
 * you may not use this file except in compliance with the License.
   *     This name can have no relation with the gRPC services that the server is running with.
   * error on checking the status of a cleared service.
/**
 * A {@code HealthStatusManager} object manages a health check service. A health check service is
   * prevents future updates to services.  This method is meant to be called prior to server
 * The health status manager can update the health statuses of the server.

import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
}
   * @param service the name of some aspect of the server that is associated with a health status.
import io.grpc.BindableService;
