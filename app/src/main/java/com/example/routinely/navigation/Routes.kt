package com.example.routinely.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation destinations.
 *
 * @author Heba Hijazi
 */
@Serializable
object TodayRoute

@Serializable
object HabitsRoute

@Serializable
object StatsRoute

@Serializable
data class AddEditRoute(val habitId: Int? = null)

@Serializable
data class DetailsRoute(val habitId: Int)