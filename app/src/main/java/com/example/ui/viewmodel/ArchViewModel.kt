package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ContactInquiry
import com.example.data.ProjectItem
import com.example.data.SavedProject
import com.example.data.StaticProjectList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ArchViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val savedProjectDao = db.savedProjectDao
    private val contactInquiryDao = db.contactInquiryDao

    // All available projects
    val allProjects: List<ProjectItem> = StaticProjectList

    // Saved projects from local database Flow
    val savedProjects: StateFlow<List<SavedProject>> = savedProjectDao.getAllSavedProjectsFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Filter & Search states
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Screen navigation tracking (if we are not using NavController for some components or need a visual overlay)
    private val _selectedProject = MutableStateFlow<ProjectItem?>(null)
    val selectedProject: StateFlow<ProjectItem?> = _selectedProject.asStateFlow()

    // Form inputs
    private val _formName = MutableStateFlow("")
    val formName: StateFlow<String> = _formName.asStateFlow()

    private val _formEmail = MutableStateFlow("")
    val formEmail: StateFlow<String> = _formEmail.asStateFlow()

    private val _formPhone = MutableStateFlow("")
    val formPhone: StateFlow<String> = _formPhone.asStateFlow()

    private val _formServiceType = MutableStateFlow("Architectural Design")
    val formServiceType: StateFlow<String> = _formServiceType.asStateFlow()

    private val _formMessage = MutableStateFlow("")
    val formMessage: StateFlow<String> = _formMessage.asStateFlow()

    private val _formSubmitSuccess = MutableStateFlow(false)
    val formSubmitSuccess: StateFlow<Boolean> = _formSubmitSuccess.asStateFlow()

    val filteredProjects: StateFlow<List<ProjectItem>> = combine(
        _selectedCategory,
        _searchQuery
    ) { category, query ->
        allProjects.filter { project ->
            val matchesCategory = (category == "All" || project.category.equals(category, ignoreCase = true))
            val matchesSearch = (query.isEmpty() || 
                    project.title.contains(query, ignoreCase = true) || 
                    project.description.contains(query, ignoreCase = true) ||
                    project.location.contains(query, ignoreCase = true))
            matchesCategory && matchesSearch
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), allProjects)

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectProject(project: ProjectItem?) {
        _selectedProject.value = project
    }

    // Toggle save / bookmark
    fun toggleSaveProject(project: ProjectItem) {
        viewModelScope.launch {
            val isCurrentlySaved = savedProjectDao.isProjectSaved(project.id)
            if (isCurrentlySaved) {
                savedProjectDao.deleteProjectById(project.id)
            } else {
                savedProjectDao.saveProject(
                    SavedProject(
                        id = project.id,
                        title = project.title,
                        category = project.category,
                        description = project.description,
                        designTheme = project.style
                    )
                )
            }
        }
    }

    fun isProjectSavedState(projectId: String): Flow<Boolean> {
        return savedProjectDao.isProjectSavedFlow(projectId)
    }

    // Form operations
    fun updateFormFields(
        name: String? = null,
        email: String? = null,
        phone: String? = null,
        service: String? = null,
        message: String? = null
    ) {
        name?.let { _formName.value = it }
        email?.let { _formEmail.value = it }
        phone?.let { _formPhone.value = it }
        service?.let { _formServiceType.value = it }
        message?.let { _formMessage.value = it }
    }

    // Submits the local inquiry, returning the drafted WhatsApp text
    fun submitInquiry(onInquiryStored: (ContactInquiry, String) -> Unit) {
        val name = _formName.value
        val email = _formEmail.value
        val phone = _formPhone.value
        val service = _formServiceType.value
        val msg = _formMessage.value

        if (name.isBlank() || phone.isBlank()) return

        viewModelScope.launch {
            val inquiry = ContactInquiry(
                fullName = name,
                email = email,
                phoneNumber = phone,
                serviceType = service,
                briefDescription = msg,
                isSentToWhatsApp = true
            )
            contactInquiryDao.insertInquiry(inquiry)

            // Compose professional WhatsApp text
            val whatsAppMessage = """
                *New Architectural Inquiry*
                *Studio:* Bin Saeed Architects
                
                *Client Name:* $name
                *Contact Phone:* $phone
                *Email:* ${if(email.isBlank()) "Not provided" else email}
                *Service Chosen:* $service
                
                *Message Details:*
                $msg
                
                _Sent from Bin Saeed App_
            """.trimIndent()

            // Reset form
            _formName.value = ""
            _formEmail.value = ""
            _formPhone.value = ""
            _formServiceType.value = "Architectural Design"
            _formMessage.value = ""
            _formSubmitSuccess.value = true

            onInquiryStored(inquiry, whatsAppMessage)
        }
    }

    fun dismissSuccessDialog() {
        _formSubmitSuccess.value = false
    }
}
