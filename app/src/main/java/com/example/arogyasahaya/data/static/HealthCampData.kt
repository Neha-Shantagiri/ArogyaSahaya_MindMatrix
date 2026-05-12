package com.example.arogyasahaya.data.static

data class HealthCamp(
    val name: String,
    val date: String,
    val time: String,
    val location: String,
    val type: String,
    val description: String
)

object HealthCampData {
    val camps = listOf(
        HealthCamp("Eye Checkup Camp", "May 15, 2026", "09:00 AM - 01:00 PM", "Community Hall, Ward 4", "Specialist", "Free eye screening and cataract consultation for senior citizens."),
        HealthCamp("General Health Camp", "May 22, 2026", "10:00 AM - 04:00 PM", "Primary School, North", "General", "Routine checkups including BP, sugar levels, and general physician consultation."),
        HealthCamp("Diabetes & Nutrition Awareness", "Jun 05, 2026", "11:00 AM - 02:00 PM", "Panchayat Health Center", "Consultation", "Educational session on diabetes management, diet, and free glucose testing."),
        HealthCamp("Vaccination Drive", "Jun 12, 2026", "08:00 AM - 12:00 PM", "Anganwadi Center", "Immunization", "Childhood immunizations and booster doses for adults.")
    )
}
