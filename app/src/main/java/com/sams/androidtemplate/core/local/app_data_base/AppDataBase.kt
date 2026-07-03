package com.sams.androidtemplate.core.local.app_data_base

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 *here you will add all your entities
 * **/
@Database(
    entities = [
//        Entities::class,
//        Entities::class,
    ], version = 1
)
@TypeConverters(
//    Converter::class,
//    Converter::class
)
abstract class AppDataBase : RoomDatabase() {
    /**
     *here you will add all your daos
     * **/

//    abstract fun entitiesDao(): entitiesDao
//    abstract fun entitiesDao(): entitiesDao


    companion object {
        private var INSTANCE: AppDataBase? = null

        val MIGRATION_1_2 = object : Migration(13, 14) {
            override fun migrate(database: SupportSQLiteDatabase) {

                database.execSQL(
                    """
                
                    """
                )
            }
        }

        /**
         * Change the name of the database to your needs
         */
        fun getDataBase(context: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {

                Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "NOME_DO_BANCO"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}