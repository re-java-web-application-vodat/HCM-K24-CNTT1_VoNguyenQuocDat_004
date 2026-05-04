package com.testdot2.service;

import com.testdot2.model.Department;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class DepartmentService {
    private List<Department> list = new ArrayList<>();
    private long currentId = 1;

    public List<Department> getAll() { return list; }

    public void save(Department d) {
        if (d.getId() == null) {
            d.setId(currentId++);
            list.add(d);
        } else {
            int index = IntStream.range(0, list.size())
                    .filter(i -> list.get(i).getId().equals(d.getId()))
                    .findFirst().orElse(-1);
            list.set(index, d);
        }
    }

    public void delete(Long id) { list.removeIf(d -> d.getId().equals(id)); }

    public Department findById(Long id) {
        return list.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Department> search(String kw) {
        return list.stream()
                .filter(d -> d.getDepartmentName().toLowerCase().contains(kw.toLowerCase()) ||
                        d.getDepartmentCode().toLowerCase().contains(kw.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Check trùng mã cho Validation
    public boolean isCodeExist(String code, Long id) {
        return list.stream().anyMatch(d -> d.getDepartmentCode().equalsIgnoreCase(code) && !d.getId().equals(id));
    }

    public boolean isNameExist(String name, Long id) {
        return list.stream().anyMatch(d ->
                d.getDepartmentName().equalsIgnoreCase(name) && !d.getId().equals(id));
    }
}
