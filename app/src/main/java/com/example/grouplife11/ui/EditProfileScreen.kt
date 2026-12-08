package com.example.grouplife11.ui

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.grouplife11.Event
import com.example.grouplife11.FirebaseDB
import com.example.grouplife11.User
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@SuppressLint("MutableCollectionMutableState")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen (
    navController: NavHostController
) {
    val context = LocalContext.current
    val user = Firebase.auth.currentUser
    var updateUser = User()
    var name by remember { mutableStateOf("") }
    var email: String?
    var address by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }

    if (user != null){
        email = user.email
    }else
        email = ""

    val userList = remember { mutableStateListOf<User>() }
    LaunchedEffect(Unit) {
        FirebaseDB.getUsers {
            userList.clear()
            userList.addAll(it)
        }
    }
    for ( user in userList ) {
        if (user.email == email) {
            updateUser = user
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Profile") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Text(text = "Email Address: $email")
            OutlinedTextField(
                value = name,
                onValueChange = {name = it},
                label = {Text("Enter your name.")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                placeholder = {Text(updateUser.name)}
            )
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = address,
                onValueChange = {address = it},
                label = {Text("Enter your address.")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                placeholder = {Text(updateUser.address)}
            )
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = nickname,
                onValueChange = {nickname = it},
                label = {Text("Enter your nickname.")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                placeholder = {Text(updateUser.nickname)}
            )
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = bio,
                onValueChange = {bio = it},
                label = {Text("Enter your biography.")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                placeholder = {Text(updateUser.bio)}
            )

            Spacer(Modifier.height(8.dp))

            TextButton(onClick = {
                navController.popBackStack()
            }) {
                Text(text = "Back")
            }

            Spacer(Modifier.height(4.dp))

            Button(onClick = {
                FirebaseDB.updateUser(User(updateUser.id, name, address, email!!, nickname, bio, updateUser.rsvpYes, updateUser.rsvpNo))
                navController.popBackStack()
                Toast.makeText(context, "Profile Saved", Toast.LENGTH_SHORT).show()
            }, modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }

        }

    }
}