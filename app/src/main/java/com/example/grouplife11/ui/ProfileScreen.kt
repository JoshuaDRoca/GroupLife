package com.example.grouplife11.ui

import android.net.Uri
import android.print.PrintAttributes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.example.grouplife11.Event
import com.example.grouplife11.FirebaseDB
import com.example.grouplife11.R.drawable
import com.example.grouplife11.Screens
import com.example.grouplife11.User
import com.google.android.play.integrity.internal.b
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen (
    navController : NavHostController
) {
    // taken from Firebase docs
    val firebaseUser = Firebase.auth.currentUser
    var profileUser = User()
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
            profileUser = user
        }
    }


    // profile image not working...
    // hoped it would pull from Google sign in, but I think there's a disconnect.
    val profileImage = ImageRequest.Builder(LocalContext.current)
        .data(firebaseUser?.photoUrl).build()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                ),
                actions = {
                    TextButton(
                        onClick = {navController.navigate(Screens.EditProfileScreen.name)},
                        Modifier.width(60.dp).height(50.dp)
                    ) {
                        Image(
                            painter = painterResource(id = drawable.edit),
                            contentDescription = "edit button",
                            contentScale = ContentScale.FillBounds
                        )
                    }
                }
            )

        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color.White)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                //This profile image is not showing up
                AsyncImage(
                    model = profileImage,
                    contentDescription = "Profile Picture"
                )

            }
            Spacer(Modifier.height(8.dp))
            Row(
                Modifier.fillMaxWidth().padding(5.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Changing this into two columns for more space!
                Column (
                    verticalArrangement = Arrangement.Center
                ){
                    Text(text = "Name:")
                    Spacer(Modifier.height(4.dp))
                    Text(text = "Email:")
                    Spacer(Modifier.height(4.dp))
                    Text(text = "Address:")
                    Spacer(Modifier.height(4.dp))
                    Text(text = "Nickname:")
                    Spacer(Modifier.height(4.dp))
                    Text(text = "Biography:")
                }
                Spacer(Modifier.padding(8.dp))
                Column (
                    verticalArrangement = Arrangement.Center
                ){
                    Text(text = profileUser.name)
                    Spacer(Modifier.height(4.dp))
                    Text(text = profileUser.email)
                    Spacer(Modifier.height(4.dp))
                    Text(text = profileUser.address)
                    Spacer(Modifier.height(4.dp))
                    Text(text = profileUser.nickname)
                    Spacer(Modifier.height(4.dp))
                    Text(text = profileUser.bio)
                }
            }

            Spacer(Modifier.height(8.dp))

            TextButton(onClick = {
                navController.navigate(Screens.HomeScreen.name) {
                    popUpTo(Screens.ProfileScreen.name) { inclusive = true }
                }
            }) {
                Text("Back to Home Screen.")
            }
        }
    }
}

