package com.example.softwarelab.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.softwarelab.R

val FarmerOrange = Color(0xFFDF7C64)
val FarmerYellow = Color(0xFFF3C67C) // For selected time slots
val FarmerGray = Color(0xFFEEEEEE)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color.Gray) },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = FarmerGray,
            unfocusedContainerColor = FarmerGray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = FarmerOrange),
        shape = RoundedCornerShape(25.dp)
    ) { Text(text = text, color = Color.White, fontWeight = FontWeight.Bold) }
}

@Composable
fun SocialLoginRow() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        SocialButton(iconRes = R.drawable.ic_google, contentDescription = "Google")
        SocialButton(iconRes = R.drawable.ic_apple, contentDescription = "Apple")
        SocialButton(iconRes = R.drawable.ic_facebook, contentDescription = "Facebook")
    }
}

// FIXED: Now expects an iconRes (Image) instead of Text
@Composable
fun SocialButton(iconRes: Int, contentDescription: String) {
    OutlinedButton(
        onClick = { /* TODO: Social Login */ },
        modifier = Modifier.size(96.dp, 50.dp), // Updated to wider pill shape
        shape = RoundedCornerShape(25.dp),
        border = BorderStroke(1.dp, FarmerGray),
        contentPadding = PaddingValues(0.dp) // Removes default padding so image fits
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = contentDescription,
            modifier = Modifier.size(30.dp) // Locks icon to exactly 30x30
        )
    }
}