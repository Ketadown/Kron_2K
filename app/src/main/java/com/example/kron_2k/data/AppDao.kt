package com.example.kron_2k.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Access & Manipulation of Professionals and Appointments data.
 */
@Dao
interface AppDao {

    // Class Professional (Data Methods)

    /**
     * Insert the professional in parameters into the DB.
     *
     * @param professional (object) that the user want to add.
     * @return Professional Id generate during insertion --> will be used to test AppDao methods.
     */
    @Insert
    suspend fun insertProfessional(professional : Professional) : Long

    /**
     * Update the professional in parameters.
     *
     * @param professional (object) that the user want to update
     *
     */
    @Update
    suspend fun updateProfessional(professional: Professional)

    /**
     * Delete the professional in parameters.
     *
     * @param professional (object) that the user want to delete.
     */
    @Delete
    suspend fun deleteProfessional(professional: Professional)

    /**
     * Select all professionals ordered by last name.
     *
     * @return A list of all the professionals.
     */
    @Query(
        """
        SELECT * FROM professionals
        ORDER BY lastName
        """
    )
    fun getAllProfessionals() : Flow<List<Professional>>

    /**
     * Select one professional depending on the id assigned in the method parameters.
     *
     * @param id of the professional that the user wants to select.
     * @return a flow professional that has the same id as assigned.
     *
     */
    @Query(
        """
            SELECT * FROM professionals WHERE id = :id
            ORDER BY lastName ASC
        """
    )
    fun getProfessionalById(id : Int) : Flow<Professional?>

    /**
     * Select professionals depending on the user input. The method will research professionals having postalCode & city that match more or less with the user input.
     *
     * @param query is the user input that will be sent to the method so the research can be executed.
     * @return a flow list
     *
     */
    @Query(
        """
            SELECT * FROM professionals
            WHERE city LIKE '%' || :query || '%'
            OR postalCode LIKE '%' || :query || '%'
            ORDER BY lastName ASC
        """
    )
    fun getProfessionalByCityOrPostalCode(query : String) : Flow<List<Professional>>

    // Class Appointment (Data Methods)

    /**
     * Insert the appointment in parameters into the DB.
     *
     * @param appointment (object) that the user want to add.
     * @return Appointment id generate during insertion --> will be used to test AppDao methods.
     */
    @Insert
    suspend fun insertAppointment(appointment: Appointment) : Long

    /**
     * Update the appointment in parameters.
     *
     * @param appointment (object) that the user want to update
     *
     */
    @Update
    suspend fun updateAppointment(appointment: Appointment)

    /**
     * Delete the appointment in parameters.
     *
     * @param appointment (object) that the user want to delete.
     */
    @Delete
    suspend fun deleteAppointment(appointment: Appointment)

    /**
     * Select appointments depending on the selected date by the user. The method will research appointments having the same date as the selectedDate by the user.
     *
     * @param selectedDate is the user input that will be sent to the method so the research can be executed.
     * @return a flow list.
     *
     */
    @Query(
        """
            SELECT * FROM appointments
            WHERE date = :selectedDate
            ORDER BY time ASC
        """
    )
    fun getAppointmentByDate(selectedDate : String) : Flow<List<Appointment>>

    // Class AppointmentWithProfessional (Data Methods)

    /**
     * Return every appointment paired with its professional that matches with selectedDate.
     *
     * @param selectedDate is the user input that will be sent to the method so the research can be executed.
     * @return a flow list.
     */
    @Transaction
    @Query(
        """
            SELECT * FROM appointments
            WHERE date = :selectedDate
            ORDER BY time ASC
        """
    )
    fun getAppointmentWithProfessionalByDate(selectedDate: String): Flow<List<AppointmentWithProfessional>>
}
