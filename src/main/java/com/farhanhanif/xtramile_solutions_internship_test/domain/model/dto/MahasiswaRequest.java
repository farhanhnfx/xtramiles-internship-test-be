package com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto;

import java.time.LocalDate;

public record MahasiswaRequest(
        String namaDepan,
        String namaBelakang,
        LocalDate tanggalLahir
) {}