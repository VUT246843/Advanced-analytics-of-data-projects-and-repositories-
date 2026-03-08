
```
3. Click "Files"
```
```

2. Click into a version
```
To compile a proto file and generate Java interfaces out of the service definitions:
$ ../gradlew java_pluginExecutable
Set up your system as described in [COMPILING.md](../COMPILING.md).
  --grpc-java_out=lite:"$OUTPUT_FILE" --proto_path="$DIR_OF_PROTO_FILE" "$PROTO_FILE"

you may want to build your own codegen.
`.proto` file. It works with the Protobuf Compiler (``protoc``).


```
This will compile a codegen and put it under your ``~/.m2/repository``. This

## Compiling and testing the codegen
binaries for common platforms are available on Maven Central:
will make it available to any build tool that pulls codegens from Maven

Then change to the `compiler` directory:
details on how to create a new release.
```
  --grpc-java_out="$OUTPUT_FILE" --proto_path="$DIR_OF_PROTO_FILE" "$PROTO_FILE"
## Installing the codegen to Maven local repository
gRPC Java Codegen Plugin for Protobuf Compiler
Please follow the instructions in ``RELEASING.md`` under the root directory for
```
1. Navigate to https://mvnrepository.com/artifact/io.grpc/protoc-gen-grpc-java

$ ../gradlew test
==============================================
## Creating a release of gRPC Java
```
```
$ ../gradlew publishToMavenLocal
$ cd $GRPC_JAVA_ROOT/compiler
This generates the Java interfaces out of the service definition from a
However, if the pre-compiled binaries are not compatible with your system,
```
To test the plugin with the compiler:

```
You will see a `PASS` if the test succeeds.

$ protoc --plugin=protoc-gen-grpc-java=build/exe/java_plugin/protoc-gen-grpc-java \
To compile the plugin:
$ protoc --plugin=protoc-gen-grpc-java=build/exe/java_plugin/protoc-gen-grpc-java \
To generate Java interfaces with protobuf lite:


Normally you don't need to compile the codegen by yourself, since pre-compiled
repositories.
```
