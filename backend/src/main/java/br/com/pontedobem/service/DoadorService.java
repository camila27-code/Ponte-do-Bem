package br.com.pontedobem.service;

import br.com.pontedobem.dto.pessoa.doador.DoadorCadastroDTO;
import br.com.pontedobem.entity.Doador;
import br.com.pontedobem.entity.Pessoa;
import br.com.pontedobem.exception.EmailJaCadastradoException;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import br.com.pontedobem.repository.DoadorRepository;
import br.com.pontedobem.repository.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoadorService {

    private final DoadorRepository doadorRepository;
    private final PessoaRepository pessoaRepository;

    public DoadorService(DoadorRepository doadorRepository, PessoaRepository pessoaRepository){
        this.doadorRepository = doadorRepository;
        this.pessoaRepository = pessoaRepository;
    }

    public List<Doador> listarTodos(){
        return this.doadorRepository.findByAtivoTrue();
    }

    public Doador buscarPorId(Long id){
        Doador doador = this.doadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Doador não encontrado. ID: " + id
                ));

        if (!doador.isAtivo()) {
            throw new RecursoNaoEncontradoException(
                    "Doador desativado. ID: " + id
            );
        }

        return doador;
    }

    public Doador cadastrarDoador(DoadorCadastroDTO dto){
        if(this.pessoaRepository.existsByEmail(dto.getEmail())){
            throw new EmailJaCadastradoException("Esse email ja esta cadastrado no sistema");
        }

        Doador doador = new Doador(
                dto.getNome(),
                dto.getTelefone(),
                dto.getEmail(),
                dto.getEndereco()
        );

        return this.doadorRepository.save(doador);
    }

    public Doador atualizarDoador(Long id, DoadorCadastroDTO dto){
        Doador doador = buscarPorId(id);

        if(this.pessoaRepository.existsByEmailAndIdNot(dto.getEmail(), id)){
            throw new EmailJaCadastradoException("Esse email ja existe no sistema.");
        }

        doador.setNome(dto.getNome());
        doador.setTelefone(dto.getTelefone());
        doador.setEmail(dto.getEmail());
        doador.setEndereco(dto.getEndereco());

        return doadorRepository.save(doador);
    }

    public void desativarDoador(Long id){
        Doador doador = buscarPorId(id);

        doador.setAtivo(false);

        doadorRepository.save(doador);
    }

}
