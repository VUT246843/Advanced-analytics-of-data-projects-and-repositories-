import java.io.IOException;
import io.grpc.Server;
  private static final Logger logger = Logger.getLogger(ReflectionServer.class.getName());

    @Override
      server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
  }
import io.grpc.examples.helloworld.HelloReply;
  /**
  }
        System.err.println("*** server shut down");
    logger.info("Server started, listening on " + port);
        .addService(new GreeterImpl())
    }
    /* The port on which the server should run */
  }
package io.grpc.examples.reflection;
  static class GreeterImpl extends GreeterGrpc.GreeterImplBase {
    public void sayHello(HelloRequest req, StreamObserver<HelloReply> responseObserver) {
        .build()
import io.grpc.Grpc;
import java.util.logging.Logger;

  public static void main(String[] args) throws IOException, InterruptedException {
    int port = 50051;
      server.awaitTermination();
    server.blockUntilShutdown();

 */
      responseObserver.onNext(reply);
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
        try {
import io.grpc.examples.helloworld.HelloRequest;
/**
    Runtime.getRuntime().addShutdownHook(new Thread() {
        System.err.println("*** shutting down gRPC server since JVM is shutting down");
    if (server != null) {
          ReflectionServer.this.stop();
        // Use stderr here since the logger may have been reset by its JVM shutdown hook.
}
  /**
      responseObserver.onCompleted();
  }
    });
    }

    if (server != null) {
        .addService(ProtoReflectionServiceV1.newInstance()) // add reflection service
      }
   * Await termination on the main thread since the grpc library uses daemon threads.
public class ReflectionServer {
      HelloReply reply = HelloReply.newBuilder().setMessage("Hello " + req.getName()).build();
  private Server server;
import io.grpc.InsecureServerCredentials;
          e.printStackTrace(System.err);

    }

  private void start() throws IOException {
  }
  private void stop() throws InterruptedException {
   */
import java.util.concurrent.TimeUnit;
import io.grpc.stub.StreamObserver;


 * Server that manages startup/shutdown of a {@code Greeter} server.

        }
        .start();

      public void run() {
   * Main launches the server from the command line.
    server.start();
   */
    final ReflectionServer server = new ReflectionServer();
      @Override
import io.grpc.examples.helloworld.GreeterGrpc;
        } catch (InterruptedException e) {
  private void blockUntilShutdown() throws InterruptedException {
import io.grpc.protobuf.services.ProtoReflectionServiceV1;
