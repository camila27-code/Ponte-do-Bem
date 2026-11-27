package br.com.pontedobem.service;

import br.com.pontedobem.dto.usuario.UsuarioCadastroDTO;
import br.com.pontedobem.entity.Beneficiario;
import br.com.pontedobem.entity.Doador;
import br.com.pontedobem.entity.Pessoa;
import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.enums.PerfilUsuario;
import br.com.pontedobem.exception.EmailJaCadastradoException;
import br.com.pontedobem.exception.RegraNegocioException;
import br.com.pontedobem.repository.BeneficiarioRepository;
import br.com.pontedobem.repository.DoadorRepository;
import br.com.pontedobem.repository.PessoaRepository;
import br.com.pontedobem.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PessoaRepository pessoaRepository;
    private final BeneficiarioRepository beneficiarioRepository;
    private final DoadorRepository doadorRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PessoaRepository pessoaRepository,
            BeneficiarioRepository beneficiarioRepository,
            DoadorRepository doadorRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.pessoaRepository = pessoaRepository;
        this.beneficiarioRepository = beneficiarioRepository;
        this.doadorRepository = doadorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean existeAdminCadastrado() {
        return this.usuarioRepository.existsByPerfil(PerfilUsuario.ADMIN);
    }

    @Transactional
    public Usuario cadastrarUsuario(UsuarioCadastroDTO dto) {
        return cadastrarUsuario(dto, PerfilUsuario.BENEFICIARIO);
    }

    @Transactional
    public Usuario cadastrarUsuario(UsuarioCadastroDTO dto, PerfilUsuario perfil) {
        if (perfil != PerfilUsuario.BENEFICIARIO && perfil != PerfilUsuario.DOADOR) {
            throw new RegraNegocioException("Perfil de cadastro inválido.");
        }

        if (this.usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new EmailJaCadastradoException("E-mail já cadastrado");
        }

        Usuario usuario = new Usuario(
                dto.getNome(),
                dto.getEmail(),
                passwordEncoder.encode(dto.getSenha())
        );
        usuario.setPerfil(perfil);

        Pessoa pessoaExistente = pessoaRepository.findByEmail(dto.getEmail()).orElse(null);
        if (pessoaExistente != null) {
            if (!pessoaExistente.isAtivo()) {
                throw new EmailJaCadastradoException(
                        "Já existe um cadastro inativo com os dados informados."
                );
            }
            associarUsuarioExistente(pessoaExistente, usuario, perfil);
            usuarioRepository.save(usuario);
            pessoaRepository.save(pessoaExistente);
            return usuario;
        }

        usuarioRepository.save(usuario);
        criarPessoaMinima(usuario, perfil);
        return usuario;
    }

    @Transactional
    public Usuario criarUsuarioProvisorioParaPessoa(Pessoa pessoa, PerfilUsuario perfil) {
        if (perfil != PerfilUsuario.BENEFICIARIO && perfil != PerfilUsuario.DOADOR) {
            throw new RegraNegocioException("Perfil de cadastro inválido.");
        }
        if (pessoa.getEmail() == null || pessoa.getEmail().isBlank()) {
            throw new RegraNegocioException(
                    "Informe um e-mail válido para criar a conta de acesso."
            );
        }
        if (pessoa.getUsuario() != null || usuarioRepository.existsByEmail(pessoa.getEmail())) {
            throw new EmailJaCadastradoException(
                    "Já existe uma conta associada aos dados informados."
            );
        }

        Usuario usuario = new Usuario(
                pessoa.getNome(),
                pessoa.getEmail(),
                passwordEncoder.encode(pessoa.getNome())
        );
        usuario.setPerfil(perfil);
        usuario.setDeveAlterarSenha(true);
        usuarioRepository.save(usuario);
        pessoa.setUsuario(usuario);
        return usuario;
    }

    private void criarPessoaMinima(Usuario usuario, PerfilUsuario perfil) {
        if (perfil == PerfilUsuario.BENEFICIARIO) {
            Beneficiario beneficiario = new Beneficiario(
                    usuario.getNome(), null, usuario.getEmail(), null, null
            );
            beneficiario.setUsuario(usuario);
            beneficiarioRepository.save(beneficiario);
            return;
        }

        Doador doador = new Doador(
                usuario.getNome(), null, usuario.getEmail(), null
        );
        doador.setUsuario(usuario);
        doadorRepository.save(doador);
    }

    private void associarUsuarioExistente(
            Pessoa pessoa,
            Usuario usuario,
            PerfilUsuario perfil
    ) {
        boolean perfilCompativel = perfil == PerfilUsuario.BENEFICIARIO
                ? pessoa instanceof Beneficiario
                : pessoa instanceof Doador;

        if (!perfilCompativel || pessoa.getUsuario() != null) {
            throw new EmailJaCadastradoException(
                    "Já existe um cadastro de pessoa incompatível com os dados informados."
            );
        }

        pessoa.setUsuario(usuario);
    }
}
