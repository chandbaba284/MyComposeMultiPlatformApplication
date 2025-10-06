package org.example.project.expect

import android.content.Context
import org.example.project.R

actual class CharacterDetailStrings {
    actual val name: String = appContext.getString(R.string.character_name)

    actual val status: String = appContext.getString(R.string.character_status)

    actual val species: String = appContext.getString(R.string.character_species)

    actual val origin: String = appContext.getString(R.string.character_origin)

}