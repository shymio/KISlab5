package ru.miit.lab4validate;

public class PureDeanery {
    private String name;
    private String code;
    private String faculty;
    private Integer departmentsCount; // Новое поле
    private Integer teachersCount;    // Новое поле
    private Integer staffCount;
    private String email;
    private String phone;
    private Double area;

    public PureDeanery() {
    }

    // Геттеры и сеттеры для новых полей
    public Integer getDepartmentsCount() {
        return departmentsCount;
    }

    public void setDepartmentsCount(Integer departmentsCount) {
        this.departmentsCount = departmentsCount;
    }

    public Integer getTeachersCount() {
        return teachersCount;
    }

    public void setTeachersCount(Integer teachersCount) {
        this.teachersCount = teachersCount;
    }

    // Остальные геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public Integer getStaffCount() {
        return staffCount;
    }

    public void setStaffCount(Integer staffCount) {
        this.staffCount = staffCount;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }
}