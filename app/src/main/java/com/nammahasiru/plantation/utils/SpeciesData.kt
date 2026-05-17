package com.nammahasiru.plantation.utils

object SpeciesData {
    
    data class Species(
        val id: Int,
        val commonName: String,
        val scientificName: String,
        val description: String,
        val bestSoilType: String,
        val waterRequirement: String,
        val sunlight: String,
        val growthRate: String,
        val successRate: Float,
        val benefits: List<String>
    )

    fun getAllSpecies(): List<Species> {
        return listOf(
            Species(
                id = 1,
                commonName = "Neem",
                scientificName = "Azadirachta indica",
                description = "Hardy tree with medicinal properties and pesticide benefits. Thrives in most soil types and requires minimal water.",
                bestSoilType = "All soil types",
                waterRequirement = "Low",
                sunlight = "Full sun",
                growthRate = "Medium",
                successRate = 95f,
                benefits = listOf("Medicinal", "Pesticide", "Air purification", "Long-lived")
            ),
            Species(
                id = 2,
                commonName = "Mango",
                scientificName = "Mangifera indica",
                description = "Fruit-bearing tree with moderate growth. Provides excellent shade and nutritious fruits. Requires good drainage.",
                bestSoilType = "Well-drained loam",
                waterRequirement = "Moderate",
                sunlight = "Full sun",
                growthRate = "Moderate",
                successRate = 85f,
                benefits = listOf("Fruit production", "Shade", "Income generation", "Nutritious")
            ),
            Species(
                id = 3,
                commonName = "Coconut",
                scientificName = "Cocos nucifera",
                description = "Tropical species with high survival rate in coastal areas. Multiple uses and high economic value.",
                bestSoilType = "Sandy loam",
                waterRequirement = "High",
                sunlight = "Full sun",
                growthRate = "Slow",
                successRate = 80f,
                benefits = listOf("Coconut production", "Wood", "Fibers", "Oil extraction")
            ),
            Species(
                id = 4,
                commonName = "Tamarind",
                scientificName = "Tamarindus indica",
                description = "Drought resistant tree with long lifespan. Produces edible fruits and provides valuable wood. Low maintenance.",
                bestSoilType = "Any soil type",
                waterRequirement = "Low",
                sunlight = "Full sun",
                growthRate = "Slow",
                successRate = 90f,
                benefits = listOf("Drought resistant", "Long-lived", "Fruit production", "Wood value")
            ),
            Species(
                id = 5,
                commonName = "Banyan",
                scientificName = "Ficus benghalensis",
                description = "Sacred tree symbolizing strength and longevity. Provides extensive shade and supports biodiversity.",
                bestSoilType = "Well-drained soil",
                waterRequirement = "Moderate",
                sunlight = "Full sun to partial shade",
                growthRate = "Fast",
                successRate = 92f,
                benefits = listOf("Shade provider", "Biodiversity", "Cultural significance", "Long-lived")
            ),
            Species(
                id = 6,
                commonName = "Guava",
                scientificName = "Psidium guajava",
                description = "Hardy fruit-bearing tree that grows quickly. Tolerates poor soil and requires minimal maintenance.",
                bestSoilType = "Any soil type",
                waterRequirement = "Low",
                sunlight = "Full sun",
                growthRate = "Fast",
                successRate = 88f,
                benefits = listOf("Fast growth", "Fruit production", "Low maintenance", "Vitamin C rich")
            ),
            Species(
                id = 7,
                commonName = "Pipal",
                scientificName = "Ficus religiosa",
                description = "Sacred fig tree with air-purifying properties. Provides shade and supports wildlife. Moderate growth.",
                bestSoilType = "Well-drained soil",
                waterRequirement = "Moderate",
                sunlight = "Full sun to partial shade",
                growthRate = "Moderate",
                successRate = 87f,
                benefits = listOf("Air purification", "Wildlife support", "Sacred value", "Medicinal")
            ),
            Species(
                id = 8,
                commonName = "Ashoka",
                scientificName = "Saraca asoca",
                description = "Ornamental tree with beautiful flowers and medicinal properties. Prefers slightly acidic soil.",
                bestSoilType = "Loamy soil",
                waterRequirement = "Moderate",
                sunlight = "Partial shade to full sun",
                growthRate = "Moderate",
                successRate = 75f,
                benefits = listOf("Beautiful flowers", "Medicinal properties", "Ornamental", "Attracts butterflies")
            )
        )
    }

    fun getSpeciesByName(name: String): Species? {
        return getAllSpecies().find { it.commonName.equals(name, ignoreCase = true) }
    }

    fun getSpeciesBySoilType(soilType: String): List<Species> {
        return getAllSpecies().filter { 
            it.bestSoilType.contains(soilType, ignoreCase = true) ||
            it.bestSoilType.contains("All", ignoreCase = true) ||
            it.bestSoilType.contains("Any", ignoreCase = true)
        }
    }

    fun getTopSpeciesBySuccessRate(limit: Int = 5): List<Species> {
        return getAllSpecies().sortedByDescending { it.successRate }.take(limit)
    }
}
