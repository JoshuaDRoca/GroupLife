package com.example.grouplife11

import com.example.grouplife11.FirebaseDB.updateUser

data class User(
    var id: String = "",
    var name: String = "",
    val address: String = "",
    var email: String = "",
    val nickname: String = "",
    val bio: String = "",
    val rsvpYes: MutableList<String> = mutableListOf(),
    val rsvpNo: MutableList<String> = mutableListOf()
) {
    fun rsvpYesFor(event: String) {
        rsvpYes.add(event)
        updateUser(this)
    }
    fun rsvpNoFor(event: String) {
        rsvpNo.add(event)
        updateUser(this)
    }

    // Had to add this because of a weird JVM name declaration error...
    @JvmName("create_new_id")
    fun setId (id: String) {
        this.id = id
    }

}

