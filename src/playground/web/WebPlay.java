package playground.web;

import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class WebPlay {
    public static void main(String[] args) {
        var client = WebClient.builder()
                .baseUrl("https://jsonplaceholder.typicode.com/posts/1")
                .build();
        Mono<Post> post = client.get()
                .retrieve()
                .bodyToMono(Post.class);
    }

    record Post(int userId, int id, String title, String body) {}
}
