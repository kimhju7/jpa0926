package com.du.jpa0926;

import com.du.jpa0926.entity.Post;
import com.du.jpa0926.repository.PostRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class Jpa0926ApplicationTests {

    @Autowired
    private PostRepository postRepository;

	@Test
	void insertPost() {
		Post post = Post.builder()
                .title("안녕")
                .content("안녕하세요")
                .author("홍길순")
                .build();
        postRepository.save(post);

	}

    @Test
    void findPostById() {             // 하나 찾아
        Optional<Post> post = postRepository.findById(1L);
        System.out.println(post);
    }

    @Test
    void findAllPosts() {            // 다 찾아
        List<Post> posts = postRepository.findAll();
        for (Post post : posts) {
            System.out.println(post);
        }
    }

    @Test
    void updatePost() {        // 업뎃
        Post post = postRepository.findById(1L).get();  // 1번 자료를 가져와서 바꾸겠다.
        post.setAuthor("김하나");
        post.setTitle("감사합니다");
        postRepository.save(post);
    }

    @Test
    void deletePost() {                 // 삭제
        postRepository.deleteById(1L);
    }

}
