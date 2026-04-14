package com.example.softwarelab.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.softwarelab.viewmodel.AuthViewModel
import kotlinx.coroutines.launch
import com.example.softwarelab.R
@Composable
fun OnboardingScreen(navController: NavController) {
    // 1. Data Model for your 3 screens
    data class OnboardingPage(
        val imageRes: Int,
        val title: String,
        val description: String,
        val buttonText: String,
        val backgroundColor: Color
    )

    // The data matching your screenshots
    val pages = listOf(
        OnboardingPage(
            imageRes = R.drawable.onboarding1, // REPLACE WITH: R.drawable.onboarding1
            title = "Quality",
            description = "Sell your farm fresh products directly to consumers, cutting out the middleman and reducing emissions of the global supply chain.",
            buttonText = "Join the movement!",
            backgroundColor = Color(0xFF5CAE5C) // Green
        ),
        OnboardingPage(
            imageRes = R.drawable.onboarding2, // REPLACE WITH: R.drawable.onboarding2
            title = "Convenient",
            description = "Our team of delivery drivers will make sure your orders are picked up on time and exactly to your customers' doors.",
            buttonText = "Join the movement!",
            backgroundColor = Color(0xFFD5715B) // Orange/Red from SS2
        ),
        OnboardingPage(
            imageRes = R.drawable.onboarding3, // REPLACE WITH: R.drawable.onboarding3
            title = "Local",
            description = "We love the earth and know you do too! Join us in reducing our local carbon footprint one order at a time.",
            buttonText = "Join the movement!",
            backgroundColor = Color(0xFFF3C67C) // Yellow from SS3
        )
    )

    // 2. State to track the current page and handle animations
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val coroutineScope = rememberCoroutineScope()


    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { position ->
        // This block draws the UI for whatever page is currently active
        val currentPageData = pages[position]

        Column(modifier = Modifier.fillMaxSize()) {

            // TOP HALF: Background Image Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(currentPageData.backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                // Background Illustration
                Image(
                    painter = painterResource(id = currentPageData.imageRes),
                    contentDescription = "Onboarding Illustration",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit // Adjusts image to fit the box beautifully
                )
            }

            // BOTTOM HALF: White Text Area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                    )
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = currentPageData.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = currentPageData.description,
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(32.dp))

                // THE 3 DOT INDICATOR (Synced to Pager)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(pages.size) { iteration ->
                        val color = if (pagerState.currentPage == iteration) Color.Black else Color.LightGray
                        val width = if (pagerState.currentPage == iteration) 24.dp else 8.dp // Active dot is wider

                        Box(
                            modifier = Modifier
                                .height(8.dp)
                                .width(width)
                                .background(color, RoundedCornerShape(50))
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // DYNAMIC BUTTON LOGIC
                Button(
                    onClick = {
                        if (pagerState.currentPage < pages.size - 1) {
                            // Slide to next screen
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        } else {
                            // On last screen, go to login!
                            navController.navigate("login")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = currentPageData.backgroundColor),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text(currentPageData.buttonText)
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Login",
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable { navController.navigate("login") }
                )
            }
        }
    }
}

