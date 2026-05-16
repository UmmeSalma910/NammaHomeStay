package com.example.nammahomestay

import android.os.Bundle
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.layout.ContentScale
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.firestore.FirebaseFirestore
import androidx.activity.ComponentActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.activity.compose.setContent
import android.app.DatePickerDialog
import java.util.Calendar
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.clickable
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.math.max
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Icon
import kotlinx.coroutines.launch
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
data class HostInfo(
    val homestayName: String = "",
    val price: String = "",
    val location: String = "",
    val phone: String = "",
    val email: String = ""
)
data class MenuItem(
    val category: String = "",
    val mealType: String = "",
    val itemName: String = "",
    val description: String = ""
)
data class SecretSpot(
    val spotName: String = "",
    val location: String = "",
    val spotType: String = "",
    val description: String = "",
    val imageUri: String = ""
)
data class TravelerInquiry(
    val travelerName: String = "",
    val phone: String = "",
    val travelerLocation: String = "",
    val destination: String = "",
    val checkInDate: String = "",
    val checkOutDate: String = "",
    val guests: String = "",
    val foodPreference: String = "",
    val message: String = "",
    val status: String = "Pending",
    val aiReply: String = ""
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaHomeStayApp()
        }
    }
}

@Composable
fun NammaHomeStayApp() {
    var screen by remember { mutableStateOf("role") }

    when (screen) {
        "role" -> RoleSelectionScreen(
            onHostClick = { screen = "host" },
            onTravelerClick = { screen = "traveler" }
        )

        "host" -> HostFlowScreen(
            onBack = { screen = "role" }
        )
        "traveler" -> TravelerDashboardScreen(
            onBack = { screen = "role" }
        )
    }
}

