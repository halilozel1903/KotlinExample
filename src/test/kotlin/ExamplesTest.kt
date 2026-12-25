import java.io.File
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ExamplesTest {
    @Test
    fun `every average gets a letter`() {
        assertEquals("AA", letterGrade(averageOf(100, 100)))
        assertEquals("AA", letterGrade(70.0))
        assertEquals("BB", letterGrade(69.9))
        assertEquals("FF", letterGrade(0.0))
        assertFailsWith<IllegalArgumentException> { averageOf(101, 0) }
    }

    @Test
    fun `a birthday later this year does not count`() {
        val birthday = LocalDate.of(1995, 7, 16)
        assertEquals(30, ageOn(LocalDate.of(2026, 7, 15), birthday))
        assertEquals(31, ageOn(LocalDate.of(2026, 7, 16), birthday))
    }

    @Test
    fun `every example runs`() {
        System.setIn("Halil\n31\n".byteInputStream())
        File("src/main/kotlin").listFiles().orEmpty().forEach { file ->
            Class.forName("${file.nameWithoutExtension}Kt").getMethod("main").invoke(null)
        }
    }
}
