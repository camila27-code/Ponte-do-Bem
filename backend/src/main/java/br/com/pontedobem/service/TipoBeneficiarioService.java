package br.com.pontedobem.service;

import br.com.pontedobem.dto.pessoa.beneficiario.tipoBeneficiario.TipoBeneficiarioCadastroDTO;
import br.com.pontedobem.entity.TipoBeneficiario;
import br.com.pontedobem.exception.NomeJaCadastradoException;
import br.com.pontedobem.repository.TipoBeneficiarioRepository;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoBeneficiarioService {

    private final TipoBeneficiarioRepository tipoBeneficiarioRepository;

    public TipoBeneficiarioService(
            TipoBeneficiarioRepository tipoBeneficiarioRepository) {

        this.tipoBeneficiarioRepository = tipoBeneficiarioRepository;
    }

    public List<TipoBeneficiario> listarTodos(){

        return tipoBeneficiarioRepository.findByAtivoTrue();
    }

    public TipoBeneficiario buscarPorId(Long id){
        TipoBeneficiario tipoBeneficiario = tipoBeneficiarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Tipo de beneficiario não encontrado. ID: " + id
                ));

        if (!tipoBeneficiario.isAtivo()) {
            throw new RecursoNaoEncontradoException(
                    "Tipo de beneficiario desativado. ID: " + id
            );
        }

        return tipoBeneficiario;
    }

    public TipoBeneficiario cadastrarTipoBeneficiario(TipoBeneficiarioCadastroDTO dto){

        if(this.tipoBeneficiarioRepository.existsByNome(dto.getNome())){
            throw new NomeJaCadastradoException("Já existe um tipo de beneficiário com esse nome.");
        }

        TipoBeneficiario tipoBeneficiario = new TipoBeneficiario(
                dto.getNome(),
                dto.getDescricao()
        );

        return this.tipoBeneficiarioRepository.save(tipoBeneficiario);
    }

    public TipoBeneficiario atualizarTipoBeneficiario( Long id, TipoBeneficiarioCadastroDTO dto){

        TipoBeneficiario tipoBeneficiario = buscarPorId(id);

        if(tipoBeneficiarioRepository.existsByNomeAndIdNot(
                dto.getNome(), id)){
            throw new NomeJaCadastradoException("Ja existe outro tipo de beneficiario com esse nome.");
        }

        tipoBeneficiario.setNome(dto.getNome());
        tipoBeneficiario.setDescricao(dto.getDescricao());

        return tipoBeneficiarioRepository.save(tipoBeneficiario);
    }

    public void desativarTipoBeneficiario(Long id){
        TipoBeneficiario tipoBeneficiario = buscarPorId(id);

        tipoBeneficiario.setAtivo(false);

        tipoBeneficiarioRepository.save(tipoBeneficiario);
    }


}