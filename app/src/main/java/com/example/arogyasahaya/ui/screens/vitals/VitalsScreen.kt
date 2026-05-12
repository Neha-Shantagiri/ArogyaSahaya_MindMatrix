package com.example.arogyasahaya.ui.screens.vitals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.arogyasahaya.ArogyaSahayaApplication
import com.example.arogyasahaya.data.local.entity.Vital
import com.example.arogyasahaya.viewmodel.VitalsViewModel
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.ValueFormatter
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VitalsScreen(
    onBack: () -> Unit,
    viewModel: VitalsViewModel = viewModel(
        factory = VitalsViewModel.Factory(
            (LocalContext.current.applicationContext as ArogyaSahayaApplication).vitalRepository
        )
    )
) {
    val vitals by viewModel.allVitals.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Vital Logs", 
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack, 
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        floatingActionButton = {
            // Standard FloatingActionButton matching MedicineScreen style
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(Icons.Default.Add, contentDescription = "Log Vitals")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
        ) {
            if (vitals.isNotEmpty()) {
                Text(
                    text = "Weekly Trends",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.primary
                )
                
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    VitalsTrendChart(
                        vitals = vitals.takeLast(7),
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    )
                }
            }

            Text(
                text = "History",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                ),
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.primary
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(vitals.reversed()) { vital ->
                    VitalItem(vital)
                }
            }
        }

        if (showAddDialog) {
            AddVitalDialog(
                onDismiss = { showAddDialog = false },
                onAdd = { sys, dia, hr ->
                    viewModel.addVital(sys, dia, hr)
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
fun VitalsTrendChart(vitals: List<Vital>, modifier: Modifier = Modifier) {
    val colorSystolic = Color(0xFF0D47A1).toArgb() // High Contrast Deep Blue
    val colorDiastolic = Color(0xFFB71C1C).toArgb() // High Contrast Deep Red
    
    AndroidView(
        factory = { context ->
            LineChart(context).apply {
                description.isEnabled = false
                setTouchEnabled(true)
                setPinchZoom(false)
                setDrawGridBackground(false)
                
                legend.apply {
                    isEnabled = true
                    textSize = 12f
                    form = com.github.mikephil.charting.components.Legend.LegendForm.CIRCLE
                }

                xAxis.apply {
                    position = XAxis.XAxisPosition.BOTTOM
                    setDrawGridLines(false)
                    granularity = 1f
                    valueFormatter = object : ValueFormatter() {
                        override fun getFormattedValue(value: Float): String {
                            val index = value.toInt()
                            return if (index >= 0 && index < vitals.size) {
                                SimpleDateFormat("MM/dd", Locale.getDefault()).format(Date(vitals[index].timestamp))
                            } else ""
                        }
                    }
                }

                axisLeft.apply {
                    setDrawGridLines(true)
                    gridColor = android.graphics.Color.LTGRAY
                }
                
                axisRight.isEnabled = false
            }
        },
        modifier = modifier,
        update = { chart ->
            val entriesSys = vitals.mapIndexed { index, vital ->
                Entry(index.toFloat(), vital.systolic.toFloat())
            }
            val entriesDia = vitals.mapIndexed { index, vital ->
                Entry(index.toFloat(), vital.diastolic.toFloat())
            }

            val dataSetSys = LineDataSet(entriesSys, "Systolic").apply {
                color = colorSystolic
                setCircleColor(colorSystolic)
                lineWidth = 3f
                circleRadius = 5f
                setDrawValues(false)
                mode = LineDataSet.Mode.CUBIC_BEZIER
                setDrawFilled(true)
                fillColor = colorSystolic
                fillAlpha = 30
            }

            val dataSetDia = LineDataSet(entriesDia, "Diastolic").apply {
                color = colorDiastolic
                setCircleColor(colorDiastolic)
                lineWidth = 3f
                circleRadius = 5f
                setDrawValues(false)
                mode = LineDataSet.Mode.CUBIC_BEZIER
                setDrawFilled(true)
                fillColor = colorDiastolic
                fillAlpha = 30
            }

            chart.data = LineData(dataSetSys, dataSetDia)
            chart.animateX(800)
            chart.invalidate()
        }
    )
}

@Composable
fun VitalItem(vital: Vital) {
    val date = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(Date(vital.timestamp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "BP: ${vital.systolic}/${vital.diastolic} mmHg", 
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                )
                Text(
                    text = "Heart Rate: ${vital.heartRate} bpm", 
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = date, 
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AddVitalDialog(onDismiss: () -> Unit, onAdd: (Int, Int, Int) -> Unit) {
    var sys by remember { mutableStateOf("") }
    var dia by remember { mutableStateOf("") }
    var hr by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log Vitals", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = sys, 
                    onValueChange = { sys = it }, 
                    label = { Text("Systolic (top)") },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                OutlinedTextField(
                    value = dia, 
                    onValueChange = { dia = it }, 
                    label = { Text("Diastolic (bottom)") },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                OutlinedTextField(
                    value = hr, 
                    onValueChange = { hr = it }, 
                    label = { Text("Heart Rate (bpm)") },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                val s = sys.toIntOrNull() ?: 0
                val d = dia.toIntOrNull() ?: 0
                val h = hr.toIntOrNull() ?: 0
                if (s > 0 && d > 0 && h > 0) onAdd(s, d, h)
            }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
