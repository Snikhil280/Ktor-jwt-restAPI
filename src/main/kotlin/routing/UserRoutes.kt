import com.example.user.User
import com.example.user.UserRequest
import com.example.user.UserResponse
import com.example.user.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import java.util.UUID

fun Route.userRoutes(
    userService: UserService
) {
    post {
        val userRequest = call.receive<UserRequest>()
        val createdUser = userService.saveUser(
            userRequest.toModel()
        ) ?: return@post call.respond(HttpStatusCode.BadRequest)

        call.response.header(
            name = "id", value = createdUser.id.toString()
        )

        call.respond(HttpStatusCode.Created)
    }

    get {
        val users = userService.getAllUsers()
        call.respond(users.map (User::toResponse))
    }

    get("/{id}") {
        val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
        val user = userService.getUserById(id) ?: return@get call.respond(HttpStatusCode.NotFound)
        call.respond(user.toResponse())
    }

    get("by-username/{username}") {
        val username = call.parameters["username"] ?: return@get call.respond(HttpStatusCode.BadRequest)
        val user = userService.findUserByUsername(username) ?: return@get call.respond(HttpStatusCode.NotFound)
        call.respond(user.toResponse())
    }

    delete("/{id}") {
        val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
        val deleted = userService.deleteUserById(id)
        if (deleted) {
            call.respond(HttpStatusCode.NoContent)
        } else {
            call.respond(HttpStatusCode.NotFound)
        }
    }
}

private fun UserRequest.toModel(): User =
    User(
        id = UUID.randomUUID(),
        userName = this.userName,
        password = this.password
    )

private fun User.toResponse(): UserResponse =
    UserResponse(
        id = this.id,
        userName = this.userName
    )
