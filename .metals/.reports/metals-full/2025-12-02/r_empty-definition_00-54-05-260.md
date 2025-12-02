error id: file://<WORKSPACE>/build.mill:`<none>`.
file://<WORKSPACE>/build.mill
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -mill/TestModule.
	 -mill/scalalib/TestModule.
	 -TestModule.
	 -scala/Predef.TestModule.
offset: 659
uri: file://<WORKSPACE>/build.mill
text:
```scala
package build

import mill._, mill.scalalib._
import mill.scalalib.TestModule

object adventOfCode extends SbtModule {
  def scalaVersion  = "2.13.16"
  def chiselVersion = "7.0.0"

  def scalacOptions = Seq(
    "-language:reflectiveCalls",
    "-deprecation",
    "-feature",
    "-Xcheckinit",
    "-Ymacro-annotations"
  )

  // Main module dependencies
  def mvnDeps = T {
    Seq(
      mvn"org.chipsalliance::chisel::${chiselVersion}"
    )
  }

  // Chisel compiler plugin
  def scalacPluginMvnDeps = T {
    Seq(
      mvn"org.chipsalliance:::chisel-plugin::${chiselVersion}"
    )
  }

  // Test module
  object test extends ScalaTests with TestModu@@le.ScalaTest {
    // Inherit main deps and add ScalaTest
    def mvnDeps = T {
      super.mvnDeps() ++ Seq(
        mvn"org.scalatest::scalatest::3.2.19"
      )
    }
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.