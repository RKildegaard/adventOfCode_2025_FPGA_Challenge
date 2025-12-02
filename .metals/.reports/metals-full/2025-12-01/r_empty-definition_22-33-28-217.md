error id: file://<WORKSPACE>/src/main/scala/aoc2025/common/Util.scala:`<none>`.
file://<WORKSPACE>/src/main/scala/aoc2025/common/Util.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 190
uri: file://<WORKSPACE>/src/main/scala/aoc2025/common/Util.scala
text:
```scala
package aoc2025.common

import scala.io.Source

object Util {

  /** Read a text file as a sequence of lines. */
  def readLines(path: String): Seq[String] =
    Source.fromFile(path).getLin@@es().toVector

  /** Parsed representation of one instruction line, e.g. "L68". */
  final case class Instr(dirIsRight: Boolean, amt: Int)

  /** Parse "L68" / "R5" style lines into Instr. */
  def parseInstr(line: String): Instr = {
    val trimmed = line.trim
    require(trimmed.nonEmpty, "Empty instruction line")

    val dir = trimmed.head
    val amt = trimmed.tail.trim.toInt

    dir match {
      case 'L' => Instr(dirIsRight = false, amt = amt)
      case 'R' => Instr(dirIsRight = true,  amt = amt)
      case other =>
        throw new IllegalArgumentException(s"Unknown direction '$other' in '$line'")
    }
  }
}


object Util {
    def readLines(path: String): Seq[String]=
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.