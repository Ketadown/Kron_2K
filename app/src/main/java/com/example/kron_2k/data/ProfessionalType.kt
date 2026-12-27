package com.example.kron_2k.data

/**
 * Available medical roles for a [Professional].
 *
 * @property label French display label shown in the UI.
 */
enum class ProfessionalType(val label: String) {
    PHARMACIST("Pharmacien"),
    GENERAL_PRACTITIONER("Médecin généraliste"),
    CARDIOLOGIST("Cardiologue"),
    PEDIATRICIAN("Pédiatre"),
    DERMATOLOGIST("Dermatologiste")
}