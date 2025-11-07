package com.kreggscode.norwegianalphabets.data.model

data class NorwegianPhrase(
    val norwegian: String,
    val english: String,
    val pronunciation: String,
    val category: String
)

object NorwegianPhrases {
    val commonPhrases = listOf(
        // Basic Conversation
        NorwegianPhrase("Hva heter du?", "What is your name?", "vah heh-ter doo", "Basic"),
        NorwegianPhrase("Jeg heter...", "My name is...", "yay heh-ter", "Basic"),
        NorwegianPhrase("Hvordan har du det?", "How are you?", "voor-dahn hahr doo deh", "Basic"),
        NorwegianPhrase("Jeg har det bra", "I'm fine", "yay hahr deh brah", "Basic"),
        NorwegianPhrase("Snakker du engelsk?", "Do you speak English?", "snak-er doo eng-elsk", "Basic"),
        NorwegianPhrase("Jeg forstår ikke", "I don't understand", "yay for-stawr ik-eh", "Basic"),
        NorwegianPhrase("Unnskyld", "Excuse me/Sorry", "oon-shewl", "Basic"),
        
        // Questions
        NorwegianPhrase("Hvor er...?", "Where is...?", "voor air", "Questions"),
        NorwegianPhrase("Hva er dette?", "What is this?", "vah air det-eh", "Questions"),
        NorwegianPhrase("Når?", "When?", "nawr", "Questions"),
        NorwegianPhrase("Hvorfor?", "Why?", "voor-for", "Questions"),
        NorwegianPhrase("Hvem?", "Who?", "vemm", "Questions"),
        NorwegianPhrase("Hvor mye koster det?", "How much does it cost?", "voor mew-eh kos-ter deh", "Questions"),
        
        // Useful Phrases
        NorwegianPhrase("Jeg elsker Norge", "I love Norway", "yay els-ker nor-geh", "Useful"),
        NorwegianPhrase("Kan du hjælpe meg?", "Can you help me?", "kahn doo yel-peh may", "Useful"),
        NorwegianPhrase("Jeg er sulten", "I'm hungry", "yay air sool-ten", "Useful"),
        NorwegianPhrase("Jeg er tørst", "I'm thirsty", "yay air tursht", "Useful"),
        NorwegianPhrase("Hvor er toalettet?", "Where is the bathroom?", "voor air too-ah-let-et", "Useful"),
        NorwegianPhrase("Jeg liker det", "I like it", "yay lee-ker deh", "Useful"),
        NorwegianPhrase("Det er vakkert", "It's beautiful", "deh air vak-ert", "Useful"),
        
        // Travel
        NorwegianPhrase("Jeg vil gjerne...", "I would like...", "yay vil yair-neh", "Travel"),
        NorwegianPhrase("Hvor er stasjonen?", "Where is the station?", "voor air stah-shoo-nen", "Travel"),
        NorwegianPhrase("En billett, takk", "One ticket, please", "ehn bil-let tahk", "Travel"),
        NorwegianPhrase("Jeg er på ferie", "I'm on vacation", "yay air paw fair-ee-eh", "Travel"),
        
        // Weather
        NorwegianPhrase("Hvordan er været?", "How's the weather?", "voor-dahn air vair-et", "Weather"),
        NorwegianPhrase("Det er kaldt", "It's cold", "deh air kahlt", "Weather"),
        NorwegianPhrase("Det er varmt", "It's warm", "deh air vahrmt", "Weather"),
        NorwegianPhrase("Det snør", "It's snowing", "deh snur", "Weather"),
        NorwegianPhrase("Det regner", "It's raining", "deh rayn-er", "Weather")
    )
}
