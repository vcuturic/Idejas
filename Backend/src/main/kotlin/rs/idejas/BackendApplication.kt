package rs.idejas

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration
import org.springframework.boot.runApplication

@SpringBootApplication(
    exclude = [DataSourceAutoConfiguration::class]
)
class BackendApplication

fun main(args: Array<String>) {
    runApplication<BackendApplication>(*args)
    println("Idejas backend is live.")
}
