package org.example.capstone_3;

import org.example.capstone_3.Api.ApiException;
import org.example.capstone_3.DTO.IN.MentorDTOIn;
import org.example.capstone_3.DTO.OUT.MentorDTOOut;
import org.example.capstone_3.Model.Mentor;
import org.example.capstone_3.Repository.MentorRepository;
import org.example.capstone_3.Service.MentorService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MentorServiceTest {

    @InjectMocks
    MentorService mentorService;

    @Mock
    MentorRepository mentorRepository;

    Mentor mentor1, mentor2;
    MentorDTOIn mentorDTOIn;
    List<Mentor> mentors;

    @BeforeEach
    void setUp() {
        mentor1 = new Mentor(1, "Ahmed Ali", "966512345678", "ahmed@email.com",
                "pass123A", "Backend Engineer", "STC", "Java", 5,
                "Experienced Java developer", 200.0, 4.5, true,
                LocalDateTime.now(), null, null);

        mentor2 = new Mentor(2, "Sara Nasser", "966598765432", "sara@email.com",
                "pass456B", "Frontend Engineer", "Aramco", "React", 3,
                "Passionate about UI/UX", 150.0, 0.0, false,
                LocalDateTime.now(), null, null);

        mentorDTOIn = new MentorDTOIn("Khalid Hassan", "966511111111", "khalid@email.com",
                "pass789C", "DevOps Engineer", "Mobily", "Cloud", 7,
                "Cloud and DevOps expert", 250.0);

        mentors = new ArrayList<>();
        mentors.add(mentor1);
        mentors.add(mentor2);
    }

    @Test
    public void getAllMentorsTest() {
        when(mentorRepository.findAll()).thenReturn(mentors);

        List<MentorDTOOut> result = mentorService.getAllMentors();

        Assertions.assertEquals(2, result.size());
        verify(mentorRepository, times(1)).findAll();
    }

    @Test
    public void getApprovedMentorsTest() {
        List<Mentor> approvedMentors = new ArrayList<>();
        approvedMentors.add(mentor1);

        when(mentorRepository.findMentorsByAcceptedByAdmin(true)).thenReturn(approvedMentors);

        List<MentorDTOOut> result = mentorService.getApprovedMentors();

        Assertions.assertEquals(1, result.size());
        verify(mentorRepository, times(1)).findMentorsByAcceptedByAdmin(true);
    }

    @Test
    public void getByIdTest() {
        when(mentorRepository.findMentorById(mentor1.getId())).thenReturn(mentor1);

        MentorDTOOut result = mentorService.getById(mentor1.getId());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(mentor1.getEmail(), result.getEmail());
        verify(mentorRepository, times(1)).findMentorById(mentor1.getId());
    }

    @Test
    public void getByIdNotFoundTest() {
        when(mentorRepository.findMentorById(99)).thenReturn(null);

        Assertions.assertThrows(ApiException.class, () -> mentorService.getById(99));
        verify(mentorRepository, times(1)).findMentorById(99);
    }

    @Test
    public void createMentorDuplicateEmailTest() {
        when(mentorRepository.findMentorByEmail(mentorDTOIn.getEmail())).thenReturn(mentor1);

        Assertions.assertThrows(ApiException.class, () -> mentorService.create(mentorDTOIn));
        verify(mentorRepository, times(1)).findMentorByEmail(mentorDTOIn.getEmail());
        verify(mentorRepository, never()).save(any());
    }
}