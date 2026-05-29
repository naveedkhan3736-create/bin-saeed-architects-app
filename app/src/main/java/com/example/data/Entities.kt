package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_projects")
data class SavedProject(
    @PrimaryKey val id: String,
    val title: String,
    val category: String,
    val description: String,
    val designTheme: String,
    val bookmarkedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "contact_inquiries")
data class ContactInquiry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val email: String,
    val phoneNumber: String,
    val serviceType: String,
    val briefDescription: String,
    val submittedAt: Long = System.currentTimeMillis(),
    val isSentToWhatsApp: Boolean = false
)