@Composable
fun LoginScreen(navController: NavController, viewModel: AuthViewModel) {
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val apiMessage by viewModel.apiMessage.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("FarmerEats", fontSize = 16.sp, modifier = Modifier.padding(top = 16.dp))
        Spacer(modifier = Modifier.height(40.dp))
        Text("Welcome back!", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Row {
            Text("New here? ", color = Color.Gray)
            Text("Create account", color = FarmerOrange, modifier = Modifier.clickable { navController.navigate("signup_1") })
        }
        Spacer(modifier = Modifier.height(32.dp))

        CustomTextField(email, { viewModel.email.value = it }, "Email Address", leadingIcon = { Icon(Icons.Default.Email, "Email") })
        CustomTextField(
            password, { viewModel.password.value = it }, "Password",
            leadingIcon = { Icon(Icons.Default.Lock, "Password") },
            trailingIcon = { Text("Forgot?", color = FarmerOrange, modifier = Modifier.padding(end = 16.dp)) }
        )

        if (apiMessage.isNotEmpty()) Text(apiMessage, color = Color.Red, modifier = Modifier.padding(vertical = 8.dp))
        Spacer(modifier = Modifier.height(24.dp))

        if (isLoading) CircularProgressIndicator(color = FarmerOrange)
        else PrimaryButton("Login", onClick = { viewModel.loginUser { navController.navigate("success_screen") } })

        Spacer(modifier = Modifier.height(24.dp))
        Text("or login with", color = Color.Gray, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        SocialLoginRow()
    }
}

@Composable
fun SignupStep1Screen(navController: NavController, viewModel: AuthViewModel) {
    val fullName by viewModel.fullName.collectAsState()
    val email by viewModel.email.collectAsState()
    val phone by viewModel.phone.collectAsState()
    val password by viewModel.password.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("FarmerEats", fontSize = 16.sp)
        Text("Signup 1 of 4", color = Color.Gray, modifier = Modifier.padding(top = 16.dp))
        Text("Welcome!", fontSize = 32.sp, fontWeight = FontWeight.Bold)

        SocialLoginRow()
        Text("or signup with", color = Color.Gray, modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), textAlign = TextAlign.Center)

        CustomTextField(fullName, { viewModel.fullName.value = it }, "Full Name", leadingIcon = { Icon(Icons.Default.Person, "") })
        CustomTextField(email, { viewModel.email.value = it }, "Email Address", leadingIcon = { Icon(Icons.Default.Email, "") })
        CustomTextField(phone, { viewModel.phone.value = it }, "Phone Number", leadingIcon = { Icon(Icons.Default.Phone, "") })
        CustomTextField(password, { viewModel.password.value = it }, "Password", leadingIcon = { Icon(Icons.Default.Lock, "") })

        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Login", textDecoration = TextDecoration.Underline, modifier = Modifier.clickable { navController.navigate("login") })
            PrimaryButton("Continue", onClick = { navController.navigate("signup_2") }, modifier = Modifier.width(200.dp))
        }
    }
}

@Composable
fun SignupStep2Screen(navController: NavController, viewModel: AuthViewModel) {
    val businessName by viewModel.businessName.collectAsState()
    val informalName by viewModel.informalName.collectAsState()
    val address by viewModel.address.collectAsState()
    val city by viewModel.city.collectAsState()
    val state by viewModel.state.collectAsState()
    val zipCode by viewModel.zipCode.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("FarmerEats", fontSize = 16.sp)
        Text("Signup 2 of 4", color = Color.Gray, modifier = Modifier.padding(top = 16.dp))
        Text("Farm Info", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        CustomTextField(businessName, { viewModel.businessName.value = it }, "Business Name", leadingIcon = { Icon(Icons.Default.ShoppingCart, "") })
        CustomTextField(informalName, { viewModel.informalName.value = it }, "Informal Name", leadingIcon = { Icon(Icons.Default.Face, "") })
        CustomTextField(address, { viewModel.address.value = it }, "Street Address", leadingIcon = { Icon(Icons.Default.Home, "") })
        CustomTextField(city, { viewModel.city.value = it }, "City", leadingIcon = { Icon(Icons.Default.LocationOn, "") })

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.weight(1f)) { CustomTextField(state, { viewModel.state.value = it }, "State", trailingIcon = { Icon(Icons.Default.ArrowDropDown, "") }) }
            Box(modifier = Modifier.weight(1f)) { CustomTextField(zipCode, { viewModel.zipCode.value = it }, "Enter Zipcode") }
        }

        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "") }
            PrimaryButton("Continue", onClick = { navController.navigate("signup_3") }, modifier = Modifier.width(200.dp))
        }
    }
}

