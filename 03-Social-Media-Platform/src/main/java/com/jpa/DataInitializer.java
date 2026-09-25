package com.jpa;

import com.jpa.models.Post;
import com.jpa.models.SocialGroup;
import com.jpa.models.SocialProfile;
import com.jpa.models.SocialUser;
import com.jpa.repositories.PostRepository;
import com.jpa.repositories.SocialGroupRepository;
import com.jpa.repositories.SocialProfileRepository;
import com.jpa.repositories.SocialUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    private final SocialUserRepository socialUserRepository;
    private final SocialGroupRepository socialGroupRepository;
    private final SocialProfileRepository socialProfileRepository;
    private final PostRepository postRepository;

    public DataInitializer(SocialUserRepository socialUserRepository, SocialGroupRepository socialGroupRepository, SocialProfileRepository socialProfileRepository, PostRepository postRepository) {
        this.socialUserRepository = socialUserRepository;
        this.socialGroupRepository = socialGroupRepository;
        this.socialProfileRepository = socialProfileRepository;
        this.postRepository = postRepository;
    }

    @Bean
    public CommandLineRunner initializeData(){
        return args -> {
            // Create SocialProfiles
            SocialProfile profile1 = new SocialProfile();
            SocialProfile profile2 = new SocialProfile();
            SocialProfile profile3 = new SocialProfile();

            // Save SocialGroups
            SocialGroup group1 = new SocialGroup();
            SocialGroup group2 = new SocialGroup();

            socialGroupRepository.save(group1);
            socialGroupRepository.save(group2);

            // Create SocialUsers and link relationships
            SocialUser user1 = new SocialUser();
            SocialUser user2 = new SocialUser();
            SocialUser user3 = new SocialUser();

            // Bidirectional linking between SocialUser and SocialProfile
            profile1.setSocialUser(user1);
            user1.setSocialProfile(profile1);

            profile2.setSocialUser(user2);
            user2.setSocialProfile(profile2);

            profile3.setSocialUser(user3);
            user3.setSocialProfile(profile3);

            user1.getSocialGroups().add(group1);
            user2.getSocialGroups().add(group1);
            user2.getSocialGroups().add(group2);
            user3.getSocialGroups().add(group2);

            group1.getSocialUsers().add(user1);
            group1.getSocialUsers().add(user2);
            group2.getSocialUsers().add(user2);
            group2.getSocialUsers().add(user3);

            // Saving socialUsers will cascade-persist socialProfiles due to cascade = CascadeType.ALL
            socialUserRepository.save(user1);
            socialUserRepository.save(user2);
            socialUserRepository.save(user3);

            // Save Posts
            Post post1 = new Post();
            Post post2 = new Post();
            Post post3 = new Post();

            post1.setSocialUser(user1);
            post2.setSocialUser(user2);
            post3.setSocialUser(user3);

            postRepository.save(post1);
            postRepository.save(post2);
            postRepository.save(post3);

            //FETCH TYPES
            System.out.println("Fetching social user!");
            socialUserRepository.findById(1L);
        };
    }
}
