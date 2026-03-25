package adeot.info.Serveur

import org.springframework.web.bind.annotation.*

data class LoginRequest(
    val username: String,
    val password: String
)

@RestController
@RequestMapping("/auth")
class AuthController {

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): String {

        return if (request.username == "user" && request.password == "123") {
            "Login réussi ✅"
        } else {
            "Login échoué ❌"
        }
    }


}