package com.example.dados

// Imports de anotações Room, banco SQLite local e Flow reativo
import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// @Entity cria a tabela 'metas' no banco SQLite; cada propriedade vira uma coluna
@Entity(tableName = "metas")
data class MetaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val categoria: String,
    val feita: Boolean = false,
    // Caminho opcional da foto de comprovação capturada com CameraX (Cap. 16)
    val caminhoFoto: String? = null
)

// @Dao define os comandos SQL verificados em tempo de compilação pelo KSP
@Dao
interface MetaDao {
    // Consultas que retornam Flow atualizam a UI automaticamente quando a tabela muda
    @Query("SELECT * FROM metas ORDER BY id DESC")
    fun observarTodas(): Flow<List<MetaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(meta: MetaEntity)

    @Update
    suspend fun atualizar(meta: MetaEntity)

    @Query("DELETE FROM metas WHERE id = :id")
    suspend fun excluirPorId(id: Int)

    @Query("SELECT COUNT(*) FROM metas")
    suspend fun contar(): Int
}

// exportSchema = false evita gerar arquivos JSON de histórico do esquema; ao evoluir version no futuro, cria-se uma Migration
@Database(entities = [MetaEntity::class], version = 1, exportSchema = false)
abstract class MetaFocoDatabase : RoomDatabase() {
    abstract fun metaDao(): MetaDao

    companion object {
        // Singleton manual com @Volatile e synchronized garante uma única conexão SQLite aberta no app
        @Volatile
        private var INSTANCIA: MetaFocoDatabase? = null

        fun obter(context: Context): MetaFocoDatabase {
            return INSTANCIA ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    MetaFocoDatabase::class.java,
                    "metafoco.db"
                )
                    .build()
                    .also { INSTANCIA = it }
            }
        }
    }
}
