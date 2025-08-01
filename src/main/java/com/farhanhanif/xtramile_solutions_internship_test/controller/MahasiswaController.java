package com.farhanhanif.xtramile_solutions_internship_test.controller;

import com.farhanhanif.xtramile_solutions_internship_test.application.MahasiswaService;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaDetailResponse;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaRequest;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mahasiswa")
public class MahasiswaController {
    private final MahasiswaService service;

    public MahasiswaController(MahasiswaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MahasiswaResponse> create(@RequestBody MahasiswaRequest request) {
        MahasiswaResponse response = service.createMahasiswa(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public MahasiswaResponse update(
            @PathVariable int id,
            @RequestBody MahasiswaRequest request
    ) {
        return service.updateMahasiswa(id, request);
    }

    @GetMapping
    public List<MahasiswaResponse> getAll() {
        return service.getAllMahasiswa();
    }

    @GetMapping("/{id}")
    public MahasiswaDetailResponse getById(@PathVariable int id) {
        return service.getMahasiswaDetail(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteMahasiswa(id);
    }
}