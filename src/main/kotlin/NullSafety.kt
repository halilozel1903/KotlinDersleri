fun main() {

    // String tipi null olamaz.
    val surname: String = "Ozel"
    println("Soyadı uzunluğu: ${surname.length}")

    // String? tipi null olabilir. Bu yüzden length'e doğrudan erişilemez.
    val name: String? = findName(1)
    val missing: String? = findName(2)


    // ?. güvenli çağrı: değer null ise sonuç da null olur, program çökmez.
    println("İsim uzunluğu: ${name?.length}")
    println("Olmayan isim uzunluğu: ${missing?.length}")


    // ?: Elvis operatörü: değer null ise sağdaki kullanılır.
    println("Olmayan isim: ${missing ?: "bilinmiyor"}")


    // if ile kontrol edilen değişken, blok içinde String gibi kullanılır.
    if (name != null) {
        println("Büyük harfle: ${name.uppercase()}")
    }


    // !! "bu değer null değil" demektir. Değer null ise NullPointerException fırlatır.
    // Mümkün olduğunca ?. ve ?: tercih edilir.
    try {
        println(missing!!.length)
    } catch (e: NullPointerException) {
        println("!! null değerde hata fırlattı")
    }
}

// 1 numaralı öğrenci var, diğerleri yok.
fun findName(id: Int): String? = if (id == 1) "Halil" else null
