fun main() {

    try {
        println("введите sin")
        var sin: Double = readLine()!!.toDouble()

        println("введите X")
        var x: Double = readLine()!!.toDouble()

        println("введите cos")
        var cos: Double = readLine()!!.toDouble()

        println("введите y")
        var y: Double = readLine()!!.toDouble()


        var rez: Double = Math.sqrt(Math.pow(sin, 2.0)*x+Math.pow(cos, 2.0)*Math.pow(y, 3.0))

        if (rez < 0) {
            println("корень не может быть меньше нуля")
        }
        else {
            println("ответ %.2f".format(rez))
        }
    }

    catch (e:NumberFormatException) {
        println("ошибка")

    }


}