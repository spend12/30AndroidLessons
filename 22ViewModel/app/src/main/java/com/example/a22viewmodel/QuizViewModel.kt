package com.example.a22viewmodel

import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel() {

    private var questions = listOf(
        Question(
            "Какой язык мы изучаем на этом курсе?",
            listOf("Java", "Kotlin", "Python", "C++"),
            1
        ),
        Question(
            "В каком файле описывают внешний вид экрана?",
            listOf("Kotlin-файл", "Gradle", "XML-макет", "Манифест"),
            2
        ),
        Question(
            "Что выведет 7 / 2 в Kotlin?",
            listOf("3.5", "3", "4", "Ошибка"),
            1
        ),
        Question(
            "Какой элемент показывает длинные списки?",
            listOf("ScrollView", "Spinner", "RecyclerView", "TextView"),
            2
        ),
        Question(
            "Что делает finish()?",
            listOf("Закрывает экран", "Удаляет приложение", "Сохраняет данные", "Перезапускает экран"),
            0
        ),
        // ★ Три новых вопроса
        Question(
            "Что такое ViewModel?",
            listOf(
                "Класс для хранения данных экрана",
                "Макет экрана",
                "Файл манифеста",
                "База данных"
            ),
            0
        ),
        Question(
            "Какой метод вызывается при создании Activity?",
            listOf("onStart", "onCreate", "onResume", "onDestroy"),
            1
        ),
        Question(
            "Что делает binding?",
            listOf(
                "Связывает код и элементы макета",
                "Запускает приложение",
                "Хранит настройки",
                "Создаёт базу данных"
            ),
            0
        )
    )

    init {
        shuffleQuestions()
    }

    var currentIndex = 0
        private set
    var score = 0
        private set
    var answered = false
        private set
    var lastAnswerCorrect = false
        private set

    val totalQuestions: Int
        get() = questions.size

    val isFinished: Boolean
        get() = currentIndex >= questions.size

    fun currentQuestion(): Question = questions[currentIndex]

    fun answer(index: Int) {
        if (answered) return
        answered = true
        lastAnswerCorrect = index == currentQuestion().correctIndex
        if (lastAnswerCorrect) score++
    }

    fun next() {
        currentIndex++
        answered = false
    }

    fun restart() {
        currentIndex = 0
        score = 0
        answered = false
        shuffleQuestions()
    }

    private fun shuffleQuestions() {
        questions = questions.shuffled()
    }
}