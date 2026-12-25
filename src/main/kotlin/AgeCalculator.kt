import java.time.LocalDate
import java.time.temporal.ChronoUnit

/** Counts full years, so a birthday later this year does not count yet. */
fun ageOn(date: LocalDate, birthday: LocalDate): Long = ChronoUnit.YEARS.between(birthday, date)

fun main() {
    val birthday = LocalDate.of(1995, 7, 16)
    println("Born on $birthday: ${ageOn(LocalDate.now(), birthday)} years old.")
}
