fun main() {

    // Değişken adı sayı ile başlayamaz ve boşluk içeremez.
    // Birden çok kelime camelCase ile yazılır. (Örn: nameSurname)
    // Adın ortasında ya da sonunda rakam kullanılabilir. (Örn: number1)
    // ü, ç, ı, ö gibi harfler hata vermez ama kullanılması önerilmez.

    // var ile tanımlanan değişken güncellenebilir.
    var age = 23 // Int
    println("Benim yaşım: $age")

    age = 24 // değeri güncellendi
    println("Yeni yaşım: $age")


    // val ile tanımlanan değişken bir daha değiştirilemez.
    val pi = 3.14 // Double
    println("Pi: $pi")

    val name = "Halil" // String
    println("İsim: $name")

    // name = "Enes" // Hata: val yeniden atanamaz.


    // Tip çoğu zaman yazılmaz, istenirse açıkça belirtilir.
    val year: Int = 2026
    println("Yıl: $year")
}
