      } else {
      continue;

                         "on the service");
        *vars,
  char prev = '*';
    "    }\n"
    "finalize",
            if (client_streaming) {
      "private static volatile $ServiceDescriptor$ serviceDescriptor;\n\n");
        while (++p != end && *p != c);
  vars["ServerServiceDefinition"] =
        if (prev == '*') {
  }

      "io.grpc.protobuf.ProtoMethodDescriptorSupplier";
        break;
}
// consideration. This is generally achieved by putting logic in io.grpc.stub
  vars["ProtoFileDescriptorSupplier"] =
  if (!disable_version) {
        "\n"
  // additional ones added by us
               if (server_streaming) {
    (*vars)["proto_method_descriptor_supplier"] = service_name + "MethodDescriptorSupplier";
      } else {
static void PrintStubFactory(
}
          if (server_streaming) {
               "    $lower_method_name$()");
  p->Print(
  p->Indent();
        // Avoid interpretation as HTML.
  p->Print("  }\n"

  switch (type) {
    (*vars)["arg_out_id"] = to_string(2 * i + 1);
  vars["String"] = "java.lang.String";
                                          bool mangle_object_methods = false) {
              (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.asyncServerStreamingCall";
  "false",
              *vars,
        break;
          p->Print(
      "    $Channel$ channel) {\n");
        (*vars)["calls_method"] = "io.grpc.stub.ServerCalls.asyncServerStreamingCall";
              *vars,
        GRPC_CODEGEN_CHECK(!client_streaming && !server_streaming)
  p->Print("return result;\n");
  return result;
          (*vars)["last_line_prefix"] = client_streaming ? "return " : "";

  }
                     protobuf::io::ZeroCopyOutputStream* out,
}
  vars["ProtoServiceDescriptorSupplier"] =
    switch (call_type) {
                                       const char* delim,
        const char* start = p;
      stub_type_name = "";
using protobuf::io::Printer;
    case BLOCKING_CLIENT_IMPL:
      // close the comment.
    }
           "$ServerServiceDefinition$.builder(getServiceDescriptor())\n");
      break;
static std::vector<std::string> GrpcGetDocLines(const std::string& comments) {


        "protected $stub_name$ build(\n"
              (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.asyncUnaryCall";
template <typename ITR>
    (*vars)["input_type"] = MessageFullJavaName(method->input_type());
      stub_base_class_name = "AbstractBlockingStub";
    }
           "}\n");
#include <set>
  p->Print(

                "    getChannel(), $method_method_name$(), getCallOptions(), $params$);\n");
  GrpcWriteServiceDocComment(p, service, type);
  p->Print(
      break;
    result.resize(last_dot_pos);
    (*vars)["arg_in_id"] = to_string(2 * i);
      "    $StreamObserver$<Resp> responseObserver) {\n"
              "$output_type$ $lower_method_name$($input_type$ request)");
  p->Print("result = serviceDescriptor;\n");
        "    $Channel$ channel, $CallOptions$ callOptions) {"
}
      case FUTURE_CALL:
    (*vars)["lower_method_name"] = LowerMethodName(method);
  "byte",
       }
  p->Print("}\n\n");
  if (java_keywords.find(w) != java_keywords.end() ||

    }
  // All non-generated classes must be referred by fully qualified names to
  }
                     bool disable_version,
      *vars,
  }
  std::string::size_type begin_index, end_index;
            } else {
  if (interface) {
  "continue",
 * Licensed under the Apache License, Version 2.0 (the "License");
// best viewed as a library that depends on gRPC (as it may be used within a
  p->Print(
        result.append("&amp;");
    "  new $StubFactory$<$stub_full_name$>() {\n"

      "return $service_name$BlockingStub.newStub(factory, channel);\n");
  while (begin_index != std::string::npos) {
  GrpcWriteDocComment(p, " Creates a new async stub that supports all call types for the service");
  p->Print("\n.build();\n");
    const char* end = p + full.size();
    return w + "_";
}
    case BLOCKING_V2_CLIENT_IMPL:
      printer->Print(vars, " * A stub to allow clients to do asynchronous rpc calls to service $service$.\n");
  PrintStubFactory(service, vars, p, FUTURE_CLIENT_IMPL);
  }
// unneeded. In particular, we want uncalled RPC methods to have their
  (*vars)["service_name"] = service_name;
      "public $StreamObserver$<Req> invoke(\n"
          result.push_back(c);
    if (method->options().deprecated()) {
    p->Print(
      // No extra description
  "case",
 *
  p->Print(
    return;
void GenerateService(const ServiceDescriptor* service,
#define FALLTHROUGH
    char c = input[i];
      break;
  }



    //   write it back as HTML, but this requires a Markdown parser.  For now
                }
  vars["AbstractBlockingStub"] = "io.grpc.stub.AbstractBlockingStub";
        "\n"
    p->Print(
        p->Print(
        "    $output_type$> $method_new_field_name$;\n"
    prev = c;
    (*vars)["method_id_name"] = MethodIdFieldName(method);
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
    p->Print(*vars, ".addMethod(\n");
    case BLOCKING_CLIENT_IMPL:

    const MethodDescriptor* method = service->method(i);
    "    @$Override$\n"
            "$method_method_name$(), responseObserver);\n");
    (*vars)["proto_base_descriptor_supplier"] = service_name + "BaseDescriptorSupplier";
        "    this.methodName = methodName;\n"
    if (end_index == std::string::npos) {
  std::string service_name = std::string(service->name());
      call_type = FUTURE_CALL;
      *vars,
}
template <typename DescriptorType>

#endif
    }

}

  PrintMethodHandlerClass(service, vars, p);

 *
      "  switch (methodId) {\n");
std::string ServiceJavaPackage(const FileDescriptor* file) {
          p->Print(
          p->Print(
  std::vector<std::string> lines = GrpcGetDocLinesForDescriptor(service);
    if (flavor == ProtoFlavor::NORMAL) {
              (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.blockingUnaryCall";
  p->Indent();
};
        
//   - An underscore is inserted where a lower case letter is followed by an
    case BLOCKING_CLIENT_IMPL:
      "    io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,\n"
        "\n");
      stub_type_name = "Future";
    case ABSTRACT_CLASS:
            "$method_method_name$(), responseObserver);\n");

    (*vars)["method_id_name"] = MethodIdFieldName(method);
  vars["Deprecated"] = "java.lang.Deprecated";
        "    synchronized ($service_class_name$.class) {\n"
    "toString",
      } else {
  "throw",
  #include <google/protobuf/compiler/java/names.h>
        "private static abstract class $proto_base_descriptor_supplier$\n"
    p->Print(
    }
      *vars,
        } else {
}
    sorted_methods[i] = service->method(i);
      "$ServiceDescriptor$ result = serviceDescriptor;\n");
        "    $Channel$ channel, $CallOptions$ callOptions) {"
  p->Outdent();

    (*vars)["proto_class_name"] = protobuf::compiler::java::QualifiedClassName(service->file());
// careful not to add new references to methods that would retain them even when
      } else {
  }
    std::map<std::string, std::string>* vars,
                         std::map<std::string, std::string>* vars,
  PrintStubFactory(service, vars, p, ASYNC_CLIENT_IMPL);
        "package $package_name$;\n\n",
        == protobuf::MethodOptions_IdempotencyLevel_NO_SIDE_EFFECTS;
      stub_name += "Stub";
      "@$Override$\n"
        "            $MethodDescriptor$.<$input_type$, $output_type$>newBuilder()\n"
        "public static final class $stub_name$\n"
      if (client_streaming) {

  // TODO(nmittler): Replace with WriteServiceDocComment once included by protobuf distro.
           "bindService(AsyncService service) {\n");
    if (surroundWithPreTag) {
              "    $lower_method_name$($input_type$ request)");
  // Sort method ids based on client_streaming() so switch tables are compact.
      "  switch (methodId) {\n");
      case '*':
    (*vars)["output_type"] = MessageFullJavaName(method->output_type());
  p->Print(
      }
  p->Indent();
  p->Print("}\n");
