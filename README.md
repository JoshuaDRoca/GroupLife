# GroupLife 

Welcome to the front page of GroupLife, a social media app project where friends can connect over shared events! 

## What Can GroupLife Do? 

GroupLife can show you a list of events that you and your friends have created, and you can RSVP to let them know whether you'll be coming or not! 

## How Does GroupLife Work? 

GroupLife was built using the Kotlin programming language within Android Studio. It is also made possible for Google Firebase, the lightweight backend that allows for quick and easy persistent, virtual data handling. 

## How to Try GroupLife For Yourself 

To run GroupLife, you will need a few things: 
1) Android Studio installed on your machine. 
2) A Google account with a Firebase project (create one here: https://console.firebase.google.com/) 

Once you've done that, follow these steps: 
* Download the ZIP file for GroupLife and open it inside Android Studio. 
* Next, open your Firebase project and go to Settings > General on the left.
* In "Project Settings", scroll to the bottom to find "Your Apps".
* You should have no apps in your project, select the Android option.
* Here, create a package name (whatever you like) and register your app with your Firebase project.
* From there follow the Firebase directions by downloading the google-services.json config file and dropping it into your app-level root directory.
* Firebase will also direct you to add any SDKs into your build.gradle.kts (app-level) file, you can copy and paste the necessary dependencies for GroupLife from my "gradle_dependencies.txt" file in this repo.
* Once your Android Studio project has been added as an App inside your Firebase console, you will also have to set up your SHA-1 fingerprint.
* To do this, open Android Studio and click the Gradle tab on the right.
* Then, go to YourApp > Tasks > android > singingReport and open it.
* Copy the SHA1 string from the Run console at the bottom.
* Then, back in the Firebase console, in Settings > General at the bottom, scroll down to "Your apps" and click on "+ Add Fingerprint" to paste in your SHA1 string. 

Once you have done all these steps, you should be able to open GroupLife in Android Studio, allow Gradle to sync everything together, and run the completed app!
