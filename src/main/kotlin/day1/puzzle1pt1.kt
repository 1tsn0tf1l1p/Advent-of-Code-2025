package day1

fun main() {

    var start = 50
    var password = 0

    while (true) {
        val line = readlnOrNull() ?: break
        if (line.isEmpty()) break
        val direction = line.first()
        val num = line.drop(1).toInt()

        if (direction == 'L') {
            start = ((start - num)%100 + 100)%100
        } else {
            start = ((start + num)%100 + 100)%100
        }

        if (start == 0) password++
    }

    print(password)
}