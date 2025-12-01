package day1

fun main() {
    var start = 50
    var password = 0

    while (true) {
        val line = readlnOrNull() ?: break
        if (line.isEmpty()) break

        val direction = line.first()
        val num = line.drop(1).toInt()

        password += num / 100

        val remainder = num % 100

        if (direction == 'L') {
            if (start > 0 && start - remainder <= 0) {
                password++
            }
            start = ((start - remainder) % 100 + 100) % 100
        } else {
            if (start + remainder >= 100) {
                password++
            }
            start = (start + remainder) % 100
        }
    }

    print(password)
}