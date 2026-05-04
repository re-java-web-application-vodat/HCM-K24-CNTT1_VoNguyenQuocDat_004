package com.testdot2.controller;

import com.testdot2.model.Department;
import com.testdot2.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService service;

    @GetMapping("/list")
    public String list(@RequestParam(value="search", required=false) String kw, Model model) {
        List<Department> departments = (kw != null && !kw.isEmpty()) ? service.search(kw) : service.getAll();
        model.addAttribute("items", departments);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("department", new Department());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("department") Department d, BindingResult result, Model model) {

        // 1.Kiểm tra trùng Mã
        if (service.isCodeExist(d.getDepartmentCode(), d.getId() == null ? -1L : d.getId())) {
            result.rejectValue("departmentCode", null, "Mã phòng ban này đã tồn tại trong hệ thống");
        }

        // 2.Kiểm tra trùng Tên
        if (service.isNameExist(d.getDepartmentName(), d.getId() == null ? -1L : d.getId())) {
            result.rejectValue("departmentName", null, "Tên phòng ban này đã tồn tại");
        }

        // nếu có bất kỳ lỗi nào
        if (result.hasErrors()) {
            return "form";
        }

        // 4. Lưu và chuyển hướng
        service.save(d);
        return "redirect:/department/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        Department d = service.findById(id);
        model.addAttribute("department", d);
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/department/list";
    }
}
