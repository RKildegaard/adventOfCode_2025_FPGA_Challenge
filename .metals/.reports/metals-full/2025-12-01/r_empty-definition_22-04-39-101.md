error id: file://<WORKSPACE>/src/main/scala/aoc2025/day01/Day01Ref.scala:`<none>`.
file://<WORKSPACE>/src/main/scala/aoc2025/day01/Day01Ref.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -aoc2025/common/Util.Instr.
	 -aoc2025/common/Util.Instr#
	 -aoc2025/common/Util.Instr().
	 -Instr.
	 -Instr#
	 -Instr().
	 -scala/Predef.Instr.
	 -scala/Predef.Instr#
	 -scala/Predef.Instr().
offset: 50
uri: file://<WORKSPACE>/src/main/scala/aoc2025/day01/Day01Ref.scala
text:
```scala
package aoc2025.day01

import aoc2025.common.Util.@@Instr

object Day01Ref {

  /** Solve the dial puzzle in pure Scala. */
  def solve(instructions: Seq[Instr],
            startPos: Int = 50,
            modulus: Int = 100): Int = {

    var pos   = startPos
    var count = 0

    instructions.foreach { instr =>
      pos =
        if (instr.dirIsRight) {
          Math.floorMod(pos + instr.amt, modulus)
        } else {
          Math.floorMod(pos - instr.amt, modulus)
        }

      if (pos == 0) count += 1
    }

    count
  }
}


```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.