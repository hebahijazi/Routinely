package com.example.routinely.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation destinations.
 *
 * @author Heba Hijazi
 */
@Serializable
object TodayDestination

@Serializable
object HabitsDestination

@Serializable
object StatsDestination

@Serializable
data class AddEditDestination(val habitId: Int? = null)

@Serializable
data class DetailsDestination(val habitId: Int)