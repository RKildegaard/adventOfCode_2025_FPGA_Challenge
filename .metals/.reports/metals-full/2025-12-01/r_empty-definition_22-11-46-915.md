error id: file://<WORKSPACE>/src/test/scala/aoc2025/day01/Day01Spec.scala:`<none>`.
file://<WORKSPACE>/src/test/scala/aoc2025/day01/Day01Spec.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/ChiselSim#
	 -chisel3/simulator/scalatest/ChiselSim#
	 -ChiselSim#
	 -scala/Predef.ChiselSim#
offset: 289
uri: file://<WORKSPACE>/src/test/scala/aoc2025/day01/Day01Spec.scala
text:
```scala
package aoc2025.day01

import aoc2025.common.Util
import aoc2025.common.Util.Instr
import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class Day01Spec extends AnyFlatSpec with Matchers with @@ChiselSim {

  behavior of "DialCore (ChiselSim)"

  /** Run one sequence of instructions on the DUT and return the final zeroCount. */
  private def runProgram(instrs: Seq[Instr]): Int = {
    var hwResult = -1

    simulate(new DialCore()) { dut =>
      // Initialize inputs
      dut.io.start.poke(false)
      dut.io.instrValid.poke(false)
      dut.io.instrLast.poke(false)
      dut.io.instrDir.poke(false)
      dut.io.instrAmt.poke(0)

      // Give the simulator a couple cycles
      dut.clock.step(2)

      // Start a new run
      dut.io.start.poke(true)
      dut.clock.step(1)
      dut.io.start.poke(false)
      dut.clock.step(1)

      // Feed instructions, 1 per cycle
      for ((instr, idx) <- instrs.zipWithIndex) {
        val isLast = idx == instrs.size - 1

        dut.io.instrDir.poke(instr.dirIsRight)      // Bool
        dut.io.instrAmt.poke(instr.amt)            // Int
        dut.io.instrLast.poke(isLast)
        dut.io.instrValid.poke(true)

        dut.clock.step(1)

        dut.io.instrValid.poke(false)
        dut.io.instrLast.poke(false)
      }

      // Let done propagate if you care, then read zeroCount
      dut.clock.step(1)
      hwResult = dut.io.zeroCount.peek().toInt
    }

    hwResult
  }

  it should "match the example in the problem statement" in {
    val exampleLines = Seq(
      "L68",
      "L30",
      "R48",
      "L5",
      "R60",
      "L55",
      "L1",
      "L99",
      "R14",
      "L82"
    )

    val instrs = exampleLines.map(Util.parseInstr)
    val golden = Day01Ref.solve(instrs)   // pure Scala reference

    val hw = runProgram(instrs)

    hw shouldBe golden
  }

  it should "match the reference solution on inputs/day01.txt" in {
    val path   = "inputs/day01.txt"
    val lines  = Util.readLines(path).filter(_.trim.nonEmpty)
    val instrs = lines.map(Util.parseInstr)
    val golden = Day01Ref.solve(instrs)

    println(s"[Day01] Scala reference answer: $golden")

    val hw = runProgram(instrs)

    hw shouldBe golden
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.