package com.example.model

import androidx.annotation.DrawableRes

enum class AppLanguage(val code: String, val displayName: String) {
    TR("tr", "Türkçe"),
    EN("en", "English")
}

enum class EvidenceLevel {
    ESTABLISHED,
    LIMITED,
    INSUFFICIENT
}

enum class ExposureRoute {
    DERMAL,
    INHALATION,
    ORAL,
    OCULAR
}

enum class ProductCategory {
    FOOD_BEVERAGE,
    COSMETIC,
    PERSONAL_CARE,
    HOUSEHOLD_CLEANER
}

enum class AnalysisSource {
    DEMO_SAMPLE,
    PHOTO_DEMO,
    BARCODE_DEMO,
    MANUAL_ENTRY,
    AI_VISION,
    AI_ASSISTED
}

data class IngredientInfo(
    val id: String,
    val inciName: String,
    val commonNameTr: String,
    val commonNameEn: String,
    val casNumber: String,
    val ecNumber: String? = null,
    val eCode: String? = null,
    val formula: String? = null,
    val categoryTr: String,
    val categoryEn: String,
    val propertiesTr: String,
    val propertiesEn: String,
    val potentialEffectsTr: List<String>,
    val potentialEffectsEn: List<String>,
    val exposureRoutes: List<ExposureRoute>,
    val evidenceLevel: EvidenceLevel,
    val establishedEvidenceTr: String,
    val establishedEvidenceEn: String,
    val uncertainOrMissingDataTr: String,
    val uncertainOrMissingDataEn: String,
    val contextNoteTr: String,
    val contextNoteEn: String,
    val isFallbackUnknown: Boolean = false,
    val isAiGenerated: Boolean = false
)

data class ProductAnalysis(
    val id: String,
    val productName: String,
    val brandOrType: String,
    val barcode: String?,
    val category: ProductCategory,
    val analyzedAtLabel: String,
    val timestampMillis: Long,
    val isDemoSample: Boolean,
    val sourceType: AnalysisSource,
    @DrawableRes val imageResId: Int? = null,
    val imageUriString: String? = null,
    val rawIngredientsText: String,
    val ingredients: List<IngredientInfo>,
    val unrecognizedTokens: List<String>,
    val missingInfoTr: List<String>,
    val missingInfoEn: List<String>,
    val summaryTr: String,
    val summaryEn: String,
    val isAiAssisted: Boolean = false
)

data class UserProfileSettings(
    val userName: String = "Elif Kaya",
    val sensitivityFocus: String = "Hassas Cilt",
    val language: AppLanguage = AppLanguage.TR,
    val showDemoLabels: Boolean = true,
    val showUncertainDataDetails: Boolean = true,
    val darkMode: Boolean = false
)

data class AiLabelExtraction(
    val productName: String,
    val category: ProductCategory,
    val ingredients: List<String>,
    val note: String
)

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Streaming(val text: String) : AiUiState
    data class Success(val text: String) : AiUiState
    data class Error(val message: String) : AiUiState
}
