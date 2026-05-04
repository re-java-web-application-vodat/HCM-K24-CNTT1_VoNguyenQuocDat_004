package com.testdot2.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public class Department {
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, max = 100, message = "Tên từ 5-100 ký tự")
    private String departmentName;

    @NotBlank(message = "Mã không được để trống")
    @Pattern(regexp = "^[A-Z0-9]{3,10}$", message = "Mã 3-10 ký tự, in hoa và số")
    private String departmentCode;

    @NotBlank(message = "Trưởng phòng không được để trống")
    private String managerName;

    @NotNull(message = "Số lượng NV không được trống")
    @Min(0) @Max(500)
    private Integer employeeCount;

    @NotNull(message = "Ngân sách không được trống")
    @Min(0) @Max(10000000000L)
    private Double budget;

    private String description;

    public Department() {
    }

    public Department(Long id, String departmentName, String departmentCode, String managerName, Integer employeeCount, Double budget, String description) {
        this.id = id;
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
        this.managerName = managerName;
        this.employeeCount = employeeCount;
        this.budget = budget;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "Tên không được để trống") @Size(min = 5, max = 100, message = "Tên từ 5-100 ký tự") String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(@NotBlank(message = "Tên không được để trống") @Size(min = 5, max = 100, message = "Tên từ 5-100 ký tự") String departmentName) {
        this.departmentName = departmentName;
    }

    public @NotBlank(message = "Mã không được để trống") @Pattern(regexp = "^[A-Z0-9]{3,10}$", message = "Mã 3-10 ký tự, in hoa và số") String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(@NotBlank(message = "Mã không được để trống") @Pattern(regexp = "^[A-Z0-9]{3,10}$", message = "Mã 3-10 ký tự, in hoa và số") String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public @NotBlank(message = "Trưởng phòng không được để trống") String getManagerName() {
        return managerName;
    }

    public void setManagerName(@NotBlank(message = "Trưởng phòng không được để trống") String managerName) {
        this.managerName = managerName;
    }

    public @Min(0) @Max(500) Integer getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(@Min(0) @Max(500) Integer employeeCount) {
        this.employeeCount = employeeCount;
    }

    public @Min(0) @Max(10000000000L) Double getBudget() {
        return budget;
    }

    public void setBudget(@Min(0) @Max(10000000000L) Double budget) {
        this.budget = budget;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
