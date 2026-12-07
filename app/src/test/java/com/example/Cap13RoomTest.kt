package com.example

// Imports de contexto de teste, Room em memória, corrotinas e Robolectric
import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.dados.MetaEntity
import com.example.dados.MetaFocoDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Cap13RoomTest {

    @Test
    fun `inserir e ler meta no banco em memoria`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        // Cria um SQLite temporário apenas na RAM (apagado ao final do teste)
        val banco = Room.inMemoryDatabaseBuilder(context, MetaFocoDatabase::class.java)
            .allowMainThreadQueries()
            .build()

        try {
            val dao = banco.metaDao()
            dao.inserir(MetaEntity(titulo = "Testar Room", categoria = "Estudos"))

            // first() lê a primeira lista emitida pelo Flow retornado pelo DAO
            val lista = dao.observarTodas().first()
            assertEquals(1, lista.size)
            assertEquals("Testar Room", lista.first().titulo)
        } finally {
            banco.close()
        }
    }
}
