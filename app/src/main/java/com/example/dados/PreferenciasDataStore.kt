package com.example.dados

// Imports do DataStore tipado por Preferences e Flow para leitura reativa
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Delegate no nível superior do arquivo garante instância única do arquivo "metafoco_prefs" por Context
val Context.metaFocoDataStore: DataStore<Preferences> by preferencesDataStore(name = "metafoco_prefs")

// Centraliza as chaves tipadas e as operações assíncronas de leitura e gravação
object PreferenciasMetaFoco {
    private val CHAVE_MINUTOS_DIARIOS = intPreferencesKey("minutos_diarios")
    private val CHAVE_LEMBRETES_ATIVOS = booleanPreferencesKey("lembretes_ativos")

    // Retorna um Flow que emite o novo valor sempre que a chave mudar no disco (padrão 25 min)
    fun observarMinutos(context: Context): Flow<Int> =
        context.metaFocoDataStore.data.map { prefs -> prefs[CHAVE_MINUTOS_DIARIOS] ?: 25 }

    fun observarLembretes(context: Context): Flow<Boolean> =
        context.metaFocoDataStore.data.map { prefs -> prefs[CHAVE_LEMBRETES_ATIVOS] ?: true }

    // edit {} abre uma transação segura fora da thread principal da interface
    suspend fun salvarMinutos(context: Context, minutos: Int) {
        context.metaFocoDataStore.edit { prefs -> prefs[CHAVE_MINUTOS_DIARIOS] = minutos }
    }

    suspend fun salvarLembretes(context: Context, ativos: Boolean) {
        context.metaFocoDataStore.edit { prefs -> prefs[CHAVE_LEMBRETES_ATIVOS] = ativos }
    }
}
