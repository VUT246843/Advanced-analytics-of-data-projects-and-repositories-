 * Unless required by applicable law or agreed to in writing, software
    return *os;

// Abort the program after logging the message.
/*
#include <string>
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
#ifndef NET_GRPC_COMPILER_JAVA_GENERATOR_H_
 */

#include <google/protobuf/io/zero_copy_stream.h>
void GenerateService(const impl::protobuf::ServiceDescriptor* service,
 *
#include <google/protobuf/descriptor.h>

namespace protobuf = google::protobuf;

  NORMAL, LITE



#define NET_GRPC_COMPILER_JAVA_GENERATOR_H_


                     impl::protobuf::io::ZeroCopyOutputStream* out,
// Returns the package name of the gRPC services defined in the given file.
 public:
  LogHelper(std::ostream* os) : os(os) {}
#endif  // NET_GRPC_COMPILER_JAVA_GENERATOR_H_
 * Licensed under the Apache License, Version 2.0 (the "License");
    *os << std::endl;

 * See the License for the specific language governing permissions and
  std::ostream* os;

    ::abort();
 *
  std::ostream& get_os() {
};
};
};
#include <stdlib.h>  // for abort()
// Returns the name of the outer class that wraps in all the generated code for
 * limitations under the License.
#include <iostream>
std::string ServiceJavaPackage(const impl::protobuf::FileDescriptor* file);
} // namespace impl

                     GeneratedAnnotation generated_annotation);
  [[ noreturn ]] ~LogHelper() {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
class LogHelper {

namespace java_grpc_generator {
enum ProtoFlavor {
                             << "CHECK FAILED: " << __FILE__ << ":" \
}  // namespace java_grpc_generator

                             << __LINE__ << ": "
// Abort the program after logging the message if the given condition is not
 *
// Writes the generated service interface into the given ZeroCopyOutputStream


  }
enum GeneratedAnnotation {
// true. Otherwise, do nothing.
 * you may not use this file except in compliance with the License.
#define GRPC_CODEGEN_FAIL GRPC_CODEGEN_CHECK(false)
#define GRPC_CODEGEN_CHECK(x) !(x) && LogHelper(&std::cerr).get_os() \
// the given service.
 * Copyright 2019 The gRPC Authors
                     ProtoFlavor flavor,
std::string ServiceClassName(const impl::protobuf::ServiceDescriptor* service);
                     bool disable_version,
namespace impl {
 * distributed under the License is distributed on an "AS IS" BASIS,
  OMIT, JAVAX