@Composable
fun RoleSelectionScreen(
    onHostClick: () -> Unit,
    onTravelerClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6F0))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.size(74.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF5B5D3F)),
                elevation = CardDefaults.cardElevation(10.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "⌂",
                        fontSize = 38.sp,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Namma\nHomeStay",
                fontSize = 44.sp,
                lineHeight = 48.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color(0xFF5B5D3F),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "\"Where every coastal home tells a\nbeautiful story of culture\nand hospitality.\"",
                fontSize = 19.sp,
                lineHeight = 26.sp,
                fontStyle = FontStyle.Italic,
                color = Color(0xFF74765D),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(74.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoleCard(
                    title = "I am a Host",
                    subtitle = "Share your home\nand local culture.",
                    icon = "👩‍🌾",
                    backgroundColor = Color.White,
                    titleColor = Color(0xFF5B5D3F),
                    subtitleColor = Color(0xFF6F705D),
                    iconBoxColor = Color(0xFFF0EFE8),
                    arrowColor = Color(0xFFAAA99B),
                    onClick = onHostClick,
                    modifier = Modifier.weight(1f)
                )

                RoleCard(
                    title = "I am a Traveler",
                    subtitle = "Find unique coastal stays\nand local food.",
                    icon = "⌖",
                    backgroundColor = Color(0xFF5B5D3F),
                    titleColor = Color.White,
                    subtitleColor = Color(0xFFE8E5D8),
                    iconBoxColor = Color(0xFF737654),
                    arrowColor = Color(0xFFBDBBA7),
                    onClick = onTravelerClick,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "SELECT LANGUAGE • ಕನ್ನಡಕ್ಕೆ ಬದಲಿಸಿ",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFBDB9AA),
                letterSpacing = 1.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
@Composable
fun RoleCard(
    title: String,
    subtitle: String,
    icon: String,
    backgroundColor: Color,
    titleColor: Color,
    subtitleColor: Color,
    iconBoxColor: Color,
    arrowColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(245.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Card(
                    modifier = Modifier.size(66.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = iconBoxColor)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = icon,
                            fontSize = 30.sp,
                            color = titleColor
                        )
                    }
                }

                Spacer(modifier = Modifier.height(42.dp))

                Text(
                    text = title,
                    fontSize = 22.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = titleColor,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = subtitle,
                    fontSize = 15.sp,
                    lineHeight = 20.sp,
                    color = subtitleColor
                )
            }

            Text(
                text = "›",
                fontSize = 36.sp,
                color = arrowColor
            )
        }
    }
}
@Composable
fun HostDashboardScreen(
    hostInfo: HostInfo,
    onBack: () -> Unit
){
    var menuExpanded by remember { mutableStateOf(false) }
    var selectedPage by remember { mutableStateOf("My Home") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6F0))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text(
                    text = "Hello, Umme 👋",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = Color(0xFF5B5D3F)
                )

                Text(
                    text = "Manage your coastal homestay",
                    fontSize = 18.sp,
                    color = Color(0xFF74765D)
                )
            }

            Box {
                Text(
                    text = "⋮",
                    fontSize = 34.sp,
                    color = Color(0xFF5B5D3F),
                    modifier = Modifier.clickable { menuExpanded = true }
                )

                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("🏠  My Home") },
                        onClick = {
                            selectedPage = "My Home"
                            menuExpanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("🍛  Daily Menu") },
                        onClick = {
                            selectedPage = "Daily Menu"
                            menuExpanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("📩  CRM / Leads") },
                        onClick = {
                            selectedPage = "CRM / Leads"
                            menuExpanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("📍  Secret Spots") },
                        onClick = {
                            selectedPage = "Secret Spots"
                            menuExpanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("🚪  Logout") },
                        onClick = {
                            menuExpanded = false
                            onBack()
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF5B5D3F)),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "AI Host Insight",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Add today’s special food and local stories to attract more travelers.",
                    fontSize = 18.sp,
                    lineHeight = 26.sp,
                    color = Color(0xFFE8E5D8)
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = "Generate AI Tip",
                        color = Color(0xFF5B5D3F),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        when (selectedPage) {
            "My Home" -> MyHomeSection(hostInfo)
            "Daily Menu" -> DailyMenuScreen()
            "CRM / Leads" -> CrmLeadsScreen()
            "Secret Spots" -> SecretSpotsScreen()
        }
    }
}
@Composable
fun MyHomeSection(hostInfo: HostInfo) {
    var selectedImages by remember { mutableStateOf<List<Uri>>(emptyList()) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        selectedImages = uris
    }

    Text(
        text = "My Home",
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Text(
                text = hostInfo.homestayName.ifBlank { "Namma Coastal Homestay" },
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color(0xFF5B5D3F)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("📍 ${hostInfo.location.ifBlank { "Udupi, Coastal Karnataka" }}", fontSize = 16.sp, color = Color(0xFF74765D))
            Text("₹${hostInfo.price.ifBlank { "1200" }} per guest / day", fontSize = 16.sp, color = Color(0xFF74765D))
            Text("📞 ${hostInfo.phone.ifBlank { "Phone not added" }}", fontSize = 16.sp, color = Color(0xFF74765D))
            Text("✉️ ${hostInfo.email.ifBlank { "Email not added" }}", fontSize = 16.sp, color = Color(0xFF74765D))
            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B5D3F)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Add Homestay Photos")
            }

            if (selectedImages.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(selectedImages) { imageUri ->
                        Card(
                            modifier = Modifier.size(120.dp),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(imageUri),
                                contentDescription = "Homestay Photo",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(18.dp))

    Text(
        text = "Host Checklist",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(10.dp))

    HostChecklist()
}

@Composable
fun ChecklistItem(text: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            color = Color(0xFF5B5D3F),
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun SimpleHostPage(title: String, subtitle: String) {
    Text(
        text = title,
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Text(
            text = subtitle,
            fontSize = 18.sp,
            lineHeight = 26.sp,
            color = Color(0xFF74765D),
            modifier = Modifier.padding(22.dp)
        )
    }
}

@Composable
fun DashboardCard(
    icon: String,
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier.size(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF0EFE8))
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = icon, fontSize = 28.sp)
                }
            }

            Spacer(modifier = Modifier.width(18.dp))

            Column {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = Color(0xFF5B5D3F)
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    lineHeight = 19.sp,
                    color = Color(0xFF74765D)
                )
            }
        }
    }
}
@Composable
fun SimpleScreen(
    title: String,
    subtitle: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F1E3))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2F5D50),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = subtitle,
            fontSize = 16.sp,
            color = Color(0xFF5F6F52),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2F5D50))
        ) {
            Text("Back to Role Selection")
        }
    }
}
@Composable
fun ChecklistCheckbox(
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onCheckedChange(!checked) }
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFF5B5D3F),
                    checkmarkColor = Color.White
                )
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = text,
                fontSize = 16.sp,
                color = Color(0xFF5B5D3F)
            )
        }
    }
}
@Composable
fun HostChecklist() {
    var cleanRooms by remember { mutableStateOf(false) }
    var toiletAvailable by remember { mutableStateOf(false) }
    var homemadeFood by remember { mutableStateOf(false) }
    var parkingSpace by remember { mutableStateOf(false) }
    var localGuide by remember { mutableStateOf(false) }

    ChecklistCheckbox(
        text = "Clean rooms and bedsheets",
        checked = cleanRooms,
        onCheckedChange = { cleanRooms = it }
    )

    ChecklistCheckbox(
        text = "Attached toilet available",
        checked = toiletAvailable,
        onCheckedChange = { toiletAvailable = it }
    )

    ChecklistCheckbox(
        text = "Homemade coastal food",
        checked = homemadeFood,
        onCheckedChange = { homemadeFood = it }
    )

    ChecklistCheckbox(
        text = "Safe parking space",
        checked = parkingSpace,
        onCheckedChange = { parkingSpace = it }
    )

    ChecklistCheckbox(
        text = "Local guide support",
        checked = localGuide,
        onCheckedChange = { localGuide = it }
    )
}
@Composable
fun HostFlowScreen(onBack: () -> Unit) {

    var isLoading by remember { mutableStateOf(true) }
    var isSetupDone by remember { mutableStateOf(false) }

    var hostInfo by remember {
        mutableStateOf(HostInfo())
    }

    LaunchedEffect(Unit) {

        FirebaseFirestore.getInstance()
            .collection("hosts")
            .document("host_1")
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    hostInfo = HostInfo(
                        homestayName = document.getString("homestayName") ?: "",
                        price = document.getString("price") ?: "",
                        location = document.getString("location") ?: "",
                        phone = document.getString("phone") ?: "",
                        email = document.getString("email") ?: ""
                    )

                    isSetupDone = true
                }

                isLoading = false
            }
    }

    if (isLoading) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                color = Color(0xFF5B5D3F)
            )
        }

    } else {

        if (!isSetupDone) {

            HostSetupScreen(
                onBack = onBack,
                onSetupComplete = {

                    hostInfo = it
                    isSetupDone = true
                }
            )

        } else {

            HostDashboardScreen(
                hostInfo = hostInfo,
                onBack = onBack
            )
        }
    }
}
@Composable
fun HostSetupScreen(
    onBack: () -> Unit,
    onSetupComplete: (HostInfo) -> Unit
) {
    var homestayName by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6F0))
            .verticalScroll(rememberScrollState())
            .padding(22.dp)
    ) {
        Text(
            text = "Set Your Home",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF5B5D3F)
        )

        Text(
            text = "Add your homestay details before opening the host dashboard.",
            fontSize = 16.sp,
            color = Color(0xFF74765D)
        )

        Spacer(modifier = Modifier.height(22.dp))

        HostInputField("Homestay Name", homestayName) { homestayName = it }
        HostInputField("Price per day / guest", price) { price = it }
        HostInputField("Location", location) { location = it }
        HostInputField("Phone Number", phone) { phone = it }
        HostInputField("Email ID", email) { email = it }

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick ={

                val hostInfo = HostInfo(
                    homestayName = homestayName,
                    price = price,
                    location = location,
                    phone = phone,
                    email = email
                )

                FirebaseFirestore.getInstance()
                    .collection("hosts")
                    .document("host_1")
                    .set(hostInfo)
                    .addOnSuccessListener {

                        onSetupComplete(hostInfo)

                    }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B5D3F)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Set Host Dashboard")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF5B5D3F))
        ) {
            Text("Back")
        }
    }
}

