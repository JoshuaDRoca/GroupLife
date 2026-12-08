package com.example.grouplife11.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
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
fun DetailScreen (
    title: String,
    navController: NavHostController
) {

    val events = remember { mutableStateListOf<Event>() }
    var detailEvent = Event()
    LaunchedEffect(Unit) {
        FirebaseDB.getEvents {
            events.clear()
            events.addAll(it)
        }
    }
    for (e in events) {
        if (e.title == title) {
            // Initializing the event which will be detailed in the page.
            detailEvent = e
        }
    }

    // taken from home screen
    val firebaseUser = Firebase.auth.currentUser
    val context = LocalContext.current // Need this for making a toast :)
    var homeUser = User()
    val email : String?
    // initializing name and email based on existence of user
    if (firebaseUser != null) {
        email = firebaseUser.email
    } else {
        email = ""
    }

    val userList = remember { mutableStateListOf<User>() }
    LaunchedEffect(Unit) {
        FirebaseDB.getUsers {
            userList.clear()
            userList.addAll(it)
        }
    }
    for ( user in userList ) {
        if (user.email == email) {
            homeUser = user
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Event Details")},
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
                .padding(padding)
                .fillMaxSize()
                .background((Color.White))
        ) {
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Changing this into two columns for more space!
                Column {
                    Text(text = "Title:")
                }
                Spacer(Modifier.padding(8.dp))
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = detailEvent.title)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Changing this into two columns for more space!
                Column {
                    Text(text = "Host:")
                }
                Spacer(Modifier.padding(8.dp))
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = detailEvent.host)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Changing this into two columns for more space!
                Column {
                    Text(text = "Location:")
                }
                Spacer(Modifier.padding(8.dp))
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = detailEvent.location)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Changing this into two columns for more space!
                Column {
                    Text(text = "Start Time:")
                }
                Spacer(Modifier.padding(8.dp))
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = detailEvent.startTime)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Changing this into two columns for more space!
                Column {
                    Text(text = "Description:")
                }
                Spacer(Modifier.padding(8.dp))
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text = detailEvent.description)
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("RSVP:")
            }
            Spacer(Modifier.height(4.dp))
            Row(
                Modifier.fillMaxWidth().padding(4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        homeUser.rsvpYesFor(detailEvent.title)
                        Toast.makeText(context, "RSVP Successful", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    },
                    enabled = !(homeUser.rsvpYes.contains(detailEvent.title)
                            || homeUser.rsvpNo.contains(detailEvent.title)),
                    colors = ButtonColors(
                        Color.Green,
                        contentColor = Color.White,
                        disabledContainerColor = Color.DarkGray,
                        disabledContentColor = Color.White
                    )
                ) {
                    Text("YES")
                }
                Spacer(Modifier.width(4.dp))
                Button(
                    onClick = {
                        homeUser.rsvpNoFor(detailEvent.title)
                        Toast.makeText(context, "RSVP Successful", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    },
                    enabled = !(homeUser.rsvpNo.contains(detailEvent.title)
                            || homeUser.rsvpYes.contains(detailEvent.title)),
                    colors = ButtonColors(
                        Color.Red,
                        contentColor = Color.White,
                        disabledContainerColor = Color.DarkGray,
                        disabledContentColor = Color.White
                    )
                ) {
                    Text("NO")
                }
            }
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = {
                navController.navigate(Screens.HomeScreen.name) {
                    popUpTo(Screens.DetailScreen.name) { inclusive = true }
                }
            }) {
                Text("Back to Home Screen.")
            }
        }
    }
}
