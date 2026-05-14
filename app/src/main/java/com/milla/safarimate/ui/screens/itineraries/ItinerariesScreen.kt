package com.milla.safarimate.ui.screens.itineraries

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun ItinerariesScreen(
    name: String,
    navController: NavController
) {

    val itineraries = when (name) {

        "Diani Beach" -> listOf(
            Triple("Relaxation Getaway", "3 Days", "Beach relaxation and snorkeling"),
            Triple("Luxury Beach Stay", "5 Days", "Resorts and ocean views")
        )

        "Maasai Mara" -> listOf(
            Triple("Safari Adventure", "3 Days", "Game drives and wildlife"),
            Triple("Migration Experience", "5 Days", "Witness the Great Migration")
        )

        "Mount Kenya" -> listOf(
            Triple("Beginner Hike", "3 Days", "Easy trekking routes"),
            Triple("Summit Challenge", "5 Days", "Advanced mountain climbing")
        )

        else -> listOf(
            Triple("City Explorer", "2 Days", "Explore Nairobi highlights")
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F3))
            .padding(16.dp)
    ) {

        // 🧭 Title
        Text(
            text = "$name Itineraries",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(itineraries) { itinerary ->

                Card(
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate(
                                "itinerary_details/${itinerary.first.replace(" ", "_")}/$name"
                            )
                        }
                ){

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = itinerary.first,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = itinerary.second,
                            color = Color(0xFFD4A373)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = itinerary.third,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(16.dp))


                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ItinerariesScreenPreview(){
    ItinerariesScreen(
        name = "Diani Beach",
        navController = rememberNavController()
    )
}
