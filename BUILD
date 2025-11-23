load("@io_bazel_rules_scala//scala:scala_toolchain.bzl", "scala_toolchain")
load("@io_bazel_rules_scala//scala:scala.bzl", "scala_binary", "scala_library")

scala_toolchain(
    name = "toolchain-scala_lsp",
    scalacopts = [
                "-encoding",
                "UTF-8",
                "-feature",
                "-unchecked",
                "-deprecation",
                "-language:existentials",
                "-language:higherKinds",
                "-language:implicitConversions",
            ],
    visibility = ["//visibility:public"],
    enable_diagnostics_report = True,
    enable_semanticdb = True
)

toolchain(
    name = "lsp",
    toolchain = "toolchain-scala_lsp",
    toolchain_type = "@io_bazel_rules_scala//scala:toolchain_type",
    visibility = ["//visibility:public"],
)

scala_library(
    name = "hello_lib",
    srcs = ["Hello.scala", "Bar.scala"],
)

scala_binary(
    name = "hello",
    srcs = ["Main.scala", "Decode.scala"],
    main_class = "main",
    deps = [":hello_lib"],
)
