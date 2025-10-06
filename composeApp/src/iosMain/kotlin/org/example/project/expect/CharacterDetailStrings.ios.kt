package org.example.project.expect

import platform.Foundation.NSBundle
import platform.posix.gets

actual class CharacterDetailStrings {
    private fun getString(key: String): String {
        return NSBundle.mainBundle.localizedStringForKey(key, value = null, table = null)
    }
    actual val name: String
        get() = getString("characterName")
    actual val status: String
        get() = getString("characterstatus")
    actual val species: String
        get() = getString("characterspecies")
    actual val origin: String
        get() = getString("characterorigin")

}