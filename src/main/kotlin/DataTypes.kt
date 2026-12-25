fun main() {

    // Tam sayılar
    val age: Byte = 23           // -128..127
    val number1: Short = 31000   // -32768..32767
    val number2: Int = 222222
    val number3: Long = 12345L

    println("Byte: $age")
    println("Short: $number1")
    println("Int: $number2")
    println("Long: $number3")


    // Ondalıklı sayılar
    val number4: Float = 1122.55F
    val number5: Double = 535353.789

    println("Float: $number4")
    println("Double: $number5")


    // Tip dönüşümü: toInt() ondalık kısmı atar, yuvarlamaz.
    val newNumber = number4.toInt()
    println("Float -> Int: $newNumber")


    // Boolean
    val kucukMu = 3 < 5
    println("3, 5'ten küçük mü? $kucukMu")


    // Char: tek karakter, tek tırnak ile yazılır
    val karakterim = 'G'
    println("Char: $karakterim")


    // String: metin, çift tırnak ile yazılır
    val schoolName = "Atatürk Üniversitesi"
    println("String: $schoolName")


    // Array: boyutu sabit dizi, ilk elemanın indeksi 0'dır
    val tekSayilar = arrayOf(1, 3, 5, 7, 9)
    println("İlk eleman: ${tekSayilar[0]}")
    println("Dizi boyutu: ${tekSayilar.size}")
}
