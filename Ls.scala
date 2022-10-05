//> using scala "2.13"
//> using lib "com.lihaoyi::os-lib:0.8.1"
//> using publish.organization "io.github.alexarchambault.test"
//> using publish.version "0.1.0"
//> using publish.repository "sonatype-s01"

object Ls {
  def main(args: Array[String]): Unit = {
    val paths =
      if (args.isEmpty) Seq(os.pwd)
      else args.toSeq.map(os.Path(_, os.pwd))
    for (p <- paths) {
      for (f <- os.list(p) if !f.last.startsWith(".")) {
        println(f.last)
      }
    }
  }
}
