package com.flamycat.kpohw2.serialization

import com.charleskorn.kaml.Yaml
import com.charleskorn.kaml.YamlConfiguration
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import java.util.UUID

val json = Json {
    serializersModule = SerializersModule {
        contextual(UUID::class, UuidSerializer)
    }
}

val yaml = Yaml(
    configuration = YamlConfiguration(),
    serializersModule = SerializersModule {
        contextual(UUID::class, UuidSerializer)
    }
)