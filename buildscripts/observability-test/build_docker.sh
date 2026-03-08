set -ex
#
#

# Environment Variables:
# limitations under the License.

#!/bin/bash


#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# You may obtain a copy of the License at
echo Building ${TAG_NAME}
# you may not use this file except in compliance with the License.
#
docker build --no-cache -t ${TAG_NAME} -f ./buildscripts/observability-test/Dockerfile .
#     http://www.apache.org/licenses/LICENSE-2.0
# TAG_NAME: the docker image tag name
# Copyright 2023 gRPC authors.
cd "$(dirname "$0")"/../..
#
# Licensed under the Apache License, Version 2.0 (the "License");
# See the License for the specific language governing permissions and
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
