package com.moaz.evorii.domain

data class Profile(
    val id: Int,
    val name: String,
    val age: Int,
    val countryAr: String,
    val countryEn: String,
    val cityAr: String,
    val cityEn: String,
    val jobAr: String,
    val jobEn: String,
    val bioAr: String,
    val bioEn: String,
    val interests: List<String>,
    val values: List<String>,
    val verified: Boolean,
    val likesYou: Boolean
)

data class Message(val fromMe: Boolean, val text: String)

enum class Screen { Welcome, SignIn, SignUp, Discover, Recommendations, Interests, Chats, Chat, MyProfile, Settings, Notifications }

/** Compatibility: shared interests + shared values, scaled to 55..98. */
object Compatibility {
    fun score(myInterests: Set<String>, myValues: Set<String>, p: Profile): Int {
        val sharedI = p.interests.count { it in myInterests }
        val sharedV = p.values.count { it in myValues }
        return (55 + sharedI * 9 + sharedV * 12).coerceIn(55, 98)
    }
}
