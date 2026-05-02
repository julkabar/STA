import org.junit.jupiter.api.Test;
import yyb.jullkabar.model.Post;
import yyb.jullkabar.model.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserTest {

    @Test
    void testAllFields() {

        User user = new User();

        user.setId(1L);
        user.setUsername("user");
        user.setEmail("mail@test.com");
        user.setPassword("pass");
        user.setFirstName("FirstName");
        user.setLastName("LastName");
        user.setAge(30);
        user.setGender("male");
        user.setAddress("Street 1");
        user.setWebsite("example.com");
        user.setResetToken("token");

        List<Post> posts = new ArrayList<>();
        posts.add(new Post());
        user.setPosts(posts);

        assertEquals(1L, user.getId());
        assertEquals("user", user.getUsername());
        assertEquals("mail@test.com", user.getEmail());
        assertEquals("pass", user.getPassword());
        assertEquals("FirstName", user.getFirstName());
        assertEquals("LastName", user.getLastName());
        assertEquals(30, user.getAge());
        assertEquals("male", user.getGender());
        assertEquals("Street 1", user.getAddress());
        assertEquals("example.com", user.getWebsite());
        assertEquals("token", user.getResetToken());
        assertEquals(1, user.getPosts().size());
    }
}
