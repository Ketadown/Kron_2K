package com.example.kron_2k

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.kron_2k.data.AppDao
import com.example.kron_2k.data.Appointment
import com.example.kron_2k.data.Kron2kDataBase
import com.example.kron_2k.data.Professional
import com.example.kron_2k.data.ProfessionalType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented tests verifying Room database operations on [Kron2kDataBase].
 */
@RunWith(AndroidJUnit4::class)
class Kron2kDatabaseTest {

    private fun testDb(block: suspend (AppDao) -> Unit) = runBlocking {
        val db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            Kron2kDataBase::class.java
        ).allowMainThreadQueries().build()
        try {
            block(db.appDao())
        } finally {
            db.close()
        }
    }

    /**
     * Checks that inserting a professional works and can be read back by ID.
     */
    @Test
    fun insertAndGetProfessional() = testDb { dao ->
        val id = dao.insertProfessional(
            Professional(
                lastName = "Rigal",
                firstName = "Jean",
                type = ProfessionalType.PHARMACIST,
                address = "10 Rue Principale",
                postalCode = "31840",
                city = "Seilh",
                email = "rigal@gmail.com",
                phone = "0612345678"
            )
        ).toInt()

        val found = dao.getProfessionalById(id).first()
        assertNotNull(found)
        assertEquals("Rigal", found?.lastName)
        assertEquals("Seilh", found?.city)
    }

    /**
     * Checks that updating a professional modifies its fields in the database.
     */
    @Test
    fun updateProfessional() = testDb { dao ->
        val id = dao.insertProfessional(
            Professional(
                lastName = "Henot",
                firstName = "Guenièvre",
                type = ProfessionalType.GENERAL_PRACTITIONER,
                address = "1 Rue Jean Jaurès",
                postalCode = "31000",
                city = "Toulouse",
                email = "henot@gmail.com",
                phone = "0600000000"
            )
        ).toInt()

        val original = dao.getProfessionalById(id).first()!!
        dao.updateProfessional(original.copy(city = "Blagnac", postalCode = "31700"))

        val updated = dao.getProfessionalById(id).first()!!
        assertEquals("Blagnac", updated.city)
        assertEquals("31700", updated.postalCode)
    }

    /**
     * Checks that searching by city or postal code filters professionals correctly.
     */
    @Test
    fun searchProfessionalByCityOrPostalCode() = testDb { dao ->
        dao.insertProfessional(
            Professional(
                lastName = "Rigal",
                firstName = "Jean",
                type = ProfessionalType.PHARMACIST,
                address = "10 Rue Principale",
                postalCode = "31840",
                city = "Seilh",
                email = "rigal@gmail.com",
                phone = "0612345678"
            )
        )
        dao.insertProfessional(
            Professional(
                lastName = "Henot",
                firstName = "Guenièvre",
                type = ProfessionalType.GENERAL_PRACTITIONER,
                address = "1 Rue Jean Jaurès",
                postalCode = "31000",
                city = "Toulouse",
                email = "henot@gmail.com",
                phone = "0699999999"
            )
        )

        val byCity = dao.getProfessionalByCityOrPostalCode("Toulouse").first()
        assertEquals(1, byCity.size)
        assertEquals("Henot", byCity.first().lastName)

        val byPostalCode = dao.getProfessionalByCityOrPostalCode("31840").first()
        assertEquals(1, byPostalCode.size)
        assertEquals("Rigal", byPostalCode.first().lastName)
    }

    /**
     * Checks that appointments for a date are returned with their professional and sorted by time.
     */
    @Test
    fun insertAndGetAppointmentsByDateSorted() = testDb { dao ->
        val proId = dao.insertProfessional(
            Professional(
                lastName = "El-Damad",
                firstName = "Karim",
                type = ProfessionalType.CARDIOLOGIST,
                address = "5 Avenue de Toulouse",
                postalCode = "31270",
                city = "Cugnaux",
                email = "eldamad@gmail.com",
                phone = "0611223344"
            )
        ).toInt()

        dao.insertAppointment(
            Appointment(title = "Suivi après-midi", time = "16:30", date = "2026-12-27", idPro = proId)
        )
        dao.insertAppointment(
            Appointment(title = "Présentation matin", time = "09:30", date = "2026-12-27", idPro = proId)
        )
        dao.insertAppointment(
            Appointment(title = "Autre jour", time = "10:00", date = "2026-12-28", idPro = proId)
        )

        val results = dao.getAppointmentWithProfessionalByDate("2026-12-27").first()
        assertEquals(2, results.size)
        assertEquals("09:30", results[0].appointment.time)
        assertEquals("16:30", results[1].appointment.time)
        assertEquals("El-Damad", results[0].professional.lastName)
    }

    /**
     * Checks that deleting an appointment removes only that appointment and keeps the professional.
     */
    @Test
    fun deleteAppointment() = testDb { dao ->
        val proId = dao.insertProfessional(
            Professional(
                lastName = "Morel",
                firstName = "Claire",
                type = ProfessionalType.PEDIATRICIAN,
                address = "12 Rue des Fleurs",
                postalCode = "31700",
                city = "Blagnac",
                email = "morel@gmail.com",
                phone = "0655443322"
            )
        ).toInt()

        val apptId = dao.insertAppointment(
            Appointment(title = "Visite", time = "11:00", date = "2026-12-27", idPro = proId)
        ).toInt()

        val appt = dao.getAppointmentByDate("2026-12-27").first().first { it.idAppointment == apptId }
        dao.deleteAppointment(appt)

        assertEquals(0, dao.getAppointmentByDate("2026-12-27").first().size)
        assertNotNull(dao.getProfessionalById(proId).first())
    }

    /**
     * Checks that deleting a professional automatically deletes its linked appointments (CASCADE).
     */
    @Test
    fun deleteProfessionalCascade() = testDb { dao ->
        val proId = dao.insertProfessional(
            Professional(
                lastName = "Benali",
                firstName = "Youssef",
                type = ProfessionalType.DERMATOLOGIST,
                address = "8 Allée Jean Jaurès",
                postalCode = "31770",
                city = "Colomiers",
                email = "benali@gmail.com",
                phone = "0677889900"
            )
        ).toInt()

        dao.insertAppointment(
            Appointment(title = "Dépôt échantillons", time = "14:00", date = "2026-12-27", idPro = proId)
        )

        val pro = dao.getProfessionalById(proId).first()!!
        dao.deleteProfessional(pro)

        assertNull(dao.getProfessionalById(proId).first())
        assertEquals(0, dao.getAppointmentByDate("2026-12-27").first().size)
    }
}
