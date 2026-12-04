package com.angga.agentictutorial

data class Todo(
    val title: String,
    val isCompleted: Boolean = false
)

fun main() {
    val todos = mutableListOf<Todo>()

    todos.add(Todo("Learn Kotlin"))
    todos.add(Todo("Learn AI Harness"))

    todos.forEach {
        println(it.title)
    }
}