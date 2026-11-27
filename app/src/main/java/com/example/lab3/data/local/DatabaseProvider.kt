package com.example.lab3.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

object DatabaseProvider {

    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "recipes_database"
            )
                .addCallback(object : RoomDatabase.Callback() {

                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)

                        CoroutineScope(
                            SupervisorJob() + Dispatchers.IO
                        ).launch {

                            getDatabaseDao().insertInitialRecipes(
                                listOf(
                                    RecipeEntity(
                                        id = 1,
                                        name = "Паста Карбонара",
                                        ingredients = "Спагеті, бекон, яйця, пармезан, перець",
                                        instructions = "1. Відварити спагеті.\n2. Обсмажити бекон.\n3. Змішати яйця з сиром.\n4. Поєднати всі інгредієнти.",
                                        cookingTime = 25,
                                        difficulty = "Середньо"
                                    ),
                                    RecipeEntity(
                                        id = 2,
                                        name = "Омлет",
                                        ingredients = "Яйця, молоко, сіль, масло",
                                        instructions = "1. Збити яйця з молоком.\n2. Додати сіль.\n3. Розігріти сковорідку.\n4. Посмажити омлет до готовності.",
                                        cookingTime = 10,
                                        difficulty = "Легко"
                                    ),
                                    RecipeEntity(
                                        id = 3,
                                        name = "Шоколадний кекс",
                                        ingredients = "Борошно, цукор, яйця, какао, молоко, масло",
                                        instructions = "1. Змішати сухі інгредієнти.\n2. Додати яйця, молоко та масло.\n3. Перемішати тісто.\n4. Випікати 30 хвилин.",
                                        cookingTime = 40,
                                        difficulty = "Складно"
                                    )
                                )
                            )
                        }
                    }
                })
                .build()

            INSTANCE = instance
            instance
        }
    }

    private fun getDatabaseDao(): RecipeDao {
        return INSTANCE!!.recipeDao()
    }
}

