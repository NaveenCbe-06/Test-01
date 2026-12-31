package com.craftora.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        CraftEntity::class,
        SavedCraftEntity::class,
        LessonProgressEntity::class,
        QuizResultEntity::class,
        UserPreferenceEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class CraftoraDatabase : RoomDatabase() {
    abstract fun craftDao(): CraftDao
    abstract fun savedCraftDao(): SavedCraftDao
    abstract fun lessonProgressDao(): LessonProgressDao
    abstract fun quizResultDao(): QuizResultDao
    abstract fun userPreferenceDao(): UserPreferenceDao

    companion object {
        private const val DATABASE_NAME = "craftora.db"

        /**
         * Non-destructive migration adding materials, technique, and image-source metadata columns.
         */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE crafts ADD COLUMN materials TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE crafts ADD COLUMN technique TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE crafts ADD COLUMN imageSource TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE crafts ADD COLUMN imageSourceUrl TEXT NOT NULL DEFAULT ''")
            }
        }

        @Volatile
        private var INSTANCE: CraftoraDatabase? = null

        fun getInstance(context: Context): CraftoraDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CraftoraDatabase::class.java,
                    DATABASE_NAME
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
