ThisBuild / organization := "ME"
ThisBuild / scalaVersion := "2.13.16"
ThisBuild / version      := "0.1.0"

lazy val chiselVersion = "7.0.0"

lazy val root = (project in file("."))
  .settings(
    name := "adventOfCode",

    libraryDependencies ++= Seq(
      "org.chipsalliance" %% "chisel"          % chiselVersion,
      "org.scalatest"     %% "scalatest"       % "3.2.19" % Test,
    ),

    scalacOptions ++= Seq(
      "-language:reflectiveCalls",
      "-deprecation",
      "-feature",
      "-Xcheckinit",
      "-Ymacro-annotations",
    ),

    addCompilerPlugin(
      "org.chipsalliance" % "chisel-plugin" % chiselVersion cross CrossVersion.full
    ),

    testFrameworks += new TestFramework("org.scalatest.tools.Framework")
  )
