package br.com.pontedobem.service;

import org.springframework.stereotype.Service;

import java.util.List;

import br.com.pontedobem.entity.TipoBeneficiario;
import br.com.pontedobem.repository.TipoBeneficiarioRepository;

@Service
public class TipoBeneficiarioService {

    private final TipoBeneficiarioRepository tipoBeneficiarioRepository;

    public TipoBeneficiarioService(
            TipoBeneficiarioRepository tipoBeneficiarioRepository) {

        this.tipoBeneficiarioRepository = tipoBeneficiarioRepository;
    }
}