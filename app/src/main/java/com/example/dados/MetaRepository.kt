package com.example.dados

// Importa Flow para expor a lista reativa de metas vinda do DAO
import kotlinx.coroutines.flow.Flow

// Repository isola o DAO do ViewModel e centraliza regras como limpeza de texto e dados iniciais
class MetaRepository(private val dao: MetaDao) {
    val metas: Flow<List<MetaEntity>> = dao.observarTodas()

    suspend fun semearSeVazio() {
        if (dao.contar() == 0) {
            dao.inserir(MetaEntity(titulo = "Ler manual do Compose", categoria = "Estudos", feita = true))
            dao.inserir(MetaEntity(titulo = "Caminhar 20 minutos", categoria = "Saúde"))
            dao.inserir(MetaEntity(titulo = "Organizar tarefas da semana", categoria = "Trabalho"))
        }
    }

    suspend fun adicionar(titulo: String, categoria: String) {
        dao.inserir(MetaEntity(titulo = titulo.trim(), categoria = categoria))
    }

    suspend fun alternar(meta: MetaEntity) {
        dao.atualizar(meta.copy(feita = !meta.feita))
    }

    suspend fun anexarFoto(meta: MetaEntity, caminho: String) {
        dao.atualizar(meta.copy(caminhoFoto = caminho, feita = true))
    }

    suspend fun remover(id: Int) {
        dao.excluirPorId(id)
    }
}
