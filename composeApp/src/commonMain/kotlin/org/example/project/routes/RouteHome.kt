package org.example.project.routes

import kotlinx.serialization.Serializable

@Serializable
object RouteHome

@Serializable
data class RouteCharacterDetails(val characterId : String)