import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;
import yyb.jullkabar.controller.AuthController;
import yyb.jullkabar.model.User;
import yyb.jullkabar.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class AuthControllerTest {

    @InjectMocks
    private AuthController controller;

    @Mock
    private UserRepository userRepo;

    @Mock
    private PasswordEncoder encoder;

    @Mock
    private HttpServletRequest request;

    @Mock
    private Model model;

    @Test
    void loginPage_withError_shouldSetErrorMessage() {

        String result = controller.loginPage("error", null, model);

        assertEquals("login", result);
        verify(model).addAttribute("error", "Invalid username/password, Try again!");
    }

    @Test
    void loginPage_withLogout_shouldSetMessage() {

        String result = controller.loginPage(null, "logout", model);

        assertEquals("login", result);
        verify(model).addAttribute("error", "You must be logged in first!");
    }

    @Test
    void loginPage_withoutParams_shouldJustReturnLogin() {

        String result = controller.loginPage(null, null, model);

        assertEquals("login", result);
        verify(model, never()).addAttribute(any(), any());
    }

    @Test
    void registerPage_shouldReturnRegisterView() {
        assertEquals("register", controller.registerPage());
    }

    @Test
    void register_passwordMismatch_shouldReturnRegister() {

        User user = new User();
        user.setPassword("123");

        String result = controller.register(user, "456", request, model);

        assertEquals("register", result);
        verify(model).addAttribute("error", "The password and its confirm are not the same");
    }

    @Test
    void register_success_shouldSaveUserAndLogin() throws Exception {

        User user = new User();
        user.setUsername("test");
        user.setPassword("123");

        when(encoder.encode("123")).thenReturn("encoded");

        String result = controller.register(user, "123", request, model);

        assertEquals("redirect:/", result);

        verify(userRepo).save(user);
        verify(request).login("test", "123");
    }

    @Test
    void forgot_userNotFound_shouldReturnError() {

        when(userRepo.findByEmail("test@mail.com"))
                .thenReturn(Optional.empty());

        String result = controller.forgot("test@mail.com", model);

        assertEquals("forgot-password", result);
        verify(model).addAttribute("error", "No account with that email address exists.");
    }
}
