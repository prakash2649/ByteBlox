package com.byteblox.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String,
    val nickname: String,
    val emailHash: String,
    val passwordSalt: String,
    val passwordHash: String,
    val ageBand: String,
    val creatorInterest: String,
    val parentalConsentGiven: Boolean,
    val isGuest: Boolean,
    val xp: Int,
    val streakDays: Int,
    val lastActiveEpochDay: Long,
    val onboardingCompleted: Boolean,
    val createdAt: Long
)

@Entity(tableName = "lesson_progress", primaryKeys = ["userId", "lessonId"])
data class LessonProgressEntity(
    val userId: String,
    val lessonId: String,
    val stageId: Int,
    val lessonCompleted: Boolean,
    val quizCompleted: Boolean,
    val challengeCompleted: Boolean,
    val xpEarned: Int,
    val updatedAt: Long
)

@Entity(tableName = "badges", primaryKeys = ["userId", "badgeId"])
data class BadgeEntity(
    val userId: String,
    val badgeId: String,
    val unlockedAt: Long
)

@Entity(tableName = "daily_challenges", primaryKeys = ["userId", "dateKey"])
data class DailyChallengeEntity(
    val userId: String,
    val dateKey: String,
    val completed: Boolean,
    val submittedCode: String,
    val completedAt: Long
)

@Entity(tableName = "playground_scripts")
data class PlaygroundScriptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String,
    val title: String,
    val code: String,
    val updatedAt: Long
)
