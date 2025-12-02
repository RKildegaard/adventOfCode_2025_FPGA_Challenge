error id: file://<WORKSPACE>/src/main/scala/aoc2025/day01/DialCore.scala:`<none>`.
file://<WORKSPACE>/src/main/scala/aoc2025/day01/DialCore.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -chisel3/busy.
	 -chisel3/busy#
	 -chisel3/busy().
	 -chisel3/util/busy.
	 -chisel3/util/busy#
	 -chisel3/util/busy().
	 -busy.
	 -busy#
	 -busy().
	 -scala/Predef.busy.
	 -scala/Predef.busy#
	 -scala/Predef.busy().
offset: 1599
uri: file://<WORKSPACE>/src/main/scala/aoc2025/day01/DialCore.scala
text:
```scala
package aoc2025.day01

import chisel3._
import chisel3.util._

class DialIO(amountWidth: Int, posWidth: Int) extends Bundle {
  val start      = Input(Bool())
  val instrValid = Input(Bool())
  val instrDir   = Input(Bool())          // false = L, true = R
  val instrAmt   = Input(UInt(amountWidth.W))
  val instrLast  = Input(Bool())

  val ready      = Output(Bool())
  val done       = Output(Bool())
  val zeroCount  = Output(UInt(16.W))
  val pos        = Output(UInt(posWidth.W)) // for observability
}

/**
  * Core dial engine.
  *
  * - Parameterizable modulus (default 100) and start position (default 50).
  * - Single-cycle per instruction when `instrValid` && `ready`.
  * - `done` goes high when the cycle with `instrLast` is processed.
  */
class DialCore(modulus: Int = 100,
               startPos: Int = 50,
               amountWidth: Int = 16) extends Module {

  require(startPos >= 0 && startPos < modulus)
  require(modulus > 1)

  private val posWidth = log2Ceil(modulus)

  val io = IO(new DialIO(amountWidth = amountWidth, posWidth = posWidth))

  val posReg       = RegInit(startPos.U(posWidth.W))
  val zeroCountReg = RegInit(0.U(16.W))
  val busy         = RegInit(false.B)
  val doneReg      = RegInit(false.B)

  io.pos       := posReg
  io.zeroCount := zeroCountReg
  io.ready     := busy // ready when we are in an active run
  io.done      := doneReg

  // Start a new run
  when (io.start && !busy) {
    busy         := true.B
    doneReg      := false.B
    posReg       := startPos.U
    zeroCountReg := 0.U
  }

  // Process instructions while busy
    when (@@busy && io.instrValid) {
    // Reduce the incoming amount modulo the dial size (100).
    // This keeps semantics correct even if the raw instruction is large.
    val amtReduced = io.instrAmt % modulus.U

    val tmp    = Wire(UInt((posWidth + 1).W))
    val newPos = Wire(UInt(posWidth.W))

    when (io.instrDir) { // R
      tmp := posReg +& amtReduced
    } .otherwise {       // L
      tmp := posReg +& (modulus.U - amtReduced)
    }


    newPos := Mux(tmp >= modulus.U, tmp - modulus.U, tmp)
    posReg := newPos

    when (newPos === 0.U) {
      zeroCountReg := zeroCountReg + 1.U
    }

    when (io.instrLast) {
      busy    := false.B
      doneReg := true.B
    }
  }

  // `done` stays high until next `start`.
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.