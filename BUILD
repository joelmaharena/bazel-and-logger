java_library(
    name = "logger-lib",
    srcs= [
        "Logger.java",
        "LogMessage.java",
        "ConsoleLogger.java"
    ],
)

java_binary(
    name = "my-app",
    srcs = ["Application.java"],
    main_class = "Application",
    deps = [":logger-lib"],
    data = ["build_logs.txt"],
)
