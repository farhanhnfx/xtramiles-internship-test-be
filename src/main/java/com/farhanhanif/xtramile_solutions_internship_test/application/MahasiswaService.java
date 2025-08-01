package com.farhanhanif.xtramile_solutions_internship_test.application;

import com.farhanhanif.xtramile_solutions_internship_test.domain.model.Mahasiswa;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaDetailResponse;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaRequest;
import com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto.MahasiswaResponse;
import com.farhanhanif.xtramile_solutions_internship_test.domain.port.MahasiswaRepositoryPort;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MahasiswaService {
    private final MahasiswaRepositoryPort repository;

    public MahasiswaService(MahasiswaRepositoryPort repository) {
        this.repository = repository;
    }

    public MahasiswaResponse createMahasiswa(MahasiswaRequest request) {
        Mahasiswa domain = Mahasiswa.fromRequest(request);
        Mahasiswa saved = repository.save(domain);
        return saved.toResponse();
    }

    public MahasiswaResponse updateMahasiswa(int id, MahasiswaRequest request) {
        Mahasiswa existing = repository.findByNim(id)
                .orElseThrow(() -> new EntityNotFoundException("Mahasiswa not found"));

        existing.setNamaDepan(request.namaDepan());
        existing.setNamaBelakang(request.namaBelakang());
        existing.setTanggalLahir(request.tanggalLahir());

        Mahasiswa updated = repository.save(existing);
        return updated.toResponse();
    }

    public List<MahasiswaResponse> getAllMahasiswa() {
        return repository.findAll().stream()
                .map(Mahasiswa::toResponse)
                .collect(Collectors.toList());
    }

    public MahasiswaDetailResponse getMahasiswaDetail(int id) {
        return repository.findByNim(id)
                .map(Mahasiswa::toDetailResponse)
                .orElseThrow(() -> new EntityNotFoundException("Mahasiswa not found"));
    }

    public void deleteMahasiswa(int id) {
        repository.deleteByNim(id);
    }
}