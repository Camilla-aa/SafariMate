package com.milla.safarimate.ui.screens.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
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
import com.milla.safarimate.viewmodel.SavedViewModel

@Composable
fun ItineraryDetailsScreen(
    title: String,
    destination: String,
    navController: NavController,
    savedViewModel: SavedViewModel   // ✅ ADD THIS
){

    // 🎯 Select image based on destination
    val imageRes = when (destination) {
        "Diani Beach" -> R.drawable.diani
        "Maasai Mara" -> R.drawable.mara
        "Mount Kenya" -> R.drawable.mountkenya
        else -> R.drawable.nairobi
    }

    // 📅 Day-by-day plans
    val days = when (destination) {

        "Diani Beach" -> listOf(
            "Day 1: Arrival & Beach Relaxation",
            "Day 2: Snorkeling and Water Sports",
            "Day 3: Dolphin Tour & Departure"
        )

        "Maasai Mara" -> listOf(
            "Day 1: Travel to Mara & Evening Game Drive",
            "Day 2: Full Day Safari Experience",
            "Day 3: Maasai Village Visit & Departure"
        )

        "Mount Kenya" -> listOf(
            "Day 1: Start Trek & Camp Setup",
            "Day 2: Summit Attempt",
            "Day 3: Descent & Departure"
        )

        else -> listOf(
            "Day 1: City Tour",
            "Day 2: Cultural Experience"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F3))
    ) {

        // 🖼 IMAGE HEADER
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        )

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // 🧭 TITLE
            Text(
                text = title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            // 📍 Destination
            Text(
                text = destination,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ⭐ Rating
            Text(
                text = "⭐ 4.8 (120 reviews)",
                color = Color(0xFFD4A373)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 📅 Section Title
            Text(
                text = "Itinerary Plan",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 📜 Day-by-day list
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {

                items(days) { day ->

                    Card(
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = day,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔘 BUTTONS
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // ❤️ SAVE
                Button(
                    onClick = {
                        savedViewModel.save(title, destination)
                        navController.navigate("saved")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD4A373)
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Save")
                }


            }
        }
    }

}
@Preview(showBackground = true)
@Composable
fun ItineraryDetailsScreenPreview(){

    val fakeViewModel = SavedViewModel()

    ItineraryDetailsScreen(
        title = "Safari Adventure",
        destination = "Maasai Mara",
        navController = rememberNavController(),
        savedViewModel = fakeViewModel
    )
}
