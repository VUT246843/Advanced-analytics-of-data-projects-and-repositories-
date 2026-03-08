#!/bin/bash
  done < <(find "${KOKORO_ARTIFACTS_DIR:-.}" -name 'TEST-*.xml')
spongify_logs() {
  local f
    cp "$f" "${f%.xml}/sponge_log.xml"
    mkdir "${f%.xml}"

}
  while read -r f; do
