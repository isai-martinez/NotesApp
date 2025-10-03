package data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface NoteDAO {

    @Insert
    fun insert(note: Note)

    @Update
    fun update(note: Note)

    @Delete
    fun delete(note: Note)

    // Consulta para obtener las notas de forma descendente.
    @Query("SELECT * FROM Note ORDER BY createdAt DESC")
    fun getAllDesc(): LiveData<List<Note>>

    // Consulta para obtener las notas de forma ascendente.
    @Query("SELECT * FROM Note ORDER BY createdAt DESC")
    fun getAllAsc(): LiveData<List<Note>>

    // Consulta para obtener una nota por el ID
    @Query("SELECT * FROM Note WHERE id = :id")
    fun getNoteById(id: Int): Note?
}