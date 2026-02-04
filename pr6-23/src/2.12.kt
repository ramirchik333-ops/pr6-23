fun main()
{
 println("введите четырехзначное число")
 var a = readln()!!.toInt()
 if(a == null  || a !in 1000..9999)
 {
     println("ошибка")
     return
 }
    var ftd = a/100
    var ltd = a%100
    var are = ftd == ltd
    println("четырехзначное число: $a")
    println("первые две цифры(двузначное число): $ftd ")
    println("последние две цифры(двузначное число): $ltd ")
    println("два двухзначных числа одинаковы? - $are")
    println(if(are) "да" else "нет")
}
