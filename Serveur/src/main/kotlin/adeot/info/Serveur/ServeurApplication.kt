package adeot.info.Serveur

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration

@SpringBootApplication(exclude = [DataSourceAutoConfiguration::class])
class ServeurApplication

fun main(args: Array<String>) {
	runApplication<ServeurApplication>(*args)
}
