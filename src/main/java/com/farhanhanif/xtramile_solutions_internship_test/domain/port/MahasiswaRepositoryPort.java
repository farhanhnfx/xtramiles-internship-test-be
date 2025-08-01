package com.farhanhanif.xtramile_solutions_internship_test.domain.port;

import com.farhanhanif.xtramile_solutions_internship_test.domain.model.Mahasiswa;
import java.util.List;
import java.util.Optional;

public interface MahasiswaRepositoryPort {
    Mahasiswa save(Mahasiswa m);
    List<Mahasiswa> findAll();
    Optional<Mahasiswa> findByNim(int id);
    void deleteByNim(int id);
}