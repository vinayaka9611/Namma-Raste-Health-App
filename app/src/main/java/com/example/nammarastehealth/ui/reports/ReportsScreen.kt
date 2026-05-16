package com.example.nammarastehealth.ui.reports

import android.graphics.Bitmap
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DamageReport(
    val roadName: String,
    val severity: String,
    val time: String
)

@Composable
fun ReportsScreen() {

    val context = LocalContext.current

    var reportText by remember {
        mutableStateOf("")
    }

    var roadName by remember {
        mutableStateOf("")
    }

    var reportSubmitted by remember {
        mutableStateOf(false)
    }

    var selectedSeverity by remember {
        mutableStateOf("LOW")
    }

    var totalReports by remember {
        mutableStateOf(24)
    }

    var capturedImage by remember {
        mutableStateOf<Bitmap?>(null)
    }

    val reportsList = remember {
        mutableStateListOf<DamageReport>()
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->

        capturedImage = bitmap
    }

    val currentTime = SimpleDateFormat(
        "dd/MM/yyyy HH:mm",
        Locale.getDefault()
    ).format(Date())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Namma-Raste Health",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Road Damage Reporting System",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(30.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Card(
                shape = RoundedCornerShape(16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text("$totalReports")
                    Text("Reports")
                }
            }

            Card(
                shape = RoundedCornerShape(16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text("8")
                    Text("High Risk")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = roadName,
            onValueChange = {
                roadName = it
            },
            label = {
                Text("Road Name")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = reportText,
            onValueChange = {
                reportText = it
            },
            label = {
                Text("Describe Road Damage")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Select Severity"
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Button(
                onClick = {
                    selectedSeverity = "LOW"
                }
            ) {
                Text("LOW")
            }

            Button(
                onClick = {
                    selectedSeverity = "MEDIUM"
                }
            ) {
                Text("MEDIUM")
            }

            Button(
                onClick = {
                    selectedSeverity = "HIGH"
                }
            ) {
                Text("HIGH")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Selected Severity: $selectedSeverity"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Report Time: $currentTime"
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Road Damage Photo"
        )

        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier
                .size(200.dp)
                .border(2.dp, Color.Gray),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            if (capturedImage != null) {

                Image(
                    bitmap = capturedImage!!.asImageBitmap(),
                    contentDescription = null,
                    modifier = Modifier.size(190.dp)
                )

            } else {

                Text("No Image Captured")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                try {

                    cameraLauncher.launch(null)

                } catch (e: Exception) {

                    Toast.makeText(
                        context,
                        "Camera not available",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {

            Text("Take Photo")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (roadName.isBlank() || reportText.isBlank()) {

                    Toast.makeText(
                        context,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@Button
                }

                reportsList.add(
                    DamageReport(
                        roadName = roadName,
                        severity = selectedSeverity,
                        time = currentTime
                    )
                )

                Toast.makeText(
                    context,
                    "Report Submitted",
                    Toast.LENGTH_SHORT
                ).show()

                reportSubmitted = true
                totalReports++

                roadName = ""
                reportText = ""
                selectedSeverity = "LOW"
            }
        ) {

            Text("Report Damage")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                roadName = ""
                reportText = ""
                selectedSeverity = "LOW"
                reportSubmitted = false
                capturedImage = null
            }
        ) {

            Text("Reset Form")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (reportSubmitted) {

            Text(
                text = "Report Submitted Successfully",
                color = Color.Green
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Submitted Reports",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(reportsList) { report ->

                Card(
                    modifier = Modifier
                        .padding(bottom = 12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text("Road: ${report.roadName}")

                        Text(
                            text = "Severity: ${report.severity}",
                            color =
                                when (report.severity) {

                                    "LOW" -> Color.Green

                                    "MEDIUM" -> Color(0xFFFF9800)

                                    else -> Color.Red
                                },

                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text("Time: ${report.time}")
                    }
                }
            }
        }
    }
}