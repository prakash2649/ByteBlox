package com.byteblox.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    fun observeUser(userId: String): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    suspend fun getUserById(userId: String): UserEntity?

    @Query("SELECT * FROM users WHERE emailHash = :emailHash AND isGuest = 0 LIMIT 1")
    suspend fun getUserByEmailHash(emailHash: String): UserEntity?
}

@Dao
interface ProgressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    @Query("SELECT * FROM lesson_progress WHERE userId = :userId")
    fun observeUserProgress(userId: String): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE userId = :userId AND lessonId = :lessonId LIMIT 1")
    suspend fun getLessonProgress(userId: String, lessonId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBadge(badge: BadgeEntity): Long

    @Query("SELECT * FROM badges WHERE userId = :userId")
    fun observeUserBadges(userId: String): Flow<List<BadgeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyChallenge(entry: DailyChallengeEntity)

    @Query("SELECT * FROM daily_challenges WHERE userId = :userId AND dateKey = :dateKey LIMIT 1")
    fun observeDailyChallenge(userId: String, dateKey: String): Flow<DailyChallengeEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveScript(script: PlaygroundScriptEntity)

    @Query("SELECT * FROM playground_scripts WHERE userId = :userId ORDER BY updatedAt DESC")
    fun observeScripts(userId: String): Flow<List<PlaygroundScriptEntity>>
}
