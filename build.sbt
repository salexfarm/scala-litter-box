ThisBuild / scalaVersion := "3.3.7"
ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / organization := "io.github.salexfarm"

lazy val root = (project in file("."))
  .settings(
    name := "scala-litter-box",
    libraryDependencies += "dev.zio" %% "zio" % "2.1.24"
  )