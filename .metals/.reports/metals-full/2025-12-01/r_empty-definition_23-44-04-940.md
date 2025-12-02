error id: file://<WORKSPACE>/src/main/scala/aoc2025/day01/DialIO.scala:`<none>`.
file://<WORKSPACE>/src/main/scala/aoc2025/day01/DialIO.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -Input.
	 -Input#
	 -Input().
	 -scala/Predef.Input.
	 -scala/Predef.Input#
	 -scala/Predef.Input().
offset: 120
uri: file://<WORKSPACE>/src/main/scala/aoc2025/day01/DialIO.scala
text:
```scala
class DialIO(amountWidth: Int, posWidth: Int) extends Bundle {
  val start      = Input(Bool())
  val instrValid = Input@@(Bool())
  val instrDir   = Input(Bool()) // true = R
  val instrRot   = Input(UInt(amountWidth.W))
  val instrLast  = Input(Bool())

  val ready      = Output(Bool())
  val done       = Output(Bool())
  val zeroCount  = Output(UInt(16.W))
  val pos        = Output(UInt(posWidth.W))
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.