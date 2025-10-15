package rocks.lichthuis.keycloak.domain.controller;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rocks.lichthuis.keycloak.domain.model.User;
import rocks.lichthuis.keycloak.domain.service.UserService;

@RestController
@RequestMapping("/api/")
@Tag(name = "User Controller")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @Operation(summary = "Get users", description = "Get users")
  @ApiResponse(responseCode = "200")
  @ApiResponse(responseCode = "400")
  @GetMapping(value = "/user", produces = APPLICATION_JSON_VALUE)
  public User getUser(@RequestParam("userId") String userId) {
    return userService.getUserFromCache(userId);
  }
}