using protobuf::SourceLocation;
  p->Print("}\n");
            << "Blocking client interface with client streaming is unavailable";
                 }

              "$output_type$ $lower_method_name$($input_type$ request)$throws_decl$");
        }
using protobuf::ServiceDescriptor;
      if (idempotent) {
#ifndef STR
    }
  }
      break;
};
        "            .setType($MethodType$.$method_type$)\n"
        (*vars)["method_type"] = "UNARY";

    }
  PrintStubFactory(service, vars, p, BLOCKING_V2_CLIENT_IMPL);

        *vars,
                 } else {
      call_type = BLOCKING_CALL;
    const ServiceDescriptor* service,
        if (client_streaming) {

              "    getChannel().newCall($method_method_name$(), getCallOptions()), request);\n");
      "io.grpc.MethodDescriptor.generateFullMethodName;\n\n");
static void PrintAbstractClassStub(
}
  for (size_t i = 1; i < word.length(); ++i) {
  std::string stub_base_class_name = "AbstractStub";

    printer.Print(
  BLOCKING_SERVER_INTERFACE = 3,
using std::to_string;
  vars["GrpcGenerated"] = "io.grpc.stub.annotations.GrpcGenerated";
  p->Print("default:\n"
  vars["Package"] = service->file()->package();
// on Android.
    }
                         GeneratedAnnotation generated_annotation) {
using protobuf::MethodDescriptor;
    const MethodDescriptor* method = service->method(i);
      "  @$Override$ public final $ServerServiceDefinition$ bindService() {\n"
              "    getChannel().newCall($method_method_name$(), getCallOptions()), $params$);\n");
using protobuf::FileDescriptor;
      break;
        "  }\n"
static std::set<std::string> java_object_methods = {
    p->Print(*vars, "@$Deprecated$\n");

#include <map>
    char c = delim[0];
  "transient",
  Printer printer(out, '$');
        "  $proto_file_descriptor_supplier$() {}\n"
                                         const MethodDescriptor* method2)

        // Java interprets Unicode escape sequences anywhere!
  vars["StreamObserver"] = "io.grpc.stub.StreamObserver";
        "  $MethodDescriptor$<$input_type$, $output_type$> $method_new_field_name$;\n"
std::string ServiceClassName(const ServiceDescriptor* service) {
        case BLOCKING_V2_CALL:
  p->Indent();
      call_type = ASYNC_CALL;
        "public interface $stub_name$ {\n");
    (*vars)["input_type"] = MessageFullJavaName(method->input_type());
}
        break;
