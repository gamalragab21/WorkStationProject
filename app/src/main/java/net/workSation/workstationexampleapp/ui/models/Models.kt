package net.workSation.workstationexampleapp.ui.models

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class AnimalType(
    val name: String,
    @DrawableRes val icon: Int,
    val color: Color
)

data class Animal(
    val id: String,
    val name: String,
    val breed: String,
    val age: String,
    val gender: String,
    val size: String,
    val type: String
)

data class AnimalDetail(
    val id: String,
    val name: String,
    val breed: String,
    val age: String,
    val gender: String,
    val size: String,
    val colors: List<String>,
    val status: String,
    val spayedNeutered: Boolean,
    val houseTrained: Boolean,
    val specialNeeds: Boolean,
    val shotsCurrent: Boolean,
    val email: String,
    val phone: String,
    val address: String
)

// Sample Data
fun getSampleAnimals(): List<Animal> {
    return listOf(
        Animal("1", "Luna", "Shih Tzu", "Young", "Female", "Small", "Dog"),
        Animal("2", "Max", "Golden Retriever", "Adult", "Male", "Large", "Dog"),
        Animal("3", "Bella", "Persian", "Young", "Female", "Medium", "Cat"),
        Animal("4", "Charlie", "Beagle", "Young", "Male", "Medium", "Dog"),
        Animal("5", "Lucy", "Tabby", "Adult", "Female", "Small", "Cat"),
        Animal("6", "Cooper", "Labrador", "Young", "Male", "Large", "Dog")
    )
}

fun getSampleAnimalDetail(): AnimalDetail {
    return AnimalDetail(
        id = "78676165",
        name = "Kiva aka Royalty",
        breed = "Shih Tzu",
        age = "Young",
        gender = "Female",
        size = "Small",
        colors = listOf("Black"),
        status = "adoptable",
        spayedNeutered = false,
        houseTrained = false,
        specialNeeds = false,
        shotsCurrent = true,
        email = "info@bigeasyanimalrescue.org",
        phone = "(504) 324-7773",
        address = "839 Spain St, New Orleans, LA 70117"
    )
}