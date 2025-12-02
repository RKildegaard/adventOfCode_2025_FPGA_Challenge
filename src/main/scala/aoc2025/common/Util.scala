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

  /* 
   * Creating a class to handle 'R' & 'L' as boolean and the 
   */
  case class Instr(dirIsRight: Boolean, rot: Int)

  /** Parse lines into Instr */
  def parseInstr(line: String): Instr = {
    require(line.nonEmpty, "Empty line") 

    /*
     * After i've over engineered the first solution i found that tail simply just
     * excludes the first element and vice versa with head:
     * https://www.scala-lang.org/api/2.13.2/scala/Option.html#tail:C   
     */
    val dir = line.head
    val rot = line.tail.toInt

    /*
      * Match the direction character and create the Instr case class
     */
    dir match {
      case 'L' => Instr(dirIsRight = false, rot = rot)
      case 'R' => Instr(dirIsRight = true,  rot = rot)
      case other =>
        throw new IllegalArgumentException(s"Unknown direction '$other' in '$line'")
    }
  }
}
