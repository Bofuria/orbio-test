package com.example.testpockemonapp.ui.screens

sealed class MainUIAction {
    data class Scroll(val currentQuery: String = ""): MainUIAction()
}
