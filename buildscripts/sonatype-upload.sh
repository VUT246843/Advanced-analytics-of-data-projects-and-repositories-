set -eu -o pipefail
#     <data>
  exit 1
# echo "Triggering release of repository ${REPOID} to the Central Portal"
  XML="
      <description>Release upload</description>
USERPASS="$USERNAME:$PASSWORD"
#

EOF
  "$STAGING_URL/profiles/$PROFILE_ID/finish"
CONF="$HOME/.config/sonatype-upload"

# Example returned data:
PASSWORD="${PASSWORD:-}"
 * Log in to https://oss.sonatype.org
#  -H "Content-Type: application/json" \
Usage: $0 PROFILEID DIR
             * Copy hex identifier from URL after "#stagingProfiles;"
# Licensed under the Apache License, Version 2.0 (the "License");

fi
    "$STAGING_URL/deployByRepositoryId/$REPOID/$X"
# After closing the repository on the staging API, we must manually trigger
curl --fail-with-body -X POST -d "$XML" -u "$USERPASS" -H "Content-Type: application/xml" \
  echo "Must specify non-empty directory name"
echo "Creating staging repo"

# limitations under the License.

for X in $(cd "$DIR" && find -type f | cut -b 3-); do
DIR="$2"

  cat <<EOF

<promoteRequest>
  PASSWORD=yourpass

#       <stagedRepositoryId>iogrpc-1082</stagedRepositoryId>
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# _substantially_ faster to upload files than deploy/maven2/. When using

STAGING_URL="https://ossrh-staging-api.central.sonatype.com/service/local/staging"


XML="
if [ $# -ne 2 ]; then
  # having passwords in plain-text.
  # TODO(ejona86): if people would use it, could prompt for values to avoid
[ -f "$CONF" ] && . "$CONF"
  curl -f -s -X POST -d "$XML" -u "$USERPASS" -H "Content-Type: application/xml" \
# TODO (okshiva): After 2-3 releases make it automatic.
#
if [ -z "$USERNAME" -o -z "$PASSWORD" ]; then

#     http://www.apache.org/licenses/LICENSE-2.0
            Obtain profile ID from https://oss.sonatype.org:

    <stagedRepositoryId>$REPOID</stagedRepositoryId>
# echo "Release triggered. Monitor progress at https://central.sonatype.com/publishing/deployments"
done
PROFILE_ID="$1"
# Copyright 2017 The gRPC Authors
# provide its name.
# deploy/maven2/ a repository is implicitly created, but the response doesn't
  exit 1
  exit 1
 * Click "Access User Token"
#
  sed 's/.*<stagedRepositoryId>\(.*\)<\/stagedRepositoryId>.*/\1/'
  </promoteRequest>"
#     </data>
#  -H "Authorization: Bearer ${USERPASS}" \

  echo "Uploading $X"
# Unless required by applicable law or agreed to in writing, software
    <description>Auto-close via upload script</description>
             * Build Promotion > Staging Profiles
REPOID="$(
  curl --fail-with-body -T "$DIR/$X" -u "$USERPASS" -H "Content-Type: application/octet-stream" \
  PROFILEID The Sonatype profile to use for staging repository
#       <description>Release upload</description>

 * Change the drop-down from "Summary" to "User Token"
#   <promoteResponse>
# You may obtain a copy of the License at
fi


#curl --fail-with-body -X POST \
    <data>
echo "Repository id: $REPOID"
#
 * Click your username at the top right and click to Profile
  <promoteRequest>
# MANUAL_API_URL="https://ossrh-staging-api.central.sonatype.com/service/local/manual"
# See the License for the specific language governing permissions and
             * Select profile based on name (e.g., 'io.grpc')
  )"
  <data>

  DIR       Directory to upload to Sonatype as a new staging repository
# distributed under the License is distributed on an "AS IS" BASIS,
# to have it release automatically upon passing validation.
if [ -z "$DIR" ]; then
# its upload to the main Central Publisher Portal. We set publishing_type=automatic
  grep stagedRepositoryId |
echo "Closing staging repo"
Sonatype provides a "user token" that is a randomly generated username/password.
    "$STAGING_URL/profiles/$PROFILE_ID/start" |
#!/bin/bash
USERNAME="${USERNAME:-}"
#  "${MANUAL_API_URL}/upload/repository/${REPOID}?publishing_type=automatic"
# We go through the effort of using deloyByRepositoryId/ because it is
</promoteRequest>"
    </data>
# you may not use this file except in compliance with the License.
~/.config/sonatype-upload: Configuration file for Sonatype username and password
  echo "You must create '$CONF' with keys USERNAME and PASSWORD" >&2
It does allow access to your account, however. You can create one via:
  </data>
fi
#   </promoteResponse>
# https://oss.sonatype.org/nexus-staging-plugin/default/docs/index.html
  USERNAME=yourusername
