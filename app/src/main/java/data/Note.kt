package data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// El siguiente código representa una tabla en la base de datos.
@Entity
data class Note(
    // Clave primaria autogenerada.
    @PrimaryKey(autoGenerate = true) val id: Int,

    // Para  guardar el momento de creación/actualización:
    val createdAt: Long,
    val updatedAt: Long,

    // Para establecer nombres en español de los campos.
    @ColumnInfo(name= "Titulo")
    val title: String,
    @ColumnInfo(name= "Descripcion")
    val content: String
)