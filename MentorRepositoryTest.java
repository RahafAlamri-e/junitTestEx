package org.example.capstone_3;

import org.example.capstone_3.Model.Mentor;
import org.example.capstone_3.Repository.MentorRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MentorRepositoryTest {

    @Autowired
    MentorRepository mentorRepository;

    Mentor mentor1, mentor2;

    @BeforeEach
    void setUp() {
        mentor1 = new Mentor(null, "Ahmed Ali", "966512345678", "ahmed@test.com",
                "pass123A", "Backend Engineer", "STC", "Java", 5,
                "Experienced Java developer", 200.0, 4.5, true,
                LocalDateTime.now(), null, null);

        mentor2 = new Mentor(null, "Sara Nasser", "966598765432", "sara@test.com",
                "pass456B", "Frontend Engineer", "Aramco", "React", 3,
                "Passionate about UI/UX", 150.0, 0.0, false,
                LocalDateTime.now(), null, null);

        mentorRepository.save(mentor1);
        mentorRepository.save(mentor2);
    }

    @Test
    public void findMentorByIdTest() {
        Mentor found = mentorRepository.findMentorById(mentor1.getId());

        Assertions.assertThat(found).isNotNull();
        Assertions.assertThat(found.getId()).isEqualTo(mentor1.getId());
    }

    @Test
    public void findMentorByEmailTest() {
        Mentor found = mentorRepository.findMentorByEmail("ahmed@test.com");

        Assertions.assertThat(found).isNotNull();
        Assertions.assertThat(found.getEmail()).isEqualTo("ahmed@test.com");
    }

    @Test
    public void findMentorsByAcceptedByAdminTest() {
        List<Mentor> approved = mentorRepository.findMentorsByAcceptedByAdmin(true);

        Assertions.assertThat(approved).isNotEmpty();
        Assertions.assertThat(approved.get(0).getAcceptedByAdmin()).isTrue();
    }

    @Test
    public void findMentorsBySpecializationTest() {
        List<Mentor> result = mentorRepository.findMentorsBySpecializationContainingIgnoreCase("java");

        Assertions.assertThat(result).isNotEmpty();
        Assertions.assertThat(result.get(0).getSpecialization()).containsIgnoringCase("java");
    }

    @Test
    public void findMentorsByJobTitleTest() {
        List<Mentor> result = mentorRepository.findMentorsByJobTitleContainingIgnoreCase("frontend");

        Assertions.assertThat(result).isNotEmpty();
        Assertions.assertThat(result.get(0).getJobTitle()).containsIgnoringCase("frontend");
    }
}