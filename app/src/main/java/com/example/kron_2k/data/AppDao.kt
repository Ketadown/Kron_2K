package com.example.kron_2k.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Access & Manipulation of Professionals and Appointments data.
 */
@Dao
interface AppDao {

    /**
     * Class Professional (Data Methods)
     */

    /**
     * Insert the profesional in parameters into the DB.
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
     * Select one user depending on the id assigned in the method parameters.
     *
     * @param professional (id) that the user want to select.
     * @return a flow professional that have the same id as assigned.
     *
     */
    @Query(
        """
            SELECT * FROM professionals WHERE id = :Id
        """
    )
    fun getProfessionalById(Id : Int) : Flow<Professional?>

    /**
     * Select professionals depending on the user input. The method will research professionals having postalCode & city that match more or less with the user input.
     *
     * @param query is the user input that will be send to the method so the research can be executed.
     * @return a flow list
     *
     */

    @Query(
        """
            SELECT * FROM professionals
            WHERE city LIKE '%' || :query || '%'
            OR postalCode LIKE '%' || :query || '%'
            ORDER BY lastName
        """
    )
    fun getProfessionalByResearch(query : String) : Flow<List<Professional>>

    /**
     * Class Appointment (Data Methods)
     */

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
     * Select appoinments depending on the selected date by the user. The method will research appointments having the same date as the selected_date by the user.
     *
     * @param selected_date is the user input that will be send to the method so the research can be executed.
     * @return a flow list.
     *
     */
    @Query(
        """
            SELECT * FROM appointments
            WHERE date = :selected_date
        """
    )
    fun getAppointmentByDate(selected_date : String) : Flow<List<Appointment>>












}
