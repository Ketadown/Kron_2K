package com.example.kron_2k.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kron_2k.data.AppDao
import com.example.kron_2k.data.Appointment
import com.example.kron_2k.data.AppointmentWithProfessional
import com.example.kron_2k.data.Professional
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * ViewModel bridging the Compose UI and the Room [AppDao].
 *
 * @property dao Data access object for professionals and appointments.
 */
class KronViewModel(private val dao: AppDao) : ViewModel() {

    // Query Methods

    /**
     * Returns all professionals ordered by last name.
     */
    fun getAllProfessionals(): Flow<List<Professional>> = dao.getAllProfessionals()

    /**
     * Returns a single professional matching [id].
     */
    fun getProfessionalById(id: Int): Flow<Professional?> = dao.getProfessionalById(id)

    /**
     * Searches professionals whose city or postal code matches [query].
     */
    fun getProfessionalByCityOrPostalCode(query: String): Flow<List<Professional>> =
        dao.getProfessionalByCityOrPostalCode(query)

    /**
     * Returns all appointments paired with their professional for [selectedDate], ordered by time.
     */
    fun getAppointmentWithProfessionalByDate(selectedDate: String): Flow<List<AppointmentWithProfessional>> =
        dao.getAppointmentWithProfessionalByDate(selectedDate)

    /**
     * Returns all appointments for [date], ordered by time.
     */
    fun getAppointmentByDate(date: String): Flow<List<Appointment>> = dao.getAppointmentByDate(date)

    // Mutation Methods

    /**
     * Inserts [professional] in the database asynchronously.
     */
    fun insertProfessional(professional: Professional) {
        viewModelScope.launch {
            dao.insertProfessional(professional)
        }
    }

    /**
     * Updates [professional] in the database asynchronously.
     */
    fun updateProfessional(professional: Professional) {
        viewModelScope.launch {
            dao.updateProfessional(professional)
        }
    }

    /**
     * Deletes [professional] and its linked appointments asynchronously.
     */
    fun deleteProfessional(professional: Professional) {
        viewModelScope.launch {
            dao.deleteProfessional(professional)
        }
    }

    /**
     * Inserts [appointment] in the database asynchronously.
     */
    fun insertAppointment(appointment: Appointment) {
        viewModelScope.launch {
            dao.insertAppointment(appointment)
        }
    }

    /**
     * Updates [appointment] in the database asynchronously.
     */
    fun updateAppointment(appointment: Appointment) {
        viewModelScope.launch {
            dao.updateAppointment(appointment)
        }
    }

    /**
     * Deletes [appointment] in the database asynchronously.
     */
    fun deleteAppointment(appointment: Appointment) {
        viewModelScope.launch {
            dao.deleteAppointment(appointment)
        }
    }
}