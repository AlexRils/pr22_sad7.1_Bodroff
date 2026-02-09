fun main() {

    try {

        println("введите первый член арифметической прогрессии")
        var one: Double = readLine()!!.toDouble()

        println("введите пятый член арифметической прогрессии")
        var five: Double = readLine()!!.toDouble()

        println("введите n арифметической прогрессии")
        var n: Double = readLine()!!.toDouble()

        var chek: Double = five-one-one-one-one

        var rasn = (five -one)/4
        var rez = one +(n-1)*rasn
        var s = n*(one+rez)/2

        if ( chek ==one) {

            println("разность %.2f".format(rasn))
            println("поиск n %.2f".format(rez))
            println("сумма n членов $.2f".format(s))

        }
        else {
            println("арифметическая прогрессия введена не правильно")
        }


    }
    catch (e:NumberFormatException){
        println("ошибка")
    }


}