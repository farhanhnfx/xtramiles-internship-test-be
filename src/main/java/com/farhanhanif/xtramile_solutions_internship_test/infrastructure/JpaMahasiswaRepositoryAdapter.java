package com.farhanhanif.xtramile_solutions_internship_test.infrastructure;

import com.farhanhanif.xtramile_solutions_internship_test.domain.model.Mahasiswa;
import com.farhanhanif.xtramile_solutions_internship_test.domain.port.MahasiswaRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaMahasiswaRepositoryAdapter implements MahasiswaRepositoryPort {
    private final JpaMahasiswaRepository jpaRepo;

    public JpaMahasiswaRepositoryAdapter(JpaMahasiswaRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public Mahasiswa save(Mahasiswa m) {
        return jpaRepo.save(JpaMahasiswa.fromDomain(m)).toDomain();
    }

    @Override
    public Optional<Mahasiswa> findByNim(int id) {
        return jpaRepo.findById(id).map(JpaMahasiswa::toDomain);
    }

    @Override
    public List<Mahasiswa> findAll() {
        return jpaRepo.findAll().stream()
                .map(JpaMahasiswa::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteByNim(int id) {
        jpaRepo.deleteById(id);
    }
}
