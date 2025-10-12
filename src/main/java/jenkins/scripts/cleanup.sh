#!/bin/bash
echo "=== Cleaning up after tests ==="

# Kill any leftover browser processes
pkill -f chrome
pkill -f firefox
pkill -f geckodriver

# Clean temporary files
rm -rf /tmp/.com.google.Chrome*
rm -rf /tmp/.org.chromium.Chromium*
rm -rf /tmp/.X99-lock

echo "Cleanup completed"