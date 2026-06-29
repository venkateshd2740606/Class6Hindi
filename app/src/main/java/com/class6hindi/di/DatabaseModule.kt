package com.class6hindi.di

import android.content.Context
import androidx.room.Room
import com.class6hindi.data.local.database.Class6HindiDatabase
import com.class6hindi.data.local.database.dao.AchievementDao
import com.class6hindi.data.local.database.dao.ChallengeDao
import com.class6hindi.data.local.database.dao.EconomyDao
import com.class6hindi.data.local.database.dao.GameDao
import com.class6hindi.data.local.database.dao.ProfileDao
import com.class6hindi.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class6HindiDatabase =
        Room.databaseBuilder(context, Class6HindiDatabase::class.java, "class6hindi.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class6HindiDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class6HindiDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class6HindiDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class6HindiDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class6HindiDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class6HindiDatabase): ProfileDao = db.profileDao()
}
