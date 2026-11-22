package br.com.pontedobem.service;

import br.com.pontedobem.dto.doacoes.itemDoacoes.ItemDoacaoCadastroDTO;
import br.com.pontedobem.entity.Doador;
import br.com.pontedobem.entity.ItemDoacao;
import br.com.pontedobem.enums.StatusItemDoacao;
import br.com.pontedobem.exception.RecursoNaoEncontradoException;
import br.com.pontedobem.repository.DoadorRepository;
import br.com.pontedobem.repository.ItemDoacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemDoacaoService {

    private final ItemDoacaoRepository itemDoacaoRepository;
    private final DoadorRepository doadorRepository;

    public ItemDoacaoService(
            ItemDoacaoRepository itemDoacaoRepository,
            DoadorRepository doadorRepository
    ) {
        this.itemDoacaoRepository = itemDoacaoRepository;
        this.doadorRepository = doadorRepository;
    }

    public List<ItemDoacao> listarTodos() {
        return itemDoacaoRepository.findByAtivoTrue();
    }

    public List<ItemDoacao> listarDisponiveis() {
        return itemDoacaoRepository.findByStatusAndAtivoTrue(
                StatusItemDoacao.DISPONIVEL
        );
    }

    public List<ItemDoacao> listarPorDoador(Long doadorId) {
        buscarDoadorAtivo(doadorId);
        return itemDoacaoRepository.findByDoadorIdAndAtivoTrue(doadorId);
    }

    public ItemDoacao buscarPorId(Long id) {
        ItemDoacao itemDoacao = itemDoacaoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Item de doação não encontrado. ID: " + id
                ));

        if (!itemDoacao.isAtivo()) {
            throw new RecursoNaoEncontradoException(
                    "Item de doação desativado. ID: " + id
            );
        }

        return itemDoacao;
    }

    @Transactional
    public ItemDoacao cadastrarItemDoacao(ItemDoacaoCadastroDTO dto) {
        Doador doador = buscarDoadorAtivo(dto.getDoadorId());

        ItemDoacao itemDoacao = new ItemDoacao(
                dto.getNome(),
                dto.getCategoriaItem(),
                dto.getDescricao(),
                dto.getEstadoConservacao(),
                dto.getQuantidade(),
                doador
        );

        return itemDoacaoRepository.save(itemDoacao);
    }

    @Transactional
    public ItemDoacao atualizarItemDoacao(
            Long id,
            ItemDoacaoCadastroDTO dto
    ) {
        ItemDoacao itemDoacao = buscarPorId(id);
        Doador doador = buscarDoadorAtivo(dto.getDoadorId());

        itemDoacao.setNome(dto.getNome());
        itemDoacao.setCategoriaItem(dto.getCategoriaItem());
        itemDoacao.setDescricao(dto.getDescricao());
        itemDoacao.setEstadoConservacao(dto.getEstadoConservacao());
        itemDoacao.setQuantidade(dto.getQuantidade());
        itemDoacao.setDoador(doador);

        return itemDoacaoRepository.save(itemDoacao);
    }

    @Transactional
    public void desativarItemDoacao(Long id) {
        ItemDoacao itemDoacao = buscarPorId(id);
        itemDoacao.setAtivo(false);
        itemDoacao.setStatus(StatusItemDoacao.INATIVO);
        itemDoacaoRepository.save(itemDoacao);
    }

    private Doador buscarDoadorAtivo(Long id) {
        Doador doador = doadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Doador não encontrado. ID: " + id
                ));

        if (!doador.isAtivo()) {
            throw new RecursoNaoEncontradoException(
                    "O doador informado está desativado."
            );
        }

        return doador;
    }
}
