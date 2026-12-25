import java.io.ByteArrayOutputStream
import java.io.File
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

/** Runs every lesson and checks what it prints. */
class LessonsTest {

    private val expected = mapOf(
        "HelloWorld" to listOf("Hello World !!!"),
        "Variables" to listOf("Benim yaşım: 23", "Yeni yaşım: 24", "Pi: 3.14"),
        "DataTypes" to listOf("Float -> Int: 1122", "3, 5'ten küçük mü? true", "Dizi boyutu: 5"),
        "NullSafety" to listOf(
            "İsim uzunluğu: 5",
            "Olmayan isim uzunluğu: null",
            "Olmayan isim: bilinmiyor",
            "!! null değerde hata fırlattı",
        ),
        "WhenExpressions" to listOf("Not: 85 -> Harf: B", "Gün numarası 3: Çarşamba", "Ilık"),
        "Ranges" to listOf("0 until 4: [0, 1, 2, 3]", "çift sayıların toplamı: 110", "'a'..'e': abcde"),
        "StringTemplates" to listOf("Gelecek yıl 24 yaşında olacağım.", "\"ad\": \"Enes\"", "İstanbul (8 harf)"),
        "BasicCollections" to listOf("Set (tekrarlar yok): [1, 2, 3]", "Ayşe'nin notu: 92", "Mehmet -> 76"),
    )

    @Test
    fun `every lesson prints what it teaches`() {
        expected.forEach { (lesson, lines) ->
            val output = run(lesson)
            lines.forEach { assertContains(output, it, message = lesson) }
        }
    }

    @Test
    fun `every lesson file is checked`() {
        val files = File("src/main/kotlin").listFiles().orEmpty().map { it.nameWithoutExtension }
        assertEquals(files.toSet(), expected.keys)
    }

    private fun run(lesson: String): String {
        val captured = ByteArrayOutputStream()
        val original = System.out
        System.setOut(PrintStream(captured, true, Charsets.UTF_8))
        try {
            Class.forName("${lesson}Kt").getMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        return captured.toString(Charsets.UTF_8)
    }
}
