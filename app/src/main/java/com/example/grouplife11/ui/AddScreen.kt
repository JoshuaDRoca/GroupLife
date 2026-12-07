package com.example.grouplife11.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.grouplife11.Event
import com.example.grouplife11.FirebaseDB
import com.example.grouplife11.R.drawable
import com.example.grouplife11.Screens
import com.example.grouplife11.User
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddScreen (
    navController: NavHostController
) {
    //creating variables for event
    var title by remember { mutableStateOf("")}
    var host by remember { mutableStateOf("")}
    var location by remember { mutableStateOf("")}
    var startTime by remember { mutableStateOf("")}
    var description by remember { mutableStateOf("")}
    val context = LocalContext.current

    //creating variables to bring in User data for event
    val userList = remember { mutableStateListOf<User>() }
    val user = Firebase.auth.currentUser
    var name : String = ""
    var email : String?
    var address: String = ""

    if (user != null){
        email = user.email
    }else
        email = ""

    LaunchedEffect(Unit) {
        FirebaseDB.getUsers {
            userList.clear()
            userList.addAll(it)
        }
    }

    for ( user in userList ) {
        if (user.email == email) {
            name = user.name
            address = user.address
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Event")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                ),
                navigationIcon = {TextButton(
                    onClick = {navController.navigate(Screens.ProfileScreen.name)},
                    Modifier.width(60.dp).height(50.dp)
                ) {
                    Image(
                        painter = painterResource(id = drawable.account),
                        contentDescription = "profile button",
                        contentScale = ContentScale.FillBounds
                    )
                }}
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = {title = it},
                label = {Text("Event Title")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = {Text("My Event")}
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = host,
                onValueChange = {host = it},
                label = {Text("Event Host")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = {Text(name)}
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = location,
                onValueChange = {location = it},
                label = {Text("Event Location")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = {Text(address)}
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = startTime,
                onValueChange = {startTime = it},
                label = {Text("Event Start Time")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = {Text("10:00am")}
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = description,
                onValueChange = {description = it},
                label = {Text("Event Description")},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = {Text("${name.trim()}'s event")}
            )

            Spacer(Modifier.height(16.dp))

            Button(onClick = {
                FirebaseDB.addEvent(Event("", title, host, location, startTime, description))
                navController.popBackStack()
                Toast.makeText(context, "Event Saved", Toast.LENGTH_SHORT).show()
            }, modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }

            Spacer(Modifier.height(16.dp))

            TextButton(onClick = {
                navController.navigate(Screens.HomeScreen.name) {
                    popUpTo(Screens.AddScreen.name) { inclusive = true }
                }
            }) {
                Text("Back to Home Screen.")
            }

        }
    }
}