}
    }
class JavaGrpcGenerator : public protobuf::compiler::CodeGenerator {
// and net/proto2/compiler/public/plugin.h for more information on plugins.

        java_grpc_generator::ProtoFlavor::NORMAL;
    java_grpc_generator::GeneratedAnnotation generated_annotation =
#endif
    for (size_t i = 0; i < options.size(); i++) {

#include <google/protobuf/descriptor.h>
 * distributed under the License is distributed on an "AS IS" BASIS,
  protobuf::Edition GetMaximumEdition() const override {
//
  }
// Protobuf 5.27 released edition 2023.
  return protobuf::compiler::PluginMain(argc, argv, &generator);
int main(int argc, char* argv[]) {
  JavaGrpcGenerator() {}
    return Feature::FEATURE_PROTO3_OPTIONAL |
        java_grpc_generator::GeneratedAnnotation::OMIT;
      }
#include <google/protobuf/compiler/plugin.h>

    return protobuf::Edition::EDITION_PROTO2;
    std::string package_filename = JavaPackageToDir(package_name);
 * limitations under the License.
    protobuf::compiler::ParseGeneratorParameter(parameter, &options);
#include <google/protobuf/compiler/java/java_features.pb.h>

      std::unique_ptr<protobuf::io::ZeroCopyOutputStream> output(
  protobuf::Edition GetMinimumEdition() const override {

         if (options[i].second == "omit") {
 */
#include <google/protobuf/io/zero_copy_stream.h>
#endif
      } else if (options[i].first == "noversion") {
    if (package_dir[i] == '.') {
          + java_grpc_generator::ServiceClassName(service) + ".java";
        disable_version = true;
           generated_annotation = java_grpc_generator::GeneratedAnnotation::OMIT;
    return {GetExtensionReflection(pb::java)};
 * You may obtain a copy of the License at
      package_dir[i] = '/';
        flavor = java_grpc_generator::ProtoFlavor::LITE;
static std::string JavaPackageToDir(const std::string& package_name) {
    return protobuf::Edition::EDITION_2024;
#if GOOGLE_PROTOBUF_VERSION >= 6032000
    std::vector<std::pair<std::string, std::string> > options;
}
  }
    }
    std::string package_name = java_grpc_generator::ServiceJavaPackage(file);
      std::string filename = package_filename
#else
                        std::string* error) const override {
    for (int i = 0; i < file->service_count(); ++i) {
#else
    return true;
      const protobuf::ServiceDescriptor* service = file->service(i);
  virtual bool Generate(const protobuf::FileDescriptor* file,
  }

      java_grpc_generator::GenerateService(
  for (size_t i = 0; i < package_dir.size(); ++i) {
  }
  uint64_t GetSupportedFeatures() const override {
  virtual ~JavaGrpcGenerator() {}
  std::vector<const protobuf::FieldDescriptor*> GetFeatureExtensions()
         } else if (options[i].second == "javax") {

  std::string package_dir = package_name;
           generated_annotation = java_grpc_generator::GeneratedAnnotation::JAVAX;
/*
#include "java_generator.h"
      const override {
      if (options[i].first == "lite") {
  }
    return protobuf::Edition::EDITION_2023;
 * Licensed under the Apache License, Version 2.0 (the "License");
// Generates Java gRPC service interface out of Protobuf IDL.
namespace protobuf = google::protobuf;
  uint64_t GetSupportedFeatures() const override {
  }
 * Unless required by applicable law or agreed to in writing, software
#if GOOGLE_PROTOBUF_VERSION >= 5027000
#include <memory>

  return package_dir;
    return Feature::FEATURE_PROTO3_OPTIONAL;
 * See the License for the specific language governing permissions and
 * Copyright 2019 The gRPC Authors
// This is a Proto2 compiler plugin.  See net/proto2/compiler/proto/plugin.proto

    java_grpc_generator::ProtoFlavor flavor =
};
                        protobuf::compiler::GeneratorContext* context,
  JavaGrpcGenerator generator;
         }

          service, output.get(), flavor, disable_version, generated_annotation);
 * you may not use this file except in compliance with the License.
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
#include <google/protobuf/compiler/code_generator.h>
          context->Open(filename));
    bool disable_version = false;
#endif
#if GOOGLE_PROTOBUF_VERSION >= 5027000
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                        const std::string& parameter,
 *


    }
 *
  if (!package_dir.empty()) package_dir += "/";
 public:
           Feature::FEATURE_SUPPORTS_EDITIONS;
  }
      } else if (options[i].first == "@generated") {
