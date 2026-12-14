package com.survivalcoding.pokemon.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonDto(
    val id: Int? = null,
    val name: String? = null,
    @SerialName("base_experience")
    val baseExperience: Int? = null,
    val height: Int? = null,
    @SerialName("is_default")
    val isDefault: Boolean? = null,
    val order: Int? = null,
    val weight: Int? = null,
    val abilities: List<AbilityDto>? = null,
    @SerialName("past_abilities")
    val pastAbilities: List<PastAbilityDto>? = null,
    val forms: List<NamedApiResourceDto>? = null,
    @SerialName("game_indices")
    val gameIndices: List<GameIndexDto>? = null,
    @SerialName("held_items")
    val heldItems: List<HeldItemDto>? = null,
    @SerialName("location_area_encounters")
    val locationAreaEncounters: String? = null,
    val moves: List<MoveDto>? = null,
    val species: NamedApiResourceDto? = null,
    val sprites: SpritesDto? = null,
    val cries: CriesDto? = null,
    val stats: List<StatDto>? = null,
    @SerialName("past_stats")
    val pastStats: List<PastStatDto>? = null,
    val types: List<TypeDto>? = null,
    @SerialName("past_types")
    val pastTypes: List<PastTypeDto>? = null,
)

/** PokeAPI 전반에서 쓰이는 { "name", "url" } 형태 */
@Serializable
data class NamedApiResourceDto(
    val name: String? = null,
    val url: String? = null,
)

@Serializable
data class AbilityDto(
    @SerialName("is_hidden")
    val isHidden: Boolean? = null,
    val slot: Int? = null,
    val ability: NamedApiResourceDto? = null,
)

@Serializable
data class PastAbilityDto(
    val generation: NamedApiResourceDto? = null,
    val abilities: List<AbilityDto>? = null,
)

@Serializable
data class GameIndexDto(
    @SerialName("game_index")
    val gameIndex: Int? = null,
    val version: NamedApiResourceDto? = null,
)

@Serializable
data class HeldItemDto(
    val item: NamedApiResourceDto? = null,
    @SerialName("version_details")
    val versionDetails: List<HeldItemVersionDto>? = null,
)

@Serializable
data class HeldItemVersionDto(
    val rarity: Int? = null,
    val version: NamedApiResourceDto? = null,
)

@Serializable
data class MoveDto(
    val move: NamedApiResourceDto? = null,
    @SerialName("version_group_details")
    val versionGroupDetails: List<VersionGroupDetailDto>? = null,
)

@Serializable
data class VersionGroupDetailDto(
    @SerialName("level_learned_at")
    val levelLearnedAt: Int? = null,
    @SerialName("version_group")
    val versionGroup: NamedApiResourceDto? = null,
    @SerialName("move_learn_method")
    val moveLearnMethod: NamedApiResourceDto? = null,
    val order: Int? = null,
    @SerialName("enhancement_level")
    val enhancementLevel: Int? = null,
)

@Serializable
data class SpritesDto(
    @SerialName("back_default")
    val backDefault: String? = null,
    @SerialName("back_female")
    val backFemale: String? = null,
    @SerialName("back_shiny")
    val backShiny: String? = null,
    @SerialName("back_shiny_female")
    val backShinyFemale: String? = null,
    @SerialName("front_default")
    val frontDefault: String? = null,
    @SerialName("front_female")
    val frontFemale: String? = null,
    @SerialName("front_shiny")
    val frontShiny: String? = null,
    @SerialName("front_shiny_female")
    val frontShinyFemale: String? = null,
    val other: OtherSpritesDto? = null,
    /** generation 이름("generation-i") → 게임 이름("red-blue") → 스프라이트 */
    val versions: Map<String, Map<String, SpriteSetDto>>? = null,
)

@Serializable
data class OtherSpritesDto(
    val home: SpriteSetDto? = null,
    val showdown: SpriteSetDto? = null,
    @SerialName("dream_world")
    val dreamWorld: SpriteSetDto? = null,
    @SerialName("official-artwork")
    val officialArtwork: OfficialArtworkDto? = null,
)

@Serializable
data class OfficialArtworkDto(
    @SerialName("front_default")
    val frontDefault: String? = null,
    @SerialName("front_shiny")
    val frontShiny: String? = null,
    val versions: Map<String, Map<String, SpriteSetDto>>? = null,
)

/**
 * 버전/게임별 스프라이트 묶음.
 * 게임마다 제공하는 필드가 달라서 가능한 필드를 모두 nullable 로 모아둔 공용 타입.
 */
@Serializable
data class SpriteSetDto(
    @SerialName("back_default")
    val backDefault: String? = null,
    @SerialName("back_female")
    val backFemale: String? = null,
    @SerialName("back_shiny")
    val backShiny: String? = null,
    @SerialName("back_shiny_female")
    val backShinyFemale: String? = null,
    @SerialName("front_default")
    val frontDefault: String? = null,
    @SerialName("front_female")
    val frontFemale: String? = null,
    @SerialName("front_shiny")
    val frontShiny: String? = null,
    @SerialName("front_shiny_female")
    val frontShinyFemale: String? = null,
    @SerialName("back_gray")
    val backGray: String? = null,
    @SerialName("front_gray")
    val frontGray: String? = null,
    @SerialName("back_gbc")
    val backGbc: String? = null,
    @SerialName("front_gbc")
    val frontGbc: String? = null,
    @SerialName("back_transparent")
    val backTransparent: String? = null,
    @SerialName("front_transparent")
    val frontTransparent: String? = null,
    @SerialName("back_transparent_gray")
    val backTransparentGray: String? = null,
    @SerialName("front_transparent_gray")
    val frontTransparentGray: String? = null,
    @SerialName("back_shiny_transparent")
    val backShinyTransparent: String? = null,
    @SerialName("front_shiny_transparent")
    val frontShinyTransparent: String? = null,
    val animated: SpriteSetDto? = null,
    val icons: SpriteSetDto? = null,
)

@Serializable
data class CriesDto(
    val latest: String? = null,
    val legacy: String? = null,
)

@Serializable
data class StatDto(
    @SerialName("base_stat")
    val baseStat: Int? = null,
    val effort: Int? = null,
    val stat: NamedApiResourceDto? = null,
)

@Serializable
data class PastStatDto(
    val generation: NamedApiResourceDto? = null,
    val stats: List<StatDto>? = null,
)

@Serializable
data class TypeDto(
    val slot: Int? = null,
    val type: NamedApiResourceDto? = null,
)

@Serializable
data class PastTypeDto(
    val generation: NamedApiResourceDto? = null,
    val types: List<TypeDto>? = null,
)
