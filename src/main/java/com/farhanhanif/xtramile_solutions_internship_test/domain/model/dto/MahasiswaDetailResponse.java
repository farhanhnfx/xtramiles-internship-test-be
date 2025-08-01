package com.farhanhanif.xtramile_solutions_internship_test.domain.model.dto;

import java.time.LocalDate;

public record MahasiswaDetailResponse(
        int nim,
        String namaDepan,
        String namaBelakang,
        LocalDate tanggalLahir
) {}