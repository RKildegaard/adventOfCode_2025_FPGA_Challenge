package aoc2025.day01

import aoc2025.common.Util.Instr

object Day01Ref {

  def solve(instructions: Seq[Instr],
            startPos: Int = 50,
            modulus: Int = 100): Int = {

    var pos   = startPos
    var count = 0

    /*
     * I'm using floorMod since it handles correct wrap around for negative numbers
     * https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/lang/Math.html#floorMod(int,int) 
     * Where % does this : -18 % 100 == -18
     * and floorMod does this: Math.floorMod(-18, 100) == 82
     */
    instructions.foreach { instr => 
      pos =
        if (instr.dirIsRight) {
          Math.floorMod(pos + instr.rot, modulus)
        } else {
          Math.floorMod(pos - instr.rot, modulus)
        }

      if (pos == 0) count += 1
    }
    count
  }
}

