
  private final ServletAdapter servletAdapter;
import javax.servlet.http.HttpServletRequest;
  public GrpcServlet(List<? extends BindableService> bindableServices) {
 * <a href=https://github.com/grpc/grpc-java/issues/5066>the tracking issue</a>.
  }
      throws IOException {
    this.servletAdapter = servletAdapter;
 * "/full-service-name/short-method-name".
package io.grpc.servlet;
import java.io.IOException;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/5066")
  protected final void doGet(HttpServletRequest request, HttpServletResponse response)
  @Override
  }
 */
      throws IOException {
  @SuppressWarnings("serial")
import io.grpc.BindableService;

  GrpcServlet(ServletAdapter servletAdapter) {
 * are welcome to provide feedback by commenting on
 *     http://www.apache.org/licenses/LICENSE-2.0
    this(loadServices(bindableServices));
 * See the License for the specific language governing permissions and
  /**

 *
    servletAdapter.doGet(request, response);
/*

 * you may not use this file except in compliance with the License.
/**
 *
 * <p>The API is experimental. The authors would like to know more about the real usecases. Users
  }
}

import java.util.List;
 * /contextRoot/urlPattern} must match the gRPC services' path, which is
   * added on each gRPC service by {@link
import javax.servlet.http.HttpServletResponse;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2018 The gRPC Authors
 */

 *
    ServletServerBuilder serverBuilder = new ServletServerBuilder();
  }
   * io.grpc.ServerInterceptors#intercept(BindableService, io.grpc.ServerInterceptor...)}
 * Unless required by applicable law or agreed to in writing, software
  }

import io.grpc.ExperimentalApi;
    bindableServices.forEach(serverBuilder::addService);

    servletAdapter.destroy();
  }
    super.destroy();
import javax.servlet.http.HttpServlet;
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static ServletAdapter loadServices(List<? extends BindableService> bindableServices) {
  @Override
public class GrpcServlet extends HttpServlet {

   * Instantiate the servlet serving the given list of gRPC services. ServerInterceptors can be
 * A simple servlet backed by a gRPC server. Must set {@code asyncSupported} to true. The {@code
   */

 * You may obtain a copy of the License at
  protected final void doPost(HttpServletRequest request, HttpServletResponse response)
    servletAdapter.doPost(request, response);
  public void destroy() {
    return serverBuilder.buildServletAdapter();
  private static final long serialVersionUID = 1L;
 * limitations under the License.
 *
