fun main() {

    try {
        println("введите a (сторону треугольника)")
        var a:Double= readLine()!!.toDouble()

        println("введите b (сторону треугольника)")
        var b:Double= readLine()!!.toDouble()

        println("введите c (сторону треугольника)")
        var c:Double= readLine()!!.toDouble()

        var p = (a+b+c)/2

        if (a!= 0.0 && b!=0.0 && c!= 0.0) {

            var rez: Double = Math.sqrt((p-a)*(p-b)*(p-c) /p)
            println("%.2f".format(rez))
        }
        else {
            println("ошибка")
        }

        // when (p) {
        //   0.0 -> println("нельзя делить на ноль")
        //  else -> {
        //     var rez: Double = Math.sqrt((p-a)*(p-b)*(p-c) /p)
        //     if (rez < 0) {
        //        println("корень не может быть меньше нуля")
        //    }
        //   else {
        //       println(rez)
        //  }
    }
    catch (e:NumberFormatException) {
        println("ошибка")
    }


}