// Protobuf 3.21 changed the name of this file.
        "private static final int $method_id_name$ = $method_id$;\n");
  p->Print("}\n");
              (*vars)["params"] = "request";
          (*vars)["throws_decl"] = " throws io.grpc.StatusException";
    p->Print(
  for (int i = 0; i < service->method_count(); ++i) {
    case FUTURE_CLIENT_IMPL:
  } else { // GeneratedAnnotation::OMIT
        "  @$Override$\n"
      printer->Print(vars, " * Base class for the server implementation of the service $service$.\n");
      // Blocking client interface with client streaming is not available
namespace java_grpc_generator {
// Stringify helpers used solely to cast GRPC_VERSION
          // Bidirectional streaming or client streaming
  PrintStubFactory(service, vars, p, BLOCKING_CLIENT_IMPL);
static bool CompareMethodClientStreaming(const MethodDescriptor* method1,
  bool interface = false;
 */
        } else {
    }
  vars["Iterator"] = "java.util.Iterator";
        (*vars)["method_type"] = "BIDI_STREAMING";
        "private static volatile $MethodDescriptor$<$input_type$,\n"
  for (size_t i = 0; i < word.length(); ++i) {
      *vars,
       || (call_type == BLOCKING_V2_CALL && (client_streaming || server_streaming))) {
        "    implements $ProtoMethodDescriptorSupplier$ {\n"
       java_object_methods.find(w) != java_object_methods.end())) {
                                       StubType type) {
                    (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.blockingBidiStreamingCall";
// multiplied many times and could easily bloat binaries if added to without
      call_type = BLOCKING_V2_CALL;
    case ASYNC_CLIENT_IMPL:
static std::vector<std::string> GrpcGetDocLinesForDescriptor(const DescriptorType* descriptor) {
static void PrintBindServiceMethod(const ServiceDescriptor* service,
static std::string MixedLower(std::string word, bool mangle_object_methods = false) {
        "private static final class $proto_file_descriptor_supplier$\n"
  return std::string();
  p->Print("}\n");
template <typename DescriptorType>
    bool server_streaming = method->server_streaming();
  }
  p->Outdent();
  printer->Print(" */\n");
        *vars,
using protobuf::Descriptor;
}
      case ASYNC_CALL:
  std::string stub_name = service_name;
      after_underscore = true;
      *vars,
              (*vars)["params"] = "responseObserver";
  vars["Channel"] = "io.grpc.Channel";

  GrpcWriteDocCommentBody(printer, lines, true);
  FUTURE_CLIENT_INTERFACE = 2,
                } else {
  std::string w;
        "    methodType = $MethodType$.$method_type$)\n"
      // Future interface doesn't support streaming.
        "\n"
  p->Outdent();
                           const MethodDescriptor* method) {
    "$StubFactory$<$stub_full_name$> factory =\n"
    case FUTURE_CLIENT_IMPL:
  "long",
//   - remove embedded underscores & capitalize the following letter
  p->Indent();
  ASYNC_INTERFACE = 0,
  "class",
              *vars,
       } else {
      *vars,
 * You may obtain a copy of the License at
      break;
  vars["AbstractFutureStub"] = "io.grpc.stub.AbstractFutureStub";

        "  $output_type$>(\n"
        "  $input_type$,\n"
        "      }\n"
  BLOCKING_CLIENT_IMPL = 5,
  PrintGetServiceDescriptorMethod(service, vars, p, flavor);
    } else {
  p->Indent();
  }
              (*vars)["params"] = "request, responseObserver";
  p->Print(*vars,
// less of a scaling problem than for protobuf messages, additions here are

           p->Print(
      return;
    const char* p = full.data();
static inline std::string MethodIdFieldName(const MethodDescriptor* method) {
  p->Print(
  std::vector<std::string> lines = GrpcGetDocLinesForDescriptor(method);
    if (interface && call_type == ASYNC_CALL) {
  p->Outdent();

    result = "";
        }
  p->Outdent();
  p->Print("}\n\n");
 * limitations under the License.
           "return "
  if (flavor == ProtoFlavor::NORMAL) {
  }
              "$BlockingClientCall$<?, $output_type$>\n"
    case FUTURE_CLIENT_IMPL:
  }
  "while",
       break;
 * Unless required by applicable law or agreed to in writing, software
            if (server_streaming) {
              (*vars)["params"] = "request";
        } else if (server_streaming) {
  p->Print(
namespace protobuf = google::protobuf;
  p->Indent();
    default: ;
              *vars,
                *vars,
  p->Indent();
}
        switch (call_type) {
    p->Print(
      "public static $service_name$FutureStub newFutureStub(\n"
    if (call_type == BLOCKING_CALL && client_streaming) {
      "\n"
      GRPC_CODEGEN_FAIL << "Cannot generate StubFactory for StubType: " << type;
        "    service, $method_id_name$)))\n");
  GrpcWriteDocComment(p, " Creates a new ListenableFuture-style stub that supports unary calls "
  }
      "io.grpc.ServerServiceDefinition";
          }
           "public static final io.grpc.ServerServiceDefinition "
  p->Indent();
  BLOCKING_V2_CALL = 3,
#define STR(s) #s
      *vars,
  }
}
#endif
    const ServiceDescriptor* service,
      break;

    p->Print("}\n");
  }
  std::vector<std::string> lines = GrpcGetDocLines(comments);
  "const",
  GrpcSplitStringToIteratorUsing(full, delim, it);
  return result;
      *vars,
        "    value = \"by gRPC proto compiler$grpc_version$\",\n"
    } else {
        p->Print(
    case ASYNC_CLIENT_IMPL:
#if GOOGLE_PROTOBUF_VERSION >= 3021000
}

        case BLOCKING_CALL:
  p->Print("// Static method descriptors that strictly reflect the proto.\n");
  (*vars)["grpc_version"] = "";
      "\"$Package$$service_name$\";\n\n");
  if (!package_name.empty()) {
        "  serviceImpl.$lower_method_name$(($input_type$) request,\n"
  PrintStub(service, vars, p, ASYNC_CLIENT_IMPL);
        *vars,
        // Avoid interpretation as HTML.
    } else {
  printer->Print("/**\n");
    (*vars)["output_type"] = MessageFullJavaName(method->output_type());
        "    }\n"
                                   Printer* p) {
  if (flavor == ProtoFlavor::NORMAL) {
          p->Print(
    GrpcWriteMethodDocComment(p, method);
      "return $service_name$BlockingV2Stub.newStub(factory, channel);\n");
// generated code are free to use new APIs, and thus require new gRPC versions.
  p->Print("}\n\n");
  p->Outdent();
        // does not have a corresponding @Deprecated annotation.
    (*vars)["output_type"] = MessageFullJavaName(method->output_type());
  vars["ProtoMethodDescriptorSupplier"] =

            }
      stub_base_class_name = "AbstractAsyncStub";
              (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.blockingServerStreamingCall";
  p->Print("default:\n"
    p->Print(

        "case $method_id_name$:\n"

        (*vars)["calls_method"] = "io.grpc.stub.ServerCalls.asyncClientStreamingCall";
    p->Indent();
  for (int i = 0; i < service->method_count(); ++i) {
static std::string GrpcGetCommentsForDescriptor(const DescriptorType* descriptor) {
    (*vars)["method_method_name"] = MethodPropertiesGetterName(method);
        "case $method_id_name$:\n"
      "  MethodHandlers(AsyncService serviceImpl, int methodId) {\n"
 * See the License for the specific language governing permissions and
    // Method signature
    p->Print(
  p->Outdent();
        "    extends $proto_base_descriptor_supplier$\n"
  vars["MethodType"] = "io.grpc.MethodDescriptor.MethodType";
      stub_name += "BlockingV2Stub";
          result.push_back(c);
static std::string ToAllUpperCase(std::string word) {
  "enum",
  return w;
    case BLOCKING_V2_CLIENT_IMPL:
  p->Outdent();
    p->Print("}\n\n");
    Printer* p) {
        break;
  "native",
#include <algorithm>

// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
    "      return new $stub_full_name$(channel, callOptions);\n"
    case ASYNC_CLIENT_IMPL:
// Place all method invocations into a single class to reduce memory footprint
        "$calls_method$(\n");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
  }
  p->Indent();
        "        $service_class_name$.$method_new_field_name$ = $method_new_field_name$ =\n"
  "assert",


      "private static final class MethodHandlers<Req, Resp> implements\n"
    }
        *vars,
      "public static $service_name$BlockingStub newBlockingStub(\n"
        "@javax.annotation.Generated(\n"
      }
        "    fullMethodName = SERVICE_NAME + '/' + \"$method_name$\",\n"
// experimental API, is not safe as libraries do not get to choose the version
  p->Print(
                     ProtoFlavor flavor,

                  (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.blockingV2UnaryCall";
  PrintStub(service, vars, p, ASYNC_INTERFACE);
    for (size_t i = 0; i < lines.size(); i++) {
  std::back_insert_iterator< std::vector<std::string> > it(*result);
        "  }\n"
    p->Print(*vars,
#define XSTR(s) STR(s)
                   (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall";
  }
      "  }\n"
      } else {
    bool client_streaming = method->client_streaming();
                         "on the service");
    return location.leading_comments.empty() ?
      GRPC_CODEGEN_FAIL << "Call PrintAbstractClassStub for ABSTRACT_CLASS";
  (*vars)["stub_base_class_name"] = (*vars)[stub_base_class_name];
  std::string result = protobuf::compiler::java::QualifiedClassName(file);
        }
  // Constructor and build() method
// gRPC Java code generation
          // Server streaming
    (*vars)["output_type"] = MessageFullJavaName(method->output_type());
  for (int i = 0; i < service->method_count(); ++i) {
        "  @$Override$\n"
        *vars,
  (*vars)["service_name"] = service->name();
{
  p->Print(
        "  break;\n");
    (*vars)["grpc_version"] = " (version " XSTR(GRPC_VERSION) ")";
  printer->Print("/**\n");
    if (!interface) {
  p->Print(".build();\n");
        printer->Print(" *$line$\n", "line", lines[i]);
}
  if (last_dot_pos != std::string::npos) {
        "      ($StreamObserver$<$output_type$>) responseObserver);\n");
  p->Outdent();
        (*vars)["method_type"] = "CLIENT_STREAMING";
      if (server_streaming) {
  "int",
    std::string escapedComments = GrpcEscapeJavadoc(comments);
// transitive dependency tree because OSS build tools don't support that."
              *vars,
                                   ProtoFlavor flavor) {
        *result++ = std::string(start, p - start);
    case BLOCKING_CLIENT_INTERFACE:
  p->Print(
        printer->Print(" * $line$\n", "line", lines[i]);
    std::map<std::string, std::string>* vars,


};
  std::string w;
        break;
      *vars,
            "$ListenableFuture$<$output_type$> $lower_method_name$(\n"
    case BLOCKING_V2_CLIENT_IMPL:
        *vars,
  "final",
    if ((i < word.length() - 1) && islower(word[i]) && isupper(word[i + 1])) {
  for (int i = 0; i < service->method_count(); ++i) {
      if (server_streaming) {

  "short",
                                   std::map<std::string, std::string>* vars,
            } else {
      w += after_underscore ? toupper(word[i]) : word[i];
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
  p->Print("  }\n"
  p->Outdent();
  p->Outdent();
              (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.asyncClientStreamingCall";
  return w;
void PrintImports(Printer* p) {
    (*vars)["proto_file_descriptor_supplier"] = service_name + "FileDescriptorSupplier";
  vars["BindableService"] = "io.grpc.BindableService";
    (*vars)["method_name"] = method->name();
  printer->Print("/**\n");
        "    responseType = $output_type$.class,\n"
  PrintMethodFields(service, vars, p, flavor);
                                   std::map<std::string, std::string>* vars,
  (*vars)["service_class_name"] = ServiceClassName(service);
  }
};
  FUTURE_CALL = 2,
      "com.google.common.util.concurrent.ListenableFuture";
  stable_sort(sorted_methods.begin(), sorted_methods.end(),
          // Simple RPC
        (*vars)["calls_method"] = "io.grpc.stub.ServerCalls.asyncUnaryCall";
  p->Outdent();
      "}\n\n");
    (*vars)["method_method_name"] = MethodPropertiesGetterName(method);
        "  if (($method_new_field_name$ = $service_class_name$.$method_new_field_name$) == null) {\n"

      // this point as compiler would return errors when generating service interface.
                "return $calls_method$(\n"
  FUTURE_CLIENT_IMPL = 6,
  PrintService(service, &vars, &printer, flavor, disable_version, generated_annotation);
  // TODO(nmittler): Replace with WriteDocComment once included by protobuf distro.
      // NB: Skipping validation of service methods. If something is wrong, we wouldn't get to
  bool after_underscore = false;
    Printer* p, ProtoFlavor flavor) {
                                   Printer* p,
      "@$Override$\n"
      p->Print("default ");

  std::vector<std::string> result;
// descriptors and code pruned.
    }
           "}\n\n");
      *vars,
  (*vars)["stub_full_name"] = (*vars)["service_name"] + stub_type_name + "Stub";
  }
static void PrintMethodHandlerClass(const ServiceDescriptor* service,
  return GrpcGetDocLines(GrpcGetCommentsForDescriptor(descriptor));
// and limiting the generated code to API surface and inputs.


// gRPC is compatible with old versions of the generated code. New versions of
  p->Indent();
    (*vars)["lower_method_name"] = LowerMethodName(method, mangle_object_methods);
  // TODO(nmittler): Replace with WriteDocComment once included by protobuf distro.
          // Server streaming
//     upper case letter.
  for (int i = 0; i < service->method_count(); ++i) {
#include <google/protobuf/io/zero_copy_stream.h>
  "boolean",
        "            .build();\n");
    case ABSTRACT_CLASS:
  printer->Print(" */\n");
        "@$Override$\n"



  } else {
}
    p->Print(" {\n");
  if (service->options().deprecated()) {
              "    $input_type$ request)");
  switch (type) {
    }
                                   Printer* p) {
    p->Outdent();
#include <google/protobuf/stubs/common.h>
  "switch",
    // HTML-escape them so that they don't accidentally close the doc comment.
      "    $Channel$ channel) {\n");
  switch (type) {
      *vars,
        "@$GrpcGenerated$\n");
          p->Print(
        if (prev == '/') {


  std::map<std::string, std::string> vars = {{"service", std::string(service->name())}};
      printer->Print(vars, " * A stub to allow clients to do limited synchronous rpc calls to service $service$.\n");

      if (*p == c) {
static inline std::string MessageFullJavaName(const Descriptor* desc) {
        } else {
  p->Print(*vars, "return $service_name$Stub.newStub(factory, channel);\n");
        "    return getServiceDescriptor().findMethodByName(methodName);\n"
  printer->Print(" */\n");
  PrintImports(&printer);
                                       const ServiceDescriptor* service,
            }
  p->Print("}\n\n");
      break;
  p->Outdent();
      GRPC_CODEGEN_FAIL << "Cannot determine class name for StubType: " << type;
               (*vars)["params"] = "request";
        "  }\n"
        "@$GrpcGenerated$\n");
            << "server_streaming=" << server_streaming;
      p->Print(*vars, "@io.grpc.ExperimentalApi(\"https://github.com/grpc/grpc-java/issues/10918\")\n");
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  p->Outdent();
      printer->Print(" * <pre>\n");
    vars["Package"].append(".");
  "catch",
  p->Print("}\n\n");
        "    $output_type$> $method_method_name$() {\n"
  p->Outdent();
    }
#include "java_generator.h"
  "return",
    (*vars)["method_id_name"] = MethodIdFieldName(method);
  w += tolower(word[0]);
        }
    switch (c) {
      case BLOCKING_V2_CALL:
  // TODO(nmittler): Replace with WriteDocComment once included by protobuf distro.
  // RPC methods
static void PrintBindServiceMethod(const ServiceDescriptor* service,
    // If the comment itself contains block comment start or end markers,
  // TODO(nmittler): Replace with WriteDocComment once included by protobuf distro.
  GrpcWriteServiceDocComment(p, service, ABSTRACT_CLASS);
        case ASYNC_CALL:
    const MethodDescriptor* method = service->method(i);
    "  };\n");
    p->Print("}\n");
      "    $Channel$ channel) {\n");
        "            .setSchemaDescriptor(new $proto_method_descriptor_supplier$(\"$method_name$\"))\n");
      (*vars)["ProtoUtils"] = "io.grpc.protobuf.ProtoUtils";
        "\n"
  "abstract",
    p->Print(
            << "Future interface doesn't support streaming. "
    w += toupper(word[i]);
              (*vars)["params"] = "responseObserver";
          result.append("&#42;");

          result.append("&#47;");
      p->Print("public ");
  std::string service_name = std::string(service->name());
  size_t last_dot_pos = result.find_last_of('.');
  }

        "  return $method_new_field_name$;\n"
    if (surroundWithPreTag) {
      break;
    "clone",
            if (client_streaming) {

      bool idempotent = method->options().idempotency_level()
  std::map<std::string, std::string> vars;
           "  throw new AssertionError();\n");
    }
    if (method->client_streaming()) {
        // Avoid "/*".
// Adjust a method name prefix identifier to follow the JavaBean spec:
  (*vars)["service_name"] = service->name();
        *vars,
      stub_type_name = "Blocking";
        (*vars)["method_type"] = "SERVER_STREAMING";
  }
        "}\n"
  }
                         Printer* p,
  p->Indent();
#define FALLTHROUGH ABSL_FALLTHROUGH_INTENDED

  p->Print(
    case FUTURE_CLIENT_INTERFACE:
// normal to users" or "we don't require users to generate code for their
 * distributed under the License is distributed on an "AS IS" BASIS,
  "volatile",
        p->Print(
        "@$RpcMethod$(\n"
  "import",
        
#include <google/protobuf/io/printer.h>
        break;
                                   std::map<std::string, std::string>* vars,
          p->Print(
          } else { // server streaming and unary
    }
      continue;
        "    implements $ProtoFileDescriptorSupplier$, $ProtoServiceDescriptorSupplier$ {\n"
  if (generated_annotation == GeneratedAnnotation::JAVAX) {
              *vars,
  return std::string(service->name()) + "Grpc";
      *vars,
static inline std::string MethodPropertiesFieldName(const MethodDescriptor* method) {

#include <iterator>
  p->Outdent();
      "    io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,\n"

static void PrintGetServiceDescriptorMethod(const ServiceDescriptor* service,
  ASYNC_CALL = 0,
          GRPC_CODEGEN_CHECK(!client_streaming && !server_streaming)
        p->Print(*vars, "            .setIdempotent(true)\n");
  if (service->options().deprecated()) {
  p->Print("if (result == null) {\n");
        *vars,
  return result;
      "serviceDescriptor = result = $ServiceDescriptor$.newBuilder(SERVICE_NAME)");
  "double",
    "hashCode",
  vars["AbstractAsyncStub"] = "io.grpc.stub.AbstractAsyncStub";
    *vars,
  PrintAbstractClassStub(service, vars, p);
        *vars,
      "public final class $service_class_name$ {\n\n");
  "throws",
}
      stub_base_class_name = "AbstractBlockingStub";
  PrintStub(service, vars, p, BLOCKING_CLIENT_IMPL);
  "interface",

      "public static abstract class $service_name$ImplBase\n"

                                       ITR& result) {
        // cause a compile-time error if inserted before a declaration that
        if (client_streaming && server_streaming) {
              "$last_line_prefix$$calls_method$(\n"
/*
          } else {
  p->Indent();

  }
            "io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall("
        break;
      break;

      break;
                                    const std::vector<std::string>& lines,

              << "Blocking client and bidi streaming interface are not available";
    (*vars)["input_type"] = MessageFullJavaName(method->input_type());
      p->Print(*vars, "@$Deprecated$\n");
    p->Print(*vars, "@$Deprecated$\n");
            "    $input_type$ request)");
      (mangle_object_methods &&
//   - decapitalize the first letter
  GrpcWriteDocCommentBody(printer, lines, false);
    bool client_streaming = method->client_streaming();
        "  }\n"
    p->Print(*vars, "\n.addMethod($method_method_name$())");
    } else {
  return "METHODID_" + ToAllUpperCase(std::string(method->name()));
  (*vars)["stub_name"] = stub_name;
      "    return $service_class_name$.bindService(this);\n"
              "$Iterator$<$output_type$> $lower_method_name$(\n"
    if (client_streaming) {
      "io.grpc.ServerMethodDefinition";
// java keywords from: https://docs.oracle.com/javase/specs/jls/se8/html/jls-3.html#jls-3.9
  p->Print(
    const MethodDescriptor* method = sorted_methods[i];
  "void",
  begin_index = full.find_first_not_of(delim);

          break;
  vars["ServiceDescriptor"] =
  p->Print("if (result == null) {\n");
    p->Outdent();

      "io.grpc.protobuf.ProtoFileDescriptorSupplier";
        result.append("&gt;");
  (*vars)["service_name"] = service->name();
        "    requestType = $input_type$.class,\n"

          p->Print(
  return std::vector<std::string>();
        *vars,
    (*vars)["method_field_name"] = MethodPropertiesFieldName(method);
      break;
                             const char* delim,
      // with a /, since putting that right after the leading asterisk will
    if (flavor == ProtoFlavor::LITE) {
  p->Outdent();
  if (!vars["Package"].empty()) {
      after_underscore = false;
      "public static $service_name$BlockingV2Stub newBlockingV2Stub(\n"
      if (server_streaming) {
        "                $output_type$.getDefaultInstance()))\n");
    p->Print(
      } else {
  vars["MethodDescriptor"] = "io.grpc.MethodDescriptor";
      case '>':
static std::set<std::string> java_keywords = {
      case '<':
void GrpcWriteMethodDocComment(Printer* printer,
}
          break;
  // Optimize the common case where delim is a single character.
  if (service->options().deprecated()) {
    (*vars)["method_id"] = to_string(i);
 * Copyright 2019 The gRPC Authors
      }
      *vars,


          break;
              "$BlockingClientCall$<$input_type$, $output_type$>\n"
      "return $service_name$FutureStub.newStub(factory, channel);\n");
                "    getChannel(), $method_method_name$(), getCallOptions(), $params$);\n");
    const ServiceDescriptor* service,
          if (client_streaming) { // client and bidi streaming
  for (std::string::size_type i = 0; i < input.size(); i++) {
      "@java.lang.SuppressWarnings(\"unchecked\")\n"

    } else {
            } else {
}
  "implements",
                                    bool surroundWithPreTag) {

      GRPC_CODEGEN_FAIL << "Do not create Stub interfaces";
    if (!method->client_streaming()) {
static inline std::string MethodPropertiesGetterName(const MethodDescriptor* method) {

    (*vars)["method_new_field_name"] = MethodPropertiesGetterName(method);
      location.trailing_comments : location.leading_comments;
  GrpcSplitStringUsing(full, delim, &result);
          == protobuf::MethodOptions_IdempotencyLevel_IDEMPOTENT;

    begin_index = full.find_first_not_of(delim, end_index);
      p->Print(
        } else if (server_streaming) {
  (*vars)["file_name"] = service->file()->name();
                   (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.blockingClientStreamingCall";
      "\n"
  "package",
            p->Print(
      *result++ = full.substr(begin_index);
                         ProtoFlavor flavor,
          p->Print(
      "    implements $BindableService$, AsyncService {\n"
  vars["ServerMethodDefinition"] =
        if (client_streaming) { // Both Bidi and Client Streaming
      if (!lines[i].empty() && lines[i][0] == '/') {
      p->Print(*vars, "            .setSafe(true)\n");
  if (!lines.empty()) {

  vars["RpcMethod"] = "io.grpc.stub.annotations.RpcMethod";

// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
// Prints a StubFactory for given service / stub type.
      break;
}
  // avoid collision with generated classes.
              (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.asyncBidiStreamingCall";
    //   we just use <pre> to get fixed-width text formatting.
#ifdef ABSL_FALLTHROUGH_INTENDED

}  // namespace java_grpc_generator
  p->Outdent();
  #include <google/protobuf/compiler/java/java_names.h>
      GRPC_CODEGEN_FAIL << "Intentionally not creating StubType: " << type;
    }
    while (!lines.empty() && lines.back().empty()) {
      "public void invoke(Req request, $StreamObserver$<Resp> responseObserver) {\n"

      "    io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,\n"
      *vars,
}
          // Simple RPC
  "for",
  // Class head
        break;
  p->Indent();
        "private static final class $proto_method_descriptor_supplier$\n"
        "}\n\n");
  (*vars)["service_name"] = service->name();
  return protobuf::compiler::java::QualifiedClassName(desc);
static void GrpcWriteServiceDocComment(Printer* printer,
  std::string package_name = ServiceJavaPackage(service->file());
        "\n"
    bool mangle_object_methods = (call_type == BLOCKING_V2_CALL && client_streaming)
#else
        "}\n"
      call_type = ASYNC_CALL;
  }
    bool server_streaming = method->server_streaming();
        "            .setRequestMarshaller($ProtoUtils$.marshaller(\n"
            }
    (*vars)["method_method_name"] = MethodPropertiesGetterName(method);
        case FUTURE_CALL:
      *vars,
  vars["BlockingClientCall"] = "io.grpc.stub.BlockingClientCall";
  "public",
    } else if (!interface) {
        "            .setSampledToLocalTracing(true)\n"
    "    public $stub_full_name$ newStub($Channel$ channel, $CallOptions$ callOptions) {\n"
}
      "    io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {\n"
    "notifyAll",
  p->Print(
              "return $calls_method$(\n"
        result.append("&#64;");
            *vars,
 *
        result.append("&lt;");
      break;
                         "output calls on the service");
      default:
        break;
      (*vars)["ProtoUtils"] = "io.grpc.protobuf.lite.ProtoLiteUtils";
 * you may not use this file except in compliance with the License.
  return "METHOD_" + ToAllUpperCase(std::string(method->name()));
static std::string GrpcEscapeJavadoc(const std::string& input) {
}


}
        result.append("&#92;");
static void PrintStub(
  SourceLocation location;
    bool safe = method->options().idempotency_level()
    // TODO(kenton):  Ideally we should parse the comment text as Markdown and
      "  private final AsyncService serviceImpl;\n"
    "getClass",
  p->Indent();
  p->Indent();
        "return new $stub_name$(channel, callOptions);\n");
        } else {
        *vars,
      case '/':
        (*vars)["calls_method"] = "io.grpc.stub.ServerCalls.asyncBidiStreamingCall";
    (*vars)["output_type"] = MessageFullJavaName(method->output_type());
    p->Print(
#endif
        // '@' starts javadoc tags including the @deprecated tag, which will
      "@java.lang.SuppressWarnings(\"unchecked\")\n"
  p->Print(*vars,
          p->Print(
              << "client_streaming=" << client_streaming << ", "
    bool client_streaming = method->client_streaming();
                *vars,
}
    }
    p->Indent();
        *vars,
      "  }\n\n");
        "package_name", package_name);
  p->Outdent();
#else
        "      ($StreamObserver$<$output_type$>) responseObserver);\n"
      stub_type_name = "BlockingV2";
  "goto",
    Printer* p, StubType type) {
        "  public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {\n"
    }
    if (client_streaming) {
  vars["CallOptions"] = "io.grpc.CallOptions";
  // Deviating from protobuf to avoid extraneous docs
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
    const MethodDescriptor* method = service->method(i);
    end_index = full.find_first_of(delim, begin_index);
#endif
    p->Print(
                if (server_streaming) {
          *vars,
  for (size_t i = 0; i < sorted_methods.size(); i++) {
//
      *vars,

        "    return getFileDescriptor().findServiceByName(\"$service_name$\");\n"
      stub_name += "BlockingStub";
                  (*vars)["throws_decl"] = " throws io.grpc.StatusException";
      case BLOCKING_CALL:
        "\n"
static void PrintMethodFields(
      "public static $ServiceDescriptor$ getServiceDescriptor() {\n");

// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
  "instanceof",
          GRPC_CODEGEN_CHECK(!client_streaming)

          (*vars)["calls_method"] = "io.grpc.stub.ClientCalls.futureUnaryCall";
  if (descriptor->GetSourceLocation(&location)) {
      "    this.serviceImpl = serviceImpl;\n"
              "$StreamObserver$<$input_type$> $lower_method_name$(\n"
                                   std::map<std::string, std::string>* vars,
      }
      printer->Print(" * </pre>\n");
        ++p;
  "try",
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
  GrpcWriteDocCommentBody(printer, lines, true);
      "import static "

  }
// of gRPC being used. The rule here is more "everything should behave like
            *vars,
        "                $input_type$.getDefaultInstance()))\n"
      } else {
        "private $stub_name$(\n"
        GRPC_CODEGEN_CHECK(!client_streaming)
        "  $proto_method_descriptor_supplier$($String$ methodName) {\n"
    }
  "float",
  // (see https://github.com/google/protobuf/issues/1406);
}
    (*vars)["method_method_name"] = MethodPropertiesGetterName(method);

      printer->Print(vars, " * A stub to allow clients to do synchronous rpc calls to service $service$.\n");
  (*vars)["service_name"] = service_name;
    std::map<std::string, std::string>* vars,
    p->Print(
    while (p != end) {
                                   Printer* p);
      || (call_type == BLOCKING_CALL && client_streaming && server_streaming);
              CompareMethodClientStreaming);
    }
      stub_name ="AsyncService";
    p->Outdent();
              "$BlockingClientCall$<$input_type$, $output_type$>\n"
        "    extends $stub_base_class_name$<$stub_name$> {\n");
      stub_name += "FutureStub";
        "  $proto_base_descriptor_supplier$() {}\n"

  PrintBindServiceMethod(service, vars, p);
    }
    } else {
    // Method body.


}
        "  public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {\n"
    p->Outdent();

  ABSTRACT_CLASS = 7,
  p->Print("}\n");
  for (int i = 0; i < service->method_count(); ++i) {
}


  std::string stub_type_name;
  GrpcWriteDocComment(p, " Creates a new blocking-style stub that supports all types of calls "
  "extends",
      lines.pop_back();
  p->Print(
// But this isn't a special rule and is more just that the generated code is
      stub_base_class_name = "AbstractFutureStub";
    if (word[i] == '_') {
  "true",
  "private",
    p->Print("\n");
      "io.grpc.ServiceDescriptor";
    p->Indent();
//
  p->Print("}\n\n");
      "private $service_class_name$() {}\n\n");
        *vars,
    (*vars)["lower_method_name"] = LowerMethodName(method);

        "}\n"
  GrpcWriteServiceDocComment(p, service, NONE);
//   - All letters are converted to upper case

      }

  p->Print("\n");
        *vars,
    (*vars)["input_type"] = MessageFullJavaName(method->input_type());
  p->Print(
  p->Print("}\n\n");
  ASYNC_CLIENT_IMPL = 4,
           "  throw new AssertionError();\n");
    std::vector<std::string> lines = GrpcSplit(escapedComments, "\n");
        "new MethodHandlers<\n"
        }
            << "client_streaming=" << client_streaming << ", "
            *vars,
static std::vector<std::string> GrpcSplit(const std::string& full, const char* delim) {
  }
    (*vars)["method_id_name"] = MethodIdFieldName(method);
  "super",
    } else {
    p->Print("super(channel, callOptions);\n");
          p->Print(
      w += '_';
        // Avoid "*/".
    default:
              "void $lower_method_name$($input_type$ request,\n"
  p->Indent();
  }
// For the non-interface classes add a description of use before the description from proto
               "    $lower_method_name$()");
  p->Print(
    const MethodDescriptor* method = service->method(i);
  if (!interface) {
        "\n"
    bool server_streaming = method->server_streaming();
              *vars,
  p->Indent();
  "new",
#include <iostream>
    (*vars)["lower_method_name"] = LowerMethodName(method);
      case '\\':
// Converts to the identifier to the ALL_UPPER_CASE format.
      if (server_streaming) {
    const ServiceDescriptor* service, std::map<std::string, std::string>* vars,
#include <google/protobuf/descriptor.pb.h>
              *vars,
    *result++ = full.substr(begin_index, (end_index - begin_index));
  return MixedLower("get_" + std::string(method->name()) + "_method");
      printer->Print(vars, " * A stub to allow clients to do ListenableFuture-style rpc calls to service $service$.\n");
        // Avoid interpretation as HTML.
                             std::vector<std::string>* result) {
        "  @$Override$\n"
                "return $calls_method$(\n"
        = std::string(service->name()) + "MethodDescriptorSupplier";
  PrintStub(service, vars, p, BLOCKING_V2_CLIENT_IMPL);
static void PrintService(const ServiceDescriptor* service,
static void GrpcSplitStringToIteratorUsing(const std::string& full,
  result.reserve(input.size() * 2);
  return MixedLower(std::string(method->name()), mangle_object_methods);
  p->Indent();
  "if",
    p->Print(
static void GrpcWriteDocComment(Printer* printer, const std::string& comments) {
              << "Future interface doesn't support streaming. "
  #ifdef GRPC_VERSION
      "io.grpc.protobuf.ProtoServiceDescriptorSupplier";
// Java lite is designed for tools like Proguard to strip unused code. Be
enum CallType {

        "  public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {\n"
      *vars,
    const MethodDescriptor* method = service->method(i);
      *vars,
//
  PrintStub(service, vars, p, FUTURE_CLIENT_IMPL);
  "strictfp",
  BLOCKING_CALL = 1,
  p->Print(
        "  private final $String$ methodName;\n"
  vars["ListenableFuture"] =
                *vars,
}
  std::vector<const MethodDescriptor*> sorted_methods(service->method_count());
  p->Indent();
  }
        break;
  "this",
  vars["StubFactory"] = "io.grpc.stub.AbstractStub.StubFactory";
  "static",
// Methods on java.lang.Object that take no arguments.
        *vars,
    p->Print(
        break;
                         bool disable_version,
// only use stable API. Using experimental API, even if only exposing its own
  p->Print(
    return lines;
static inline std::string LowerMethodName(const MethodDescriptor* method,
// Prints a client interface or implementation class, or a server interface.
  p->Outdent();


            p->Print(
                     GeneratedAnnotation generated_annotation) {
        "  return ($StreamObserver$<Req>) serviceImpl.$lower_method_name$(\n"

  }
      case '&':
#ifndef XSTR
#include <vector>
//  Finally, if the result is a reserved java keyword or an Object method,
  "synchronized",
// TODO(nmittler): Remove once protobuf includes javadoc methods in distribution.
  "finally",

  GrpcWriteDocComment(p, " Creates a new blocking-style stub that supports unary and streaming "
  BLOCKING_CLIENT_INTERFACE = 1,
  "char",
  p->Print(
  NONE = 999,
        "public static $MethodDescriptor$<$input_type$,\n"
static void GrpcSplitStringUsing(const std::string& full,
    if ((call_type == BLOCKING_CALL && client_streaming && server_streaming)
  if (!comments.empty()) {
}
  return method1->client_streaming() < method2->client_streaming();
          }
  BLOCKING_V2_CLIENT_IMPL = 8,
      "public static $service_name$Stub newStub($Channel$ channel) {\n");
  for (int i = 0; i < service->method_count(); ++i) {
            "return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall("
        "\n.setSchemaDescriptor(new $proto_file_descriptor_supplier$())");
  "protected",
    p->Print(
    p->Outdent();
  "else",
        "  }\n"
                "    getChannel(), $method_method_name$(), getCallOptions());\n");
      *vars,
      }
      continue;
enum StubType {
  }
              "    $StreamObserver$<$output_type$> responseObserver)");
          // Server streaming or simple RPC
}
              *vars,
// library), and it should adhere to the normal rules of such. Notably, it can
                "return $calls_method$(\n"
    "notify",
  "do",
  "break",
    if (safe) {
        "      if (($method_new_field_name$ = $service_class_name$.$method_new_field_name$) == null) {\n"
        "$method_method_name$(),\n"
  // Package string is used to fully qualify method names.
  vars["AbstractStub"] = "io.grpc.stub.AbstractStub";
              *vars,
  vars["Override"] = "java.lang.Override";

              (*vars)["params"] = "request, responseObserver";
    p->Print(

    "wait",
        *vars,
    (*vars)["input_type"] = MessageFullJavaName(method->input_type());
    p->Indent();
      "synchronized ($service_class_name$.class) {\n");
      interface = true;
              "    $StreamObserver$<$output_type$> responseObserver)");
      }
        "    return $proto_class_name$.getDescriptor();\n"
        "\n");
  CallType call_type;
    case ASYNC_INTERFACE:
          break;
  #endif
              << "server_streaming=" << server_streaming;
  p->Print(
  "default",
    Printer* p, StubType type) {
    p->Indent();
    }
// The generated code should be very light-weight in terms of size. Although

  } else {
      case '@':
      continue;
      "    this.methodId = methodId;\n"
      // Most lines should start with a space.  Watch out for lines that start
    p->Print(*vars, "@$Deprecated$\n");
        result.push_back(c);
      "  private final int methodId;\n"
#include <google/protobuf/descriptor.h>
      "public static final $String$ SERVICE_NAME = "
        "    comments = \"Source: $file_name$\")\n"
        "            .setFullMethodName(generateFullMethodName(SERVICE_NAME, \"$method_name$\"))\n");
        "            .setResponseMarshaller($ProtoUtils$.marshaller(\n"

        "\n");
    (*vars)["proto_method_descriptor_supplier"]
static void GrpcWriteDocCommentBody(Printer* printer,
// append an underscore.
    default:

      }
  std::string result;
    if (call_type == FUTURE_CALL && (client_streaming || server_streaming)) {
  if (delim[0] != '\0' && delim[1] == '\0') {

    p->Print(
        "    extends $proto_base_descriptor_supplier$ {\n"
