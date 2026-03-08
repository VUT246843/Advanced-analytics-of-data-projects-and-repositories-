 1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**
```
 ```
class.
$ ../gradlew installDist
./build/install/example-gauth/bin/google-auth-client projects/xyz123
USAGE: GoogleAuthClient <project-ID>

 ```
This example illustrates how to access [Google APIs](https://cloud.google.com/apis/docs/overview) via gRPC and
`google-auth-client` requires one command line argument for the project ID:
Pub/Sub via gRPC APIs as described [here](https://cloud.google.com/iam/docs/creating-managing-service-accounts).
 ```
 ## Maven
to get the project ID.
```
 ]

 $ mvn exec:java -Dexec.mainClass=io.grpc.examples.googleAuth.GoogleAuthClient -Dexec.args="projects/xyz123"
 That's it! The client will show the list of Pub/Sub topics for the project as follows:
[service account](https://cloud.google.com/docs/authentication/#service_accounts) in order to access
==============================================
`/path/to/JSON/file` Set the value of the environment variable GOOGLE_APPLICATION_CREDENTIALS to this file path. You can also use the `gcloud` shell commands to
 If you prefer to use Bazel:
to enable features to exercise this example and this may cost some money.
 If you prefer to use Maven:
open source [Google API libraries](https://github.com/googleapis) using
[GoogleCredentials](https://github.com/googleapis/google-auth-library-java/blob/master/oauth2_http/java/com/google/auth/oauth2/GoogleCredentials.java)
your computer. Note down the path of this file or copy this file to the computer and file system where


 ## Bazel
```
```
 , name: "projects/xyz123/topics/Topic2"
3. Unless already enabled, [enable the Cloud Pub/Sub API for your project](https://console.developers.google.com/apis/api/pubsub.googleapis.com/overview)

The example uses [Google PubSub gRPC API](https://cloud.google.com/pubsub/docs/reference/rpc/) to get a list
 $ mvn verify
by clicking `Enable`.
you will be running the example application as described later. Assume this JSON file is available at
 2. Run in this directory:
The example requires grpc-java to be pre-built. Using a release tag will download the relevant binaries

gcloud pubsub topics create Topic1
1. **[Install gRPC Java library SNAPSHOT locally, including code generation plugin](../../COMPILING.md) (Only need this step for non-released versions, e.g. master HEAD).**
[Google authentication](https://developers.google.com/identity/protocols/OAuth2), specifically the


```

#### To build the examples
2. Run in this directory:
 $ # Run the client
(**Note:** This step is unnecessary on Google platforms (Google App Engine / Google Cloud Shell / Google Compute Engine) as it will

gcloud projects list

#### How to run the example:
from a maven repository. But if you need the latest SNAPSHOT binaries you will need to follow

 $ bazel build :google-auth-client
the project ID of the project you created (or used) in step 2 above.
 ```bash
used to run this example.
Use the project drop-down from the top or use the cloud shell command
```
# Run the client
1. Create or use an existing [Google Cloud](https://cloud.google.com) account. In your account, you may need

of PubSub topics for a project. You will need to perform the following steps to get the example to work.
5. You will now need to set up [authentication](https://cloud.google.com/docs/authentication/) and a
to create a topic:
```
[COMPILING](../COMPILING.md) to build these.
Google Authentication Example
 $ ../bazel-bin/google-auth-client projects/xyz123
2. Use an existing project, or [create a project](https://pantheon.corp.google.com/projectcreate),

```
 ```
Please follow the [steps](./README.md#to-build-the-examples) to build the examples. The build creates
The first argument <project-ID> is the project ID in the form "projects/xyz123" where "xyz123" is
 ```
 ```[create the service account](https://cloud.google.com/iam/docs/creating-managing-service-accounts#iam-service-accounts-create-gcloud).
and for Key type select JSON. Once you click `Create`, a JSON file containing your key is downloaded to
say `Google Auth Pubsub example`. Note down the project ID of this project - say `xyz123` for this example.


 [name: "projects/xyz123/topics/Topic1"
the script `google-auth-client` in the `build/install/examples/bin/` directory which can be




Wherever possible, the required UI links or `gcloud` shell commands are mentioned.
 INFO: Topics list:
automatically use the in-built Google credentials). Assign the [role](https://cloud.google.com/iam/docs/granting-roles-to-service-accounts) `Project -> Owner`
 $ # Run the client
4. Go to the [GCP Pub/Sub console](https://pantheon.corp.google.com/cloudpubsub). Create a couple of new
 ```text
topics using the "+ CREATE TOPIC" button, say `Topic1` and `Topic2`. You can also use the gcloud command

