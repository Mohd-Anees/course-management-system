package course_management_system.entity;

import jakarta.persistence.*;

    @Entity
    @Table(name = "courses")
    public class Course {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false)
        private String instructor;

        private double price;

        private int durationInHours;

        public Course() {
        }

        public Course(String name, String instructor, double price, int durationInHours) {
            this.name = name;
            this.instructor = instructor;
            this.price = price;
            this.durationInHours = durationInHours;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getInstructor() {
            return instructor;
        }

        public void setInstructor(String instructor) {
            this.instructor = instructor;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getDurationInHours() {
            return durationInHours;
        }

        public void setDurationInHours(int durationInHours) {
            this.durationInHours = durationInHours;
        }
    }
