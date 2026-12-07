package com.example.grouplife11

data class User(
    val id: String = "",
    var name: String = "",
    val address: String = "",
    var email: String = "",
    val nickname: String = "",
    val bio: String = "",
    val rsvpYes: MutableList<String> = mutableListOf(),
    val rsvpNo: MutableList<String> = mutableListOf()
) {
    fun RsvpYesFor(event: String) {
        rsvpYes.add(event)
    }
    fun RsvpNoFor(event: String) {
        rsvpNo.add(event)
    }

}

