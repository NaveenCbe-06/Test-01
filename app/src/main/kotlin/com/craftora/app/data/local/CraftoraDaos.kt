package com.craftora.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CraftDao {
    @Query("SELECT * FROM crafts ORDER BY name ASC")
    fun observeAllCrafts(): Flow<List<CraftEntity>>

    @Query("SELECT * FROM crafts WHERE LOWER(state) = LOWER(:stateName) ORDER BY name ASC")
    fun observeCraftsByState(stateName: String): Flow<List<CraftEntity>>

    @Query(
        "SELECT * FROM crafts WHERE name LIKE '%' || :query || '%' " +
            "OR state LIKE '%' || :query || '%' " +
            "OR region LIKE '%' || :query || '%' " +
            "OR category LIKE '%' || :query || '%' " +
            "OR materials LIKE '%' || :query || '%' " +
            "OR technique LIKE '%' || :query || '%' ORDER BY name ASC"
    )
    fun searchCrafts(query: String): Flow<List<CraftEntity>>

    @Query("SELECT COUNT(*) FROM crafts")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(crafts: List<CraftEntity>)
}

@Dao
interface SavedCraftDao {
    @Query("SELECT craftId FROM saved_crafts ORDER BY savedAtEpochMs DESC")
    fun observeSavedCraftIds(): Flow<List<String>>

    @Query("SELECT * FROM saved_crafts ORDER BY savedAtEpochMs DESC")
    fun observeAllSaved(): Flow<List<SavedCraftEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM saved_crafts WHERE craftId = :craftId)")
    suspend fun isSaved(craftId: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: SavedCraftEntity)

    @Query("DELETE FROM saved_crafts WHERE craftId = :craftId")
    suspend fun deleteById(craftId: String)
}

@Dao
interface LessonProgressDao {
    @Query("SELECT lessonId FROM lesson_progress WHERE isCompleted = 1")
    fun observeCompletedLessonIds(): Flow<List<String>>

    @Query("SELECT * FROM lesson_progress")
    fun observeAll(): Flow<List<LessonProgressEntity>>

    @Query("SELECT isCompleted FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun isCompleted(lessonId: String): Boolean?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: LessonProgressEntity)

    @Query("DELETE FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun deleteById(lessonId: String)
}

@Dao
interface QuizResultDao {
    @Query("SELECT * FROM quiz_results ORDER BY takenAtEpochMs DESC")
    fun observeAllResults(): Flow<List<QuizResultEntity>>

    @Query("SELECT COUNT(*) FROM quiz_results")
    fun observeAttemptCount(): Flow<Int>

    @Query(
        "SELECT * FROM quiz_results " +
            "ORDER BY (CAST(score AS REAL) / CASE WHEN totalQuestions > 0 THEN totalQuestions ELSE 1 END) DESC, " +
            "score DESC, takenAtEpochMs DESC LIMIT 1"
    )
    fun observeBestResult(): Flow<QuizResultEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(result: QuizResultEntity)
}

@Dao
interface UserPreferenceDao {
    @Query("SELECT * FROM user_preferences WHERE id = :id LIMIT 1")
    fun observePreferences(id: Int = UserPreferenceEntity.SINGLETON_ID): Flow<UserPreferenceEntity?>

    @Query("SELECT * FROM user_preferences WHERE id = :id LIMIT 1")
    suspend fun getPreferencesOnce(id: Int = UserPreferenceEntity.SINGLETON_ID): UserPreferenceEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(preferences: UserPreferenceEntity)
}
