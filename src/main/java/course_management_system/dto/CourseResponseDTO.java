package course_management_system.dto;


import java.time.LocalDate;

public class CourseResponseDTO {

    private Long id;
    private String name;
    private String instructor;
    private double price;
    private int durationInHours;
    private String description;
    private String category;
    private String level;
    private LocalDate startDate;
    private boolean isActive;

    public CourseResponseDTO() {
    }

    public CourseResponseDTO(Long id, String name, String instructor, double price,
                             int durationInHours, String description, String category,
                             String level, LocalDate startDate, boolean isActive) {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
        this.price = price;
        this.durationInHours = durationInHours;
        this.description = description;
        this.category = category;
        this.level = level;
        this.startDate = startDate;
        this.isActive = isActive;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDurationInHours() { return durationInHours; }
    public void setDurationInHours(int durationInHours) { this.durationInHours = durationInHours; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
