package aoc2025.day01

import chisel3._

class DialIO(amountWidth: Int, posWidth: Int) extends Bundle {
  val start      = Input(Bool())
  val instrValid = Input(Bool())
  val instrDir   = Input(Bool()) // true = R
  val instrRot   = Input(UInt(amountWidth.W))
  val instrLast  = Input(Bool())

  val ready      = Output(Bool())
  val done       = Output(Bool())
  val zeroCount  = Output(UInt(16.W))
  val pos        = Output(UInt(posWidth.W))
}