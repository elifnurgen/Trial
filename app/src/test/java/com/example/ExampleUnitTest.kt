package com.example

import com.example.data.SampleChemRepository
import com.example.model.AnalysisSource
import com.example.model.ProductCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `matches food e-codes and turkish ingredient names`() {
        val result = SampleChemRepository.analyzeInput(
            productName = "Örnek İçecek",
            rawIngredients = "E330, E211, Aspartam, Kafein, Bilinmeyen Katkı",
            barcode = null,
            selectedCategory = ProductCategory.FOOD_BEVERAGE,
            imageUriString = null,
            imageResId = null,
            sourceType = AnalysisSource.MANUAL_ENTRY
        )

        assertEquals(ProductCategory.FOOD_BEVERAGE, result.category)
        assertEquals(4, result.ingredients.size)
        assertTrue(result.ingredients.any { it.eCode == "E330" })
        assertTrue(result.ingredients.any { it.eCode == "E211" })
        assertTrue(result.ingredients.any { it.eCode == "E951" })
        assertTrue(result.ingredients.any { it.id == "caffeine" })
        assertEquals(listOf("Bilinmeyen Katkı"), result.unrecognizedTokens)
    }

    @Test
    fun `demo catalog covers food cosmetic personal care and cleaner categories`() {
        val categories = SampleChemRepository.demoProducts.map { it.category }.toSet()
        assertTrue(categories.contains(ProductCategory.FOOD_BEVERAGE))
        assertTrue(categories.contains(ProductCategory.COSMETIC))
        assertTrue(categories.contains(ProductCategory.PERSONAL_CARE))
        assertTrue(categories.contains(ProductCategory.HOUSEHOLD_CLEANER))
    }

    @Test
    fun `searchIngredients finds e-codes turkish names and cas numbers`() {
        val byECode = SampleChemRepository.searchIngredients("e330")
        assertTrue(byECode.any { it.id == "citric_acid" })

        val byTurkish = SampleChemRepository.searchIngredients("şekersiz")
        val productMatches = SampleChemRepository.searchProducts("şekersiz", SampleChemRepository.demoProducts)
        assertTrue(byTurkish.isEmpty())
        assertTrue(productMatches.any { it.id == "demo_cola_beverage" })

        val byCas = SampleChemRepository.searchIngredients("22839-47-0")
        assertTrue(byCas.any { it.id == "aspartame" })
    }
}
