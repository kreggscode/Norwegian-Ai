package com.kreggscode.norwegianalphabets.data.model

data class NorwegianVerb(
    val infinitive: String,
    val present: String,
    val past: String,
    val pastParticiple: String,
    val english: String,
    val pronunciation: String
)

object NorwegianVerbs {
    val commonVerbs = listOf(
        NorwegianVerb("å være", "er", "var", "vært", "to be", "aw vair-eh"),
        NorwegianVerb("å ha", "har", "hadde", "hatt", "to have", "aw hah"),
        NorwegianVerb("å gjøre", "gjør", "gjorde", "gjort", "to do", "aw yur-eh"),
        NorwegianVerb("å si", "sier", "sa", "sagt", "to say", "aw see"),
        NorwegianVerb("å gå", "går", "gikk", "gått", "to go", "aw gaw"),
        NorwegianVerb("å komme", "kommer", "kom", "kommet", "to come", "aw kom-eh"),
        NorwegianVerb("å se", "ser", "så", "sett", "to see", "aw seh"),
        NorwegianVerb("å vite", "vet", "visste", "visst", "to know", "aw vee-teh"),
        NorwegianVerb("å få", "får", "fikk", "fått", "to get", "aw faw"),
        NorwegianVerb("å ta", "tar", "tok", "tatt", "to take", "aw tah"),
        NorwegianVerb("å spise", "spiser", "spiste", "spist", "to eat", "aw spee-seh"),
        NorwegianVerb("å drikke", "drikker", "drakk", "drukket", "to drink", "aw drik-eh"),
        NorwegianVerb("å snakke", "snakker", "snakket", "snakket", "to speak", "aw snak-eh"),
        NorwegianVerb("å lese", "leser", "leste", "lest", "to read", "aw leh-seh"),
        NorwegianVerb("å skrive", "skriver", "skrev", "skrevet", "to write", "aw skree-veh"),
        NorwegianVerb("å høre", "hører", "hørte", "hørt", "to hear", "aw hur-eh"),
        NorwegianVerb("å lære", "lærer", "lærte", "lært", "to learn", "aw lair-eh"),
        NorwegianVerb("å arbeide", "arbeider", "arbeidet", "arbeidet", "to work", "aw ar-bay-deh"),
        NorwegianVerb("å bo", "bor", "bodde", "bodd", "to live", "aw boo"),
        NorwegianVerb("å elske", "elsker", "elsket", "elsket", "to love", "aw els-keh")
    )
}
