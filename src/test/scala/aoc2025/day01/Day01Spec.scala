package aoc2025.day01

import aoc2025.common.Util
import aoc2025.common.Util.Instr
import chisel3._
import chisel3.simulator.scalatest.ChiselSim
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class Day01Spec extends AnyFlatSpec with Matchers with ChiselSim {

  behavior of "DialCore"

  private def runProgram(instrs: Seq[Instr]): Int = {
    var hwResult = -1

    simulate(new DialCore()) { dut =>
      dut.io.start.poke(false)
      dut.io.instrValid.poke(false)
      dut.io.instrLast.poke(false)
      dut.io.instrDir.poke(false)
      dut.io.instrRot.poke(0)

      dut.io.start.poke(true)
      dut.clock.step(1)
      dut.io.start.poke(false)
      dut.clock.step(1)

      for ((instr, idx) <- instrs.zipWithIndex) {
        val isLast = idx == instrs.size - 1

        dut.io.instrDir.poke(instr.dirIsRight)
        dut.io.instrRot.poke(instr.rot)
        dut.io.instrLast.poke(isLast)
        dut.io.instrValid.poke(true)

        dut.clock.step(1)

        dut.io.instrValid.poke(false)
        dut.io.instrLast.poke(false)
      }

      dut.clock.step(1)
      hwResult = dut.io.zeroCount.peek().litValue.toInt
    }

    hwResult
  }

  it should "match the example given in the problem day01" in {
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
    val golden = Day01Ref.solve(instrs)
    val hw = runProgram(instrs)

    hw shouldBe golden
  }

  it should "match the reference solution on inputs/day01.txt" in {
    val path   = "inputs/day01.txt"
    val lines  = Util.readLines(path)
    val instrs = lines.map(Util.parseInstr)
    val golden = Day01Ref.solve(instrs)

    println(s"[Day01] answer: $golden")

    val hw = runProgram(instrs)

    hw shouldBe golden
  }
}