@Composable
fun SignupStep3Screen(navController: NavController, viewModel: AuthViewModel) {
    val fileName by viewModel.fileName.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("FarmerEats", fontSize = 16.sp)
        Text("Signup 3 of 4", color = Color.Gray, modifier = Modifier.padding(top = 16.dp))
        Text("Verification", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text("Attached proof of Department of Agriculture registrations i.e. Florida Fresh, USDA Approved, USDA Organic", color = Color.Gray, modifier = Modifier.padding(vertical = 16.dp))

        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Attach proof of registration")
            IconButton(onClick = { viewModel.fileName.value = "usda_registration.pdf" }, modifier = Modifier.background(FarmerOrange, RoundedCornerShape(50))) {
                Icon(Icons.Default.AccountBox, "Camera", tint = Color.White) // Placeholder for Camera Icon
            }
        }
        if (fileName.isNotEmpty()) {
            Row(modifier = Modifier.fillMaxWidth().background(FarmerGray, RoundedCornerShape(8.dp)).padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(fileName, textDecoration = TextDecoration.Underline)
                IconButton(onClick = { viewModel.fileName.value = "" }) { Icon(Icons.Default.Close, "") }
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "") }
            PrimaryButton("Continue", onClick = { navController.navigate("signup_4") }, modifier = Modifier.width(200.dp))
        }
    }
}

@Composable
fun SignupStep4Screen(navController: NavController, viewModel: AuthViewModel) {
    val isLoading by viewModel.isLoading.collectAsState()
    val businessHours by viewModel.businessHours.collectAsState()
    val apiMessage by viewModel.apiMessage.collectAsState() // Added API message state

    // State to track which day the user is currently viewing/editing
    var selectedDay by remember { mutableStateOf("mon") }

    val daysOfWeek = listOf("mon" to "M", "tue" to "T", "wed" to "W", "thu" to "Th", "fri" to "F", "sat" to "S", "sun" to "Su")
    val allSlots = listOf("8:00am - 10:00am", "10:00am - 1:00pm", "1:00pm - 4:00pm", "4:00pm - 7:00pm", "7:00pm - 10:00pm")

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("FarmerEats", fontSize = 16.sp)
        Text("Signup 4 of 4", color = Color.Gray, modifier = Modifier.padding(top = 16.dp))
        Text("Business Hours", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text("Choose the hours your farm is open for pickups. This will allow customers to order deliveries.", color = Color.Gray, modifier = Modifier.padding(vertical = 16.dp))

        // Day Selector Row
        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            daysOfWeek.forEach { (apiDay, label) ->
                val isSelected = selectedDay == apiDay
                val hasData = businessHours[apiDay]?.isNotEmpty() == true

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = if (isSelected) FarmerOrange else if (hasData) FarmerGray else Color.Transparent,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { selectedDay = apiDay },
                    contentAlignment = Alignment.Center
                ) {
                    Text(label, color = if (isSelected) Color.White else Color.Black)
                }
            }
        }

        // Time Slot Grid
        val selectedSlotsForDay = businessHours[selectedDay] ?: emptyList()

        allSlots.chunked(2).forEach { rowItems ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowItems.forEach { slot ->
                    val isSlotSelected = selectedSlotsForDay.contains(slot)
                    Button(
                        onClick = { viewModel.toggleTimeSlot(selectedDay, slot) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSlotSelected) FarmerYellow else FarmerGray,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).padding(vertical = 4.dp)
                    ) { Text(slot, fontSize = 12.sp) }
                }
                if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f)) // Fill empty space if odd number
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // --- ADDED ERROR DISPLAY ---
        if (apiMessage.isNotEmpty()) {
            Text(
                text = apiMessage,
                color = Color.Red,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                textAlign = TextAlign.Center
            )
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "") }
            if (isLoading) CircularProgressIndicator(color = FarmerOrange)
            else PrimaryButton("Signup", onClick = { viewModel.submitRegistration { navController.navigate("success_screen") } }, modifier = Modifier.width(200.dp))
        }
    }
}

@Composable
fun SuccessScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "✅", fontSize = 100.sp, modifier = Modifier.padding(bottom = 32.dp))
        Text("You're all done!", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Hang tight! We are currently reviewing your account and will follow up with you in 2-3 business days.", color = Color.Gray, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(modifier = Modifier.weight(1f))
        PrimaryButton("Got it!", onClick = { navController.navigate("login") { popUpTo("success_screen") { inclusive = true } } })
    }
}