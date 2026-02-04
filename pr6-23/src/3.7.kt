fun main()
{
    println("введите температуру")
    var temp = readln()!!.toDouble()
    if(temp >=60)
    {
        println("ВНИМАНИЕ!!! Пожарная ситуация")
    }
    else if(temp <0)
    {
        println("включите обогреватель!!")
    }
}