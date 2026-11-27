package br.com.pontedobem.service;

import br.com.pontedobem.dto.pessoa.doador.DoadorCadastroDTO;
import br.com.pontedobem.entity.Doador;
import br.com.pontedobem.entity.Pessoa;
import br.com.pontedobem.enums.PerfilUsuario;
import br.com.pontedobem.exception.EmailJaCadastradoException;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import br.com.pontedobem.repository.DoadorRepository;
import br.com.pontedobem.repository.PessoaRepository;
import br.com.pontedobem.repository.UsuarioRepository;
import br.com.pontedobem.entity.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoadorService {

    private final DoadorRepository doadorRepository;
    private final PessoaRepository pessoaRepository;
    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepository;

    public DoadorService(
            DoadorRepository doadorRepository,
            PessoaRepository pessoaRepository,
            UsuarioService usuarioService,
            UsuarioRepository usuarioRepository
    ){
        this.doadorRepository = doadorRepository;
        this.pessoaRepository = pessoaRepository;
        this.usuarioService = usuarioService;
        this.usuarioRepository = usuarioRepository;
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

    @Transactional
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

        usuarioService.criarUsuarioProvisorioParaPessoa(
                doador,
                PerfilUsuario.DOADOR
        );

        return this.doadorRepository.save(doador);
    }

    @Transactional
    public Doador atualizarDoador(Long id, DoadorCadastroDTO dto){
        Doador doador = buscarPorId(id);

        if(this.pessoaRepository.existsByEmailAndIdNot(dto.getEmail(), id)){
            throw new EmailJaCadastradoException("Esse email ja existe no sistema.");
        }

        Usuario usuarioVinculado = doador.getUsuario();
        Usuario usuarioComEmail = usuarioRepository.findByEmail(dto.getEmail()).orElse(null);
        if (usuarioComEmail != null
                && (usuarioVinculado == null
                || !usuarioComEmail.getId().equals(usuarioVinculado.getId()))) {
            throw new EmailJaCadastradoException("Esse email ja existe no sistema.");
        }

        doador.setNome(dto.getNome());
        doador.setTelefone(dto.getTelefone());
        doador.setEmail(dto.getEmail());
        doador.setEndereco(dto.getEndereco());

        if (usuarioVinculado != null) {
            usuarioVinculado.setNome(dto.getNome());
            usuarioVinculado.setEmail(dto.getEmail());
            usuarioRepository.save(usuarioVinculado);
        }

        return doadorRepository.save(doador);
    }

    @Transactional
    public void desativarDoador(Long id){
        Doador doador = buscarPorId(id);

        doador.setAtivo(false);

        Usuario usuario = doador.getUsuario();
        if (usuario != null) {
            usuario.setAtivo(false);
            usuarioRepository.save(usuario);
        }

        doadorRepository.save(doador);
    }

}
