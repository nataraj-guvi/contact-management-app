#!/bin/bash
echo "=== Setting up test environment ==="

# Set display for headless execution (if needed)
export DISPLAY=:99

# Create necessary directories
mkdir -p target/screenshots
mkdir -p target/logs
mkdir -p target/extent-reports

# Set permissions
chmod +x /usr/local/bin/chromedriver
chmod +x /usr/local/bin/geckodriver

echo "Environment setup completed"