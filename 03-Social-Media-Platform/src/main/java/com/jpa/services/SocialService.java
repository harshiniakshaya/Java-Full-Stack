package com.jpa.services;

import com.jpa.models.Post;
import com.jpa.models.SocialProfile;
import com.jpa.models.SocialUser;
import com.jpa.repositories.PostRepository;
import com.jpa.repositories.SocialProfileRepository;
import com.jpa.repositories.SocialUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    SocialUserRepository socialUserRepository;

    @Autowired
    SocialProfileRepository socialProfileRepository;

    @Autowired
    PostRepository postRepository;

    public List<SocialUser> getAllUsers() {
        return socialUserRepository.findAll();
    }

    public SocialUser saveUser(SocialUser socialUser) {
        if (socialUser.getId() != null && !socialUserRepository.existsById(socialUser.getId())) {
            socialUser.setId(null);
        }

        if (socialUser.getSocialProfile() != null) {
            SocialProfile profile = socialUser.getSocialProfile();
            if (profile.getId() != null && !socialProfileRepository.existsById(profile.getId())) {
                profile.setId(null);
            }
            profile.setSocialUser(socialUser);
        }

        if (socialUser.getPosts() != null) {
            for (Post post : socialUser.getPosts()) {
                if (post.getId() != null && !postRepository.existsById(post.getId())) {
                    post.setId(null);
                }
                post.setSocialUser(socialUser);
            }
        }

        return socialUserRepository.save(socialUser);
    }

    public SocialUser deleteUser(Long id) {
        SocialUser socialUser = socialUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        socialUserRepository.delete(socialUser);
        return socialUser;
    }
}
