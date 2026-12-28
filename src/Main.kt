import java.util.Scanner
import kotlin.math.pow

fun main() {
    val scaner = Scanner(System.`in`)

    val x = scaner.nextDouble()
    val n = scaner.nextInt()

    var sum = 0.0

    for(i in 0..n) {
        sum += 1.0 / ((2*i+1) * x.pow(2*i+1))
    }
    println(2 * sum)
}