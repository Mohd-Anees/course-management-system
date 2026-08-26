package course_management_system.service;

import course_management_system.dto.CourseRequestDTO;
import course_management_system.dto.CourseResponseDTO;
import course_management_system.entity.Course;
import course_management_system.exception.ResourceNotFoundException;
import course_management_system.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    private CourseResponseDTO mapToResponseDTO(Course course) {
        return new CourseResponseDTO(
                course.getId(),
                course.getName(),
                course.getInstructor(),
                course.getPrice(),
                course.getDurationInHours(),
                course.getDescription(),
                course.getCategory(),
                course.getLevel(),
                course.getStartDate(),
                course.isActive()
        );
    }


    private Course mapToEntity(CourseRequestDTO dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setInstructor(dto.getInstructor());
        course.setPrice(dto.getPrice());
        course.setDurationInHours(dto.getDurationInHours());
        course.setDescription(dto.getDescription());
        course.setCategory(dto.getCategory());
        course.setLevel(dto.getLevel());
        course.setStartDate(dto.getStartDate());
        return course;
    }

    public CourseResponseDTO createCourse(CourseRequestDTO requestDTO) {
        Course course = mapToEntity(requestDTO);
        Course saved = courseRepository.save(course);
        return mapToResponseDTO(saved);
    }

    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public CourseResponseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        return mapToResponseDTO(course);
    }

    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO requestDTO) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        existingCourse.setName(requestDTO.getName());
        existingCourse.setInstructor(requestDTO.getInstructor());
        existingCourse.setPrice(requestDTO.getPrice());
        existingCourse.setDurationInHours(requestDTO.getDurationInHours());
        existingCourse.setDescription(requestDTO.getDescription());
        existingCourse.setCategory(requestDTO.getCategory());
        existingCourse.setLevel(requestDTO.getLevel());
        existingCourse.setStartDate(requestDTO.getStartDate());

        Course updated = courseRepository.save(existingCourse);
        return mapToResponseDTO(updated);
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }
}