# Build Tool Log Analyzer

Java application that monitors build logs and tracks errors. Built with Bazel.

## Features

- Continuously monitors `build_logs.txt` for ERROR entries
- Tracks error metrics
- Dependency injection pattern with Logger interface
- Docker and Kubernetes deployment support

## Prerequisites

- Java 11+
- Bazel
- Docker (optional)

## Quick Start

**Build:**
```bash
bazel build //:my-app
```

**Run:**
```bash
bazel run //:my-app
```

**Docker:**
```bash
docker build -t build-log-analyzer .
docker run build-log-analyzer
```

**Kubernetes:**
```bash
kubectl apply -f deployment.yaml
```

## Configuration

- Monitoring interval: 10 seconds
- Log file: `build_logs.txt`

Both configurable in [Application.java](Application.java).
