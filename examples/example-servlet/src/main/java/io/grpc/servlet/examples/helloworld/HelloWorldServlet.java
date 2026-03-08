
@WebServlet(urlPatterns = {"/helloworld.Greeter/SayHello"}, asyncSupported = true)
import io.grpc.servlet.ServletAdapter;
import javax.servlet.http.HttpServletRequest;

  @Override
import javax.servlet.annotation.WebServlet;
 *
  }
      responseObserver.onNext(reply);
import javax.servlet.http.HttpServletResponse;
      throws IOException {
 * Unless required by applicable law or agreed to in writing, software
    } else {
import io.grpc.examples.helloworld.HelloRequest;
    response.getWriter().println("<p>Hello World!</p>");
 * limitations under the License.
      throws IOException {
 * extend or register a {@link io.grpc.servlet.GrpcServlet} instead.
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
    servletAdapter.destroy();
  private static final long serialVersionUID = 1L;
/*
  private static final class GreeterImpl extends GreeterGrpc.GreeterImplBase {
import io.grpc.stub.StreamObserver;
import io.grpc.examples.helloworld.GreeterGrpc;
      new ServletServerBuilder().addService(new GreeterImpl()).buildServletAdapter();
      response.getWriter().println("<p>Hello non-gRPC client!</p>");
  @Override

  private final ServletAdapter servletAdapter =
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
    }
 * you may not use this file except in compliance with the License.
import io.grpc.servlet.ServletServerBuilder;
 *
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
 *

    response.setContentType("text/html");
    }
}
 * Licensed under the Apache License, Version 2.0 (the "License");
    super.destroy();
package io.grpc.servlet.examples.helloworld;
      servletAdapter.doPost(request, response);
  }
      response.setContentType("text/html");
import java.io.IOException;
  }

import io.grpc.examples.helloworld.HelloReply;
import javax.servlet.http.HttpServlet;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2018 The gRPC Authors
 */


 * clients over HTTP/1.0+.
 * <p>For creating a servlet that solely serves gRPC services, do not follow this example, simply
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
  }
 * See the License for the specific language governing permissions and
/**

 */
    @Override
public class HelloWorldServlet extends HttpServlet {
    GreeterImpl() {}
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
    if (ServletAdapter.isGrpc(request)) {

 * A servlet that hosts a gRPC server over HTTP/2 and shares the resource URI for the normal servlet
  @Override
      responseObserver.onCompleted();
  public void destroy() {
