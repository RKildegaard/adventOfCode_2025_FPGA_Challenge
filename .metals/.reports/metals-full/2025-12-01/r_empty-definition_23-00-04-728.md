error id: file://<WORKSPACE>/src/main/scala/aoc2025/common/Util.scala:java/lang/String#trim().
file://<WORKSPACE>/src/main/scala/aoc2025/common/Util.scala
empty definition using pc, found symbol in pc: java/lang/String#trim().
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -line/trim.
	 -line/trim#
	 -line/trim().
	 -scala/Predef.line.trim.
	 -scala/Predef.line.trim#
	 -scala/Predef.line.trim().
offset: 927
uri: file://<WORKSPACE>/src/main/scala/aoc2025/common/Util.scala
text:
```scala
package aoc2025.common
import scala.io.Source

object Util {

  /*
   * Reads all the lines from a file.
   * getLines returns an iterator excluding newlines etc. -> https://www.scala-lang.org/api/2.13.5/scala/io/Source.html#getLines():Iterator[String]
   * this creates one comand for `it.next()` in the format "L68"
   * We can then convert the iterator to a vector so each command is is indexed.
   * 
   * Improvements:
   *    This keeps a 1:1 full isntruction set in memory which might not be suitable for large instruction sets.
   *    Larger instrctuion sets should proccess on the fly.
   */
  def readLines(path: String): Seq[String] =
    Source.fromFile(path).getLines().toVector

  /** Parsed representation of one instruction line, e.g. "L68". */
  class Instr(dirIsRight: Boolean, amt: Int)

  /** Parse "L68" / "R5" style lines into Instr. */
  def parseInstr(line: String): Instr = {
    val trimmed = line.tr@@im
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

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/String#trim().