package course_management_system.service;

import course_management_system.dto.CourseRequestDTO;
import course_management_system.dto.CourseResponseDTO;
import course_management_system.entity.Course;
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

    // Convert Entity -> Response DTO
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

    // Convert Request DTO -> Entity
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

    public Optional<CourseResponseDTO> getCourseById(Long id) {
        return courseRepository.findById(id)
                .map(this::mapToResponseDTO);
    }

    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO requestDTO) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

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
        courseRepository.deleteById(id);
    }
}