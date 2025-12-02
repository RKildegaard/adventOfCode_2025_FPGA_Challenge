package aoc2025.day01

import chisel3._
import chisel3.util._

object DialState extends ChiselEnum {
  val Idle, Run, Done = Value
}

class DialCore(modulus: Int = 100,
               startPos: Int = 50,
               amountWidth: Int = 16) extends Module {

  require(startPos >= 0 && startPos < modulus)
  require(modulus > 1)

  private val posWidth = log2Ceil(modulus)

  val io = IO(new DialIO(amountWidth = amountWidth, posWidth = posWidth))

  val state        = RegInit(DialState.Idle)
  val posReg       = RegInit(startPos.U(posWidth.W))
  val zeroCountReg = RegInit(0.U(16.W))

  // default outputs
  io.pos       := posReg
  io.zeroCount := zeroCountReg
  io.ready     := false.B
  io.done      := false.B

  switch(state) {
    is(DialState.Idle) {
      io.ready := false.B
      io.done  := false.B

      when (io.start) {
        posReg       := startPos.U
        zeroCountReg := 0.U
        state        := DialState.Run
      }
    }

    is(DialState.Run) {
      io.ready := true.B
      io.done  := false.B

      when (io.instrValid) {
        val rot = io.instrRot % modulus.U

        // One extra bit for addition since adding two 7-bit numbers 
        // can potentially produce an 8-bit
        val tmp    = Wire(UInt((posWidth + 1).W))
        val newPos = Wire(UInt(posWidth.W))

        when (io.instrDir) { // R
          tmp := posReg +& rot
        } .otherwise {       // L (modulus.U - rot) for keeping it unsigned
          tmp := posReg +& (modulus.U - rot)
        }

        // Wrap around modulus
        newPos := Mux(tmp >= modulus.U, tmp - modulus.U, tmp)
        posReg := newPos

        // Increase zero count if we hit zero
        when (newPos === 0.U) {
          zeroCountReg := zeroCountReg + 1.U
        }

        when (io.instrLast) {
          state := DialState.Done
        }
      }
    }

    is(DialState.Done) {
      io.ready := false.B
      io.done  := true.B

      when (io.start) {
        posReg       := startPos.U
        zeroCountReg := 0.U
        state        := DialState.Run
      }
    }
  }
}
