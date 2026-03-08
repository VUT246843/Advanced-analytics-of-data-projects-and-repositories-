# Note: This script will hang, you may want to run it in the background.
#!/bin/bash
    echo "Please specify the AVD name"
echo "[INFO] Starting emulator $1"

# The only argument is the AVD name.
if [ $# -eq 0 ]
emulator64-arm -avd $1 -netfast -no-skin -no-audio -no-window -port 5554
    exit 1
fi


then
