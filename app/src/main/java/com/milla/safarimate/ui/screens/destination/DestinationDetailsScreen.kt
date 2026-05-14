package com.milla.safarimate.ui.screens.destination

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import com.milla.safarimate.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun DestinationDetailsScreen(
    name: String,
    navController: NavController
) {

    // 🧠 Destination Data
    val (image, title, rating, bestTime, famousFor) = when (name) {

        "Diani Beach" -> listOf(
            R.drawable.diani,
            "Diani Beach",
            "4.8 ⭐",
            "June – October",
            "White sand beaches, snorkeling, and relaxation"
        )

        "Maasai Mara" -> listOf(
            R.drawable.mara,
            "Maasai Mara",
            "4.9 ⭐",
            "July – October",
            "Wildlife safaris and the Great Migration"
        )

        "Mount Kenya" -> listOf(
            R.drawable.mountkenya,
            "Mount Kenya",
            "4.7 ⭐",
            "January – March, June – October",
            "Hiking, climbing, and scenic views"
        )

        else -> listOf(
            R.drawable.nairobi,
            "Nairobi",
            "4.5 ⭐",
            "All year round",
            "City life and Nairobi National Park"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F3))
    ) {

        // 🖼️ IMAGE
        Image(
            painter = painterResource(id = image as Int),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            // 📍 Title
            Text(
                text = title as String,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ⭐ Rating
            Text(
                text = rating as String,
                color = Color(0xFFD4A373),
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 📅 Best Time
            Text(
                text = "Best Time to Visit",
                fontWeight = FontWeight.SemiBold
            )

            Text(bestTime as String)

            Spacer(modifier = Modifier.height(16.dp))

            // 🌍 Famous For
            Text(
                text = "Famous For",
                fontWeight = FontWeight.SemiBold
            )

            Text(famousFor as String)

            Spacer(modifier = Modifier.height(24.dp))

            // 🔘 VIEW ITINERARIES BUTTON
            Button(
                onClick = {
                    navController.navigate("itineraries/$name")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD4A373)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Itineraries", color = Color.White)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ❤️ SAVE BUTTON
            Button(
                onClick = {
                    navController.navigate("saved")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }

    }
}
@Preview(showBackground = true)
@Composable
fun DestinationPreview() {
    DestinationDetailsScreen(
        name = "Diani Beach",
        navController = rememberNavController()
    )
}

