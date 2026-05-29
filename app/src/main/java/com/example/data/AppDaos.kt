package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedProjectDao {
    @Query("SELECT * FROM saved_projects ORDER BY bookmarkedAt DESC")
    fun getAllSavedProjectsFlow(): Flow<List<SavedProject>>

    @Query("SELECT EXISTS(SELECT 1 FROM saved_projects WHERE id = :projectId)")
    fun isProjectSavedFlow(projectId: String): Flow<Boolean>

    @Query("SELECT EXISTS(SELECT 1 FROM saved_projects WHERE id = :projectId)")
    suspend fun isProjectSaved(projectId: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProject(project: SavedProject)

    @Delete
    suspend fun deleteProject(project: SavedProject)

    @Query("DELETE FROM saved_projects WHERE id = :projectId")
    suspend fun deleteProjectById(projectId: String)
}

@Dao
interface ContactInquiryDao {
    @Query("SELECT * FROM contact_inquiries ORDER BY submittedAt DESC")
    fun getAllInquiries(): Flow<List<ContactInquiry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInquiry(inquiry: ContactInquiry): Long

    @Query("DELETE FROM contact_inquiries WHERE id = :id")
    suspend fun deleteInquiry(id: Int)
}
