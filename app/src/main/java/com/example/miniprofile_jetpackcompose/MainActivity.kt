package com.example.miniprofile_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.tooling.preview.Preview
import com.example.miniprofile_jetpackcompose.ui.theme.MiniProfile_JetpackComposeTheme


// Colors definition
val navyBlue = Color(0xFF3D548E)
val beige= Color(0xFFF6F2E7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiniProfile_JetpackComposeTheme {
                MainNavigationScreen()
            }
        }
    }
}


// Data Class to hold value of profile items
data class ProfileItem(
    val title: String,
    val value: String
)

// Fragment Transactions
@Composable
fun MainNavigationScreen() {
    // State to track if we are viewing the main profile or a fragment detail
    var selectedItem by remember { mutableStateOf<ProfileItem?>(null) }

    Scaffold(
        bottomBar = {
            if (selectedItem == null) {
                BottomNavigationBar(onItemSelect = { selectedItem = it })
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            if (selectedItem == null) {
                // Show the profile content. Updating selectedItem state, triggers recomposition
                ProfileContent(onItemClick = { selectedItem = it}) // "it" is the selected Profile item from the list. assigning it to the selectedItem
            } else {
                // If selectedItem has value show the detail screen(Fragment replacement)
                ProfileDetailScreen(
                    item = selectedItem!!,
                    onBack = { selectedItem = null } // Clicking back sets it to null
                )
            }
        }
    } // paddingValues provided by Scaffold
}

// MAIN PROFILE CONTENT (activity_main.xml replacement)
@Composable
fun ProfileContent(onItemClick: (ProfileItem) -> Unit) {
    val profileItems = listOf(
        ProfileItem(
            stringResource(R.string.birthday_text),
            stringResource(R.string.birthday_value)
        ),
        ProfileItem(
            stringResource(R.string.address_text),
            stringResource(R.string.address_value)
        ),
        ProfileItem(
            stringResource(R.string.degree_text),
            stringResource(R.string.degree_value)
        ),
        ProfileItem(
            stringResource(R.string.yis_text),
            stringResource(R.string.yis_value)
        ),
        ProfileItem(
            stringResource(R.string.skills_text),
            stringResource(R.string.skills_value)
        )
    )

    // Column replaces linear layout
    Column(modifier = Modifier.fillMaxSize()){
        // App Title
        Text(
            text = stringResource(R.string.app_title),
            color = navyBlue,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 30.dp, start = 12.dp) // Replaces layout_marginTop
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Box: Replaces FrameLayout. Used to stack the Image on top of the Blue backgroun
        // Profile Image Section
        Box(contentAlignment = Alignment.TopCenter,modifier = Modifier.fillMaxWidth()) {
            // Blue Background Block
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(206.dp)
                    .padding(top = 60.dp)
                    .background(navyBlue)
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Profile Image
                Image(
                    painter = painterResource(R.drawable.sgpic), // Replaces android:src
                    contentDescription = stringResource(R.string.profile_img),
                    modifier = Modifier
                        .size(120.dp) // Replaces layout width/height
                        .clip(CircleShape) // Replaces the "ShapeableImageView" circle style
                        .border(2.dp, Color.White, CircleShape), // Adds a white border
                    contentScale = ContentScale.Crop // Replaces scaleType="centerCrop"
                )

                // Name, Email, Skills
                Text(
                    stringResource((R.string.profile_name)),
                    color = beige,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    stringResource(R.string.profile_email),
                    color = beige,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Text(
                    stringResource(R.string.profile_skills),
                    color = beige,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        // Start of Basic Information Section
        Text(
            stringResource(R.string.basic_info),
            fontWeight = FontWeight.Bold,
            color = navyBlue,
            modifier = Modifier.padding(16.dp)
        )

        // List items (Replaces RecyclerView)
        LazyColumn(modifier = Modifier.weight(1f)) {
            // For every single entry in the list, Compose runs the code inside the brackets
            items(profileItems) { item ->
                ProfileRowItem(item, onItemClick) // Draw the row. item = the data to show, onItemClick = tells the brain to redirect the user when they tap the row
            }
        }

        // Logout Button
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = navyBlue),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 20.dp)
        ) {
            Text(stringResource(R.string.btn_logout_text))
        }
    }
}

// LIST ITEM (Replaces item_basic_info.xml, ViewHolder, and Adapter)
@Composable
fun ProfileRowItem(item: ProfileItem, onItemClick: (ProfileItem) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(item) } // Replaces setInClickListener
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween, // Pushes Text to left, Icon to right
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = item.title,
                fontSize = 18.sp,
                color = navyBlue
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_right),
                contentDescription = null,
                tint = navyBlue,
                modifier = Modifier.size(20.dp)
            )
        }
        // Replaces the 1dp <View> used as a separator in xml
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp), color = Color.LightGray)
    }
}

// DETAIL SCREEN (Replaces fragment_profile_info.xml and ProfileFragment.ky)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileDetailScreen(item: ProfileItem, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Blue header
        TopAppBar(
            title = { Text(item.title, color = beige) },
            navigationIcon = {
                // A button wrapper specifically  for Icons
                IconButton(onClick = onBack) { // Clicking calls 'selectedItem = null' in parent
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back),
                        contentDescription = stringResource(R.string.arrow_back),
                        tint = beige,
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = navyBlue)
        )

        // Box with Center alignment: Replaces the ConstraintLayout centering logic
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = item.value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// Bottom Navigation (Replaces bottom_nav_menu.xml
@Composable
fun BottomNavigationBar(onItemSelect: (ProfileItem) -> Unit) {
    NavigationBar(containerColor = Color.White) {
        val navItems = listOf(
            Triple(
                stringResource(R.string.nav_birthday_title),
                R.drawable.ic_birthday,
                stringResource(R.string.birthday_value)
            ), // Birthday
            Triple(
                stringResource(R.string.nav_address_title),
                R.drawable.ic_address,
                stringResource(R.string.address_value)
            ), // Address
            Triple(
                stringResource(R.string.nav_degree_title),
                R.drawable.ic_degree,
                stringResource(R.string.degree_value)
            ), // Degree
            Triple(
                stringResource(R.string.nav_yis_title),
                R.drawable.ic_yis,
                stringResource(R.string.yis_value)
            ), // Years in Service
            Triple(
                stringResource(R.string.nav_skills_title),
                R.drawable.ic_skills,
                stringResource(R.string.skills_value)
            ), // Skills
        )
        navItems.forEach { (title, iconRes, value) ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = title,
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = { Text(title, fontSize = 10.sp) },
                selected = false,
                onClick = {
                    onItemSelect(ProfileItem(title, value))
                }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfilePreview() {
    MiniProfile_JetpackComposeTheme {
        MainNavigationScreen()
    }
}