@Composable
fun HostInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(18.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF5B5D3F),
            focusedLabelColor = Color(0xFF5B5D3F),
            cursorColor = Color(0xFF5B5D3F)
        )
    )
}
@Composable
fun DailyMenuScreen() {
    var category by remember { mutableStateOf("Veg") }
    var mealType by remember { mutableStateOf("") }
    var itemName by remember { mutableStateOf("") }
    var isGenerating by remember { mutableStateOf(false) }

    var menuItems by remember { mutableStateOf<List<MenuItem>>(emptyList()) }
    val scope = rememberCoroutineScope()

    val model = remember {
        Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel("gemini-2.5-flash")
    }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("dailyMenu")
            .get()
            .addOnSuccessListener { result ->
                menuItems = result.documents.mapNotNull { doc ->
                    doc.toObject(MenuItem::class.java)
                }
            }
    }

    Text(
        text = "🍛 Daily Menu",
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Text(
        text = "Add today’s coastal food specials with AI descriptions.",
        fontSize = 15.sp,
        color = Color(0xFF74765D)
    )

    Spacer(modifier = Modifier.height(16.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(7.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = category == "Veg",
                    onClick = { category = "Veg" },
                    label = { Text("🥦 Veg") }
                )

                FilterChip(
                    selected = category == "Non-Veg",
                    onClick = { category = "Non-Veg" },
                    label = { Text("🍗 Non-Veg") }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            HostInputField("Meal Type: Breakfast / Lunch / Dinner", mealType) {
                mealType = it
            }

            HostInputField("Dish Name", itemName) {
                itemName = it
            }

            Button(
                onClick =  {
                    if (itemName.isNotBlank()) {

                        val aiDescription =
                            "A warm homemade $category dish prepared with fresh coastal Karnataka flavours."

                        val menuItem = MenuItem(
                            category = category,
                            mealType = mealType,
                            itemName = itemName,
                            description = aiDescription
                        )

                        FirebaseFirestore.getInstance()
                            .collection("dailyMenu")
                            .add(menuItem)
                            .addOnSuccessListener {
                                menuItems = menuItems + menuItem
                                itemName = ""
                                mealType = ""
                            }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B5D3F)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Auto Describe & Save")
            }
        }
    }

    Spacer(modifier = Modifier.height(22.dp))

    MenuSection("🥦 Veg Specials", menuItems.filter { it.category == "Veg" })
    MenuSection("🍗 Non-Veg Specials", menuItems.filter { it.category == "Non-Veg" })
}
@Composable
fun MenuSection(title: String, items: List<MenuItem>) {
    Text(
        text = title,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(10.dp))

    if (items.isEmpty()) {
        Text(
            text = "No items added yet.",
            fontSize = 14.sp,
            color = Color(0xFF74765D)
        )
    }

    items.forEach { item ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = item.mealType,
                    fontSize = 14.sp,
                    color = Color(0xFF74765D)
                )

                Text(
                    text = item.itemName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = Color(0xFF5B5D3F)
                )

                Text(
                    text = item.description,
                    fontSize = 15.sp,
                    lineHeight = 21.sp,
                    color = Color(0xFF74765D)
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
}
@Composable
fun SecretSpotsScreen() {
    var spotName by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var spotType by remember { mutableStateOf("Beach") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    var spots by remember { mutableStateOf<List<SecretSpot>>(emptyList()) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        selectedImageUri = uri
    }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("secretSpots")
            .get()
            .addOnSuccessListener { result ->
                spots = result.documents.mapNotNull { doc ->
                    doc.toObject(SecretSpot::class.java)
                }
            }
    }

    Text(
        text = "📍 Secret Spots",
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Text(
        text = "Add hidden local places for travelers.",
        fontSize = 15.sp,
        color = Color(0xFF74765D)
    )

    Spacer(modifier = Modifier.height(16.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(7.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = spotType == "Beach",
                    onClick = { spotType = "Beach" },
                    label = { Text("🏖 Beach") }
                )

                FilterChip(
                    selected = spotType == "Waterfall",
                    onClick = { spotType = "Waterfall" },
                    label = { Text("💧 Waterfall") }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = spotType == "Temple",
                    onClick = { spotType = "Temple" },
                    label = { Text("🛕 Temple") }
                )

                FilterChip(
                    selected = spotType == "Viewpoint",
                    onClick = { spotType = "Viewpoint" },
                    label = { Text("🌄 Viewpoint") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            HostInputField("Spot Name", spotName) {
                spotName = it
            }

            HostInputField("Location", location) {
                location = it
            }

            OutlinedButton(
                onClick = {
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF5B5D3F))
            ) {
                Text(if (selectedImageUri == null) "Add Spot Picture" else "Picture Selected ✓")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (spotName.isNotBlank()) {
                        val autoDescription =
                            "A peaceful hidden $spotType near $location, loved by local hosts and travelers."

                        val spot = SecretSpot(
                            spotName = spotName,
                            location = location,
                            spotType = spotType,
                            description = autoDescription,
                            imageUri = selectedImageUri?.toString() ?: ""
                        )

                        FirebaseFirestore.getInstance()
                            .collection("secretSpots")
                            .add(spot)
                            .addOnSuccessListener {
                                spots = spots + spot
                                spotName = ""
                                location = ""
                                selectedImageUri = null
                            }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B5D3F)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Auto Describe & Save Spot")
            }
        }
    }

    Spacer(modifier = Modifier.height(22.dp))

    Text(
        text = "Saved Secret Spots",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(12.dp))

    spots.forEach { spot ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 14.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column {
                if (spot.imageUri.isNotBlank()) {
                    Image(
                        painter = rememberAsyncImagePainter(spot.imageUri),
                        contentDescription = "Secret Spot Photo",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(170.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = spot.spotType,
                        fontSize = 14.sp,
                        color = Color(0xFF74765D)
                    )

                    Text(
                        text = spot.spotName,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        color = Color(0xFF5B5D3F)
                    )

                    Text(
                        text = "📍 ${spot.location}",
                        fontSize = 15.sp,
                        color = Color(0xFF74765D)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = spot.description,
                        fontSize = 15.sp,
                        lineHeight = 21.sp,
                        color = Color(0xFF74765D)
                    )
                }
            }
        }
    }
}
@Composable
fun CrmLeadsScreen() {
    var inquiries by remember { mutableStateOf<List<TravelerInquiry>>(emptyList()) }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("travelerInquiries")
            .get()
            .addOnSuccessListener { result ->
                inquiries = result.documents.mapNotNull { doc ->
                    doc.toObject(TravelerInquiry::class.java)
                }
            }
    }

    Text(
        text = "📩 CRM / Leads",
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Text(
        text = "Manage traveler enquiries and follow-ups.",
        fontSize = 15.sp,
        color = Color(0xFF74765D)
    )

    Spacer(modifier = Modifier.height(16.dp))

    Button(
        onClick = {
            val sampleInquiry = TravelerInquiry(
                travelerName = "Aisha Khan",
                phone = "9876543210",
                destination = "Udupi Coastal Homestay",
                message = "Is the room available this weekend for 2 people?",
                status = "Pending",
                aiReply = "Hello Aisha, yes, the room is available. We would be happy to host you with warm coastal hospitality."
            )

            FirebaseFirestore.getInstance()
                .collection("travelerInquiries")
                .add(sampleInquiry)
                .addOnSuccessListener {
                    inquiries = inquiries + sampleInquiry
                }
        },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B5D3F)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text("Add Sample Inquiry")
    }

    Spacer(modifier = Modifier.height(20.dp))

    if (inquiries.isEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            Text(
                text = "No traveler enquiries yet.",
                modifier = Modifier.padding(20.dp),
                fontSize = 16.sp,
                color = Color(0xFF74765D)
            )
        }
    }

    inquiries.forEach { inquiry ->
        InquiryCard(inquiry)
    }
}
@Composable
fun InquiryCard(inquiry: TravelerInquiry) {
    var status by remember { mutableStateOf(inquiry.status) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {

            Text(
                text = inquiry.travelerName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color(0xFF5B5D3F)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text("📞 ${inquiry.phone}", fontSize = 15.sp, color = Color(0xFF74765D))
            Text("📍 ${inquiry.destination}", fontSize = 15.sp, color = Color(0xFF74765D))
            Text("📍 From: ${inquiry.travelerLocation}", fontSize = 15.sp, color = Color(0xFF74765D))
            Text("🏡 Destination: ${inquiry.destination}", fontSize = 15.sp, color = Color(0xFF74765D))
            val stayDays = calculateStayDays(inquiry.checkInDate, inquiry.checkOutDate)

            Text(
                text = "📅 ${inquiry.checkInDate} to ${inquiry.checkOutDate} ($stayDays days)",
                fontSize = 15.sp,
                color = Color(0xFF74765D)
            )
            Text("👥 Guests: ${inquiry.guests}", fontSize = 15.sp, color = Color(0xFF74765D))
            Text("🍽 Food: ${inquiry.foodPreference}", fontSize = 15.sp, color = Color(0xFF74765D))

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Message:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5B5D3F)
            )

            Text(
                text = inquiry.message,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                color = Color(0xFF74765D)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "AI Suggested Reply",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5B5D3F)
            )

            Text(
                text = inquiry.aiReply,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                color = Color(0xFF74765D)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = status == "Pending",
                    onClick = { status = "Pending" },
                    label = { Text("Pending") }
                )

                FilterChip(
                    selected = status == "Confirmed",
                    onClick = { status = "Confirmed" },
                    label = { Text("Confirmed") }
                )

                FilterChip(
                    selected = status == "Cancelled",
                    onClick = { status = "Cancelled" },
                    label = { Text("Cancelled") }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B5D3F)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Send Response")
            }
        }
    }
}
@Composable
fun TravelerDashboardScreen(onBack: () -> Unit) {
    var selectedTab by remember { mutableStateOf("Explore") }
    var selectedHome by remember { mutableStateOf<HostInfo?>(null) }

    if (selectedHome != null) {
        HomestayDetailsPage(
            hostInfo = selectedHome!!,
            onBack = { selectedHome = null }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F6F0))
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = "Explore Coastal Homes",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        color = Color(0xFF5B5D3F)
                    )

                    Text(
                        text = "\"Authentic coastal living, just a click away.\"",
                        fontSize = 15.sp,
                        color = Color(0xFF74765D)
                    )
                }

                Text(
                    text = "←",
                    fontSize = 30.sp,
                    color = Color(0xFF5B5D3F),
                    modifier = Modifier.clickable { onBack() }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = selectedTab == "Explore",
                    onClick = { selectedTab = "Explore" },
                    label = { Text("EXPLORE") }
                )

                FilterChip(
                    selected = selectedTab == "Messages",
                    onClick = { selectedTab = "Messages" },
                    label = { Text("VIEW MESSAGES") }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            when (selectedTab) {
                "Explore" -> TravelerExploreCards(
                    onOpenHome = { selectedHome = it }
                )
                "Messages" -> TravelerMessagesSection()
            }
        }
    }
}
@Composable
fun TravelerExploreCards(onOpenHome: (HostInfo) -> Unit) {
    var firebaseHost by remember { mutableStateOf(HostInfo()) }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("hosts")
            .document("host_1")
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    firebaseHost = HostInfo(
                        homestayName = document.getString("homestayName") ?: "",
                        price = document.getString("price") ?: "",
                        location = document.getString("location") ?: "",
                        phone = document.getString("phone") ?: "",
                        email = document.getString("email") ?: ""
                    )
                }
            }
    }

    HomestayExploreCard(
        imageEmoji = "🌴",
        price = "4200",
        location = "MANGALORE, KARNATAKA",
        title = "Royal Coastal Homestay",
        description = "A peaceful coastal home with garden views and homemade food.",
        onClick = { }
    )

    HomestayExploreCard(
        imageEmoji = "🏡",
        price = firebaseHost.price.ifBlank { "3500" },
        location = firebaseHost.location.ifBlank { "COASTAL KARNATAKA" }.uppercase(),
        title = firebaseHost.homestayName.ifBlank { "Namma HomeStay" },
        description = "A warm local stay with traditional food, culture, and hidden places.",
        onClick = { onOpenHome(firebaseHost) }
    )

    HomestayExploreCard(
        imageEmoji = "🌊",
        price = "5500",
        location = "UDUPI, KARNATAKA",
        title = "Beachside Heritage Villa",
        description = "A beautiful stay near the beach with calm coastal hospitality.",
        onClick = { }
    )
}
@Composable
fun HomestayExploreCard(
    imageEmoji: String,
    price: String,
    location: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 18.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(Color(0xFFDDE7C7)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = imageEmoji,
                    fontSize = 70.sp
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White
                    ) {
                        Text(
                            text = "₹$price/NIGHT",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5B5D3F)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xFF24B47E)
                    ) {
                        Text(
                            text = "✓ VERIFIED",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = location,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color = Color(0xFFD47B28)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = Color(0xFF5B5D3F)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = description,
                    fontSize = 15.sp,
                    lineHeight = 21.sp,
                    color = Color(0xFF74765D)
                )
            }
        }
    }
}
@Composable
fun HomestayDetailsPage(
    hostInfo: HostInfo,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf("Details") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6F0))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "← Back",
            fontSize = 18.sp,
            color = Color(0xFF5B5D3F),
            modifier = Modifier.clickable { onBack() }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = hostInfo.homestayName.ifBlank { "Namma HomeStay" },
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF5B5D3F)
        )

        Text(
            text = "Traditional coastal hospitality with modern comfort.",
            fontSize = 15.sp,
            color = Color(0xFF74765D)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = selectedTab == "Details", onClick = { selectedTab = "Details" }, label = { Text("Details") })
            FilterChip(selected = selectedTab == "Menu", onClick = { selectedTab = "Menu" }, label = { Text("Menu") })
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = selectedTab == "Secret Spots", onClick = { selectedTab = "Secret Spots" }, label = { Text("Secret Spots") })
            FilterChip(selected = selectedTab == "Inquiry", onClick = { selectedTab = "Inquiry" }, label = { Text("Inquiry") })
        }

        Spacer(modifier = Modifier.height(20.dp))

        when (selectedTab) {
            "Details" -> TravelerDetailsTab(hostInfo)
            "Menu" -> TravelerDailyMenuView()
            "Secret Spots" -> TravelerSecretSpotsView()
            "Inquiry" -> TravelerInquiryForm(hostInfo.homestayName.ifBlank { "Namma HomeStay" })
        }
    }
}
@Composable
fun TravelerDetailsTab(hostInfo: HostInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Text(
                text = "Homestay Details",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color(0xFF5B5D3F)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("📍 Location: ${hostInfo.location.ifBlank { "Coastal Karnataka" }}", color = Color(0xFF74765D))
            Text("₹ Price: ${hostInfo.price.ifBlank { "1200" }} per person/day", color = Color(0xFF74765D))
            Text("📞 Phone: ${hostInfo.phone.ifBlank { "Not added" }}", color = Color(0xFF74765D))
            Text("✉️ Email: ${hostInfo.email.ifBlank { "Not added" }}", color = Color(0xFF74765D))

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "This homestay offers a warm coastal experience with homemade food, local culture, clean rooms, and guidance to nearby hidden places.",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = Color(0xFF74765D)
            )
        }
    }
}
@Composable
fun TravelerExploreSection() {
    var hostInfo by remember { mutableStateOf(HostInfo()) }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("hosts")
            .document("host_1")
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    hostInfo = HostInfo(
                        homestayName = document.getString("homestayName") ?: "",
                        price = document.getString("price") ?: "",
                        location = document.getString("location") ?: "",
                        phone = document.getString("phone") ?: "",
                        email = document.getString("email") ?: ""
                    )
                }
            }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Text(
                text = hostInfo.homestayName.ifBlank { "Namma Coastal Homestay" },
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color(0xFF5B5D3F)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("📍 ${hostInfo.location.ifBlank { "Coastal Karnataka" }}", color = Color(0xFF74765D))
            Text("₹${hostInfo.price.ifBlank { "1200" }} per guest / day", color = Color(0xFF74765D))
            Text("📞 ${hostInfo.phone.ifBlank { "Contact not added" }}", color = Color(0xFF74765D))

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "A peaceful local homestay with homemade food, coastal culture, and warm hospitality.",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = Color(0xFF74765D)
            )
        }
    }

    Spacer(modifier = Modifier.height(20.dp))

    TravelerDailyMenuView()

    Spacer(modifier = Modifier.height(20.dp))

    TravelerSecretSpotsView()

    Spacer(modifier = Modifier.height(20.dp))

    TravelerInquiryForm(hostInfo.homestayName.ifBlank { "Namma Coastal Homestay" })
}
@Composable
fun TravelerDailyMenuView() {
    var menuItems by remember { mutableStateOf<List<MenuItem>>(emptyList()) }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("dailyMenu")
            .get()
            .addOnSuccessListener { result ->
                menuItems = result.documents.mapNotNull { doc ->
                    doc.toObject(MenuItem::class.java)
                }
            }
    }

    Text(
        text = "Today’s Menu",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(10.dp))

    MenuSection("🥦 Veg", menuItems.filter { it.category == "Veg" })
    MenuSection("🍗 Non-Veg", menuItems.filter { it.category == "Non-Veg" })
}
@Composable
fun TravelerSecretSpotsView() {
    var spots by remember { mutableStateOf<List<SecretSpot>>(emptyList()) }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("secretSpots")
            .get()
            .addOnSuccessListener { result ->
                spots = result.documents.mapNotNull { doc ->
                    doc.toObject(SecretSpot::class.java)
                }
            }
    }

    Text(
        text = "Local Secret Spots",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(10.dp))

    spots.forEach { spot ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 14.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column {
                if (spot.imageUri.isNotBlank()) {
                    Image(
                        painter = rememberAsyncImagePainter(spot.imageUri),
                        contentDescription = "Spot Image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Column(modifier = Modifier.padding(18.dp)) {
                    Text(spot.spotType, fontSize = 14.sp, color = Color(0xFF74765D))

                    Text(
                        text = spot.spotName,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        color = Color(0xFF5B5D3F)
                    )

                    Text("📍 ${spot.location}", fontSize = 15.sp, color = Color(0xFF74765D))

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = spot.description,
                        fontSize = 15.sp,
                        lineHeight = 21.sp,
                        color = Color(0xFF74765D)
                    )
                }
            }
        }
    }
}
@Composable
fun TravelerInquiryForm(destinationName: String) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var travelerLocation by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf(destinationName) }
    var checkIn by remember { mutableStateOf("") }
    var checkOut by remember { mutableStateOf("") }
    var guests by remember { mutableStateOf("1") }
    var foodPreference by remember { mutableStateOf("Choose") }
    var message by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf("") }

    Text(
        text = "Detailed Inquiry",
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(14.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            HostInputField("Your Name", name) { name = it }
            HostInputField("Your Phone", phone) { phone = it }
            HostInputField("Your Location", travelerLocation) { travelerLocation = it }
            HostInputField("Destination", destination) { destination = it }
            DatePickerField(
                label = "Check-in Date",
                selectedDate = checkIn,
                onDateSelected = { checkIn = it }
            )

            DatePickerField(
                label = "Check-out Date",
                selectedDate = checkOut,
                onDateSelected = { checkOut = it }
            )
            HostInputField("Number of Guests", guests) { guests = it }
            FoodPreferenceDropdown(
                selectedPreference = foodPreference,
                onPreferenceSelected = { foodPreference = it }
            )
            HostInputField("Detailed Message", message) { message = it }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    val inquiry = TravelerInquiry(
                            travelerName = name,
                            phone = phone,
                            travelerLocation = travelerLocation,
                            destination = destination,
                            checkInDate = checkIn,
                            checkOutDate = checkOut,
                            guests = guests,
                            foodPreference = foodPreference,
                            message = message,
                            status = "Pending",
                            aiReply = "Hello $name, thank you for your inquiry. We will respond shortly.")
                        FirebaseFirestore.getInstance()
                            .collection("travelerInquiries")
                            .add(inquiry)

                        // SALESFORCE WEB TO LEAD
                        CoroutineScope(Dispatchers.IO).launch {

                                try {

                                    val firstName =
                                        URLEncoder.encode(name.substringBefore(" "), "UTF-8")

                                    val lastName =
                                        URLEncoder.encode(name.substringAfter(" ", "Traveler"), "UTF-8")

                                    val emailEncoded =
                                        URLEncoder.encode("traveler@gmail.com", "UTF-8")

                                    val phoneEncoded =
                                        URLEncoder.encode(phone, "UTF-8")

                                    val companyEncoded =
                                        URLEncoder.encode(destination, "UTF-8")

                                    val cityEncoded =
                                        URLEncoder.encode(travelerLocation, "UTF-8")

                                    val descriptionEncoded =
                                        URLEncoder.encode(
                                            """
                Destination: $destination

                Check-In: $checkIn
                Check-Out: $checkOut

                Guests: $guests
                Food Preference: $foodPreference

                Message:
                $message
                """.trimIndent(),
                                            "UTF-8"
                                        )

                                    val postData =
                                        "oid=00DdN00000wp1FC" +
                                                "&first_name=$firstName" +
                                                "&last_name=$lastName" +
                                                "&email=$emailEncoded" +
                                                "&phone=$phoneEncoded" +
                                                "&company=$companyEncoded" +
                                                "&city=$cityEncoded" +
                                                "&country_code=IN" +
                                                "&state_code=KA" +
                                                "&description=$descriptionEncoded"

                                    val url =
                                        URL("https://webto.salesforce.com/servlet/servlet.WebToLead?encoding=UTF-8")

                                    val connection =
                                        url.openConnection() as HttpURLConnection

                                    connection.requestMethod = "POST"
                                    connection.doOutput = true

                                    connection.setRequestProperty(
                                        "Content-Type",
                                        "application/x-www-form-urlencoded"
                                    )

                                    connection.outputStream.use { output ->
                                        output.write(postData.toByteArray(Charsets.UTF_8))
                                    }

                                    val responseCode = connection.responseCode

                                    println("Salesforce Response Code: $responseCode")

                                    connection.inputStream.close()

                                    connection.disconnect()

                                } catch (e: Exception) {

                                    e.printStackTrace()
                                }
                            }

                        savedMessage = "Inquiry submitted to Host CRM & Salesforce."

                        name = ""
                        phone = ""
                        travelerLocation = ""
                        checkIn = ""
                        checkOut = ""
                        guests = "1"
                        foodPreference = "Veg Only"
                        message = ""
                    },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF09A9D9)),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = "💬 Submit Inquiry\n☁ Sync with Salesforce CRM",
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }

            if (savedMessage.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = savedMessage,
                    fontSize = 14.sp,
                    color = Color(0xFF5B5D3F)
                )
            }
        }
    }
}
@Composable
fun TravelerMessagesSection() {
    var inquiries by remember { mutableStateOf<List<TravelerInquiry>>(emptyList()) }

    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("travelerInquiries")
            .get()
            .addOnSuccessListener { result ->
                inquiries = result.documents.mapNotNull { doc ->
                    doc.toObject(TravelerInquiry::class.java)
                }
            }
    }

    Text(
        text = "Your Messages",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Serif,
        color = Color(0xFF5B5D3F)
    )

    Spacer(modifier = Modifier.height(12.dp))

    inquiries.forEach { inquiry ->
        InquiryCard(inquiry)
    }
}
@Composable
fun DatePickerField(
    label: String,
    selectedDate: String,
    onDateSelected: (String) -> Unit
) {

    val context = LocalContext.current

    val calendar = Calendar.getInstance()

    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
            .clickable {

                DatePickerDialog(
                    context,
                    { _, selectedYear, selectedMonth, selectedDay ->

                        val formattedDate =
                            "$selectedDay/${selectedMonth + 1}/$selectedYear"

                        onDateSelected(formattedDate)

                    },
                    year,
                    month,
                    day
                ).show()
            }
    ) {

        OutlinedTextField(
            value = selectedDate,
            onValueChange = { },
            readOnly = true,
            enabled = false,
            label = { Text(label) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            trailingIcon = {
                Text("📅", fontSize = 20.sp)
            },
            colors = OutlinedTextFieldDefaults.colors(
                disabledBorderColor = Color(0xFF5B5D3F),
                disabledLabelColor = Color(0xFF5B5D3F),
                disabledTextColor = Color.Black
            )
        )
    }
}
@Composable
fun FoodPreferenceDropdown(
    selectedPreference: String,
    onPreferenceSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
    ) {
        OutlinedTextField(
            value = selectedPreference,
            onValueChange = { },
            readOnly = true,
            label = { Text("Food Preference") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown",
                    modifier = Modifier.clickable { expanded = true }
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF5B5D3F),
                focusedLabelColor = Color(0xFF5B5D3F),
                cursorColor = Color(0xFF5B5D3F)
            )
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("Veg") },
                onClick = {
                    onPreferenceSelected("Veg")
                    expanded = false
                }
            )

            DropdownMenuItem(
                text = { Text("Non-Veg") },
                onClick = {
                    onPreferenceSelected("Non-Veg")
                    expanded = false
                }
            )

            DropdownMenuItem(
                text = { Text("Anything") },
                onClick = {
                    onPreferenceSelected("Anything")
                    expanded = false
                }
            )
        }
    }
}
fun calculateStayDays(checkIn: String, checkOut: String): Long {
    return try {
        val format = SimpleDateFormat("d/M/yyyy", Locale.getDefault())
        val startDate = format.parse(checkIn)
        val endDate = format.parse(checkOut)

        if (startDate != null && endDate != null) {
            val diff = endDate.time - startDate.time
            max(1, diff / (1000 * 60 * 60 * 24))
        } else {
            0
        }
    } catch (e: Exception) {
        0
    }
}