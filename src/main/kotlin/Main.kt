package ru.netology.pusher

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message
import java.io.FileInputStream

fun main() {

    val options = FirebaseOptions.builder()
        .setCredentials(GoogleCredentials.fromStream(FileInputStream("fcm.json")))
        .build()

    FirebaseApp.initializeApp(options)

    val likeMessage = Message.builder()
        .putData("action", "LIKE")
        .putData(
            "content", """{
        "userId": 1,
        "userName": "Neuromancer" ,
        "postId": 2,
        "postAuthor": "Netology"
        }
        """.trimIndent()
        )
        .setToken(token)
        .build()

    val newPostMessage = Message.builder()
        .putData("action", "NEW_POST")
        .putData(
            "content", """{
            "userId": 1,
            "userName": "Netology",
            "postId": 3,
            "postContent": "Какой-то длинный пост, настолько длинный, чтобы он был явно больше 2-х строчек. Даже если в нем не останется никакого смысла. Ну очень длинный пост. \n Даже с переносом на новую строку. Все ради BigStyleText"
        }
       """.trimIndent()
        ).setToken(token)
        .build()

//    FirebaseMessaging.getInstance().send(likeMessage)
    FirebaseMessaging.getInstance().send(newPostMessage)
}